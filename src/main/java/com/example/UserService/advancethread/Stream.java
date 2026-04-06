package com.example.UserService.advancethread;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Stream {

    public static void main(String[] args) {
        List<Integer> reverse = Arrays.asList(89, 76, 89, 78);
        List<Integer> revvalue = reverse.stream().distinct().toList();
        System.out.println(" revvalue222 " + revvalue);
        //List<Integer>secMax = Arrays.asList(89, 90, 89, 78);
      //long secMaxvalue=secMax.stream().sorted().

    }

}
