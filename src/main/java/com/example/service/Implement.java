package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.model.*;

import java.util.List;

import com.example.repository.database;

@Service
public class Implement{
    @Autowired 
    private database db;

    public User adduser(User user){
     return db.save(user);
    }
    

    public List<User> getallusers(){
        return db.findAll();
    }

     public  boolean count(List<User> a){
        for(int i=0;i<a.size();i++){
            User user=a.get(i);
            if(user.getusername().equals("thiru@gmail.com") && user.getpassword().equals("thiru@2004")){
                return true;
            }
        }
        return false;
     }

}
