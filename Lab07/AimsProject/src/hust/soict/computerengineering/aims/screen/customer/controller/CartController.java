package hust.soict.computerengineering.aims.screen.customer.controller;

import java.io.IOException;
import java.util.function.Predicate;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.exception.PlayerException;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;
import hust.soict.computerengineering.aims.store.Store;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class CartController {
	private Store store;
	private Cart cart;

	public CartController(Store store, Cart cart) {
		this.store = store;
		this.cart = cart;
	}

	@FXML
	private Button btnPlay;

	@FXML
	private Button btnRemove;

	@FXML
	private TableColumn<Media, Integer> colMediaId;

	@FXML
	private TableColumn<Media, String> colMediaTitle;

	@FXML
	private TableColumn<Media, String> colMediaCategory;

	@FXML
	private TableColumn<Media, Float> colMediaCost;

	@FXML
	private Label costLabel;

	@FXML
	private ToggleGroup filterCategory;

	@FXML
	private RadioButton radioBtnFilterId;

	@FXML
	private RadioButton radioBtnFilterTitle;

	@FXML
	private TableView<Media> tblMedia;

	@FXML
	private TextField tfFilter;

	@FXML
	public void initialize() {
		colMediaId.setCellValueFactory(new PropertyValueFactory<Media, Integer>("id"));
		colMediaTitle.setCellValueFactory(new PropertyValueFactory<Media, String>("title"));
		colMediaCategory.setCellValueFactory(new PropertyValueFactory<Media, String>("category"));
		colMediaCost.setCellValueFactory(new PropertyValueFactory<Media, Float>("cost"));

		if (cart.getItemsOrdered() != null) {
			tblMedia.setItems(cart.getItemsOrdered());
		}

		btnPlay.setVisible(false);
		btnRemove.setVisible(false);
		costLabel.setText(String.format("%.2f $", cart.totalCost()));

		tblMedia.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Media>() {
			@Override
			public void changed(ObservableValue<? extends Media> observable, Media oldValue, Media newValue) {
				updateButtonBar(newValue);
			}
		});

		tfFilter.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
				showFilteredMedia(newValue);
			}
		});
	}

	void showFilteredMedia(String filter) {
		FilteredList<Media> filteredData = new FilteredList<Media>(cart.getItemsOrdered());

		if (filter == null || filter.isEmpty()) {
			tblMedia.setItems(cart.getItemsOrdered());
			return;
		}

		if (radioBtnFilterId.isSelected()) {
			filteredData.setPredicate(new Predicate<Media>() {
				@Override
				public boolean test(Media media) {
					return String.valueOf(media.getId()).contains(filter);
				}
			});
		} else if (radioBtnFilterTitle.isSelected()) {
			filteredData.setPredicate(new Predicate<Media>() {
				@Override
				public boolean test(Media media) {
					return media.getTitle().toLowerCase().contains(filter.toLowerCase());
				}
			});
		}

		tblMedia.setItems(filteredData);
	}

	void updateButtonBar(Media media) {
		if (media == null) {
			btnPlay.setVisible(false);
			btnRemove.setVisible(false);
		} else {
			btnRemove.setVisible(true);
			if (media instanceof Playable) {
				btnPlay.setVisible(true);
			} else {
				btnPlay.setVisible(false);
			}
		}
	}

	@FXML
	void btnPlayPressed(ActionEvent event) {
		Media media = tblMedia.getSelectionModel().getSelectedItem();
		if (media instanceof Playable) {
			try {
				((Playable) media).play();

				String message = "";
				if (media instanceof DigitalVideoDisc) {
					DigitalVideoDisc dvd = (DigitalVideoDisc) media;
					message = "Playing DVD: " + dvd.getTitle() + "\n" + "DVD length: " + dvd.getLength();
				} else if (media instanceof CompactDisc) {
					CompactDisc cd = (CompactDisc) media;
					message = "Playing CD: " + cd.getTitle() + "\n" + "CD length: " + cd.getLength() + "\n";
				}

				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setTitle("Playing Media");
				alert.setHeaderText(null);
				alert.setContentText(message);
				alert.showAndWait();
			} catch (PlayerException e) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Illegal Media length");
				alert.setHeaderText(null);
				alert.setContentText(e.getMessage());
				alert.showAndWait();
			}
		}
	}

	@FXML
	void btnRemovePressed(ActionEvent event) {
		Media media = tblMedia.getSelectionModel().getSelectedItem();
		if (media != null) {
			cart.removeMedia(media);
			costLabel.setText(String.format("%.2f $", cart.totalCost()));
		}
	}

	@FXML
	void btnPlaceOrderPressed(ActionEvent event) {
		if (cart.getItemsOrdered().isEmpty()) {
			Alert alert = new Alert(Alert.AlertType.WARNING);
			alert.setTitle("Place Order");
			alert.setHeaderText(null);
			alert.setContentText("Your cart is empty!");
			alert.showAndWait();
			return;
		}

		cart.clear();
		costLabel.setText("0.00 $");

		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Place Order");
		alert.setHeaderText(null);
		alert.setContentText("An order has been created!");
		alert.showAndWait();
	}

	@FXML
	void btnViewStorePressed(ActionEvent event) {
		try {
			final String STORE_FXML_FILE_PATH = "/hust/soict/computerengineering/aims/screen/customer/view/Store.fxml";
			FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
			fxmlLoader.setController(new ViewStoreController(store, cart));
			Parent root = fxmlLoader.load();

			Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
			stage.setScene(new Scene(root));
			stage.setTitle("Store");
			stage.show();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}