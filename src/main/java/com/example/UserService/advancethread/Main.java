package com.example.UserService.advancethread;// Use this editor to write, compile and run your Java code online
import java.util.*;
import java.util.stream.*;
class Main {
    public static void main(String[] args) {
     List<String> list = Arrays.asList("Naveen", "sanja", "suthan", "abi");
     
     StringJoiner s = new StringJoiner("-");
     
     String collect = list.stream().filter(e -> e.length() % 3 == 0 || e.length() % 4 ==0).collect(Collectors.joining(",","[","]"));
     
     for(int i=0; i< list.size(); i++){
         s.add(list.get(i));
     }
     
     System.out.println(collect);
    }
}