//package com.tnsif.userservice;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/users")
//@CrossOrigin("*")
//public class UserController {
//
//    @Autowired
//    private UserService userService;
//
//    @PostMapping("/register")
//    public User registerUser(@RequestBody User user) {
//        return userService.addUser(user);
//    }
//
//    @PostMapping("/login")
//    public User loginUser(@RequestBody User user) {
//        return userService.loginUser(user);
//    }
//
//    @PostMapping("/logout")
//    public String logout() {
//        userService.logout();
//        return "User logged out successfully";
//    }
//
//    @PutMapping("/update")
//    public User updateUser(@RequestBody User user) {
//        return userService.updateUser(user);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteUser(@PathVariable Long id) {
//        boolean deleted = userService.deleteUser(id);
//        return deleted ? "User deleted successfully" : "User not found";
//    }
//
//    @GetMapping
//    public List<User> getAllUsers() {
//        return userService.getAllUsers();
//    }
//}

package com.tnsif.userservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tnsif.userservice.User;
import com.tnsif.userservice.UserService;

@RestController
@RequestMapping("/users")  // Base URL for user module
public class UserController {

    @Autowired
    private UserService userService;

    // 🟢 Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.listAll();
    }

    // 🔵 Get user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable long id) {
        return userService.get(id);
    }

    // 🟠 Add new user
    @PostMapping
    public String addUser(@RequestBody User user) {
        userService.save(user);
        return "✅ User added successfully!";
    }

    // 🟣 Update existing user
    @PutMapping("/{id}")
    public String updateUser(@PathVariable long id, @RequestBody User user) {
        User existingUser = userService.get(id);
        if (existingUser != null) {
            user.setId(id); // keep same ID
            userService.update(user);
            return "🔄 User updated successfully!";
        } else {
            return "❌ User not found!";
        }
    }

    // 🔴 Delete user by ID
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable long id) {
        userService.delete(id);
        return "🗑️ User deleted successfully!";
    }
}
