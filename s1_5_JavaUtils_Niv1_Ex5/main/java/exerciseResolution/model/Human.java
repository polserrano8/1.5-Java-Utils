package exerciseResolution.model;

import java.io.Serial;
import java.io.Serializable;

public class Human implements Serializable {

    private String name;
    private Sex sexHuman;
    private HairColor hairColor;
    private EyeColor eyeColor;
    private double stature;
    private int income;

    public enum Sex {Men, Woman};
    public enum HairColor {Brown,Black,Red,Blond,Bald}
    public enum EyeColor{Blue,Brown,Green}

    public Human(String name, double stature, EyeColor eyeColor, int income, Sex sexHuman,HairColor hairColor){
        this.name = name;
        this.stature = stature;
        this.eyeColor = eyeColor;
        this.sexHuman = sexHuman;
        this.hairColor = hairColor;
        this.income = income;
    }

    @Override
    public String toString() {
        return " Human:"+"\b"  +
                " Name='" + name +",  \n" +
                " Sex =" + sexHuman +",  \n" +
                " Hair Color=" + hairColor +",  \n"  +
                " Eye Color=" + eyeColor +",  \n"  +
                " Stature=" + stature +",  \n"  +
                " Income=" + income +",  \n";
    }
}
