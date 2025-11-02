package com.bank.entity;

import java.util.Objects;

public class Users {

       private String username;
       private String password;

       public Users(String username, String password, String contactNUm, String role, Double accountBalnce) {
              this.username = username;
              this.password = password;
              this.contactNUm = contactNUm;
              this.role = role;
              this.accountBalnce = accountBalnce;
       }

       @Override
       public boolean equals(Object o) {
              if (this == o) return true;
              if (o == null || getClass() != o.getClass()) return false;

              Users users = (Users) o;

              if (!Objects.equals(username, users.username)) return false;
              if (!Objects.equals(password, users.password)) return false;
           return Objects.equals(contactNUm, users.contactNUm);
       }

       @Override
       public int hashCode() {
              int result = username != null ? username.hashCode() : 0;
              result = 31 * result + (password != null ? password.hashCode() : 0);
              result = 31 * result + (contactNUm != null ? contactNUm.hashCode() : 0);
              return result;
       }

       private String contactNUm;
       private String role;
       private Double accountBalnce;
       public String getUsername() {
              return username;
       }

       public void setUsername(String username) {
              this.username = username;
       }

       public String getPassword(){
              return password;
       }

       public void setPassword(String password){
              this.password= password;
       }

       public String getContactNUm() {
              return contactNUm;
       }

       public void setContactNUm(String contactNUm) {
              this.contactNUm = contactNUm;
       }

       public String getRole() {
              return role;
       }

       public void setRole(String role) {
              this.role = role;
       }

       public Double getAccountBalnce() {
              return accountBalnce;
       }

       public void setAccountBalnce(Double accountBalnce) {
              this.accountBalnce = accountBalnce;
       }
       @Override
       public String toString() {
              return "Users{" +
                      "username='" + username + '\'' +
                      ", password='" + password + '\'' +
                      ", contactNUm='" + contactNUm + '\'' +
                      ", role='" + role + '\'' +
                      ", accountBalnce=" + accountBalnce +
                      '}';
       }
}
