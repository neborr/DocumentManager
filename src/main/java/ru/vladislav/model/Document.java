package ru.vladislav.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "documents")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "doc_type")
@Getter
@Setter
@NoArgsConstructor
public abstract class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String number;

    private LocalDate date;

    @Column(name = "creator_user")
    private String user;

    private Double sum;

    @Transient
    private boolean selected;

    protected static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    protected Document(String number, LocalDate date, String user, Double sum) {
        this.number = number;
        this.date = date;
        this.user = user;
        this.sum = sum;
    }

    public abstract String getShortDescription();
    public abstract String getFullDetails();
}