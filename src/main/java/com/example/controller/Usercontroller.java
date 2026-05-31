package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.service.Implement;
import com.example.model.*;
import java.util.*;

@RestController
public class Usercontroller {
    @Autowired
    private Implement implement;
    @PostMapping("/adduser")
    public String  adduser(@RequestBody User user){
             user.getusername();
             user.getpassword();
        implement.adduser(user);
        return "inserted sucessfully";
    }

    @GetMapping("/getallusers")
    public List<User> getallusers(){
        List<User> a=new ArrayList<>();
       a= implement.getallusers();
      boolean t= implement.count(a);
      if(t){
        System.out.println("login in sucefully");
      }else{
        System.out.println("false to login");
      }

       return a;
    }
}
