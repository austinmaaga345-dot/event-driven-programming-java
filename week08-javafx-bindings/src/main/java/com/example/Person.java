package com.example;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/** Activity 1: an observable data model. */
public class Person {
    private final StringProperty name = new SimpleStringProperty("");
    private final IntegerProperty age = new SimpleIntegerProperty(0);

    public String getName() { return name.get(); }
    public void setName(String value) { name.set(value); }
    public int getAge() { return age.get(); }
    public void setAge(int value) { age.set(value); }

    // Property getters: required for bindings and listeners
    public StringProperty nameProperty() { return name; }
    public IntegerProperty ageProperty() { return age; }
}
