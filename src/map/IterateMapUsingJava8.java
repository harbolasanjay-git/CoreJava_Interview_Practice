package map;

import java.util.*;

public class IterateMapUsingJava8 {
    public static void main(String[] args) {
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Sanjay");
        map.put(2,"Rakesh");
        map.put(3,"Harshil");
        map.put(4,"Mandeep");
        map.put(5,"Pawandeep");
        map.put(6,"Aditya");

        //Iterating map using java8 stream

        map.forEach((Key,Value)->System.out.println("Key : "+Key +" Value = "+Value));

    }
}
