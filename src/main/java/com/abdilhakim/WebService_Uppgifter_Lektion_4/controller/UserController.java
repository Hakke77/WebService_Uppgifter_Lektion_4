package com.abdilhakim.WebService_Uppgifter_Lektion_4.controller;

import com.abdilhakim.WebService_Uppgifter_Lektion_4.model.CustomUser;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Iterator;

@RestController
@RequestMapping(value = "/v1/user")
public class UserController {

    @GetMapping("/users")
    public ArrayList<CustomUser> getAllUsers() {
        return users;
    }

    private final ArrayList<CustomUser> users = new ArrayList<>();

    {
        users.add(new CustomUser(1, "Hakim", "777", true));
        users.add(new CustomUser(2, "Winner", "888", true));
        users.add(new CustomUser(3, "Benny", "999", false));
    }

    @GetMapping("/newUser/{username}")
    public CustomUser getNewUser(@PathVariable String username) {
        return new CustomUser(123, username, "123", true);
    }

    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable int id) {
        Iterator<CustomUser> iterator = users.iterator();
        while (iterator.hasNext()) {
            CustomUser user = iterator.next();
            if (user.id() == id) {
                iterator.remove();
                return "User with id " + id + " has been deleted.";
            }
        }
        return "User with id " + id + " not found.";
    }
}