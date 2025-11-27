/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beachresort;


/**
 *
 * @author Lenovo
 */
import java.time.LocalDate;

public class Reservation {
    public final int id;
    public final Guest guest;
    public int days;
    public boolean checkedIn;

    public LocalDate reservationDate, checkInDate, checkOutDate;
    public int reservedCottages, reservedBoats, reservedJackets;
    public int cottages, boats, jackets, boatHours, jacketHours;
    public int companions, entryFee, totalBill;

    public Reservation(int id, Guest guest, int days) {
        this.id = id; this.guest = guest; this.days = days; this.checkedIn = false;
    }

    @Override
    public String toString() {
        return String.format(
            "ID:%d | Guest:%s | Contact:%s | Days:%d%s | Reserved(C/B/J): %d/%d/%d | Using(C/B/J): %d/%d/%d | CheckedIn:%s%s | Total Bill:₱%d",
            id, guest.getFullname(), guest.getContactNumber(), days,
            reservationDate != null ? " | Reserved for:" + reservationDate : "",
            reservedCottages, reservedBoats, reservedJackets,
            cottages, boats, jackets,
            checkedIn ? "Yes" : "No",
            checkedIn ? " | CheckIn:" + checkInDate + " | CheckOut:" + checkOutDate : "",
            totalBill
        );
    } 
}

