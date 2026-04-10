class AddressBook {
    private AddressBookEntry[] entries = new AddressBookEntry[100];
    private int currentIndex = 0;

    // boolean is used to check if operations failed or not 

    public boolean AddEntry(AddressBookEntry entry) {
        if (currentIndex < 100) {
            entries[currentIndex] = entry;
            currentIndex++;
            return true;
        }
        return false; 
    }

    
    //Deleting entries by shifting them 
    public boolean DeleteEntry(int index) {
        if (index >= 0 && index < currentIndex) {
            for (int i = index; i < currentIndex - 1; i++) {
                entries[i] = entries[i + 1];
            }
            entries[currentIndex - 1] = null; 
            currentIndex--; 
            return true;
        }
        return false; 
    }

    public void ViewEntries() {
        if (currentIndex == 0) {
            System.out.println("No entries available.");
        } else {
            for (int i = 0; i < currentIndex; i++) {
                System.out.println("\nEntry " + (i + 1) + ":");
                System.out.println(entries[i].toString());
                System.out.println("==================================");
            }
        }
    }

    public boolean UpdateEntry(int index, String name, String address, String telephone, String email) {
        if (index >= 0 && index < currentIndex) {
            AddressBookEntry entry = entries[index];
            entry.setName(name);
            entry.setAddress(address);
            entry.setTelephoneNumber(telephone);
            entry.setEmailAddress(email);
            return true;
        }
        return false; 
    }
}
