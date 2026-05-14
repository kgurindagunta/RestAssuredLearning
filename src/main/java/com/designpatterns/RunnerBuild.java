package com.designpatterns;

public class RunnerBuild {

    public static void main(String[] args) {
       User user = new Builder().setId(1).setAge(26).setName("Kiran").setMarried(false).build();

        User user1 = new Builder().setId(2).setAge(28).setName("Uday").build();


        System.out.println("The details: " +user1.getName() +" " + user1.getId() +" " +user1.getAge()+ " " +user1.getMarried());
    }
}
