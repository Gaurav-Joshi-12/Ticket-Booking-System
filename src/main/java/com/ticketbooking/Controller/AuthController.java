package com.ticketbooking.Controller;

import com.ticketbooking.Models.User;

/**
 * Handles authentication and role resolution.
 * UI talks ONLY to this controller.
 */
public class AuthController {

    /**
     * Dummy login method.
     * Later this will validate from DB.
     */
    public User login() {

        // ===== TEMP / SIMULATION LOGIN =====
        // Change role here to test ADMIN / USER

        User user = new User();
        user.setUserId(1);
        user.setUserName("Admin");
        user.setRole("ADMIN");   // change to "USER" to test user flow
        user.setActiveYn(1);

        return user;
    }

    /**
     * Future-ready method (real login)
     * This is how it SHOULD look architecturally.
     */
    public User login(String username, String password) {

        // TODO:
        // 1. Validate username & password
        // 2. Fetch user from DB
        // 3. Check activeYn
        // 4. Return User object

        return null;
    }
}
