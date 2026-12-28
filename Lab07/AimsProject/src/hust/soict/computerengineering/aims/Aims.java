package hust.soict.computerengineering.aims;

import java.util.Scanner;

import hust.soict.computerengineering.aims.cart.Cart;
import hust.soict.computerengineering.aims.exception.PlayerException;
import hust.soict.computerengineering.aims.media.Book;
import hust.soict.computerengineering.aims.media.CompactDisc;
import hust.soict.computerengineering.aims.media.DigitalVideoDisc;
import hust.soict.computerengineering.aims.media.Media;
import hust.soict.computerengineering.aims.media.Playable;
import hust.soict.computerengineering.aims.store.Store;

public class Aims {
	public static void showMenu() {
		System.out.println("AIMS: ");
		System.out.println("--------------------------------");
		System.out.println("1. View store");
		System.out.println("2. Update store");
		System.out.println("3. See current cart");
		System.out.println("0. Exit");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3");
	}

	public static void storeMenu() {
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. See a media's details");
		System.out.println("2. Add a media to cart");
		System.out.println("3. Play a media");
		System.out.println("4. See current cart");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3-4");
	}

	public static void mediaDetailsMenu() {
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. Add to cart");
		System.out.println("2. Play");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2");
	}

	public static void cartMenu() {
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. Filter media in cart");
		System.out.println("2. Sort media in cart");
		System.out.println("3. Remove media from cart");
		System.out.println("4. Play a media");
		System.out.println("5. Place order");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3-4-5");
	}

	public static void main(String[] args) {
		Store store = new Store();
		Cart cart = new Cart();
		Scanner scanner = new Scanner(System.in);

		DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
		DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
		Book book1 = new Book();
		book1.setTitle("Clean Code");
		book1.setCategory("Programming");
		book1.setCost(29.99f);
		book1.addAuthor("Robert C. Martin");
		CompactDisc cd1 = new CompactDisc("Various Artists");
		cd1.setTitle("Greatest Hits");
		cd1.setCategory("Music");
		cd1.setCost(15.50f);

		store.addMedia(dvd1);
		store.addMedia(dvd2);
		store.addMedia(book1);
		store.addMedia(cd1);

		int choice;
		do {
			showMenu();
			choice = Integer.parseInt(scanner.nextLine());
			switch (choice) {
			case 1:
				handleViewStore(scanner, store, cart);
				break;
			case 2:
				handleUpdateStore(scanner, store);
				break;
			case 3:
				handleSeeCurrentCart(scanner, cart);
				break;
			case 0:
				System.out.println("Exiting AIMS. Goodbye!");
				break;
			default:
				System.out.println("Invalid choice! Please choose 0-1-2-3.");
			}
		} while (choice != 0);

		scanner.close();
	}

	private static void handleViewStore(Scanner scanner, Store store, Cart cart) {
		int storeChoice;
		do {
			store.printStore();
			storeMenu();
			storeChoice = Integer.parseInt(scanner.nextLine());
			switch (storeChoice) {
			case 1:
				System.out.print("Enter the title of the media: ");
				String detailTitle = scanner.nextLine();
				Media foundMedia = store.searchByTitle(detailTitle);
				if (foundMedia == null) {
					System.out.println("No media found with title: " + detailTitle);
				} else {
					System.out.println(foundMedia.toString());
					handleMediaDetails(scanner, foundMedia, cart);
				}
				break;

			case 2:
				System.out.print("Enter the title of the media to add to cart: ");
				String addTitle = scanner.nextLine();
				Media mediaToAdd = store.searchByTitle(addTitle);
				if (mediaToAdd == null) {
					System.out.println("No media found with title: " + addTitle);
				} else {
					cart.addMedia(mediaToAdd);
					if (mediaToAdd instanceof DigitalVideoDisc) {
						System.out.println("Number of DVDs in current cart: " + cart.numberOfDVDs());
					}
				}
				break;

			case 3:
				System.out.print("Enter the title of the media to play: ");
				String playTitle = scanner.nextLine();
				Media mediaToPlay = store.searchByTitle(playTitle);
				if (mediaToPlay == null) {
					System.out.println("No media found with title: " + playTitle);
				} else if (mediaToPlay instanceof Playable) {
					try {
					((Playable) mediaToPlay).play();
					} catch (PlayerException e) {
						e.printStackTrace();
					}
				} else {
					System.out.println("This media type cannot be played.");
				}
				break;

			case 4:
				handleSeeCurrentCart(scanner, cart);
				break;

			case 0:
				break;

			default:
				System.out.println("Invalid choice! Please choose 0-1-2-3-4.");
			}
		} while (storeChoice != 0);
	}

