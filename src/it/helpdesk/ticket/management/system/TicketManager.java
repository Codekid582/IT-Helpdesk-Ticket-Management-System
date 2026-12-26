/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.helpdesk.ticket.management.system;
import java.util.ArrayList;


/**
 *
 * @author User
 */

public class TicketManager {
    private ArrayList<Ticket> tickets;
    private int nextId = 1001;
    public TicketManager(){
        tickets = new ArrayList<>();
    }
    
    public void createTicket(String title, String description, Priority priority){
        Ticket ticket = new Ticket(nextId,title,description,priority);
        tickets.add(ticket);
        nextId++;
        System.out.println("Ticket created successfully!");
        System.out.println("Ticket ID: " + ticket.getId());
    }
    
    public void viewAllTickets(){
        if (tickets.isEmpty()){
            System.out.println("Empty record");
            return;
        }
        
        System.out.println("================================");
        System.out.println("ALL TICKETS");
        System.out.println("================================");
        
        for(Ticket ticket:tickets){
            System.out.println("ID : " + ticket.getId());
            System.out.println("Title : " + ticket.getTitle());
            System.out.println("Priority : " + ticket.getPriority());
            System.out.println("Status : " + ticket.getStatus());
            System.out.println("--------------------------------");
        }
    }
    
    public Ticket searchTicket(int id){
        for(Ticket ticket : tickets){
            if(ticket.getId() == id){
                return ticket;
            }
        }
        return null;
    }
    
    public void updateStatus(int id, Status status){
        Ticket ticket = searchTicket(id);
        if(ticket == null){
            System.out.println("ID not found");
            return;
        }
        ticket.setStatus(status);
        System.out.println("Update successful");
    }
    
    public void deleteTicket(int id){
        Ticket ticket = searchTicket(id);
        if(ticket == null){
            System.out.println("ID not found");
            return;
        }
        tickets.remove(ticket);
        System.out.println("Delete successful");
    }
    
    public void updatePriority(int id, Priority priority){
        Ticket ticket = searchTicket(id);
        if(ticket == null){
            System.out.println("ID not found");
            return;
        }
        ticket.setPriority(priority);
        
        System.out.println("Priority changed -> " + ticket.getPriority());
    } 
    
}
