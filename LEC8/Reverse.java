/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LEC8;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Reverse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sB = new StringBuilder();

        System.out.print("Enter string: ");
        String s = sc.nextLine();
        String[] word = s.split(" ");
        for (int i = word.length - 1; i >= 0; i--) {
             sB.append(word[i]);
            if (i > 0) {
                sB.append(" ");
            }
        }
        System.out.println(sB.toString());
    }
}
