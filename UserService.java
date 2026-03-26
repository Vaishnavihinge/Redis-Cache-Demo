package com.rediscachedemo.service;

import com.rediscachedemo.model.User;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Cacheable(value="users", key="#id")
    public User getUserById(Long id){
        System.out.println("Fetching User from DB");
        return new User(id, "User" + id, "user" + id + "@example.com");
    }

    @CachePut(value = "users", key = "#users.id")
    public Long updateUser(User user){
        System.out.println("Updating User in DB");
        return user.getId();
    }

    @CacheEvict(value="users", key = "#id")
    public void deleteUser(Long id) {
        System.out.println("Deleting user from DB" +id);
    }

    public User createUser(User user) {
        return user.createUser(user);
    }

}
