package ru.vladislav.model;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;
import lombok.*;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("PAYMENT_REQUEST")
@Getter @Setter @NoArgsConstructor
public class PaymentRequest extends Document {
    private String contractor;
    private String currency;
    private double exchangeRate;
    private double commission;

    public PaymentRequest(String n, LocalDate d, String u, double s, String con, String cur, double rate, double com) {
        super(n, d, u, s);
        this.contractor = con;
        this.currency = cur;
        this.exchangeRate = rate;
        this.commission = com;
    }

    @Override
    public String getShortDescription() {
        return String.format("Заявка на оплату от %s номер %s", getDate().format(DATE_FORMATTER), getNumber());
    }

    @Override
    public String getFullDetails() {
        return String.format("Номер: %s\nДата: %s\nПользователь: %s\nКонтрагент: %s\nСумма: %.2f\nВалюта: %s\nКурс: %.2f\nКомиссия: %.2f",
                getNumber(), getDate().format(DATE_FORMATTER), getUser(), contractor, getSum(), currency, exchangeRate, commission);
    }
}