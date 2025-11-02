package com.bank.repository;
import com.bank.entity.Transaction;
import com.bank.entity.Users;

import java.nio.DoubleBuffer;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class UserRepository {

    private static final Set<Users> Users = new HashSet<>();
    private static List <Transaction> transactions = new ArrayList<>();

    Map<String,Boolean> checkBookRequest = new HashMap<>();

    static {
        Users user1 = new Users("kushal", "saini", "123456", "admin", 0.0);
        Users user2 = new Users("abhi", "sharma", "1234567", "customer", 1000.0);
        Users user3 = new Users("alllll", "yadav", "12345678", "customer", 2000.0);

        Users.add(user1);
        Users.add((user2));
        Users.add((user3));
    }

    public void approvedCheckBookRequest(String userId){
           checkBookRequest.containsKey(userId);
           checkBookRequest.put(userId,true);
    }
    public List<String> getUseridForCheckBookRequest(){
      List<String>userIds =new ArrayList<>();
      for(Map.Entry<String,Boolean> entry: checkBookRequest.entrySet() ){
          if(!entry.getValue()){
              userIds.add(entry.getKey());
          }
      }
      return userIds;
    }
    public Map<String,Boolean> getAllCheckBookRequest(){
       return checkBookRequest;
    }
    public void raisedCheckBookRequest(String userId){
    checkBookRequest.put(userId,false);
    }

    public boolean fundTransfer(String userId, String payeeId, Double amount){
        boolean isdebit = debit(userId,amount,payeeId);
        boolean iscredit = credit(payeeId,amount,userId);
        return isdebit && iscredit;
    }


    private boolean debit(String UserId,  Double amount,String payeeId){
        Users users = getUser(UserId);
        Double accountBalance = users.getAccountBalnce();

        Users.remove(users);
        double finalBalance = accountBalance -amount;
        users.setAccountBalnce(finalBalance);

        Transaction transaction = new Transaction(LocalDate.now(),payeeId,amount,"Debit",accountBalance,finalBalance,UserId);
        System.out.println(transaction);
        transactions.add(transaction);

        return Users.add(users);
    }



    private boolean credit(String payeeId,  Double amount,String userId){
        Users users = getUser(payeeId);
        Double accountBalance = users.getAccountBalnce();

        Users.remove(users);
        double finalBalance = accountBalance +amount;
        users.setAccountBalnce(finalBalance);

        Transaction transaction = new Transaction(LocalDate.now(),userId,amount,"credit",accountBalance,finalBalance,payeeId);
        System.out.println(transaction);
        transactions.add(transaction);
        return Users.add(users);
    }


    public void printTransaction(String userId){
        List<Transaction>filteredTransaction = transactions.stream().filter(transaction -> transaction.getTransactionPerformedBy().equals(userId)).collect(Collectors.toList());
        System.out.println("date  \t userId \t amount \t Type \t accountbalance \t finalbalance ");
        System.out.println("----------------------------------------------------------------------");
        for(Transaction t: filteredTransaction){
            System.out.println(t.getTransactionDate() +"\t"+ t.getTransactionUserId()+"\t"+ t.getTransactionAmount()+"\t"+t.getTransactionType()+"\t"+t.getInitialBalance()+"\t"+t.getFinalBalance());
        }
        System.out.println("------------------------------------------------------------------------");
    }

    public Users getUser(String userId){
        List<Users> result = Users.stream().filter(users -> users.getUsername().equals(userId)).collect(Collectors.toList());
        if (!result.isEmpty()){
            return result.get(0);
        }
        return null;
    }


    public Double checkBalance(String userId) {
        List<Users> result = Users.stream().filter(users -> users.getUsername().equals(userId)).collect(Collectors.toList());
      if (!result.isEmpty()){
          return result.get(0).getAccountBalnce();
      }else {
          return null;
      }
    }
          public void printUser(){
              System.out.println(Users);
          }

          public Users login (String username, String password){
              List<Users> finalList = Users.stream()
                      .filter(users -> users.getUsername().equals(username)&&users.getPassword().equals(password))
                      .collect(Collectors.toList());

              if(!finalList.isEmpty()){
                  return finalList.get(0);
              }else {
                  return null;
              }
          }
                public boolean addNewCustomer(String username, String password, String contactNum){
                Users users = new Users(username,password,contactNum,"customer",500.0);
                return Users.add(users);
                }
    }

