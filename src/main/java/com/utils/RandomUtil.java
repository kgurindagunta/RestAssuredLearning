package com.utils;

import com.github.javafaker.Faker;
import com.github.javafaker.Name;

import java.util.Random;

public class RandomUtil {

    public static String getNameFromFaker(){
       return  new Faker().name().firstName();
    }

    public static int getAge(){
        return new  Faker().number().numberBetween(25,40);
    }

    public static int getSalary(){
        return new Faker().number().numberBetween(100000,180000);
    }

    public static void main(String[] args) {
        System.out.println(getNameFromFaker());
        System.out.println(getAge());
        System.out.println(getSalary());
    }
}
