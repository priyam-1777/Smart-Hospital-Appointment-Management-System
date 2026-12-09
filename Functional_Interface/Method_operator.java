package Functional_Interface;

import java.util.function.Function;

/**
 * Method_operator
 */
public class Method_operator {

    public static void main(String[] args) {


        Function<String,Integer> convert=Integer::parseInt;
        System.out.println(convert.apply("100"));

        
    }
}