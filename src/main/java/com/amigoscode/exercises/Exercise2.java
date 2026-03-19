package com.amigoscode.exercises;

import java.util.Arrays;
import java.util.List;

/**
 * Created by fpolizzi on 19.03.26
 */
public class Exercise2 {

    public static void main(String[] args) {

        String data = """
                    16,Fanchette,Williamson,fwilliamson0@github.com,FEMALE
                    26,Aleksandr,Matts,amatts1@webs.com,MALE
                    3,Maurie,Cordero,mcordero2@google.co.jp,MALE
                    45,Donnajean,Crowson,dcrowson3@google.com.hk,FEMALE
                    5,Ricardo,Gofton,rgofton4@nytimes.com,MALE
                    65,Gabie,Tregenna,gtregenna5@guardian.co.uk,FEMALE
                    37,Marjorie,Blumsom,mblumsom6@joomla.org,FEMALE
                    18,Lester,Huyghe,lhuyghe7@jugem.jp,MALE
                    39,Merrily,Stangoe,mstangoe8@tiny.cc,FEMALE
                    10,Reider,Karel,rkarel9@github.io,MALE
                    11,Dory,Jolliff,djolliffa@wufoo.com,FEMALE
                    32,Homerus,Averay,haverayb@skyrock.com,MALE
                    13,Alyda,Muglestone,amuglestonec@is.gd,FEMALE
                    14,Pinchas,Louca,ploucad@google.es,MALE
                    11,Cherin,Eltringham,celtringhame@parallels.com,FEMALE
                    2,Mufi,Rothert,mrothertf@dropbox.com,FEMALE
                    17,Jordana,Everex,jeverexg@ucla.edu,FEMALE
                    18,Belle,Rother,brotherh@gov.uk,FEMALE
                    19,Clevie,Sifflett,csiffletti@furl.net,MALE
                    20,Gretchen,Abell,gabellj@1688.com,FEMALE
                """;

        List<Person> people = Arrays.stream(data.split("\n"))
                .map(Exercise2::mapToPerson)
                .filter(person -> person.getGender() == Gender.FEMALE)
                .filter(person -> person.getAge() >= 13 && person.getAge() <= 19) // Assuming teenagers are between 13 and 19 years old
                .filter(person -> person.getEmail().endsWith("gov.uk"))
                .toList();

        System.out.println("Result:");
        people.forEach(System.out::println);
    }

    private static Person mapToPerson(String line) {
        String[] parts = line.trim().split(",");
        int age = Integer.parseInt(parts[0]);
        String firstName = parts[1];
        String lastName = parts[2];
        String email = parts[3];
        Gender gender = Gender.valueOf(parts[4]);
        return new Person(firstName, lastName, email, age, gender);
    }
}