	private static void handleMediaDetails(Scanner scanner, Media media, Cart cart) {
		int detailChoice;
		do {
			mediaDetailsMenu();
			detailChoice = Integer.parseInt(scanner.nextLine());
			switch (detailChoice) {
			case 1:
				cart.addMedia(media);
				if (media instanceof DigitalVideoDisc) {
					System.out.println("Number of DVDs in current cart: " + cart.numberOfDVDs());
				}
				break;
			case 2:
				if (media instanceof Playable) {
					try {
						((Playable) media).play();
					} catch (PlayerException e) {
						e.printStackTrace();
					}
				} else {
					System.out.println("This media type cannot be played.");
				}
				break;
			case 0:
				break;
			default:
				System.out.println("Invalid choice! Please choose 0-1-2.");
			}
		} while (detailChoice != 0);
	}

	private static void handleUpdateStore(Scanner scanner, Store store) {
		System.out.println("1. Add a media to store");
		System.out.println("2. Remove a media from store");
		System.out.print("Choose an option (1-2): ");
		int updateChoice = Integer.parseInt(scanner.nextLine());

		if (updateChoice == 1) {
			System.out.println("Choose media type: 1. Book | 2. DVD | 3. CD");
			int type = Integer.parseInt(scanner.nextLine());
			System.out.print("Enter title: ");
			String title = scanner.nextLine();
			System.out.print("Enter category: ");
			String category = scanner.nextLine();
			System.out.print("Enter cost: ");
			float cost = Float.parseFloat(scanner.nextLine());

			if (type == 1) {
				Book book = new Book();
				book.setTitle(title);
				book.setCategory(category);
				book.setCost(cost);
				System.out.print("Enter author name: ");
				book.addAuthor(scanner.nextLine());
				store.addMedia(book);
			} else if (type == 2) {
				System.out.print("Enter director: ");
				String director = scanner.nextLine();
				System.out.print("Enter length: ");
				int length = Integer.parseInt(scanner.nextLine());
				DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
				store.addMedia(dvd);
			} else if (type == 3) {
				System.out.print("Enter artist: ");
				String artist = scanner.nextLine();
				CompactDisc cd = new CompactDisc(artist);
				cd.setTitle(title);
				cd.setCategory(category);
				cd.setCost(cost);
				store.addMedia(cd);
			} else {
				System.out.println("Invalid media type.");
			}
		} else if (updateChoice == 2) {
			System.out.print("Enter the title of the media to remove from store: ");
			String removeTitle = scanner.nextLine();
			Media mediaToRemove = store.searchByTitle(removeTitle);
			if (mediaToRemove == null) {
				System.out.println("No media found with title: " + removeTitle);
			} else {
				store.removeMedia(mediaToRemove);
			}
		} else {
			System.out.println("Invalid choice.");
		}
	}

	private static void handleSeeCurrentCart(Scanner scanner, Cart cart) {
		int cartChoice;
		do {
			cart.printCart();
			cartMenu();
			cartChoice = Integer.parseInt(scanner.nextLine());
			switch (cartChoice) {
			case 1:
				System.out.println("Filter by: 1. ID | 2. Title");
				int filterChoice = Integer.parseInt(scanner.nextLine());
				if (filterChoice == 1) {
					System.out.print("Enter ID: ");
					int id = Integer.parseInt(scanner.nextLine());
					cart.searchById(id);
				} else if (filterChoice == 2) {
					System.out.print("Enter title: ");
					String title = scanner.nextLine();
					cart.searchByTitle(title);
				} else {
					System.out.println("Invalid filter option.");
				}
				break;

			case 2:
				System.out.println("Sort by: 1. Title | 2. Cost");
				int sortChoice = Integer.parseInt(scanner.nextLine());
				if (sortChoice == 1) {
					cart.sortByTitleCost();
					cart.printCart();
				} else if (sortChoice == 2) {
					cart.sortByCostTitle();
					cart.printCart();
				} else {
					System.out.println("Invalid sort option.");
				}
				break;

			case 3:
				System.out.print("Enter the title of the media to remove: ");
				String removeTitle = scanner.nextLine();
				Media mediaToRemove = cart.searchByTitleReturnMedia(removeTitle);
				if (mediaToRemove == null) {
					System.out.println("No media found in cart with title: " + removeTitle);
				} else {
					cart.removeMedia(mediaToRemove);
				}
				break;

			case 4:
				System.out.print("Enter the title of the media to play: ");
				String playTitle = scanner.nextLine();
				Media mediaToPlay = cart.searchByTitleReturnMedia(playTitle);
				if (mediaToPlay == null) {
					System.out.println("No media found in cart with title: " + playTitle);
				} else if (mediaToPlay instanceof Playable) {
					try {
						((Playable) mediaToPlay).play();
					} catch (PlayerException e) {
						e.printStackTrace();
					}
				} else {
					System.out.println("This media type cannot be played.");
				}
				break;

			case 5:
				System.out.println("An order is created! Thank you for shopping at AIMS.");
				cart.emptyCart();
				break;

			case 0:
				break;

			default:
				System.out.println("Invalid choice! Please choose 0-1-2-3-4-5.");
			}
		} while (cartChoice != 0);
	}
}
