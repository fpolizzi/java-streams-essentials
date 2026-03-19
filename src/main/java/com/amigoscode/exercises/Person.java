package com.amigoscode.exercises;

/**
 * Created by fpolizzi on 19.03.26
 */
class Person {
    private String firstName;
    private String lastName;
    private String email;
    private int age;
    private Gender gender;

    public Person(String firstName, Gender gender) {
        this.firstName = firstName;
        this.gender = gender;
    }

    public Person(String firstName, String lastName, String email, int age, Gender gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.gender = gender;
    }

    Gender getGender() {
        return gender;
    }

    String getEmail() {
        return email;
    }

    int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                '}';
    }
}
