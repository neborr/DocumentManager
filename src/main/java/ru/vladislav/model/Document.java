package ru.vladislav.model;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public abstract class Document {
    private String number;
    private LocalDate date;
    private String user;
    private double sum;
    private boolean selected;

    protected Document(String number, LocalDate date, String user, double sum) {
        this.number = number;
        this.date = date;
        this.user = user;
        this.sum = sum;
    }

    public abstract String getShortDescription();
    public abstract String getFullDetails();
}