package org.example;

import org.example.FieldChecker.Field;

public class Main {
    public static void main(String[] args) {
Field printerField=new Field(20,21,true);
 int printGetResult=printerField.addToner(200);
 System.out.println("number of toner = "+printGetResult);

        }

}