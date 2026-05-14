package com.oops;

import org.apache.groovy.json.internal.MapItemValue;

import java.util.HashMap;
import java.util.Map;

public class RepeatingLetter {

     static String str = "mama";
    static Map<Character, Integer> map = new HashMap<>();

    public static void main(String args[]){
       char[] ch = str.toCharArray();

       for(char c: ch){
           if(map.containsKey(c)){
               map.put(c, map.get(c)+1);
           }
           else{
               map.put(c,1);
           }

       }
       for(Map.Entry<Character,Integer>m: map.entrySet()){
           System.out.println(m.getKey() +" value is:" +m.getValue());
       }
    }

   // Map<String, Integer> map = new HashMap<>();


}
