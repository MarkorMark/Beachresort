/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beachresort;

/**
 *
 * @author Lenovo
 */
public class Guest extends Person {
    private String contactNumber;
    public Guest(String firstname, String lastname, String address, String username, String password, String contactNumber) {
        super(firstname, lastname, address, username, password);
        this.contactNumber = contactNumber;
    }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

}
