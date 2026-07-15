/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ui;

import dto.Address;
import java.util.List;

/**
 *
 * @author ychen
 */
public class AddressBookView {
    
    private UserIO io = new UserIOConsoleImpl();

    public int printMenuAndGetSelection() {
        io.print("Main Menu");
        io.print("1. Add Address");
        io.print("2. Delete Address");
        io.print("3. Find Address");
        io.print("4. List Address Count");
        io.print("5. List All Addresses");
        io.print("6. Exit");

        return io.readInt("Please select from the above choices.", 1, 6);
    }
    
    public Address getNewAddressInfo() {
        String addressId = io.readString("Please enter Address ID");
        String firstName = io.readString("Please enter First Name");
        String lastName = io.readString("Please enter Last Name");
        String streetAddress = io.readString("Please enter Street Address");
        String city = io.readString("Please enter City");
        String state = io.readString("Please enter State");
        String postalCode = io.readString("Please enter Postal Code");
        
        Address currentAddress = new Address(addressId);
        currentAddress.setFirstName(firstName);
        currentAddress.setLastName(lastName);
        currentAddress.setStreetAddress(streetAddress);
        currentAddress.setCity(city);
        currentAddress.setState(state);
        currentAddress.setPostalCode(postalCode);
        
        return currentAddress;
    }
    
    public void displayCreateAddressBanner() {
        io.print("=== Add Address Menu===");
    }
    
    public void displayCreateSuccessBanner() {
        io.readString(
            "Address added successfully.  Please hit enter to continue");
    }
    
    public void displayAddress(Address address) {
        io.print(address.getFirstName() + " " + address.getLastName());
        io.print(address.getStreetAddress());
        io.print(address.getCity() + ", " + address.getState() + ", " + address.getPostalCode());
        io.print("");
    }
    
    public void displayAddresses(List<Address> allAddress) {
        io.print("Address List:");
        for (Address address : allAddress) {
            displayAddress(address);
//            io.print(address.getFirstName() + " " + address.getLastName());
//            io.print(address.getStreetAddress());
//            io.print(address.getCity() + ", " + address.getState() + ", " + address.getPostalCode());
//            io.print("");

        }
        
        io.print("==== End of list====");
        io.print("");
    }
    
    public void displayAddressCount(int count) {
        io.print("Address Count: ");
        io.print("There are " + count + " addresses in the book.");
        io.print("");
    }
    
    public String removeAddress() {
        io.print("Delete Address Menu");
        return io.readString("Please enter Id of address to delete: ");
    }
    
    public String getLastName() {
        return io.readString("Please enter last name of owner to find: ");
    }
    
    
}
