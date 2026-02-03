package com.yurii.pavlenko;

/**
 * MagicApples: Calculates the precise distribution of items among friends.
 * Demonstrates the importance of type casting to avoid integer division data loss.
 */
public class MagicApples {
    public static void main(String[] args) {
        // Total number of magical apples
        int totalApples = 7;

        // Number of friends to share with
        int numberOfFriends = 2;

        // Calculating apples per friend using explicit casting to double
        // This ensures the division results in a fractional value (3.5)
        double applesPerFriend = (double) totalApples / numberOfFriends;

        // Displaying the exact share for each friend
        System.out.println("Apples per friend: " + applesPerFriend);
    }
}