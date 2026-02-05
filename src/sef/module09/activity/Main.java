package sef.module09.activity;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        LibraryService service = new LibraryService(library);

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Library Management System ===");
        System.out.println("Commands: add, remove, update, find, list, list-shelf, list-section, exit");
        System.out.println("1: add");
        System.out.println("2: remove");
        System.out.println("3: update");
        System.out.println("4: find");
        System.out.println("5: list");
        System.out.println("6: list-shelf");
        System.out.println("7: list-section");
        System.out.println("0: Exit");

        while (true) {
            System.out.print("\n> ");
            String cmd = sc.nextLine().trim().toLowerCase();

            try {
                switch (cmd) {
                    case "add" -> {
                        System.out.print("Section: ");
                        String section = sc.nextLine().trim();

                        System.out.print("Shelf: ");
                        String shelf = sc.nextLine().trim();

                        System.out.print("ISBN (10/13 digits): ");
                        String isbn = sc.nextLine().trim();

                        System.out.print("Author: ");
                        String author = sc.nextLine().trim();

                        System.out.print("Name: ");
                        String name = sc.nextLine().trim();

                        System.out.print("Publish year: ");
                        int year = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("State (IN_STOCK/LOANED): ");
                        BookState state = BookState.valueOf(sc.nextLine().trim().toUpperCase());

                        Book book = new Book(isbn, author, name, year, state);
                        service.addBook(section, shelf, book);

                        System.out.println("Added: " + book);
                    }

                    case "remove" -> {
                        System.out.print("ISBN: ");
                        String isbn = sc.nextLine().trim();
                        Book removed = service.removeBookByIsbn(isbn);
                        System.out.println(removed == null ? "Not found." : "Removed: " + removed);
                    }

                    case "update" -> {
                        System.out.print("ISBN: ");
                        String isbn = sc.nextLine().trim();

                        System.out.print("New Author: ");
                        String author = sc.nextLine().trim();

                        System.out.print("New Name: ");
                        String name = sc.nextLine().trim();

                        System.out.print("New Publish year: ");
                        int year = Integer.parseInt(sc.nextLine().trim());

                        System.out.print("New State (IN_STOCK/LOANED): ");
                        BookState state = BookState.valueOf(sc.nextLine().trim().toUpperCase());

                        boolean ok = service.updateBook(isbn, author, name, year, state);
                        System.out.println(ok ? "Updated: " + service.getBookByIsbn(isbn) : "Not found.");
                    }

                    case "find" -> {
                        System.out.print("ISBN: ");
                        String isbn = sc.nextLine().trim();
                        Book found = service.getBookByIsbn(isbn);
                        System.out.println(found == null ? "Not found." : found);
                    }

                    case "list" -> {
                        var all = service.getAllBooks();
                        if (all.isEmpty()) System.out.println("No books.");
                        else all.forEach(System.out::println);
                    }

                    case "list-shelf" -> {
                        System.out.print("Section: ");
                        String section = sc.nextLine().trim();
                        System.out.print("Shelf: ");
                        String shelf = sc.nextLine().trim();

                        var books = service.getBooksByShelf(section, shelf);
                        if (books.isEmpty()) System.out.println("No books for that shelf.");
                        else books.forEach(System.out::println);
                    }

                    case "list-section" -> {
                        System.out.print("Section: ");
                        String section = sc.nextLine().trim();

                        var books = service.getBooksBySection(section);
                        if (books.isEmpty()) System.out.println("No books for that section.");
                        else books.forEach(System.out::println);
                    }

                    case "exit" -> {
                        System.out.println("Bye!");
                        return;
                    }

                    default -> System.out.println("Unknown command.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
