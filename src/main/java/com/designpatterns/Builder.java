package com.designpatterns;

public class Builder {


    protected  int id;

    protected  int age;

    protected  String name;

    protected  Boolean married;

    public User build(){
        return new User(this);
    }

    public int getId() {
        return id;
    }

    public Builder setId(int id) {
        this.id = id;
        return this;
    }

    public int getAge() {
        return age;
    }

    public Builder setAge(int age) {
        this.age = age;
        return this;
    }

    public String getName() {
        return name;
    }

    public Builder setName(String name) {
        this.name = name;
        return this;
    }

    public Boolean getMarried() {
        return married;

    }

    public Builder setMarried(Boolean married) {
        this.married = married;
        return this;
    }
}
