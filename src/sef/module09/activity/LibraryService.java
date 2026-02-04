package sef.module09.activity;



import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private final Library library;

    public LibraryService(Library library) {
        this.library = library;
    }

    // ADD
    public void addBook(String sectionName, String shelfCode, Book book) {
        String isbn = book.getIsbn();

        if (library.isIsbnRegistered(isbn)) {
            throw new IllegalArgumentException("Book with ISBN already exists: " + isbn);
        }

        var section = library.getOrCreateSection(sectionName);
        var shelf = section.getOrCreateShelf(shelfCode);

        book.setLocation(sectionName, shelfCode);
        shelf.addBook(book);

        library.registerIsbn(isbn);
    }

    // REMOVE (search in whole library)
    public Book removeBookByIsbn(String isbnRaw) {
        String isbn = Book.normalizeIsbn(isbnRaw);

        for (var section : library.getSections()) {
            for (var shelf : section.getShelves()) {
                if (shelf.containsIsbn(isbn)) {
                    Book removed = shelf.removeBook(isbn);
                    library.unregisterIsbn(isbn);
                    return removed;
                }
            }
        }
        return null;
    }

    // UPDATE (replace fields; keep same ISBN)
    public boolean updateBook(String isbnRaw, String newAuthor, String newName, int newYear, BookState newState) {
        Book b = getBookByIsbn(isbnRaw);
        if (b == null) return false;

        b.setAuthor(newAuthor);
        b.setName(newName);
        b.setPublishYear(newYear);
        b.setState(newState);
        return true;
    }

    // SEARCH: Return book by ISBN
    public Book getBookByIsbn(String isbnRaw) {
        String isbn = Book.normalizeIsbn(isbnRaw);

        for (var section : library.getSections()) {
            for (var shelf : section.getShelves()) {
                Book found = shelf.getBook(isbn);
                if (found != null) return found;
            }
        }
        return null;
    }

    // ITERATE: Return all books in library
    public List<Book> getAllBooks() {
        List<Book> result = new ArrayList<>();

        for (var section : library.getSections()) {
            for (var shelf : section.getShelves()) {
                result.addAll(shelf.getAllBooks());
            }
        }
        return result;
    }

    // Return all books by shelf
    public List<Book> getBooksByShelf(String sectionName, String shelfCode) {
        var section = library.getSection(sectionName);
        if (section == null) return List.of();

        var shelf = section.getShelf(shelfCode);
        if (shelf == null) return List.of();

        return shelf.getAllBooks();
    }

    // Return all books by section
    public List<Book> getBooksBySection(String sectionName) {
        var section = library.getSection(sectionName);
        if (section == null) return List.of();

        List<Book> result = new ArrayList<>();
        for (var shelf : section.getShelves()) {
            result.addAll(shelf.getAllBooks());
        }
        return result;
    }
}
