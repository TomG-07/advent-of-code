import day5.Day5;

import java.math.BigInteger;
import java.util.Set;

public class Main {

    static void main() {
        Set<BigInteger> result = Day5.calculateNumbers();
        BigInteger sum = new BigInteger("0");
        for (BigInteger integer : result){
            sum = sum.add(integer);
        }
        System.out.println(sum);
    }
}
