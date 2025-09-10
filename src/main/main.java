
package main;

import config.config;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        
        Scanner cus = new Scanner (System.in);
        config cos = new config();
        
        System.out.println("Enter Name: ");
        String name = cus.next();
        
        System.out.println("Enter Email: ");
        String email = cus.next();
        
        System.out.println("Enter Phone No.: ");
        String number = cus.next();
        
        System.out.println("Enter Address: ");
        String address = cus.next();
        System.out.println("Enter Preferences: ");
        String pfr = cus.next();
        
        String sql = "INSERT INTO tbl_crochet_shop(Name, Email, Phone_No, Address, Preferences) VALUES (?, ?, ?, ?, ?)";
        
        cos.addRecord(sql, name, email, number, address, pfr);

        
    }
}
