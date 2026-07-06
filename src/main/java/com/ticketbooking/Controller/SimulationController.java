/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ticketbooking.Controller;

import com.ticketbooking.Models.User;
import com.ticketbooking.Service.BookingService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author gauravjoshi
 */

public class SimulationController{

    private final BookingService bookingService =  new BookingService();


    //we return string to depict user x-> booking successfull user y-> booking failed

   public List<String> simulateCurrentBooking(int eventId , int seatId , List<User> users){

       // this below is thread safe list because multiple threads will write ispr
       List<String> results = Collections.synchronizedList(new ArrayList<>());
       List<Thread> threads = new ArrayList<>();

       for(User user : users){
            Runnable task = ()->{
                try{
                    System.out.println("Inside simulate booking controller try");
                    bookingService.bookSeat(user,eventId,seatId);
                    results.add(
                            "User : "+user.getUserName()+" Booking success");
                } catch (Exception e) {
                    System.out.println("Inside simulate booking controller catch");
                    results.add(
                            "User : "+user.getUserName()+" Booking failed");
                }
            };

            // we wrap runnable inside a thread
           Thread thread = new Thread(task);
           threads.add(thread);
       }

       for( Thread t : threads){
           t.start();
       }

       // wait for all threads to finish then send reault to ui

//       Main thread:
//       - starts threads
//               - immediately returns result list

//       With join():
//
//       Main thread:
//       - starts all threads
//       - WAITS until each finishes
//               - only then returns results
       for(Thread t : threads){
           try{
               t.join();
           } catch (InterruptedException ignored) {

           }
       }

       return results;
   }


}
