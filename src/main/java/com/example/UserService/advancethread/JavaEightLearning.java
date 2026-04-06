package com.example.UserService.advancethread;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.*;
import java.util.stream.Collectors;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class JavaEightLearning {

    private final ReentrantLock lock = new ReentrantLock();

    class User {
        String name;
        int age;
        double salary;

        public User(String name, int age, double salary) {
            this.name = name;
            this.age = age;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public double getSalary() {
            return salary;
        }

        public void setSalary(double salary) {
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "User{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", salary=" + salary +
                    '}';
        }
    }

    public static void main(String[] args) {


        List<String> arrayList = Arrays.asList("keerthana", "Deepak", "Dhiya");
        List<String> arrayList2 = arrayList.stream().filter(s -> !s.startsWith("D")).collect(Collectors.toList());
        System.out.println("Results :" + arrayList2);


        JavaEightLearning obj = new JavaEightLearning();
        obj.streamApi();
//        obj.newThread();
//        obj.newThread2();


    }



    private void newThread() {
        new Thread(() -> {
            try {
                lock.lock();
                for (int i = 0; i < 10; i++) {
                    System.out.println("thread =1 : " + i);
                }
            } finally {
                lock.unlock();
            }
        }).start();
    }


    private void newThread2() {
        Runnable runnable = () -> {
            try {
                lock.lock();
                for (int i = 0; i < 10; i++) {
                    System.out.println("thread =2 :" + i);
                }
            } finally {
                lock.unlock();
            }
        };
        new Thread(runnable).start();
    }

    private void streamApi() {
List<Integer> listMAx = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

       int max=listMAx.stream().max(Integer::compareTo).orElse(0);
        System.out.println("MAx value0 = " + max);
        int min=listMAx.stream().min(Integer::compareTo).get();
        System.out.println("min value= " + min);

        List<User> users = new LinkedList<>();
        users.add(new User("G", 2, 10000000001.0));
        users.add(new User("GG", 28, 30000000000.0));
        users.add(new User("GGG", 26, 20000000000.0));


        List<Object> userMinAgeUser = users.stream().filter(user -> user.getAge() > 18 && user.getName().toUpperCase().startsWith("D")).
                map(n -> "Name :" + n.getName() + " Age : " + n.getAge() + " : " + (n.getAge() > 18 ? "adults" : "child")).collect(Collectors.toList());
        System.out.println("Results :" + userMinAgeUser);


        long count = users.stream().filter(user -> user.getAge() > 18).count();
        System.out.println("Adult count :" + count);

//        Create a list of strings like "Name - Age - adult/child" for all users.
        List<User> users2 = new ArrayList<>();
        users2.add(new User("", 16, 20000000000.0));
        users2.add(new User("deepak", 12, 30000000000.0));
        users2.add(new User("keerthana", 26, 20000000000.0));
        users2.add(new User("deepak", 26, 20000000000.0));
        users2.add(new User("keerthana", 56, 20000000000.0));
        List<String> res = users2.stream().map(s -> "Name :" + s.getName() + "-" + "Age" + s.getAge() + "-" + (s.getAge() > 18 ? "Adult" : "child")).collect(Collectors.toList());
        System.out.println("Create List :" + res);


//        Sort the users by age in ascending order and print their details.

        List<User> sortedOrder = users2.stream().sorted(Comparator.comparing(User::getAge)).collect(Collectors.toList());


        // partitionBy
        Map<Boolean, List<User>> partition = users2.stream().collect(Collectors.partitioningBy(user -> user.getAge() > 18));
        System.out.println("partition = " + partition);


        Map<String, List<User>> par = users2.stream().collect(Collectors.groupingBy(user -> user.getAge() < 5 ?
                "baby" : user.getAge() < 18 && user.getAge() > 5 ? "child" : user.getAge() < 18 && user.getAge() < 30 ? "adults" : user.getAge() < 50 ? "old" : "Very Old"));
        System.out.println("groupingBy = " + par);

//        ❓ Problem
//
//        Given a list of integers,
//                filter even numbers, multiply by 2, and collect into a list.

        List<Integer> numbers = List.of(10, 10, 110);
        List<Integer> newNum = numbers.stream().filter(n -> n % 2 == 0).map(n -> n * 2).toList();
        System.out.println("filter even numbers, multiply by 2, and collect into a list = " + newNum);

//        Find the second highest number from a list.
        int secondLarge = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println("Second highest number from a list = " + secondLarge);
//        
//        ✅ QUESTION 3 – Count Word Frequency
//        ❓ Problem
//         Count frequency of words.

        List<String> words = List.of("java", "spring", "java", "boot");
        Map<String, Long> frequency = words.stream()
                .collect(Collectors.groupingBy(
                        w -> w, Collectors.counting()));
        System.out.println("frequency = " + frequency);

//✅ QUESTION 4 – Null Handling Using Optional
//❓ Problem
//
//        Avoid NullPointerException while fetching username.

     String username=users.stream().map(User::getName).filter(name -> name.startsWith("D")).findAny().orElse("GUEST");
        System.out.println("username = " + username);
// merge two list

        List<Integer> lis1=List.of(1,12,3,4,5);
        List<Integer> lis2=List.of(2,5,6,7,8);

          List<Integer> lis3=List.of(1,2,3,4,5);

          List<Integer> mergeList=Stream.concat(lis1.stream(),lis2.stream()).toList();
          List<Integer> merge=Stream.concat(mergeList.stream(),lis3.stream()).distinct().toList();
        System.out.println("merge = " + merge);

        List<Integer> addall= Stream.of(lis1,lis3,lis2).flatMap(List::stream).distinct().sorted(Comparator.naturalOrder()).toList();
        System.out.println("addall = " + addall);



        List<String> nameConvert=users2.stream().filter(user->user.getAge() >25).map(n-> n.getName().toUpperCase()).toList();
        System.out.println("nameConvert = " + nameConvert);

        Long usercount= users2.stream().filter(n-> n.getAge() >= 18).count();
        System.out.println("usercount = " + usercount);


//        Count how many users are adults (age ≥ 18).

        List<User> user= users2.stream().sorted(Comparator.comparing(n-> n.getAge())).toList();
        System.out.println("user = " + user);


//        Find user with maximum salary.
        Optional<User> userMaxSalary= users2.stream().max(Comparator.comparing(User::getSalary));
        userMaxSalary.ifPresent(System.out::println);


        String s="Capgemini";
        char a[]=s.toCharArray();
        for(int i=s.length()-1;i>=0;i--){
            System.out.print(a[i]);
        }

        System.out.println(" ");

        List<Integer> list = List.of(1,2,3,2,4,5,1);
        HashSet<Integer> hashSet=new HashSet<>();
        HashSet<Integer> duplicate=new HashSet<>();


          for(int d:list){
              if(!hashSet.contains(d)){
                  hashSet.add(d);
              }
              else {
                  duplicate.add(d);
              }
          }
        System.out.println("duplicate = " + duplicate);
        System.out.println("Original = " + hashSet);



        String c1=  "aabbcdde";



        Map<Character, Integer> map=new HashMap<>();
        char[] chars=c1.toCharArray();
        for(char c:chars){
            map.put(c,map.getOrDefault(c,0)+1);
        }
     for(Map.Entry<Character, Integer> entry:map.entrySet()){
         System.out.println(entry.getKey()+":"+entry.getValue());
         if(entry.getValue() ==1){
             System.out.println("entry.getKey() = " + entry.getKey());
             return;
         }
     }


//     Grouping of anagrams
        List<String> map1 = Arrays.asList("eat","ate","tea","at","ta","silent","listen");

        Map<String,List<String>> ress= map1.stream().collect(Collectors.groupingBy(n-> {
             char[] val= n.toCharArray();
             Arrays.sort(val);
             return new String(val);

        }));
        System.out.println("Group of anagrams :"+ress);






    }
}

