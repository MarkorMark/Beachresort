/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package beachresort;

/**
 *
 * @author Lenovo
 */

abstract class Person {
   private String firstname, lastname;
    private final String address, username, password;

    protected Person(String firstname, String lastname, String address, String username, String password) {
        this.firstname = requireNotBlank(firstname, "firstname");
        this.lastname = requireNotBlank(lastname, "lastname");
        this.address = requireNotBlank(address, "address");
        this.username = requireNotBlank(username, "username");
        this.password = requireNotBlank(password, "password");
    }

    protected static String requireNotBlank(String v, String field) {
        if (v == null || v.trim().isEmpty()) throw new IllegalArgumentException(field + " is required");
        return v.trim();
    }

    public String getFirstname() { return firstname; }
    public String getLastname() { return lastname; }
    public String getFullname() { return firstname + " " + lastname; }
    public String getAddress() { return address; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public void setFirstname(String firstname) { this.firstname = requireNotBlank(firstname, "firstname"); }
    public void setLastname(String lastname) { this.lastname = requireNotBlank(lastname, "lastname"); }
}



