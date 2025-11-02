package com.bank.main;

import com.bank.entity.Users;
import com.bank.service.UserService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
     static  Main main = new Main();
    static UserService userService = new UserService();

    public static void main(String[] args) {





        while (true) {
            System.out.println("Enter your Username: ");
            String username = scanner.next();

            System.out.println("Enter your password");
            String password = scanner.next();

            System.out.println("Username : " + username + "Password :" + password);


            Users users = userService.login(username, password);
            if (users != null && users.getRole().equals("admin")) {
                main.initAdmin();
            } else if (users != null && users.getRole().equals("customer")) {
                System.out.println("You are a customer");
                main.initCustomer(users);
            } else {
                System.out.println("login failed");
            }
        }

    }

    private void initAdmin() {
        boolean flag = true;
        String userId = "";
        while (flag) {
            System.out.println("Press 1. to logout");
            System.out.println("press 2. to create a new customer");
            System.out.println("press 3 to check users transactions");
            System.out.println("press 4 to check the users balance");
            System.out.println("press 5 to approved the checkBookRequest");
            int selectOption = scanner.nextInt();
            switch (selectOption){
                case 1:
                    flag = false;
                    System.out.println("you have sucessfully logout");
                    break;
                case 2:
                    main.addNewCustomer();
                    break;
                case 3:
                    System.out.println("Enter the user Id");
                     userId = scanner.next();
                    main.printTransaction(userId);
                case 4:
                    System.out.println("Enter the user Id");
                     userId = scanner.next();
                    Double accounbalance = main.checkBalance(userId);
                    System.out.println("the account balance is " + accounbalance);
                    break;
                case 5:
                    List<String> userIds = getUseridForCheckBookRequest();
                    System.out.println("Please select user id from below");
                    System.out.println(userIds);

                    userId = scanner.next();

                    approvedCheckBookRequest(userId);
                    System.out.println("checkBooksrequest are qpproved");
                    break;
                default:
                    System.out.println("wrong choice");
            }
        }
    }

       private void addNewCustomer(){
           System.out.println("Enter a username");
           String username = scanner.next();

           System.out.println("Enter a password");
           String password = scanner.next();
           System.out.println("Enter a contact Num");
           String contactNum = scanner.next();

           boolean result = userService.addNewCustomer(username,password,contactNum);
           if (result){
               System.out.println("customer account is created");
           }else {
               System.out.println("failed to create customer account");
           }
       }
    private void initCustomer(Users users){
      boolean flag = true;
      while (flag){
          System.out.println("press 1 to logged out");
          System.out.println("press 2 check your balance");
          System.out.println("3. fund transfer ");
          System.out.println("4 press to see all transaction");
          System.out.println("5 press to raise a chequebookrequest");
          int selectOption = scanner.nextInt();
          switch (selectOption){
              case 1:
                  flag = false;
                  System.out.println("you have successfully logout");
                  break;
              case 2:
                Double balance =  main.checkBalance(users.getUsername());
                if (balance != null){
                    System.out.println("The account balance is " + balance);
                }else {
                    System.out.println("failed to fetch the balance");
                }
                break;
              case 3:
                  main.fundTransfer(users);
                  break;
              case 4:
                  main.printTransaction(users.getUsername());
                  break;
              case 5:
                  String userId = users.getUsername();
                  Map<String,Boolean> map = getAllCheckBookRequest();

                  if (map.containsKey(userId) && map.get(userId)){
                      System.out.println("you already raised a checkBookRequest and it is approved");
                  }else if (map.containsKey(userId)&& !map.get(userId)){
                      System.out.println("you already raised a CheckBookRequest and it is pending for approval");
                  }else {
                      raisedCheckBookRequest(userId);
                      System.out.println("CheckBoolRequest approved");
                  }

                  break;
              default:
                  System.out.println("wrong choice");
          }
      }
    }


    private void approvedCheckBookRequest(String userId){
      userService.approvedCheckBookRequest(userId);
    }


    private List<String> getUseridForCheckBookRequest(){
     return userService.getUseridForCheckBookRequest();
    }
private Map<String,Boolean> getAllCheckBookRequest(){
 return userService.getAllCheckBookRequest();
}
    private void raisedCheckBookRequest(String userId){
      userService.raisedCheckBookRequest(userId);
    }
    private void printTransaction(String userId){
userService.printTransaction(userId);
    }
    private void fundTransfer(Users usersDetail){
        System.out.println("Enter the payee user Id");
        String payeeId = scanner.next();

        Users users = getUser(payeeId);
        if (users!=null){
            System.out.println("Enter amount to be transfer ");
            Double amount = scanner.nextDouble();
             Double userAcBalance = checkBalance(usersDetail.getUsername());
             if (userAcBalance>= amount){
                  userService.fundTransfer(usersDetail.getUsername(),payeeId,amount);
             }else {
                 System.out.println("INsufficient balance" + userAcBalance);
             }
        }else {
            System.out.println("username is invalid");
        }
    }


    private  Users getUser(String userId){
     return userService.getUser(userId);
    }

      private Double checkBalance(String userId){
        return userService.checkBalance(userId);
      }
}
