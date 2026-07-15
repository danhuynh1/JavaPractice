///*
// * To change this license header, choose License Headers in Project Properties.
// * To change this template file, choose Tools | Templates
// * and open the template in the editor.
// */
//package DAO;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//import dto.Address;
//import java.util.List;
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// *
// * @author Daniel
// */
//public class AddressBookDaoImplTest {
//    AddressBookDao testDao;
//
//    public AddressBookDaoImplTest() {
//        this.testDao = new AddressBookDaoImpl();
//    }
//    
//    @BeforeAll
//    public static void setUpClass() {
//    }
//    
//    @AfterAll
//    public static void tearDownClass() {
//    }
//    
//    @BeforeEach
//    public void setUp() {
//        this.testDao = new AddressBookDaoImpl();
//    }
//    
//    @AfterEach
//    public void tearDown() {
//    }
//
//    @Test
//    public void testAddGetAddressByID() {
//        //ACT
//        System.out.println(testDao.getAllAddresses().size());
//
//        String ID = "1";
//        String firstName = "Dan";
//        String lastName = "Huynh";
//        String streetAddress = "717 Salzburg Drive";
//        String city = "Waterloo";
//        String state = "Ontario";
//        String postalCode = "N2V2N7";
//        Address testAddress = new Address(ID,firstName,lastName,streetAddress,city,state,postalCode);
//        
//        testDao.addAddress(ID, testAddress);
//        //Address testAddress2 = new Address("2",firstName,lastName,streetAddress,city,state,postalCode);
//      
//        Address retrievedAddress = testDao.getAddress(ID);
//
//
//        assertEquals(retrievedAddress,testAddress,"Received " + retrievedAddress.toString()+"When inserted was " + testAddress.toString());
//        System.out.println(testDao.getAllAddresses().size());
//
////        Address newAddress = new Address(1);
//    }
//        @Test
//    public void testAddRemoveAddress() {
//        //ACT
//        
//        System.out.println(testDao.getAllAddresses().size());
//        String ID = "1";
//        String firstName = "Dan";
//        String lastName = "Huynh";
//        String streetAddress = "717 Salzburg Drive";
//        String city = "Waterloo";
//        String state = "Ontario";
//        String postalCode = "N2V2N7";
//        Address testAddress = new Address(ID,firstName,lastName,streetAddress,city,state,postalCode);
//        testDao.addAddress(ID, testAddress);
//        
//        
//        List<Address> allAddresses = testDao.getAllAddresses();
//        
//        assertNotNull( allAddresses, "All students list should be not null.");
//        assertEquals( 1, allAddresses.size(), "All students should only have 1 student.");
//    
//        assertTrue( allAddresses.contains(testAddress), "Address book should contain Dan.");  
//
//        Address removedAddress = testDao.removeAddress(ID);
//        assertEquals(removedAddress,testAddress,"Received " + removedAddress.toString()+"When inserted was " + testAddress.toString());
//
//        allAddresses = testDao.getAllAddresses();
//        assertTrue( allAddresses.isEmpty(), "The retrieved list of students should be empty.");
//
//        
//        
//        Address retrievedAddress = testDao.getAddress(ID);
//        assertNull(retrievedAddress, "Dan was removed, should be null.");
//    }
//    
//    
//}
