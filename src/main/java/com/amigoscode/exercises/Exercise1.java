package com.amigoscode.exercises;

import java.util.List;

/**
 * Created by fpolizzi on 18.03.26
 */
public class Exercise1 {

    public static void main(String[] args) {

        List<Person> people = List.of(
                new Person("Smith", Gender.FEMALE),
                new Person("Anna", Gender.FEMALE),
                new Person("Alex", Gender.MALE),
                new Person("Oliver", Gender.MALE)
        );

        List<Person> female = people.stream()
                .filter(person -> person.getGender() == Gender.FEMALE)
                .toList();

        female.forEach(System.out::println);
    }
}

enum Gender {
    MALE,
    FEMALE
}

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

    Gender getGender() {
        return gender;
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