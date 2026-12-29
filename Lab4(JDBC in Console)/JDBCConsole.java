/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab4;


import java.sql.*;
import java.util.Scanner;

public class JDBCConsole {

    public static void main(String[] args) throws ClassNotFoundException {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Database Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db",
                "root",
                ""
            );

            System.out.println("Database Connected Successfully!");

            while (true) {

                System.out.println("\n--- STUDENT DATABASE MENU ---");
                System.out.println("1. Insert Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Address: ");
                        String address = sc.nextLine();

                        PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO students VALUES (?, ?, ?)"
                        );

                        ps.setInt(1, id);
                        ps.setString(2, name);
                        ps.setString(3, address);

                        ps.executeUpdate();
                        System.out.println("Student Inserted Successfully!");
                        break;

                    case 2:
                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(
                            "SELECT * FROM students"
                        );

                        System.out.println("\nID\tName\tAddress");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + "\t" +
                                rs.getString("name") + "\t" +
                                rs.getString("address")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        int uid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Address: ");
                        String newAddress = sc.nextLine();

                        PreparedStatement update = con.prepareStatement(
                            "UPDATE students SET name=?, address=? WHERE id=?"
                        );

                        update.setString(1, newName);
                        update.setString(2, newAddress);
                        update.setInt(3, uid);

                        int updated = update.executeUpdate();

                        if (updated > 0)
                            System.out.println("Student Updated Successfully!");
                        else
                            System.out.println("Student Not Found!");
                        break;

                    case 4:
                        System.out.print("Enter Student ID to Delete: ");
                        int did = sc.nextInt();

                        PreparedStatement delete = con.prepareStatement(
                            "DELETE FROM students WHERE id=?"
                        );

                        delete.setInt(1, did);

                        int deleted = delete.executeUpdate();

                        if (deleted > 0)
                            System.out.println("Student Deleted Successfully!");
                        else
                            System.out.println("Student Not Found!");
                        break;

                    case 5:
                        con.close();
                        System.out.println("Database Connection Closed.");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
