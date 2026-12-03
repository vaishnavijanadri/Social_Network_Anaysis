
package com.socialnetwork.ui;

import java.util.List;
import java.util.Scanner;

import com.socialnetwork.database.FriendshipDAO;
import com.socialnetwork.model.Friendship;

public class TestFriendships {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FriendshipDAO dao = new FriendshipDAO();

        int choice = 0;

        do {

            System.out.println("\n===== FRIENDSHIP MANAGEMENT =====");
            System.out.println("1. Add Friendship");
            System.out.println("2. View Friendships");
            System.out.println("3. Delete Friendship");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {

                    case 1: {
                        System.out.print("Enter first user ID: ");
                        int u1 = sc.nextInt();

                        System.out.print("Enter second user ID: ");
                        int u2 = sc.nextInt();

                        dao.addFriendship(u1, u2);

                        System.out.println(
                                "Friendship added successfully!"
                        );

                        break;
                    }

                    case 2: {
                        List<Friendship> list =
                                dao.getAllFriendships();

                        System.out.println(
                                "\n===== ALL FRIENDSHIPS ====="
                        );

                        for (Friendship f : list) {
                            System.out.println(f);
                        }

                        System.out.println(
                                "Total friendships: " + list.size()
                        );

                        break;
                    }

                    case 3: {
                        System.out.print("Enter first user ID: ");
                        int a = sc.nextInt();

                        System.out.print("Enter second user ID: ");
                        int b = sc.nextInt();

                        dao.deleteFriendship(a, b);

                        System.out.println(
                                "Delete operation completed."
                        );

                        break;
                    }

                    case 4:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (java.util.InputMismatchException ex) {

                System.out.println("Please enter numeric values.");
                sc.nextLine();

            } catch (Exception ex) {

                System.out.println(
                        "Operation failed: " + ex.getMessage()
                );
            }

        } while (choice != 4);

        sc.close();
    }
}
