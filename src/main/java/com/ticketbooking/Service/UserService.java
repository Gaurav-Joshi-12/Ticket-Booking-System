package com.ticketbooking.Service;

import com.ticketbooking.Models.User;
import com.ticketbooking.Repository.UserRepository;
import com.ticketbooking.Util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

public class UserService {
    private final UserRepository userRepository = new UserRepository();

    public User authenticate(String userName, String password) {
        User user = userRepository.login(userName, password);
        if (user == null) {
            throw new RuntimeException("Invalid username or password");
        }
        if (user.getActiveYn() != 1) {
            throw new RuntimeException("User is inactive");
        }
        return user;
    }

    public boolean isAdmin(User user){
        String role = user.getRole();
        return "ADMIN".equalsIgnoreCase(role);
    }

    public boolean isUserActive(User user){
        int activeYn = user.getActiveYn();
        return activeYn == 1;
    }
    
    public User getUserById(int userId){
        User user = userRepository.findUserById(userId);
        if(user == null)    throw  new RuntimeException("User not found with id: "+userId);
        return user;
    }

    public List<User> getAllUsers(){

         return userRepository.getAllUsers();
    }


//    public boolean loggedOut(User,user)

}
