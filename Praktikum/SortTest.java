/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Praktikum;

import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author inongmzahra
 */
public class SortTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList();
        arr.add(4);
        arr.add(2);
        arr.add(3);
        arr.add(1);
        System.out.println("Before sorting list: ");
        System.out.println(arr);
        Collections.sort(arr);
        System.out.println("After sorting list: ");
        System.out.println(arr);
    }
}
