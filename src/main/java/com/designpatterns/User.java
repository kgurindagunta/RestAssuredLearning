package com.designpatterns;

import lombok.Getter;

public class User {

    @Getter
    public final int id;
    @Getter
    private final int age;
    @Getter
    private final String name;
    @Getter
    private final Boolean married;

    public User(Builder builder){
        this.id = builder.id;
        this.age = builder.age;
        this.name = builder.name;
        this.married = builder.married;
    }


}
