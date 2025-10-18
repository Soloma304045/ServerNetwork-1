package com.soloma.service;

import com.soloma.dao.*;
import com.soloma.db.DatabaseConnection;
import com.soloma.model.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Program {

    private final AgreementDao agreementDao;
    private final RoomDao roomDao;
    private final RenterDao renterDao;

    private final Connection conn;
    private final Scanner scanner = new Scanner(System.in);

    public Program() throws SQLException, IOException {
        this.conn = DatabaseConnection.getConnection();
        this.agreementDao = AgreementDao.getInstance();
        this.roomDao = RoomDao.getInstance();
        this.renterDao = RenterDao.getInstance();
    }

    public void Start() {
        try {
            while (true) {
                System.out.println("\n--- Database Management ---");
                System.out.println("1. Show all");
                System.out.println("2. Find by ID");
                System.out.println("3. Add new");
                System.out.println("4. Update");
                System.out.println("5. Delete");
                System.out.println("0. Exit");

                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> {
                        System.out.println("\n--- Choose Table ---");
                        System.out.println("1. Agreements");
                        System.out.println("2. Rooms");
                        System.out.println("3. Renters");

                        System.out.print("Choose an option: ");
                        choice = scanner.nextInt();

                        switch (choice) {
                            case 1 -> allAgreements();
                            case 2 -> allRooms();
                            case 3 -> allRenters();
                            default -> System.out.println("Invalid choice.");
                        }
                    }
                    case 2 -> {
                        System.out.println("\n--- Choose Table ---");
                        System.out.println("1. Agreements");
                        System.out.println("2. Rooms");
                        System.out.println("3. Renters");

                        System.out.print("Choose an option: ");
                        choice = scanner.nextInt();

                        switch (choice) {
                            case 1 -> findAgreement();
                            case 2 -> findRoom();
                            case 3 -> findRenter();
                            default -> System.out.println("Invalid choice.");
                        }
                    }
                    case 3 -> {
                        System.out.println("\n--- Choose Table ---");
                        System.out.println("1. Agreements");
                        System.out.println("2. Rooms");
                        System.out.println("3. Renters");

                        System.out.print("Choose an option: ");
                        choice = scanner.nextInt();

                        switch (choice) {
                            case 1 -> addAgreement();
                            case 2 -> addRoom();
                            case 3 -> addRenter();
                            default -> System.out.println("Invalid choice.");
                        }
                    }
                    case 4 -> {
                        System.out.println("\n--- Choose Table ---");
                        System.out.println("1. Agreements");
                        System.out.println("2. Rooms");
                        System.out.println("3. Renters");

                        System.out.print("Choose an option: ");
                        choice = scanner.nextInt();

                        switch (choice) {
                            case 1 -> updateAgreement();
                            case 2 -> updateRoom();
                            case 3 -> updateRenter();
                            default -> System.out.println("Invalid choice.");
                        }
                    }
                    case 5 -> {
                        System.out.println("\n--- Choose Table ---");
                        System.out.println("1. Agreements");
                        System.out.println("2. Rooms");
                        System.out.println("3. Renters");

                        System.out.print("Choose an option: ");
                        choice = scanner.nextInt();

                        switch (choice) {
                            case 1 -> deleteAgreement();
                            case 2 -> deleteRoom();
                            case 3 -> deleteRenter();
                            default -> System.out.println("Invalid choice.");
                        }
                    }
                    case 0 -> { conn.close(); return; }
                    default -> System.out.println("Invalid choice.");
                }
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        finally {
            try {
                if (conn != null && !conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void allAgreements() throws IOException {
        List<Agreement> agreements = agreementDao.getAllAgreements(conn);
        agreements.forEach(a -> System.out.println(a.getAgreementNo() + " | " + a.getDateStart() + " - " + a.getDateEnd()));
    }

    private void allRooms() throws IOException {
        List<Room> rooms = roomDao.getAllRooms(conn);
        rooms.forEach(r -> System.out.println(r.getRoomNo() + " | " + r.getAddress() + " | " + r.getSquare() + " | " + r.getPrice()));
    }

    private void allRenters() throws IOException {
        List<Renter> renters = renterDao.getAllRenters(conn);
        renters.forEach(r -> System.out.println(r.getRenterNo() + " | " + r.getAddress() + " | " + r.getName()));
    }

    private void findAgreement() throws IOException {
        System.out.print("Enter agreement_no: ");
        int id = scanner.nextInt();
        Agreement a = agreementDao.getAgreementById(conn, id);
        System.out.println(a != null ? a : "Not found");
    }

    private void findRoom() throws IOException {
        System.out.print("Enter room_no: ");
        int id = scanner.nextInt();
        Room r = roomDao.getRoomById(conn, id);
        System.out.println(r != null ? r : "Not found");
    }

    private void findRenter() throws IOException {
        System.out.print("Enter renter_no: ");
        int id = scanner.nextInt();
        Renter r = renterDao.getRenterById(conn, id);
        System.out.println(r != null ? r : "Not found");
    }

    private void addAgreement() throws IOException {
        System.out.print("Enter agreement_no: ");
        int id = scanner.nextInt();
        System.out.print("Enter start date (yyyy-mm-dd): ");
        LocalDate start = LocalDate.parse(scanner.next());
        System.out.print("Enter end date (yyyy-mm-dd): ");
        LocalDate end = LocalDate.parse(scanner.next());
        System.out.print("Enter room_id: ");
        int room = scanner.nextInt();
        System.out.print("Enter renter_id: ");
        int renter = scanner.nextInt();

        Agreement a = new Agreement(id, start, end, room, renter);
        agreementDao.addAgreement(conn, a);
        System.out.println("Added successfully.");
    }

    private void addRoom() throws IOException {
        System.out.print("Enter room_no: ");
        int id = scanner.nextInt();
        System.out.print("Enter address: ");
        String address = scanner.next();
        System.out.print("Enter square: ");
        int square = scanner.nextInt();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();

        Room r = new Room(id, address, square, price);
        roomDao.addRoom(conn, r);
        System.out.println("Added successfully.");
    }

    private void addRenter() throws IOException {
        System.out.print("Enter renter_no: ");
        int id = scanner.nextInt();
        System.out.print("Enter address: ");
        String address = scanner.next();
        System.out.print("Enter name: ");
        String name = scanner.next();

        Renter r = new Renter(id, address, name);
        renterDao.addRenter(conn, r);
        System.out.println("Added successfully.");
    }

    private void updateAgreement() throws IOException {
        System.out.print("Enter agreement_no to update: ");
        int id = scanner.nextInt();
        System.out.print("Enter new start date (yyyy-mm-dd): ");
        LocalDate start = LocalDate.parse(scanner.next());
        System.out.print("Enter new end date (yyyy-mm-dd): ");
        LocalDate end = LocalDate.parse(scanner.next());
        System.out.print("Enter new room_id: ");
        int room = scanner.nextInt();
        System.out.print("Enter new renter_id: ");
        int renter = scanner.nextInt();

        Agreement a = new Agreement(id, start, end, room, renter);
        agreementDao.updateAgreement(conn, a);
        System.out.println("Updated successfully.");
    }

    private void updateRoom() throws IOException {
        System.out.print("Enter room_no: ");
        int id = scanner.nextInt();
        System.out.print("Enter address: ");
        String address = scanner.next();
        System.out.print("Enter square: ");
        int square = scanner.nextInt();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();

        Room r = new Room(id, address, square, price);
        roomDao.updateRoom(conn, r);
        System.out.println("Updated successfully.");
    }

    private void updateRenter() throws IOException {
        System.out.print("Enter renter_no: ");
        int id = scanner.nextInt();
        System.out.print("Enter address: ");
        String address = scanner.next();
        System.out.print("Enter name: ");
        String name = scanner.next();

        Renter r = new Renter(id, address, name);
        renterDao.updateRenter(conn, r);
        System.out.println("Updated successfully.");
    }

    private void deleteAgreement() throws IOException {
        System.out.print("Enter agreement_no to delete: ");
        int id = scanner.nextInt();
        agreementDao.deleteAgreement(conn, id);
        System.out.println("Deleted successfully.");
    }

    private void deleteRoom() throws IOException {
        System.out.print("Enter room_no to delete: ");
        int id = scanner.nextInt();
        roomDao.deleteRoom(conn, id);
        System.out.println("Deleted successfully.");
    }

    private void deleteRenter() throws IOException {
        System.out.print("Enter arenter_no to delete: ");
        int id = scanner.nextInt();
        renterDao.deleteRenter(conn, id);
        System.out.println("Deleted successfully.");
    }

    public static void main(String[] args) {
    try {
        new Program().Start();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
