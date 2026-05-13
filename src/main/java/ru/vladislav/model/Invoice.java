package ru.vladislav.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
public class Invoice extends Document {
    private String currency;
    private double exchangeRate;
    private String product;
    private double quantity;

    public Invoice(String number, LocalDate date, String user, double sum,
                   String currency, double exchangeRate, String product, double quantity) {
        super(number, date, user, sum);
        this.currency = currency;
        this.exchangeRate = exchangeRate;
        this.product = product;
        this.quantity = quantity;
    }

    @Override
    public String getShortDescription() {
        return String.format("Накладная от %s номер %s",
                getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), getNumber());
    }

    @Override
    public String getFullDetails() {
        return String.format("Номер: %s\nДата: %s\nПользователь: %s\nСумма: %.2f\nВалюта: %s\nКурс: %.2f\nТовар: %s\nКоличество: %.2f",
                getNumber(), getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")),
                getUser(), getSum(), currency, exchangeRate, product, quantity);
    }
}