package com.wamisho.SpringTutorial.service;

import com.wamisho.SpringTutorial.entity.MyUsers;

import com.wamisho.SpringTutorial.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserSerivceImpl implements UserService{
    @Autowired
    private UserRepository userRepository;
    public MyUsers  saveNewUser(MyUsers users){
        return  userRepository.save(users);
    }

    @Override
    public String deleteUserAccount(Long id) {
        MyUsers user = userRepository.findById(id).orElseThrow(()-> new RuntimeException(
                "There is no user with id: "+id
        ));
       userRepository.delete(user);
       return  "User deleted successfully";
    }

    @Override
    public MyUsers updateUser(Long id, MyUsers user) {
        MyUsers user1 = userRepository.findById(id).orElseThrow(()-> new RuntimeException("" +
                "No user with this id"));
        user1.setName(user.getName());
        user1.setAge(user.getAge());
        user1.setCountry(user.getCountry());
        user1.setEmail(user.getEmail());
        return  userRepository.save(user1);
    }

    @Override
    public List<MyUsers> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Object getUsersWithCountry(String country) {
        return userRepository.findByCountry(country);
    }

}
