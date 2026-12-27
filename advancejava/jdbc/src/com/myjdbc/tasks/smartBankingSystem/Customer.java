package com.myjdbc.tasks.smartBankingSystem;

class Customer {

    private String id;
    private String name;
    private String acno;
    private String mobileno;
    private String email;
    private boolean isLoggedIn;

    public Customer(String id, String name, String acno, String mobileno, String email, boolean isLoggedIn) {
        this.id = id;
        this.name = name;
        this.acno = acno;
        this.mobileno = mobileno;
        this.email = email;
        this.isLoggedIn = isLoggedIn;
    }


    void display() {
        System.out.println("\n======================================");
        System.out.println("Customer Id : " + id);
        System.out.println("Name : " + name);
        System.out.println("Account No : " + acno);
        System.out.println("Session : " + (isLoggedIn ? "Active" : ""));
        System.out.println("======================================\n");
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAcno() {
        return acno;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileno() {
        return mobileno;
    }
}
