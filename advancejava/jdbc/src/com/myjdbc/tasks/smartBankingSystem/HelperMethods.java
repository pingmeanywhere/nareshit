package com.myjdbc.tasks.smartBankingSystem;

import java.util.InputMismatchException;

class HelperMethods {

    static void validateRegisterInput(String fullname, String mobileno, String email, String aadhaar,
                                      String panno)
            throws InputMismatchException {
        if (fullname == null || !fullname.matches("^[a-zA-Z ]{1,24}$")) {
            throw new InputMismatchException
                    ("Enter a valid full name [only english letters and length between 6 - 24]");
        }

        if (mobileno.length() != 10 || !mobileno.matches("^\\d{10}$")) {
            throw new InputMismatchException("Invalid mobile number");
        }

        if (email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new InputMismatchException("Invalid email id");
        }

        if (aadhaar.length() != 12 || !aadhaar.matches("^\\d{12}$")) {
            throw new InputMismatchException("Invalid Aadhaar Number : 12 digit enter");
        }

        if (panno == null || !panno.matches("^[A-Z0-9]{10}$")) {
            throw new InputMismatchException
                    ("Enter a valid pan number [capital english letters and numbers only]");
        }

    }
}
