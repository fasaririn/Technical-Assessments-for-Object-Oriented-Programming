public class Main {
    public static void main(String[] args) {
        AddressBook book = new AddressBook();

        // samples
        
        book.AddEntry(new AddressBookEntry(
                "John Santos", 
                "Sampaloc, Manila",
                "12345",
                "john@sample.com"
        ));
        book.AddEntry(new AddressBookEntry(
                "Jane Smith",
                "Quezon City",
                "67890",
                "jane@sample.com"
        ));
        book.AddEntry(new AddressBookEntry(
                "Alice Johnson",
                "Cebu City",
                "54321",
                "alice@sample.com"
        ));

        
        System.out.println("\nViewing All Entries");
        book.ViewEntries();  
        System.out.println("\n=== Updating Entry 1 ===");
        book.UpdateEntry(1, "Janet Smith", "Makity City", "98765", "janet@sample.com"); 
        System.out.println("\n=== Deleting Entry 0 ===");
        book.DeleteEntry(0);  
        System.out.println("\n=== Adding New Entry ===");
        book.AddEntry(new AddressBookEntry("Bob Brown", "Makati", "11223", "bob@sample.com"));
        System.out.println("\nViewing All Entries");
        book.ViewEntries();  
    }
}