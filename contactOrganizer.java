import java.util.*;
import java.time.LocalDate;

// 1. Encapsulated Contact Class
class Contact {
    private String contactId;
    private String name;
    private String phoneNo;
    private String companyName;
    private double salary;
    private String birthday;

    // Constructor
    public Contact(String contactId, String name, String phoneNo, String companyName, double salary, String birthday) {
        this.contactId = contactId;
        this.name = name;
        this.phoneNo = phoneNo;
        this.companyName = companyName;
        this.salary = salary;
        this.birthday = birthday;
    }

    // Getters and Setters (Encapsulation)
    public String getContactId() { return contactId; }
    public void setContactId(String contactId) { this.contactId = contactId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getBirthday() { return birthday; }
    public void setBirthday(String birthday) { this.birthday = birthday; }
}

// 2. Main Controller Class
public class contactOrganizer {
   
    public static Contact[] contactArray = new Contact[0];
    public static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            clearConsole();
            System.out.println("==========================================================================================");
            System.out.println("         /$$ /$$$$$$$$ /$$$$$$$   /$$$$$$ /$$$$$$$$ /$$   /$$ /$$$$$$$                    ");
            System.out.println("        |__/| $$_____/| $$__  $$|__  $$_/| $$_____/| $$$ | $$| $$__  $$        ");
            System.out.println("         /$$| $$      | $$  \\ $$   | $$  | $$      | $$$$| $$| $$  \\ $$          ");
            System.out.println("        | $$| $$$$$   | $$$$$$$/   | $$  | $$$$$   | $$ $$ $$| $$  | $$             " );
            System.out.println("        | $$| $$__/   | $$__  $$   | $$  | $$__/   | $$  $$$$| $$  | $$          ");
            System.out.println("        | $$| $$      | $$  \\ $$   | $$  | $$      | $$\\  $$$| $$  | $$             ");
            System.out.println("        | $$| $$      | $$  | $$  /$$$$$$| $$$$$$$$| $$ \\  $$| $$$$$$$/             ");
            System.out.println("        |__/|__/      |__/  |___/|______/|________/|__/  \\__/|_______/                        ");
            System.out.println("    ____               _        _             _____                           _                ");
            System.out.println("   / ___|             | |      | |           / ___ \\                         (_)                  ");
            System.out.println("  | |     ___   _ ___ | |____ _| |__ __     | |   | |_ __ __ _  ___ _ _ ___  _ ____ __ _ __        ");
            System.out.println("  | |    / _ \\ | '__ \\| __/ _' | __/ __|    | |   | | '__/ _' |/ _ ' | ' _ \\| |_  / __\\ '__|       ");
            System.out.println("  | |___| (_) || |  | | || |_| | |_\\__ \\    | |___| | | | |_| | |_|  | |  | | |/ /  __/ |        ");
            System.out.println("   \\____|\\___/ |_|  |_|\\__\\__,_|\\__|___/     \\_____/|_|  \\__, |\\___,_|_|  |_|_/___\\___|_|         ");
            System.out.println("                                                         __/ |              ");
            System.out.println("                                                        |___/               ");
            System.out.println("==========================================================================================");
            System.out.println("    [01] ADD Contacts");
            System.out.println("    [02] UPDATE Contacts");
            System.out.println("    [03] DELETE Contacts");
            System.out.println("    [04] SEARCH Contacts");
            System.out.println("    [05] LIST Contacts");
            System.out.println("    [06] Exit");
            System.out.println("==========================================================================================");
            
