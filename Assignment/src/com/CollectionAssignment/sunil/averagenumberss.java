package com.CollectionAssignment.sunil;

import java.util.Scanner;

public class averagenumberss {
    public static void main(String[] args) {
        int[] nums = new int[5];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 numbers:");
        for(int i=0; i<5; i++) {
            nums[i] = sc.nextInt();
        }

        for(int i=0; i<5; i++) {
            if(nums[i] < 10) {
                nums[i] *= 2;
            }
        }

        int sum = 0;
        for(int i=0; i<5; i++) {
            sum += nums[i];
        }
        double avg = sum / 5.0;

        System.out.println("Average: " + avg);
    }
}


