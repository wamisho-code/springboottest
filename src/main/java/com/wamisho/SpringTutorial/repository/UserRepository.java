package com.wamisho.SpringTutorial.repository;

import com.wamisho.SpringTutorial.entity.MyUsers;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<MyUsers,Long> {
    public List<MyUsers> findByCountry(String country);

}
