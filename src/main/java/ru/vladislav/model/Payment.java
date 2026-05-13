package ru.vladislav.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
public class Payment extends Document {
    private String employee;

    public Payment(String number, LocalDate date, String user, double sum, String employee) {
        super(number, date, user, sum);
        this.employee = employee;
    }

    @Override
    public String getShortDescription() {
        return String.format("Платёжка от %s номер %s",
                getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), getNumber());
    }

    @Override
    public String getFullDetails() {
        return String.format("Номер: %s\nДата: %s\nПользователь: %s\nСумма: %.2f\nСотрудник: %s",
                getNumber(), getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")),
                getUser(), getSum(), employee);
    }
}