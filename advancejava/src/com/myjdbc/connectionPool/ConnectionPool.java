package com.myjdbc.connectionPool;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Vector;

class ConnectionPool {

    private String driver, url, user, password;

    Vector<Connection> v = new Vector<>();

    public ConnectionPool(String driver, String url, String user, String password) {
        this.driver = driver;
        this.url = url;
        this.user = user;
        this.password = password;
    }

    void conInitialization() {
        System.out.println("Creating connection objects");

        System.out.println("Size Before : " + v.size());

        while (v.size() < 5) {
            try {

                Class.forName(driver);
                Connection con = DriverManager.getConnection(url, user, password);
                v.add(con);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("Size After : " + v.size());

        System.out.println("Printing all the objects : \n");
        for (Object obj : v) {
            System.out.println(obj);
        }
        System.out.println();
    }

    Connection conAccuisation() {
        if (v.isEmpty()) {
            throw new RuntimeException("Connection Pool is empty");
        }
        System.out.println("ACQUIRE : Getting the connectoin object");
        return v.remove(1);
    }

    void conReturn(Connection con) {
        if (con == null) {
            throw new RuntimeException("Connection object is null");
        }

        System.out.println("RETURN : Adding back to the pool" + con);
        v.add(con);
    }

}
