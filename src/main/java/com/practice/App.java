package com.practice;

public class App {
    public static void main(String[] args) {
        String name = args.length > 0 ? String.join(" ", args) : "DevOps Learner";
        System.out.println(greeting(name));
    }

    public static String greeting(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, DevOps Learner! Your Java CI/CD project is running.";
        }
        return "Hello, " + name.trim() + "! Your Java CI/CD project is running.";
    }
}
