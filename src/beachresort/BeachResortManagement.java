/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package beachresort;
import java.util.*;

/**
 *
 * @author Lenovo
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/*
 * Main program. Keep all files in the same directory and compile together.
 */
public class BeachResortManagement {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static ArrayList<Reservation> completedReservations = new ArrayList<>();
    static int idCounter = 1;
    enum ItemType { COTTAGE, BOAT, JACKET }

    // Inventory & Pricing
    static int TOTAL_COTTAGES = 10, TOTAL_BOATS = 10, TOTAL_JACKETS = 10;
    static final int PRICE_COTTAGE = 1000, PRICE_BOAT = 500, PRICE_JACKET = 200;
    static final int CHILD_FEE = 10, ADULT_FEE = 20;

    static Map<LocalDate, Integer> reservedCottagesPerDate = new HashMap<>();
    static Map<LocalDate, Integer> reservedBoatsPerDate = new HashMap<>();
    static Map<LocalDate, Integer> reservedJacketsPerDate = new HashMap<>();

    static Staff admin = new Staff("Resort", "Admin", "Beach HQ", "admin", "admin123");
    static Staff staff1 = new Staff("Staff", "One", "Beach HQ", "staff", "staff123");
    static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM-dd-yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== 🌴 BEACH RESORT MANAGEMENT 🌴 =====");
            System.out.println("[1] Login as Admin  [2] Login as Staff  [3] Exit");
            System.out.print("Choice: ");
            switch (readIntInput()) {
                case 1: if (login(admin)) adminMenu(); break;
                case 2: if (login(staff1)) staffMenu(); break;
                case 3: System.out.println("Exiting system..."); System.exit(0);
                default: System.out.println("❌ Invalid choice.");
            }
        }
    }

    // ===== LOGIN =====
    public static boolean login(Staff user) {
        while (true) {
            System.out.print("Username: "); String username = sc.nextLine();
            System.out.print("Password: "); String password = sc.nextLine();
            if (username.equals(user.getUsername()) && password.equals(user.getPassword())) {
                System.out.println("✅ Login successful! Welcome " + user.getFullname());
                return true;
            } else {
                System.out.println("❌ Invalid credentials. Retry? 1.Yes 2.Back");
                if (readIntInput() == 2) return false;
            }
        }
    }

    // ===== ADMIN MENU =====
    public static void adminMenu() {
        int choice;
        do {
            System.out.println("\n==== 🛠 ADMIN MENU 🛠 ====");
            System.out.println("[1] Add Inventory  [2] View Completed Transactions  [3] View Earnings  [4] Reserved Items by Date  [5] Logout");
            System.out.print("Choice: "); choice = readIntInput();
            switch(choice){
                case 1: addInventory(); break;
                case 2: viewCompletedTransactions(); break;
                case 3: viewTotalEarnings(); break;
                case 4: viewReservedByDate(); break;
                case 5: System.out.println("Logging out..."); break;
                default: System.out.println("❌ Invalid choice.");
            }
        } while(choice != 5);
    }

    public static void addInventory() {
        System.out.print("Cottages to add: "); TOTAL_COTTAGES += Math.max(0, readIntInput());
        System.out.print("Boats to add: "); TOTAL_BOATS += Math.max(0, readIntInput());
        System.out.print("Lifejackets to add: "); TOTAL_JACKETS += Math.max(0, readIntInput());
        System.out.printf("✅ Inventory updated: Cottages=%d, Boats=%d, Jackets=%d%n", TOTAL_COTTAGES, TOTAL_BOATS, TOTAL_JACKETS);
    }

    public static void viewCompletedTransactions() {
        if (completedReservations.isEmpty()) { System.out.println("No completed transactions."); return; }
        for(Reservation r: completedReservations) System.out.println(r);
    }

    public static void viewTotalEarnings() {
        int total = completedReservations.stream().mapToInt(r -> r.totalBill).sum();
        System.out.println("💰 Total Earnings: ₱" + total);
    }

    public static void viewReservedByDate() {
        System.out.print("Enter date (MM-dd-yyyy): "); LocalDate d = readDateInput();
        System.out.printf("📅 %s - Cottages:%d/%d  Boats:%d/%d  Jackets:%d/%d%n",
            d,
            reservedCottagesPerDate.getOrDefault(d,0), TOTAL_COTTAGES,
            reservedBoatsPerDate.getOrDefault(d,0), TOTAL_BOATS,
            reservedJacketsPerDate.getOrDefault(d,0), TOTAL_JACKETS
        );
    }

    // ===== STAFF MENU =====
    public static void staffMenu() {
        int choice;
        do {
            System.out.println("\n==== 👨‍💼 STAFF MENU 👨‍💼 ====");
            System.out.println("[1] Add Reservation  [2] View Reservations  [3] Search  [4] Check-In Guest");
            System.out.println("[5] Update Reservation  [6] Cancel Reservation  [7] Check-Out  [8] View Inventory");
            System.out.println("[9] View Checked-In Guests  [10] Logout");
            System.out.print("Choice: "); choice = readIntInput();
            switch(choice){
                case 1: addReservation(); break;
                case 2: viewReservations(); break;
                case 3: searchReservation(); break;
                case 4: checkInGuest(); break;
                case 5: updateReservation(); break;
                case 6: cancelReservation(); break;
                case 7: checkOutGuest(); break;
                case 8: viewAvailableInventoryForDate(); break;
                case 9: viewCheckedInGuests(); break;
                case 10: System.out.println("Logging out..."); break;
                default: System.out.println("❌ Invalid choice.");
            }
        } while(choice != 10);
    }

    // ===== ADD RESERVATION =====
    public static void addReservation() {
        System.out.println("\n=== Add New Reservation ===");
        System.out.print("Firstname: "); String fname = sc.nextLine().trim();
        System.out.print("Lastname: "); String lname = sc.nextLine().trim();
        System.out.print("Address: "); String addr = sc.nextLine().trim();
        System.out.print("Contact Number: "); String contact = sc.nextLine().trim();

        String username = (fname.length()>0?fname.toLowerCase():"guest")+idCounter;
        Guest g = new Guest(fname,lname,addr,username,"guest123",contact);

        System.out.print("Number of Days: "); int days = Math.max(1, readIntInput());
        Reservation r = new Reservation(idCounter++, g, days);

        System.out.print("Reservation Date (MM-dd-yyyy): "); r.reservationDate = readDateInput();

        System.out.printf("Available: Cottages=%d, Boats=%d, Jackets=%d%n",
                getAvailableForDate(r.reservationDate,ItemType.COTTAGE),
                getAvailableForDate(r.reservationDate,ItemType.BOAT),
                getAvailableForDate(r.reservationDate,ItemType.JACKET));

        r.reservedCottages = reserveItems("cottages", r.reservationDate, ItemType.COTTAGE);
        r.reservedBoats = reserveItems("boats", r.reservationDate, ItemType.BOAT);
        if(r.reservedBoats>0){ System.out.print("Hours to rent boat(s): "); r.boatHours = readIntInput(); }
        r.reservedJackets = reserveItems("jackets", r.reservationDate, ItemType.JACKET);
        if(r.reservedJackets>0){ System.out.print("Hours to rent jacket(s): "); r.jacketHours = readIntInput(); }

        System.out.print("Enter number of companions? (1.Yes 2.No): "); if(readIntInput()==1){
            System.out.print("Number of companions: "); int comp = clampNonNegative(readIntInput());
            r.companions=comp; int fee=0;
            for(int k=1;k<=comp;k++){ System.out.print("Age of companion "+k+": "); int age=readIntInput(); fee += (age<10?CHILD_FEE:ADULT_FEE); }
            r.entryFee=fee;
        }

        reservations.add(r);
        System.out.println("✅ Reservation created! ID="+r.id+" for "+r.guest.getFullname());
    }

    // ===== UPDATE RESERVATION =====
    public static void updateReservation(){
        System.out.print("Reservation ID to update: "); 
        int id = readIntInput();

        for(Reservation r : reservations){
            if(r.id == id){
                // Update guest name
                System.out.print("New Guest Name (leave blank to skip): "); 
                String newName = sc.nextLine().trim();
                if(!newName.isEmpty()){ 
                    String[] parts = newName.split(" "); 
                    r.guest.setFirstname(parts[0]); 
                    if(parts.length > 1) r.guest.setLastname(parts[1]); 
                }

                // Update contact number
                System.out.print("New Contact Number (leave blank to skip): "); 
                String newContact = sc.nextLine().trim(); 
                if(!newContact.isEmpty()) r.guest.setContactNumber(newContact);

                // Update days of stay
                System.out.print("New Days of Stay (0 to skip): "); 
                int days = readIntInput(); 
                if(days > 0) r.days = days;

                // Update reservation date
                System.out.print("New Reservation Date (MM-dd-yyyy, leave blank to skip): "); 
                String dateInput = sc.nextLine().trim();
                if(!dateInput.isEmpty()) {
                    try {
                        LocalDate newDate = LocalDate.parse(dateInput, fmt);
                        r.reservationDate = newDate;
                        System.out.println("✅ Reservation date updated to: " + newDate);
                    } catch(Exception e) {
                        System.out.println("❌ Invalid date format. Skipping date update.");
                    }
                }

                System.out.println("✅ Reservation updated successfully."); 
                return;
            }
        }
        System.out.println("❌ Reservation not found.");
    }

    // ===== HELPER METHODS =====
    private static int reserveItems(String name, LocalDate d, ItemType type){
        System.out.print("Number of "+name+" to reserve: "); 
        int n=clampNonNegative(readIntInput());
        while(n>getAvailableForDate(d,type)){ 
            System.out.println("Not enough "+name+" available."); 
            n=clampNonNegative(readIntInput()); 
        }
        incrementReservedForDate(d,type,n); 
        return n;
    }

    private static void rentAdditionalItems(Reservation r){
        System.out.print("Rent cottages? 1.Yes 2.No: "); 
        if(readIntInput()==1){ 
            System.out.print("Number to add: "); 
            int add=clampNonNegative(readIntInput()); 
            if(add<=getAvailableForDate(r.checkInDate,ItemType.COTTAGE)){r.cottages+=add; incrementReservedForDate(r.checkInDate,ItemType.COTTAGE,add);} else System.out.println("Not enough cottages.");
        }
        System.out.print("Rent boats? 1.Yes 2.No: "); 
        if(readIntInput()==1){ 
            System.out.print("Number to add: "); 
            int add=clampNonNegative(readIntInput()); 
            if(add<=getAvailableForDate(r.checkInDate,ItemType.BOAT)){r.boats+=add; incrementReservedForDate(r.checkInDate,ItemType.BOAT,add); System.out.print("Hours: "); r.boatHours+=readIntInput();} else System.out.println("Not enough boats.");
        }
        System.out.print("Rent jackets? 1.Yes 2.No: "); 
        if(readIntInput()==1){ 
            System.out.print("Number to add: "); 
            int add=clampNonNegative(readIntInput()); 
            if(add<=getAvailableForDate(r.checkInDate,ItemType.JACKET)){r.jackets+=add; incrementReservedForDate(r.checkInDate,ItemType.JACKET,add); System.out.print("Hours: "); r.jacketHours+=readIntInput();} else System.out.println("Not enough jackets.");
        }
    }

    // ===== CHECK-IN =====
    public static void checkInGuest() {
        System.out.print("Do you have a reservation? (1.Yes 2.No): "); int hasRes = readIntInput();
        if(hasRes==1){
            System.out.print("Reservation ID: "); int id = readIntInput();
            for(Reservation r: reservations){
                if(r.id==id){
                    if(r.checkedIn){ System.out.println("Already checked in."); return; }
                    if(!LocalDate.now().equals(r.reservationDate)){ System.out.println("Cannot check in. Reservation date is "+r.reservationDate); return; }
                    r.checkInDate = LocalDate.now(); r.checkOutDate = r.checkInDate.plusDays(r.days);
                    r.cottages=r.reservedCottages; r.boats=r.reservedBoats; r.jackets=r.reservedJackets;
                    rentAdditionalItems(r);
                    System.out.print("Number of companions: "); int comp=clampNonNegative(readIntInput()); r.companions=comp; int fee=0;
                    for(int k=1;k<=comp;k++){ System.out.print("Age of companion "+k+": "); int age=readIntInput(); fee+=(age<10?CHILD_FEE:ADULT_FEE);}
                    r.entryFee=fee;
                    r.totalBill=r.cottages*PRICE_COTTAGE+r.boats*PRICE_BOAT*r.boatHours+r.jackets*PRICE_JACKET*r.jacketHours+r.entryFee;
                    r.checkedIn=true;
                    System.out.println("✅ Guest checked in successfully!"); return;
                }
            }
            System.out.println("Reservation not found.");
        } else {
            // Walk-in
            System.out.println("=== Walk-in Check-In ===");
            System.out.print("Firstname: "); String fname=sc.nextLine().trim();
            System.out.print("Lastname: "); String lname=sc.nextLine().trim();
            System.out.print("Address: "); String addr=sc.nextLine().trim();
            System.out.print("Contact Number: "); String contact=sc.nextLine().trim();
            String username=(fname.length()>0?fname.toLowerCase():"guest")+idCounter;
            Guest g=new Guest(fname,lname,addr,username,"guest123",contact);
            System.out.print("Number of days: "); int days=Math.max(1,readIntInput());
            Reservation r=new Reservation(idCounter++,g,days);
            r.checkInDate=LocalDate.now(); r.checkOutDate=r.checkInDate.plusDays(days);
            rentAdditionalItems(r);
            System.out.print("Number of companions: "); int comp=clampNonNegative(readIntInput()); r.companions=comp; int fee=0;
            for(int k=1;k<=comp;k++){ System.out.print("Age of companion "+k+": "); int age=readIntInput(); fee+=(age<10?CHILD_FEE:ADULT_FEE);}
            r.entryFee=fee;
            r.totalBill=r.cottages*PRICE_COTTAGE+r.boats*PRICE_BOAT*r.boatHours+r.jackets*PRICE_JACKET*r.jacketHours+r.entryFee;
            r.checkedIn=true; reservations.add(r);
            System.out.println("✅ Walk-in guest checked in! ID="+r.id);
        }
    }

    // ===== VIEW, SEARCH, CANCEL, CHECKOUT =====
    public static void viewReservations(){ if(reservations.isEmpty()){System.out.println("No reservations."); return;} for(Reservation r:reservations) System.out.println(r);}
    public static void searchReservation(){
        System.out.println("Search by: 1.ID 2.Firstname 3.Lastname 4.Address 5.Reservation Date"); int ch=readIntInput(); ArrayList<Reservation> found=new ArrayList<>();
        switch(ch){
            case 1: System.out.print("ID: "); int id=readIntInput(); reservations.stream().filter(r->r.id==id).forEach(found::add); break;
            case 2: System.out.print("Firstname: "); String fname=sc.nextLine().trim().toLowerCase(); reservations.stream().filter(r->r.guest.getFirstname().toLowerCase().contains(fname)).forEach(found::add); break;
            case 3: System.out.print("Lastname: "); String lname=sc.nextLine().trim().toLowerCase(); reservations.stream().filter(r->r.guest.getLastname().toLowerCase().contains(lname)).forEach(found::add); break;
            case 4: System.out.print("Address: "); String addr=sc.nextLine().trim().toLowerCase(); reservations.stream().filter(r->r.guest.getAddress().toLowerCase().contains(addr)).forEach(found::add); break;
            case 5: System.out.print("Reservation Date (MM-dd-yyyy): "); LocalDate d=readDateInput(); reservations.stream().filter(r->r.reservationDate.equals(d)).forEach(found::add); break;
            default: System.out.println("Invalid choice."); return;
        }
        if(found.isEmpty()){System.out.println("No reservation found.");} else found.forEach(System.out::println);
    }
    public static void cancelReservation(){
        System.out.print("Reservation ID to cancel: "); int id=readIntInput();
        reservations.removeIf(r->r.id==id); System.out.println("✅ Reservation cancelled if existed.");
    }
    public static void checkOutGuest(){
        System.out.print("Reservation ID to check out: "); int id=readIntInput();
        for(Reservation r:reservations){
            if(r.id==id && r.checkedIn){
                completedReservations.add(r); reservations.remove(r);
                System.out.println("✅ Guest checked out. Total Bill:₱"+r.totalBill); return;
            }
        }
        System.out.println("Reservation not found or not checked in.");
    }
    public static void viewAvailableInventoryForDate(){
        System.out.print("Enter date (MM-dd-yyyy): "); LocalDate d=readDateInput();
        System.out.printf("Available: Cottages=%d, Boats=%d, Jackets=%d%n",
                getAvailableForDate(d,ItemType.COTTAGE),
                getAvailableForDate(d,ItemType.BOAT),
                getAvailableForDate(d,ItemType.JACKET));
    }
    public static void viewCheckedInGuests(){
        reservations.stream().filter(r->r.checkedIn).forEach(System.out::println);
    }

    // ===== INVENTORY HELPER =====
    public static int getAvailableForDate(LocalDate d, ItemType type){
        switch(type){
            case COTTAGE: return TOTAL_COTTAGES - reservedCottagesPerDate.getOrDefault(d,0);
            case BOAT: return TOTAL_BOATS - reservedBoatsPerDate.getOrDefault(d,0);
            case JACKET: return TOTAL_JACKETS - reservedJacketsPerDate.getOrDefault(d,0);
        } return 0;
    }
    public static void incrementReservedForDate(LocalDate d, ItemType type, int n){
        switch(type){
            case COTTAGE: reservedCottagesPerDate.put(d,reservedCottagesPerDate.getOrDefault(d,0)+n); break;
            case BOAT: reservedBoatsPerDate.put(d,reservedBoatsPerDate.getOrDefault(d,0)+n); break;
            case JACKET: reservedJacketsPerDate.put(d,reservedJacketsPerDate.getOrDefault(d,0)+n); break;
        }
    }

    // ===== UTILITY =====
    public static int readIntInput(){ while(true){ try{ return Integer.parseInt(sc.nextLine().trim()); } catch(Exception e){ System.out.print("Enter a valid number: "); } } }
    public static int clampNonNegative(int v){ return Math.max(0,v); }
    public static LocalDate readDateInput(){ while(true){ try{ return LocalDate.parse(sc.nextLine().trim(),fmt); } catch(Exception e){ System.out.print("Invalid date format. Try MM-dd-yyyy: "); } } }
}
