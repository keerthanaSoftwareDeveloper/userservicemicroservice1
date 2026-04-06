package com.example.UserService.advancethread;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.IntUnaryOperator;

public class StrwamPre {
    public static void main(String[] args) {
        // print above 10 (1,24,53,2,34,56,45,78,21,2434,54545,0,9)
        List<Integer> numberabove= Arrays.asList(1,24,53,2,34,56,45,78,21,2434,54545,0,9);
         //numberabove.stream().filter(i ->i>=10).sorted(Comparator.reverseOrder()).forEach(System.out::println
        // );
        List<Integer>countvalue = Arrays.asList(1,24,53,2,34,56,45,78,21,2434,54545,0,9);
        //countvalue.stream().filter(i->i%2==0).sorted(Comparator.reverseOrder()).forEach(System.out::println);
        countvalue.stream().filter(i->i>=10).
                forEach(System.out::println);

    }

//List<String>letters=Arrays.asList("anu","kavi","abi")

}
