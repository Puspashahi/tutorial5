import java.util.Arrays;
import kfa.model.Book;
import kfa.model.Magazine;
import kfa.model.DVD;
import kfa.model.LibraryItem;
import kfa.service.ShelfManager;
import kfa.service.CatalogueManager;
import kfa.service.BorrowManager;
import kfa.service.ReportGenerator;
import kfa.service.StringUtils;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("RS Available 850", "Kent Beck", "B001", 750);
        Book b2 = new Book("Effective Java 2nd Ed", "Brian Goetz", "B002", 900);
        Book b3 = new Book("Design Patterns: Elements", "Ralph Johnson", "B003", 1100);
        Book b4 = new Book("Refactoring: Improving", "Grady Booch", "B004", 820);

        Book[] books = {b1, b2, b3, b4};

        // =========================
        // Tutorial 5 – Section A
        // =========================
        System.out.println("\n=== Tutorial 5: Section A – String Utilities ===");
        System.out.println(StringUtils.sanitizeTitle(" the GREAT gatsby "));
        System.out.println(StringUtils.sanitizeTitle("   war   AND   PEACE "));
        System.out.println(StringUtils.sanitizeTitle("harry   potter"));
        System.out.println(StringUtils.generateReceiptText("Puspa Shahi", b1));
        StringUtils.isbnComparisonDemo();

        // =========================
        // Tutorial 5 – Section B
        // =========================
        System.out.println("\n=== Tutorial 5: Section B – Shelf Grid & Array Utilities ===");
        String[][] shelves = new String[5][10];
        for (int i = 0; i < 5; i++) Arrays.fill(shelves[i], "");
        ShelfManager.placeOnShelf(shelves, "B001");
        ShelfManager.placeOnShelf(shelves, "B002");
        ShelfManager.printShelves(shelves);

        System.out.println("Most expensive: " + ShelfManager.findMostExpensive(books));
        System.out.println("Before reverse:");
        for (Book b : books) System.out.println(b);
        ShelfManager.reverseInPlace(books);
        System.out.println("After reverse:");
        for (Book b : books) System.out.println(b);

        // =========================
        // Tutorial 5 – Section C
        // =========================
        System.out.println("\n=== Tutorial 5: Section C – ArrayList Catalogue ===");
        CatalogueManager cm = new CatalogueManager();
        cm.addItem(new Book("RS Available 850", "Kent Beck", "B001", 750));
        cm.addItem(new Book("Effective Java 2nd Ed", "Brian Goetz", "B002", 900));
        cm.addItem(new Book("Design Patterns: Elements", "Ralph Johnson", "B003", 1100));

        System.out.println("Catalogue:");
        cm.printCatalogue();

        System.out.println("\nSearch results for 'Java':");
        for (var item : cm.searchByTitle("Java")) System.out.println(item);

        System.out.println("\nSorted by price:");
        cm.sortByPrice();
        cm.printCatalogue();

        System.out.println("\nSorted by title:");
        cm.sortByTitle();
        cm.printCatalogue();

        System.out.println("\nRemoving B002...");
        cm.removeItem("B002");
        cm.printCatalogue();

        System.out.println("\nUndo removal:");
        cm.undoRemove();
        cm.printCatalogue();

        // =========================
        // Tutorial 5 – Section D
        // =========================
        System.out.println("\n=== Tutorial 5: Section D – HashSet & HashMap ===");
        BorrowManager bm = new BorrowManager();
        bm.addToIndex(b1);
        bm.addToIndex(b2);

        System.out.println("Borrow B001: " + bm.borrow("B001"));
        System.out.println("Borrow B001 again: " + bm.borrow("B001"));
        bm.returnBook("B001");
        System.out.println("Borrow B001 after return: " + bm.borrow("B001"));

        System.out.println("Find by ISBN B002: " + bm.findByIsbn("B002"));

        String[] borrowLog = {"Clean Code", "Effective Java", "Clean Code", "Clean Code", "Effective Java"};
        bm.mostBorrowedReport(borrowLog);
    }
}