package org.docker.basics.controller;

import org.docker.basics.model.UserModel;
import org.docker.basics.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {


    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping
    public List<UserModel> getUsers(){
        return  userService.getUsers();
    }

    @PostMapping
    public UserModel addUser(@RequestBody UserModel user){
        return userService.addUser(user);
    }

}
