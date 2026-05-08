package com.example.jpademo.Controller;

import com.example.jpademo.Service.UserService;
import com.example.jpademo.Model.UserClassSpringBoot;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserClassSpringBoot createUser(@RequestBody  UserClassSpringBoot user){
        return userService.createUser(user);
    }

    @GetMapping
    public List<UserClassSpringBoot> getUsers(){
        return userService.getAllUser();
    }


}
