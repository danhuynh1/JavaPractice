/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import dto.Address;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author ychen
 */
public class AddressBookDaoImpl implements AddressBookDao {
    
    private Map<String, Address> addressBook = new HashMap<>();

    @Override
    public Address addAddress(String addressId, Address address) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        Address prevAddress = addressBook.put(addressId, address);
        return prevAddress;
    }

    @Override
    public List<Address> getAllAddresses() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        return new ArrayList(addressBook.values());
    }

    @Override
    public Address getAddress(String addressId) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        return addressBook.get(addressId);
    }

    @Override
    public List<Address> getAddressByLastName(String lastname) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        ArrayList<Address> result = new ArrayList<>();
        for (String id : addressBook.keySet()) {
            Address address = addressBook.get(id);
            if (address.getLastName().equals(lastname)) {
                result.add(address);
            }
        }
        
        return result;
    }

    @Override
    public Address removeAddress(String addressId) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        return addressBook.remove(addressId);
    }

    @Override
    public int getAddressCount() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        return addressBook.size();
    }
    
}
