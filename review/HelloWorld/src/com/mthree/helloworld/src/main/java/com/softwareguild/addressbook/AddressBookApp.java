/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.softwareguild.addressbook;

import controller.AddressBookController;

/**
 *
 * @author ychen
 */
public class AddressBookApp {
    
    public static void main(String[] args) {
        AddressBookController controller = new AddressBookController();
        controller.run();
        
    }
    
}
