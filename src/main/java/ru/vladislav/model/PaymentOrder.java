package ru.vladislav.model;

import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;
import lombok.*;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("PAYMENT_ORDER")
@Getter @Setter @NoArgsConstructor
public class PaymentOrder extends Document {
    private String employee;

    public PaymentOrder(String n, LocalDate d, String u, double s, String emp) {
        super(n, d, u, s);
        this.employee = emp;
    }

    @Override
    public String getShortDescription() {
        return String.format("Платёжка от %s номер %s", getDate().format(DATE_FORMATTER), getNumber());
    }

    @Override
    public String getFullDetails() {
        return String.format("Номер: %s\nДата: %s\nПользователь: %s\nСумма: %.2f\nСотрудник: %s",
                getNumber(), getDate().format(DATE_FORMATTER), getUser(), getSum(), employee);
    }
}