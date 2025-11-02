package com.dalal.ticketsystem.service;
import com.dalal.ticketsystem.domain.*;
import java.util.ArrayList;
import java.util.List;


public class TicketService {
    private List<User> users = new ArrayList<>();// بنخزن المستخدمين هنا مؤقتا مستقبلا بنربطها ب sql
    private  List<Ticket> tickets = new ArrayList<>(); // بنخزن التذاكر هنا

    private int userSeq =1; //عداد لل مستخدمين
    private int ticketSeq =1;// عداد لل تكتات
// بنسجل يوزر جديد
    public User registerUser( String name ,Role role){
        User user= new User(name,role);
        user.setId(userSeq++);// نعطيه اي دي تلقائي
        users.add(user);// بنضيف اليوزر الجديد باللست
        return user;


    }
    public Ticket CreatTicket(int requesterId, Category category,String description){
        User requester = getUserById(requesterId);
        if( requester== null || requester.getRole()!=Role.REQUESTER){
            System.out.println("User Doesn't exist ");
            return null ;
        }
        String title = category.toString();//نخلي العنوان زي التصنيف مؤقتا
        Ticket ticket=new Ticket(title,category,description,requesterId);
        ticket.setId(ticketSeq++);
        tickets.add(ticket);
        return ticket;

    }
    //يدور على اليوزر برقم ال اي دي
    public User getUserById(int id){
        for (User u :users){
            if(u.getId() == id ){
                return u;
            }
        }
        return null;
    }
    public List<Ticket>getTicketsByRequester(int requesterId ){
        List<Ticket> result =new ArrayList<>();
        for (Ticket t :tickets){
            if (t.getRequesterId()== requesterId){
                result.add(t);
            }
        }
        return result;
    }


}
