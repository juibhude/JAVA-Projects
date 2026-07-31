/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.api;


import com.api.BankAccountMain;

public class BankAccountMain2 {
    public static void main(String[] args) {
        BankAccountMain userAccount =new BankAccountMain(500.00);
        
        ATM atm=new ATM(userAccount);
        atm.start();
    }
    
}
