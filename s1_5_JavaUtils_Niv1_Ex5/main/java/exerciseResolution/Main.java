package exerciseResolution;

import exerciseResolution.model.ObjectSerialize;
import exerciseResolution.model.Human;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Human Average = new Human("Maria", 167, Human.EyeColor.Brown,20000, Human.Sex.Woman, Human.HairColor.Brown );

        ObjectSerialize.objectSerialize(Average,"FirstHuman.ser");

        Human firstHuman = (Human) ObjectSerialize.objectDeSerialize("FirstHuman.ser");
        if (firstHuman != null) {
            System.out.println(firstHuman.toString());
        }
    }
}