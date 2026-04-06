package com.example.UserService.advancethread;

import java.util.List;

public class ReverseString {
    public static void main(String[] args) {
        //String s = "Capgemini";
      String  s = "keerthana";
        char[] ch = s.toCharArray();
        for (int i = s.length()-1; i >= 0; i--) {
            System.out.print(ch[i]);
        }
    }

    List<Integer> list = List.of(1,2,3,2,4,5,1);


}