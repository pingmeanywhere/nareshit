package com.myjdbc.connectionPool;

import java.sql.Connection;

public class IntroductionToConnectionPool {

    static String driver = "oracle.jdbc.OracleDriver";
    static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static String user = "aquib";
    static String password = "aquib123";

    void method1() {

        System.out.println("Using all connection pool objects");
        try {

            ConnectionPool cp = new ConnectionPool(driver, url, user, password);
            cp.conInitialization();

            System.out.println("All the connection initialized in method 1");

            Connection con1 = cp.conAccuisation();
            System.out.println("Conection is used by user 1 : " + con1);

            Connection con2 = cp.conAccuisation();
            System.out.println("Conection is used by user 2 : " + con2);

            Connection con3 = cp.conAccuisation();
            System.out.println("Conection is used by user 3 : " + con3);

            System.out.println();
            cp.conReturn(con1);
            cp.conReturn(con2);
            cp.conReturn(con3);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {

        IntroductionToConnectionPool itcp = new IntroductionToConnectionPool();
        itcp.method1();
    }
}
