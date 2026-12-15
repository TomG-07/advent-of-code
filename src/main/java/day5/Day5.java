package day5;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day5 {

    public static List<BigInteger> calculateNumbers() {
        List<String> operations = readFileInput();
        List<BigInteger> result = new ArrayList<>();
        BigInteger currentNum = BigInteger.ZERO;


        for (int j = 0; j < operations.size(); j++) {
            for (int k = j + 1; k < operations.size(); k++) {
                for (int l = k + 1; l < operations.size(); l++) {
                    currentNum = doOperation(currentNum, operations.get(j));
                    currentNum = doOperation(currentNum, operations.get(k));
                    currentNum = doOperation(currentNum, operations.get(l));
                    result.add(currentNum);
                }
            }
        }
        return result;
    }

    public static BigInteger doOperation(BigInteger curentNumber, String operation) {

        if (operation.indexOf("*") != -1) {
            return curentNumber.multiply(BigInteger.valueOf(operation.charAt(2)));

        } else if (operation.indexOf("/") != -1) {
            return curentNumber.divide(BigInteger.valueOf(operation.charAt(2)));

        } else if (operation.indexOf("->") != -1) {
            String currentNumString = curentNumber.toString();
            currentNumString = currentNumString.replaceAll(String.valueOf(operation.charAt(1)), String.valueOf(operation.charAt(4)));
            return new BigInteger(currentNumString);

        } else if (operation.indexOf("oct") != -1) {
            String octalString = curentNumber.toString(8);
            return new BigInteger(octalString);

        } else if (operation.indexOf("bksp") != -1) {
            String bkspString = curentNumber.toString(2);
            if (bkspString.length() == 1) {
                return BigInteger.ZERO;
            }
            return new BigInteger(bkspString.substring(0, bkspString.length() - 1), 2);

        } else {
            String currentNumString = curentNumber.toString();
            currentNumString = currentNumString + operation.charAt(1);
            return new BigInteger(currentNumString);
        }
    }

    private static List<String> readFileInput() {
        String input = null;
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
