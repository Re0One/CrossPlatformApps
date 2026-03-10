package ru.re0one.lab3;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Student {
    private StringProperty lastName;
    private StringProperty firstName;
    private IntegerProperty age;
    private StringProperty otchestvo;
    private StringProperty city;
    private StringProperty group;

    public Student(String lastName, String firstName, int age, String otchestvo, String city, String group) {
        this.lastName = new SimpleStringProperty(lastName);
        this.firstName = new SimpleStringProperty(firstName);
        this.age = new SimpleIntegerProperty(age);
        this.otchestvo = new SimpleStringProperty(otchestvo);
        this.city = new SimpleStringProperty(city);
        this.group = new SimpleStringProperty(group);
    }

    public Student() {
        this("", "", 0, "", "", "");
    }

    public String getCity() {
        return city.get();
    }

    public StringProperty cityProperty() {
        return city;
    }

    public String getGroup() {
        return group.get();
    }

    public StringProperty groupProperty() {
        return group;
    }

    public String getOtchestvo() {
        return otchestvo.get();
    }

    public StringProperty otchestvoProperty() {
        return otchestvo;
    }

    public String getLastName() {
        return lastName.get();
    }

    public StringProperty lastNameProperty() {
        return lastName;
    }

    public String getFirstName() {
        return firstName.get();
    }

    public StringProperty firstNameProperty() {
        return firstName;
    }

    public int getAge() {
        return age.get();
    }

    public IntegerProperty ageProperty() {
        return age;
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public void setAge(int age) {
        this.age.set(age);
    }

    public void setOtchestvo(String otchestvo) {
        this.otchestvo.set(otchestvo);
    }
    public void setCity(String city) {
        this.city.set(city);
    }
    public void setGroup(String group) {
        this.group.set(group);
    }

    @Override
    public String toString() {
        return "Студент\nФамилия: " + getLastName() +
                "\nИмя: " + getFirstName()  + "\nОтчество: " + getOtchestvo() +
                "\nВозраст: " + getAge() + "\nГород: " + getCity() + "\nГруппа: " + getGroup();
    }

}