            System.out.print("\nEnter an option to continue -> ");
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1": case "01": addContact(); break;
                case "2": case "02": updateContact(); break;
                case "3": case "03": deleteContact(); break;
                case "4": case "04": searchContact(); break;
                case "5": case "05": listContacts(); break;
                case "6": case "06":
                    System.out.println("\nExiting application... Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Press Enter to try again.");
                    scanner.nextLine();
            }
        }
    }
    
    // 1. ADD CONTACTS
    public static void addContact() {
        String option;
        do {
            clearConsole();
            System.out.println("+-------------------------------------------------+");
            System.out.println("|               Add Contact to the list           |");
            System.out.println("+-------------------------------------------------+");
            
            String nextId = String.format("C%04d", contactArray.length + 1); 
            System.out.println("\n" + nextId);
            System.out.println("========");
            
            System.out.print("\nName             : ");
            String name = scanner.nextLine();
            
            String phone;
            while (true) {
                System.out.print("Phone Number     : ");
                phone = scanner.nextLine().trim();
                if (phone.length() == 10 && phone.startsWith("0") && isPureDigits(phone)) { 
                    break;
                }
                System.out.println("\n\tInvalid phone number..."); 
                System.out.print("Do you want to add phone number again (Y/N): "); 
                String retry = scanner.nextLine().trim();
                if (!retry.equalsIgnoreCase("Y")) return; 
            }
            
            System.out.print("Company Name     : ");
            String company = scanner.nextLine();
            
            double salary;
            while (true) {
                System.out.print("Salary           : ");
                try {
                    salary = Double.parseDouble(scanner.nextLine());
                    if (salary > 0) break; 
                } catch (Exception e) {}
                System.out.println("\tInvalid Salary. Must be a positive value.");
            }
            
            String birthday;
            while (true) {
                System.out.print("B'Day(YYYY-MM-DD): ");
                birthday = scanner.nextLine().trim();
                if (isValidBirthday(birthday)) { 
                    break;
                }
                System.out.println("\n\tInvalid Birthday..."); 
                System.out.print("Do you want to input birthday again (Y/N): "); 
                String retry = scanner.nextLine().trim();
                if (!retry.equalsIgnoreCase("Y")) return;
            }
            
           
            Contact newContact = new Contact(nextId, name, phone, company, salary, birthday);
            extendArray(newContact);
            
            System.out.println("\nContact has been added successfully...\n"); 
            System.out.print("Do you want to add another Contact (Y/N): ");
            option = scanner.nextLine().trim();
            
        } while (option.equalsIgnoreCase("Y"));
    }
    
    // 2. UPDATE CONTACTS
    public static void updateContact() {
        String option;
        do {
            clearConsole();
            System.out.println("+-------------------------------------------------+");
            System.out.println("|                  UPDATE Contact                 |");
            System.out.println("+-------------------------------------------------+");
            
            System.out.print("\nSearch Contact by Name or Phone Number - "); 
            String searchKey = scanner.nextLine().trim();
            int index = searchContactIndex(searchKey);
            
            if (index == -1) {
                System.out.println("\n\tNo contact found for " + searchKey + "...");
            } else {
                printContactDetails(index);
                
                System.out.println("\nWhat do you want to update..."); 
                System.out.println("\t[01] Name");
                System.out.println("\t[02] Phone Number");
                System.out.println("\t[03] Company Name");
                System.out.println("\t[04] Salary"); 
                System.out.print("\nEnter an option to continue -> "); 
                String updateChoice = scanner.nextLine().trim();
                
                switch (updateChoice) {
                    case "1": case "01":
                        System.out.print("Input new name: "); 
                        contactArray[index].setName(scanner.nextLine());
                        break;
                    case "2": case "02":
                        while (true) {
                            System.out.print("Input new phone number: ");
                            String phone = scanner.nextLine().trim();
                            if (phone.length() == 10 && phone.startsWith("0") && isPureDigits(phone)) {
                                contactArray[index].setPhoneNo(phone);
                                break;
                            }
                            System.out.println("\tInvalid phone number.");
                        }
                        break;
                    case "3": case "03":
                        System.out.print("Input new Company Name: ");
                        contactArray[index].setCompanyName(scanner.nextLine());
                        break;
                    case "4": case "04":
                        while (true) {
                            System.out.print("Input new Salary: ");
                            try {
                                double salary = Double.parseDouble(scanner.nextLine());
                                if (salary > 0) {
                                    contactArray[index].setSalary(salary);
                                    break;
                                }
                            } catch (Exception e) {}
                            System.out.println("\tInvalid Salary.");
                        }
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
                System.out.println("\nContact has been updated successfully...\n"); 
            }
            System.out.print("Do you want to update another Contact (Y/N): "); 
            option = scanner.nextLine().trim();
        } while (option.equalsIgnoreCase("Y"));
    }
    
    // 3. DELETE CONTACTS
    public static void deleteContact() {
        String option;
        do {
            clearConsole();
            System.out.println("+-------------------------------------------------+");
            System.out.println("|                  DELETE Contact                 |");
            System.out.println("+-------------------------------------------------+");
            
            System.out.print("\nSearch Contact by Name or Phone Number - "); 
            String searchKey = scanner.nextLine().trim();
            int index = searchContactIndex(searchKey);
            
            if (index == -1) {
                System.out.println("\n\tNo contact found for " + searchKey + "...");
            } else {
                printContactDetails(index);
                System.out.print("\nDo you want to delete this Contact (Y/N): "); 
                String confirm = scanner.nextLine().trim();
                
                if (confirm.equalsIgnoreCase("Y")) {
                    removeContactAtIndex(index);
                    System.out.println("\nCustomer has been deleted successfully...\n"); 
                } else {
                    System.out.println("\nDeletion cancelled.\n");
                }
            }
            System.out.print("Do you want to delete another Contact (Y/N): "); 
            option = scanner.nextLine().trim();
        } while (option.equalsIgnoreCase("Y"));
    }
    
    // 4. SEARCH CONTACTS
    public static void searchContact() {
        String option;
        do {
            clearConsole();
            System.out.println("+-------------------------------------------------+");
            System.out.println("|                  SEARCH Contact                 |");
            System.out.println("+-------------------------------------------------+");
            
            System.out.print("\nSearch Contact by Name or Phone Number - "); 
            String searchKey = scanner.nextLine().trim();
            int index = searchContactIndex(searchKey);
            
            if (index == -1) {
                System.out.println("\n\tNo contact found for " + searchKey + "..."); 
            } else {
                printContactDetails(index);
            }
            System.out.print("\nDo you want to search another contact (Y/N): "); 
            option = scanner.nextLine().trim();
        } while (option.equalsIgnoreCase("Y"));
    }
    
    // 5. LIST CONTACTS
    public static void listContacts() {
        clearConsole();
        System.out.println("+-------------------------------------------------+");
        System.out.println("|                   SORT Contact                  |");
        System.out.println("+-------------------------------------------------+");
        System.out.println("\n\t[01] Sorting by Name"); 
        System.out.println("\t[02] Sorting by Salary"); 
        System.out.println("\t[03] Sorting by Birthday"); 
        System.out.print("\nEnter an option to continue -> "); 
        String sortChoice = scanner.nextLine().trim();
        
        int n = contactArray.length;
        int[] indexOrder = new int[n];
        for (int i = 0; i < n; i++) indexOrder[i] = i;
        
        if (sortChoice.equals("1") || sortChoice.equals("01")) {
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (contactArray[indexOrder[j]].getName().compareToIgnoreCase(contactArray[indexOrder[j + 1]].getName()) > 0) {
                        int temp = indexOrder[j];
                        indexOrder[j] = indexOrder[j + 1];
                        indexOrder[j + 1] = temp;
                    }
                }
            }
            printTable("List Contact by Name", indexOrder);
        } else if (sortChoice.equals("2") || sortChoice.equals("02")) {
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (contactArray[indexOrder[j]].getSalary() > contactArray[indexOrder[j + 1]].getSalary()) {
                        int temp = indexOrder[j];
                        indexOrder[j] = indexOrder[j + 1];
                        indexOrder[j + 1] = temp;
                    }
                }
            }
            printTable("List Contact by Salary", indexOrder);
        } else if (sortChoice.equals("3") || sortChoice.equals("03")) {
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (contactArray[indexOrder[j]].getBirthday().compareTo(contactArray[indexOrder[j + 1]].getBirthday()) > 0) {
                        int temp = indexOrder[j];
                        indexOrder[j] = indexOrder[j + 1];
                        indexOrder[j + 1] = temp;
                    }
                }
            }
            printTable("List Contact by Birthday", indexOrder);
        }
        
        System.out.print("\nDo you want to go Home Page (Y/N): ");
        scanner.nextLine();
    }
    
    // --- HELPER METHODS ---
    private static boolean isPureDigits(String s) {
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }
    
    private static boolean isValidBirthday(String bday) {
        if (bday.length() != 10 || bday.charAt(4) != '-' || bday.charAt(7) != '-') return false;
        try {
            LocalDate parsedDate = LocalDate.parse(bday);
            return !parsedDate.isAfter(LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }
    
    private static void extendArray(Contact newContact) {
        Contact[] temp = new Contact[contactArray.length + 1];
        for (int i = 0; i < contactArray.length; i++) {
            temp[i] = contactArray[i];
        }
        temp[temp.length - 1] = newContact;
        contactArray = temp;
    }
    
    private static int searchContactIndex(String key) {
        for (int i = 0; i < contactArray.length; i++) {
            if (contactArray[i].getName().equalsIgnoreCase(key) || contactArray[i].getPhoneNo().equals(key)) {
                return i;
            }
        }
        return -1;
    }
    
    private static void printContactDetails(int index) {
        System.out.println("\n\tContact ID       : " + contactArray[index].getContactId());
        System.out.println("\tName             : " + contactArray[index].getName()); 
        System.out.println("\tPhone Number     : " + contactArray[index].getPhoneNo()); 
        System.out.println("\tCompany Name     : " + contactArray[index].getCompanyName());
        System.out.println("\tSalary           : " + contactArray[index].getSalary()); 
        System.out.println("\tB'Day(YYYY-MM-DD): " + contactArray[index].getBirthday()); 
    }
    
    private static void removeContactAtIndex(int index) {
        Contact[] temp = new Contact[contactArray.length - 1];
        int loc = 0;
        for (int i = 0; i < contactArray.length; i++) {
            if (i == index) continue;
            temp[loc++] = contactArray[i];
        }
        contactArray = temp;
    }
    
    private static void printTable(String title, int[] order) {
        clearConsole();
        System.out.println("+-----------------------------------------------------------------------------------+");
        System.out.printf("| %-81s |\n", title); 
        System.out.println("+-----------------------------------------------------------------------------------+");
        System.out.printf("| %-10s | %-12s | %-12s | %-15s | %-10s | %-12s |\n", "Contact ID", "Name", "Phone Number", "Company", "Salary", "Birthday"); 
        System.out.println("+------------+--------------+--------------+-----------------+------------+--------------+");
        for (int idx : order) {
            System.out.printf("| %-10s | %-12s | %-12s | %-15s | %-10.1f | %-12s |\n", 
                contactArray[idx].getContactId(), contactArray[idx].getName(), contactArray[idx].getPhoneNo(), 
                contactArray[idx].getCompanyName(), contactArray[idx].getSalary(), contactArray[idx].getBirthday());
        }
        System.out.println("+------------+--------------+--------------+-----------------+------------+--------------+");
    }

    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name"); 
            if (os.contains("Windows")) { 
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor(); 
            } else {
                System.out.print("\033[H\033[2J"); 
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace(); 
        }
    }
}
