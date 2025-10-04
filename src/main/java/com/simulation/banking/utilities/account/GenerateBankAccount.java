package com.simulation.banking.utilities.account;

import java.util.Random;

import com.simulation.banking.consts.AppConsts;

public class GenerateBankAccount {

    public String createBankNumber(){
        return generateBankNumber();
    }

    private String generateBankNumber(){
        String IIN = generateIssuerIdentificationNumber();
        String number = generateNumberAccount();

        String accountNumber = IIN + number;
        String accountNumberWithChecksum = accountNumber + calculateLuhnChecksum(accountNumber);

        return accountNumberWithChecksum;
    }

    private String generateIssuerIdentificationNumber(){
        String[] IINs = AppConsts.IIN.split(",");

        Integer randNumber = (int) Math.random() * IINs.length;
        return IINs[randNumber];
    }

    private String generateNumberAccount(){
        Random random = new Random();
        StringBuilder result = new StringBuilder(9);

        for (int i = 0; i < 9; i++) {
            result.append(random.nextInt(10));
        }

        return result.toString();
    }

    // Method to calculate the Luhn checksum digit
    private static char calculateLuhnChecksum(String cardNumber) {
        int totalSum = 0;
        boolean doubleDigit = false;

        // Traverse the card number from right to left
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            char currentChar = cardNumber.charAt(i);
            int digit = Character.getNumericValue(currentChar);

            // Double every second digit starting from the right
            if (doubleDigit) {
                digit *= 2;

                // If doubling results in a number greater than 9, subtract 9 from it
                if (digit > 9) digit -= 9;
                
            }

            // Add the digit to the total sum
            totalSum += digit;

            // Flip the doubleDigit flag
            doubleDigit = !doubleDigit;
        }

        // The checksum digit is the number that makes the total sum divisible by 10
        int checksum = (10 - (totalSum % 10)) % 10;
        return (char) (checksum + '0');
    }
}
