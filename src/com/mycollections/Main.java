/**
 *  Java program to clone HashSet<>.
 */

package com.mycollections;

import java.util.HashSet;
import java.util.Set;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating HashSet.
        HashSet<Integer> mySet = new HashSet<>();

        // Adding elements to mySet.
        mySet.add(3);
        mySet.add(1);
        mySet.add(9);

        // Cloning mySet to mySet1.
        HashSet<Integer> mySet1 = (HashSet<Integer>) mySet.clone();

        // Printing cloned set to console.
        System.out.println(mySet1);

    }
}