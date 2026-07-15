/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import dto.Address;
import java.util.List;

/**
 *
 * @author ychen
 */
public interface AddressBookDao {
    Address addAddress(String addressId, Address address);
    
    List<Address> getAllAddresses();

    Address getAddress(String addressId);
    
    List<Address> getAddressByLastName(String lastname);

    Address removeAddress(String addressId);
    
    int getAddressCount();
    
}
