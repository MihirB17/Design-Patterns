package com.fullstack.controller;

import lombok.Data;

@Data
class Singleton {
    private Singleton() {

    }

    private static final Singleton singletonInstance = new Singleton();

    public static Singleton getSingletonInstance() {
        return singletonInstance;
    }
}


public class SingletonPattern {

    static void main() {

        Singleton singleton1 = Singleton.getSingletonInstance();
        IO.println(singleton1.hashCode());

        Singleton singleton2 = Singleton.getSingletonInstance();
        IO.println(singleton2.hashCode());
    }

}
