package ru.vladislav.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("INVOICE")
@Getter @Setter @NoArgsConstructor
public class Invoice extends Document {
    private String currency;
    private double exchangeRate;
    private String product;
    private double quantity;

    public Invoice(String n, LocalDate d, String u, double s, String cur, double rate, String prod, double qty) {
        super(n, d, u, s);
        this.currency = cur;
        this.exchangeRate = rate;
        this.product = prod;
        this.quantity = qty;
    }

    @Override
    public String getShortDescription() {
        return String.format("Накладная от %s номер %s", getDate().format(DATE_FORMATTER), getNumber());
    }

    @Override
    public String getFullDetails() {
        return String.format("Номер: %s\nДата: %s\nАвтор: %s\nСумма: %.2f\nВалюта: %s\nКурс: %.2f\nТовар: %s\nКол-во: %.2f",
                getNumber(), getDate().format(DATE_FORMATTER), getUser(), getSum(), currency, exchangeRate, product, quantity);
    }
}