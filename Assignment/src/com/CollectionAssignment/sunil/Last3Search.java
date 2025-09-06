package com.CollectionAssignment.sunil;
import java.util.ArrayDeque;
import java.util.Scanner;

public class Last3Search {


    public static void main(String[] args) {
        ArrayDeque<String> lastSearches = new ArrayDeque<>(3);
        Scanner sc = new Scanner(System.in);

        for(int i = 1; i <= 5; i++) {
            System.out.print("Enter search term " + i + ": ");
            String term = sc.nextLine();
            if(lastSearches.size() == 3) {
                lastSearches.removeFirst();
            }
            lastSearches.addLast(term);
            System.out.println("Current last 3 searches: " + lastSearches);
        }
    }
}
