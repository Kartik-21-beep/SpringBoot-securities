package com.kartik.SpringSecurity.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Student {

    private int id;
    private String name;
    private int marks;

    // No-arg constructor for Jackson
    public Student() {
    }

    @JsonCreator
    public Student(@JsonProperty("id") int id, @JsonProperty("name") String name, @JsonProperty("marks") int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

}
