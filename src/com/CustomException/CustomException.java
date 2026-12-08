
package com.CustomException;

import java.util.Scanner;
import java.util.InputMismatchException;

    class InvalidpatientIdException extends Exception {
    InvalidpatientIdException(String message) {
        super(message);
    }
}

    class InvalidReasonException extends Exception {
    InvalidReasonException(String message) {
        super(message);
    }
}

    class InvalidAmountException extends Exception {
    InvalidAmountException(String message) {
        super(message);
    }
}

     public class CustomException {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter Patient ID:");
            String id = sc.next();

            if (!id.matches("[0-9]+")) {
                throw new InvalidpatientIdException(
                    "Patient ID must contain only numbers");
            } else {
                System.out.println(id);
            }

            System.out.println("Enter Reason for Sickness:");
            String reason = sc.next();
            
            if (!reason.matches("[a-zA-Z]+")) {
                throw new InvalidReasonException(
                    "Reason must contain only alphabets");
            }

            System.out.println("Enter Amount to Pay:");
            double amount = sc.nextDouble();

            
            if (amount <= 0) {
                throw new InvalidAmountException(
                    "Amount Must Be Greater Than Zero");
            }

            System.out.println("Patient ID: " + id);
            System.out.println("Reason: " + reason);
            System.out.println("Amount: " + amount);

        } catch (InvalidpatientIdException e) {
            System.out.println(e.getMessage());

        } catch (InvalidReasonException e) {
            System.out.println(e.getMessage());

        } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());

        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid amount.");

        } finally {
            sc.close();
        }
    }
}
