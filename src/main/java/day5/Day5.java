package day5;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5 {

    public static Set<BigInteger> calculateNumbers() {
        List<String> operations = readFileInput();
        Set<BigInteger> result = new HashSet<>();
        BigInteger initialNum = BigInteger.ZERO;
        int n = operations.size();


        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    BigInteger tempnum = initialNum;
                    tempnum = doOperation(tempnum, operations.get(i));
                    tempnum = doOperation(tempnum, operations.get(k));
                    tempnum = doOperation(tempnum, operations.get(j));
                    result.add(tempnum);
                }
            }
        }
        return result;
    }

    public static BigInteger doOperation(BigInteger currentNumber, String operation) {

        if (operation.indexOf("*") != -1) {
            return currentNumber.multiply(BigInteger.valueOf(operation.charAt(2)));

        } else if (operation.indexOf("/") != -1) {
            return currentNumber.divide(BigInteger.valueOf(operation.charAt(2)));

        } else if (operation.indexOf("->") != -1) {
            String currentNumString = currentNumber.toString();
            currentNumString = currentNumString.replaceAll(String.valueOf(operation.charAt(1)), String.valueOf(operation.charAt(4)));
            return new BigInteger(currentNumString);

        } else if (operation.indexOf("oct") != -1) {
            String octalString = currentNumber.toString(8);
            return new BigInteger(octalString);

        } else if (operation.indexOf("bksp") != -1) {
            String bkspString = currentNumber.toString(2);
            if (bkspString.length() == 1) {
                return BigInteger.ZERO;
            }
            return new BigInteger(bkspString.substring(0, bkspString.length() - 1), 2);

        } else {
            String currentNumString = currentNumber.toString();
            currentNumString = currentNumString + operation.charAt(1);
            return new BigInteger(currentNumString);
        }
    }

    private static List<String> readFileInput() {
        String input;
        try {
            input = Files.readString(Path.of("src/main/resources/Day5Input.txt")).trim();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        List<String> operations = input.isEmpty()
                ? List.of()
                : List.of(input.split("\\s+"));
        return operations;
    }
}
