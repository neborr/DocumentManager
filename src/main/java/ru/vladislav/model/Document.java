package ru.vladislav.model;

import java.time.LocalDate;

public abstract class Document {
    private String number;
    private LocalDate date;
    private String user;
    private double sum;
    private boolean selected;

    public Document(String number, LocalDate date, String user, double sum) {
        this.number = number;
        this.date = date;
        this.user = user;
        this.sum = sum;
    }

    public abstract String getShortDescription();
    public abstract String getFullDetails();

    public String getNumber() { return number; }
    public LocalDate getDate() { return date; }
    public String getUser() { return user; }
    public double getSum() { return sum; }
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
}