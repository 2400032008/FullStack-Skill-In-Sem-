package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * ClientDemo Class - Demonstrates Hibernate HQL operations on Ticket entity
 * Operations: Insert, Update, Delete, and Retrieve records
 */
public class ClientDemo {

    private static SessionFactory sessionFactory;

    /**
     * Initialize Hibernate Session Factory
     */
    static {
        try {
            sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        } catch (Exception e) {
            System.err.println("Failed to initialize SessionFactory: " + e);
            e.printStackTrace();
        }
    }

    /**
     * Main method to run the demo
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("========================================");
        System.out.println("  TICKET MANAGEMENT SYSTEM - HQL DEMO  ");
        System.out.println("========================================\n");

        while (!exit) {
            displayMenu();
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    insertTickets();
                    break;
                case 2:
                    insertTicketUserInput(scanner);
                    break;
                case 3:
                    updateTicketName(scanner);
                    break;
                case 4:
                    updateTicketStatus(scanner);
                    break;
                case 5:
                    displayAllTickets();
                    break;
                case 6:
                    deleteTicket(scanner);
                    break;
                case 7:
                    searchTicketByStatus(scanner);
                    break;
                case 8:
                    exit = true;
                    System.out.println("\nThank you for using Ticket Management System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.\n");
            }
        }

        scanner.close();
        closeSessionFactory();
    }

    /**
     * Display menu options
     */
    private static void displayMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1. Insert Sample Tickets");
        System.out.println("2. Insert New Ticket");
        System.out.println("3. Update Ticket Name by ID");
        System.out.println("4. Update Ticket Status by ID");
        System.out.println("5. Display All Tickets");
        System.out.println("6. Delete Ticket by ID");
        System.out.println("7. Search Tickets by Status");
        System.out.println("8. Exit");
        System.out.println("=========================");
    }

    /**
     * Insert sample tickets using persistent objects
     */
    private static void insertTickets() {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        try {
            // Create sample tickets
            Ticket ticket1 = new Ticket(
                    "Login Page Issue",
                    "Users unable to login due to timeout errors",
                    new Date(),
                    "OPEN",
                    "HIGH",
                    "BUG",
                    "John Doe"
            );

            Ticket ticket2 = new Ticket(
                    "Database Connection Error",
                    "Connection pool exhausted during peak hours",
                    new Date(),
                    "IN_PROGRESS",
                    "CRITICAL",
                    "BUG",
                    "Jane Smith"
            );

            Ticket ticket3 = new Ticket(
                    "Add Dark Mode Feature",
                    "Implement dark mode for user interface",
                    new Date(),
                    "OPEN",
                    "MEDIUM",
                    "FEATURE",
                    "Bob Johnson"
            );

            Ticket ticket4 = new Ticket(
                    "Performance Optimization",
                    "Optimize database queries for better performance",
                    new Date(),
                    "OPEN",
                    "LOW",
                    "ENHANCEMENT",
                    "Alice Williams"
            );

            // Save tickets to database
            session.save(ticket1);
            session.save(ticket2);
            session.save(ticket3);
            session.save(ticket4);

            transaction.commit();
            System.out.println("\n✓ Sample tickets inserted successfully!\n");

        } catch (Exception e) {
            transaction.rollback();
            System.err.println("Error inserting tickets: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Insert a new ticket with user input
     */
    private static void insertTicketUserInput(Scanner scanner) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        try {
            System.out.println("\n--- Add New Ticket ---");
            System.out.print("Enter ticket name: ");
            String name = scanner.nextLine();

            System.out.print("Enter description: ");
            String description = scanner.nextLine();

            System.out.print("Enter status (OPEN/IN_PROGRESS/CLOSED): ");
            String status = scanner.nextLine();

            System.out.print("Enter priority (LOW/MEDIUM/HIGH/CRITICAL): ");
            String priority = scanner.nextLine();

            System.out.print("Enter category (BUG/FEATURE/ENHANCEMENT/OTHER): ");
            String category = scanner.nextLine();

            System.out.print("Assigned to: ");
            String assignedTo = scanner.nextLine();

            // Create and save ticket
            Ticket ticket = new Ticket(name, description, new Date(), status, priority, category, assignedTo);
            session.save(ticket);
            transaction.commit();

            System.out.println("\n✓ Ticket inserted successfully with ID: " + ticket.getTicketId() + "\n");

        } catch (Exception e) {
            transaction.rollback();
            System.err.println("Error inserting ticket: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Update ticket name by ID using HQL with positional parameters
     */
    private static void updateTicketName(Scanner scanner) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        try {
            System.out.println("\n--- Update Ticket Name ---");
            System.out.print("Enter ticket ID: ");
            int ticketId = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter new ticket name: ");
            String newName = scanner.nextLine();

            // Using HQL UPDATE query with positional parameters
            String hqlUpdate = "UPDATE Ticket SET name = ?1 WHERE ticketId = ?2";
            Query query = session.createQuery(hqlUpdate);
            query.setParameter(1, newName);
            query.setParameter(2, ticketId);

            int rowsUpdated = query.executeUpdate();
            transaction.commit();

            if (rowsUpdated > 0) {
                System.out.println("\n✓ Ticket name updated successfully!\n");
            } else {
                System.out.println("\n✗ Ticket with ID " + ticketId + " not found!\n");
            }

        } catch (Exception e) {
            transaction.rollback();
            System.err.println("Error updating ticket name: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Update ticket status by ID using HQL with positional parameters
     */
    private static void updateTicketStatus(Scanner scanner) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        try {
            System.out.println("\n--- Update Ticket Status ---");
            System.out.print("Enter ticket ID: ");
            int ticketId = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter new status (OPEN/IN_PROGRESS/CLOSED): ");
            String newStatus = scanner.nextLine();

            // Using HQL UPDATE query with positional parameters
            String hqlUpdate = "UPDATE Ticket SET status = ?1, updatedDate = ?2 WHERE ticketId = ?3";
            Query query = session.createQuery(hqlUpdate);
            query.setParameter(1, newStatus);
            query.setParameter(2, new Date());
            query.setParameter(3, ticketId);

            int rowsUpdated = query.executeUpdate();
            transaction.commit();

            if (rowsUpdated > 0) {
                System.out.println("\n✓ Ticket status updated successfully!\n");
            } else {
                System.out.println("\n✗ Ticket with ID " + ticketId + " not found!\n");
            }

        } catch (Exception e) {
            transaction.rollback();
            System.err.println("Error updating ticket status: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Display all tickets using HQL SELECT query
     */
    private static void displayAllTickets() {
        Session session = sessionFactory.openSession();

        try {
            String hqlSelect = "FROM Ticket ORDER BY ticketId DESC";
            Query query = session.createQuery(hqlSelect);
            List<Ticket> tickets = query.getResultList();

            if (tickets.isEmpty()) {
                System.out.println("\n✗ No tickets found in the database.\n");
            } else {
                System.out.println("\n========== ALL TICKETS ==========");
                for (Ticket ticket : tickets) {
                    System.out.println(ticket);
                }
                System.out.println("================================\n");
            }

        } catch (Exception e) {
            System.err.println("Error retrieving tickets: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Delete ticket by ID using HQL DELETE query
     */
    private static void deleteTicket(Scanner scanner) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        try {
            System.out.println("\n--- Delete Ticket ---");
            System.out.print("Enter ticket ID: ");
            int ticketId = scanner.nextInt();

            // Using HQL DELETE query
            String hqlDelete = "DELETE FROM Ticket WHERE ticketId = ?1";
            Query query = session.createQuery(hqlDelete);
            query.setParameter(1, ticketId);

            int rowsDeleted = query.executeUpdate();
            transaction.commit();

            if (rowsDeleted > 0) {
                System.out.println("\n✓ Ticket deleted successfully!\n");
            } else {
                System.out.println("\n✗ Ticket with ID " + ticketId + " not found!\n");
            }

        } catch (Exception e) {
            transaction.rollback();
            System.err.println("Error deleting ticket: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Search tickets by status using HQL with positional parameters
     */
    private static void searchTicketByStatus(Scanner scanner) {
        Session session = sessionFactory.openSession();

        try {
            System.out.println("\n--- Search by Status ---");
            System.out.print("Enter status to search (OPEN/IN_PROGRESS/CLOSED): ");
            String status = scanner.nextLine();

            // Using HQL SELECT query with positional parameters
            String hqlSearch = "FROM Ticket WHERE status = ?1 ORDER BY ticketId";
            Query query = session.createQuery(hqlSearch);
            query.setParameter(1, status);

            List<Ticket> tickets = query.getResultList();

            if (tickets.isEmpty()) {
                System.out.println("\n✗ No tickets found with status: " + status + "\n");
            } else {
                System.out.println("\n========== TICKETS WITH STATUS: " + status + " ==========");
                for (Ticket ticket : tickets) {
                    System.out.println(ticket);
                }
                System.out.println("========================================================\n");
            }

        } catch (Exception e) {
            System.err.println("Error searching tickets: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    /**
     * Close SessionFactory
     */
    private static void closeSessionFactory() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("Session factory closed.");
        }
    }
}
