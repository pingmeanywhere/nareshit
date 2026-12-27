package com.myjdbc.tasks.smartBankingSystem;

class Admin {

    String username;
    boolean isLoggedIn;


    public Admin(String username, boolean isLoggedIn) {
        this.username = username;
        this.isLoggedIn = isLoggedIn;
    }


    public String getUsername() {
        return username;
    }


    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    void display() {
        System.out.println("\n============ ADMIN ==================");
        System.out.println("username : " + username);
        System.out.println("Session : " + (isLoggedIn ? "Active" : ""));
        System.out.println("======================================\n");
    }
}
