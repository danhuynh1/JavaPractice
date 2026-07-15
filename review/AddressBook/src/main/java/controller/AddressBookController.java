/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import DAO.AddressBookDao;
import DAO.AddressBookDaoImpl;
import dto.Address;
import java.util.List;
import ui.AddressBookView;
import ui.UserIO;
import ui.UserIOConsoleImpl;

/**
 *
 * @author ychen
 */
public class AddressBookController {
    
    private AddressBookView view = new AddressBookView();
    private AddressBookDao dao = new AddressBookDaoImpl();
    private UserIO io = new UserIOConsoleImpl();

    public void run() {
        boolean keepGoing = true;
        int menuSelection = 0;
        while (keepGoing) {

            menuSelection = getMenuSelection();

            switch (menuSelection) {
                case 1:
                    //io.print("ADD ADDRESS");
                    createAddress();
                    break;
                case 2:
                    //io.print("DELETE ADDRESS");
                    removeAddress();
                    break;
                case 3:
                    //io.print("FIND ADDRESS BY LAST NAME");
                    findByLastName();
                    break;
                case 4:
                    //io.print("LIST ADDRESS COUNT");
                    countAddress();
                    break;
                case 5:
                    //io.print("LIST ALL ADDRESSES");
                    listAddress();
                    break;
                case 6:
                    keepGoing = false;
                    break;
                default:
                    io.print("UNKNOWN COMMAND");
            }

        }
        io.print("GOOD BYE");
    }

    private int getMenuSelection() {
        return view.printMenuAndGetSelection();
    }
    
    private void createAddress() {
        view.displayCreateAddressBanner();
        Address newAddress = view.getNewAddressInfo();
        dao.addAddress(newAddress.getAddressID(), newAddress);
        view.displayCreateSuccessBanner();
    }
    
    private void listAddress() {
        List<Address> addressList = dao.getAllAddresses();
        view.displayAddresses(addressList);
    }
    
    private void countAddress() {
        int count = dao.getAddressCount();
        view.displayAddressCount(count);
    }
    
    private void removeAddress() {
        String addressId = view.removeAddress();
        Address removedAddress = dao.removeAddress(addressId);
        view.displayAddress(removedAddress);
        io.print("Address deleted.");
        io.print("");
    }
    
    private void findByLastName() {
        String lastName = view.getLastName();
        List<Address> addresses = dao.getAddressByLastName(lastName);
        view.displayAddresses(addresses);
    }
    
    
    
}
