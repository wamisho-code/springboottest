package com.wamisho.SpringTutorial.controller;

import com.wamisho.SpringTutorial.entity.MyUsers;

import com.wamisho.SpringTutorial.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/save-user")
    public ResponseEntity<?> registerUser(@Valid @RequestBody MyUsers user){
       return ResponseEntity.ok(userService.saveNewUser(user));
    }
    @DeleteMapping("/delete-user/{user_id}")
    public String deleteUser(@PathVariable("user_id") Long id){
        return  userService.deleteUserAccount(id);
    }
    @PutMapping("/update-user/{user_id}")
    public ResponseEntity<?> update(@PathVariable("user_id") Long id, @Valid @RequestBody MyUsers user){
//       MyUsers user1 = userService.updateUser(id,user);
         return ResponseEntity.ok( userService.updateUser(id,user));
    }
    @GetMapping("/get-all-users")
    public ResponseEntity<Map<String, Object>> getUsers(){
        Map<String,Object> data = new  HashMap<>();
       try{
           List<MyUsers> users = userService.getAllUsers();

           data.put("message","Data fetched Successfully");
           data.put("data",users);
           data.put("counts",users.size());
           return ResponseEntity.ok(data);
       }catch (Exception exception){

           data.put("message","Data not fetched Successfully");
           data.put("error",exception.getMessage());

           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(data);
       }
    }
    @GetMapping("/get-users-by-country/{country}")
    public ResponseEntity<?> getUserByCountry(@PathVariable("country") String country){
        try{
           return ResponseEntity.ok(userService.getUsersWithCountry(country));
        }catch (Exception exception){
           return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong!");
        }

    }

}
