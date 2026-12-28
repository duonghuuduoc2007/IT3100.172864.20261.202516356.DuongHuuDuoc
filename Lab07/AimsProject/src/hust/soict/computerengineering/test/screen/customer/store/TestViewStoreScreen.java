package hust.soict.computerengineering.test.screen.customer.store;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.screen.customer.controller.ViewStoreController;
import hust.soict.computerengineering.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
	private static Store store;
	private static Cart cart;
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		final String STORE_FXML_FILE_PATH = "/hust/soict/computerengineering/aims/screen/customer/view/Store.fxml";
		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
		ViewStoreController viewStoreController = new ViewStoreController(store, cart);
		fxmlLoader.setController(viewStoreController);
		Parent root = fxmlLoader.load();

		primaryStage.setTitle("Store");
		primaryStage.setScene(new Scene(root));
		primaryStage.show();
	}

	public static void main(String[] args) {
		store = new Store();
		cart=new Cart();
		store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
		store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f));
		store.addMedia(new DigitalVideoDisc("Aladdin", "Animation", 18.99f));
	    
	    Book book1 = new Book();
	    book1.setTitle("Title 1");
	    book1.setCategory("Category 1");
	    book1.setCost(13.01f);
	    book1.setId(5);
	    Book book2 = new Book();
	    book2.setTitle("Title 2");
	    book2.setCategory("Category 2");
	    book2.setCost(20.07f);
	    book2.setId(6);
	    store.addMedia(book1);
	    store.addMedia(book2);
		launch(args);
	}
}