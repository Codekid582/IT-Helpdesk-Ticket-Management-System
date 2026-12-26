/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.helpdesk.ticket.management.system;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

/**
 *
 * @author User
 */
public class Main {
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        TicketManager manager = new TicketManager();
        int choice = -1;
        try{
            do{
                System.out.print("====================================\n"
                        + "     IT HELPDESK TICKET SYSTEM\n"
                        + "====================================\n"
                        + "1. Create Ticket\n"
                        + "2. View All Tickets\n"
                        + "3. Search Ticket\n"
                        + "4. Update Ticket Status\n"
                        + "5. Update Ticket Priority\n"
                        + "6. Delete Ticket\n"
                        + "0. Exit\n"
                        + "====================================\n"
                        + "Enter your choice: ");
                choice = readInt(scanner);
                switch(choice){
                    case 1:
                        System.out.println("========== CREATE TICKET ==========");
                        String title, description;
                        int selectPriority;
                        do{
                            System.out.println("Enter title (Enter 0 to return to the menu): ");
                            title = scanner.nextLine().trim();
                            if(title.isEmpty()){
                                System.out.println("Title cannot be empty.");
                            }
                        }while(title.isEmpty());
                        if(title.equals("0")){
                            break;
                        }
                        do{
                            System.out.println("Enter description : ");
                            description = scanner.nextLine().trim();
                            if(description.isEmpty()){
                                System.out.println("Description cannot be empty.");
                            }
                        }while(description.isEmpty());

                        do{
                            System.out.println("Select Priority : \n1.LOW\n2.MEDIUM\n3.HIGH\n4.CRITICAL\nEnter priority: ");
                            selectPriority = readInt(scanner);

                            switch(selectPriority){
                                case 1:
                                    manager.createTicket(title, description, Priority.LOW);
                                    break;
                                case 2:
                                    manager.createTicket(title, description, Priority.MEDIUM);
                                    break;
                                case 3:
                                    manager.createTicket(title, description, Priority.HIGH);
                                    break;
                                case 4:
                                    manager.createTicket(title, description, Priority.CRITICAL);
                                    break;
                                default:
                                    System.out.println("Invalid option! Please select 1-4.");
                                    break;
                            }
                        }while(selectPriority < 1 || selectPriority > 4);
                        break;
                    case 2:
                        manager.viewAllTickets();
                        break;
                    case 3:
                        int validID = checkID(scanner);
                        if(validID == 0){
                            break;
                        }
                        Ticket ticket = manager.searchTicket(validID);

                        if(ticket == null){
                            System.out.println("ID not found");
                            break;
                        }

                        System.out.println("ID : " + ticket.getId());
                        System.out.println("Title : " + ticket.getTitle());
                        System.out.println("Priority : " + ticket.getPriority());
                        System.out.println("Status : " + ticket.getStatus());
                        System.out.println("Description : " + ticket.getDescription());
                        System.out.println("Created At : " + ticket.getCreatedAt());
                        break;
                    case 4:
                        while(true){
                            int validID_4 = checkID(scanner);
                            if(validID_4 == 0){
                                break;
                            }
                            System.out.println("1. Open\n 2.In progress\n 3. Resolved\n 4. Closed");
                            System.out.print("Please select new status :");
                            int newStatus = readInt(scanner);
                            switch (newStatus){
                                case 1:
                                    manager.updateStatus(validID_4, Status.OPEN);
                                    break;
                                case 2:
                                    manager.updateStatus(validID_4, Status.IN_PROGRESS);
                                    break;
                                case 3:
                                    manager.updateStatus(validID_4, Status.RESOLVED);
                                    break;
                                case 4:
                                    manager.updateStatus(validID_4, Status.CLOSED);
                                    break;
                                default:
                                    System.out.println("Invalid option! Please select 1-4.");
                                    break;
                            }
                            break;
                        }
                        break;
                    case 5:
                        while(true){
                            int validID_5 = checkID(scanner);
                            if(validID_5 == 0){
                                break;
                            }
                            System.out.println("1. Low\n 2. Medium\n 3. High\n 4. Critical");
                            System.out.print("Please select new priority :");
                            int newPriority = readInt(scanner);
                            switch (newPriority){
                                case 1:
                                    manager.updatePriority(validID_5, Priority.LOW);
                                    break;
                                case 2:
                                    manager.updatePriority(validID_5, Priority.MEDIUM);
                                    break;
                                case 3:
                                    manager.updatePriority(validID_5, Priority.HIGH);
                                    break;
                                case 4:
                                    manager.updatePriority(validID_5, Priority.CRITICAL);
                                    break;
                                default:
                                    System.out.println("Invalid option! Please select 1-4.");
                                    break;
                                }
                            break;
                        }
                        break;
                    case 6:
                        int validID_6 = checkID(scanner);
                        if(validID_6 == 0){
                            break;
                        }
                        manager.deleteTicket(validID_6);
                        break;
                    case 0:
                        System.out.println("Thank you for using the system!");
                        break;
                    default:
                        System.out.println("Invalid input");
                        break;
                }
            }while(choice != 0);
        }catch(NoSuchElementException e){
            System.out.println("\nInput stream closed. Exiting system.");
        }finally{
            scanner.close();
        }
    }
    
        
    public static int checkID(Scanner scanner){
        while(true){
            System.out.print("Please enter ticket ID (0 for back):");
            int validID = readInt(scanner);
            if(validID == 0){
                break;
            }
            if(validID >= 1001)
                return validID;
                
            System.out.println("Invalid ID format");
        }
        return 0;
    }
    
    public static int readInt(Scanner scanner){
        while(true){
            try{
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }catch(InputMismatchException e){
                System.out.print("Invalid input! Please enter an integer: ");
                scanner.nextLine();
            }
        }
    }
}
