package ru.vladislav.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
public class PaymentRequest extends Document {
    private String contractor;
    private String currency;
    private double exchangeRate;
    private double commission;

    public PaymentRequest(String number, LocalDate date, String user, String contractor,
                          double sum, String currency, double exchangeRate, double commission) {
        super(number, date, user, sum);
        this.contractor = contractor;
        this.currency = currency;
        this.exchangeRate = exchangeRate;
        this.commission = commission;
    }

    @Override
    public String getShortDescription() {
        return String.format("Заявка на оплату от %s номер %s",
                getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), getNumber());
    }

    @Override
    public String getFullDetails() {
        return String.format("Номер: %s\nДата: %s\nПользователь: %s\nКонтрагент: %s\nСумма: %.2f\nВалюта: %s\nКурс: %.2f\nКомиссия: %.2f",
                getNumber(), getDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")),
                getUser(), contractor, getSum(), currency, exchangeRate, commission);
    }
}