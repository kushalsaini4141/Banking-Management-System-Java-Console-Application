package com.bank.service;

import com.bank.entity.Users;
import com.bank.repository.UserRepository;

import java.util.List;
import java.util.Map;

public class UserService {

    private UserRepository userRepository = new UserRepository();

    public void printUsers(){
        userRepository.printUser();
    }

    public Users login(String username, String password){
       return userRepository.login(username,password);
    }

    public boolean addNewCustomer(String username, String password,String contactNum){
        return userRepository.addNewCustomer(username,password,contactNum);
    }


    public Users getUser(String userId){
    return userRepository.getUser(userId);
    }


 public boolean fundTransfer(String userId, String payeeId, Double amount){
    return  userRepository.fundTransfer(userId,payeeId,amount);
 }
    public Double checkBalance(String userId){
        return userRepository.checkBalance(userId);
    }

    public void printTransaction(String userId){
       userRepository.printTransaction(userId);
    }
    public void raisedCheckBookRequest(String userId){
            userRepository.raisedCheckBookRequest(userId);
    }
    public Map<String,Boolean> getAllCheckBookRequest(){
     return userRepository.getAllCheckBookRequest();
    }

    public List<String> getUseridForCheckBookRequest(){
    return userRepository.getUseridForCheckBookRequest();
    }
    public void approvedCheckBookRequest(String userId){
     userRepository.approvedCheckBookRequest(userId);
    }
}

