package com.wamisho.SpringTutorial.service;

import com.wamisho.SpringTutorial.entity.MyUsers;
import jakarta.validation.Valid;

import java.util.List;


public interface UserService {
    public MyUsers saveNewUser(MyUsers users);

    String deleteUserAccount(Long id);

    MyUsers updateUser(Long id, @Valid MyUsers user);

    List<MyUsers> getAllUsers();

    Object getUsersWithCountry(String country);
}
