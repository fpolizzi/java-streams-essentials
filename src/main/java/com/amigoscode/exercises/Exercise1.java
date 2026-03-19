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

