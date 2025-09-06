package com.CollectionAssignment.sunil;
import java.util.Scanner;
import java.util.Stack;

public class Undostack {
    public static void main(String[] args) {
        Stack<String> commands = new Stack<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 3 commands:");
        for(int i = 0; i < 3; i++) {
            String cmd = sc.nextLine();
            commands.push(cmd);
        }
        System.out.println("Stack after adding: " + commands);

        String undone = commands.pop();
        System.out.println("Undone command: " + undone);
        System.out.println("Stack after undo: " + commands);

        commands.push(undone);
        System.out.println("Stack after redo: " + commands);
    }
}
