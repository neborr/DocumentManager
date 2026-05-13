package ru.vladislav.service;

import ru.vladislav.model.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

public class FileService {

    public void saveDocument(Document doc, File file) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8))) {
            writer.write(serialize(doc));
        }
    }

    public Document loadDocument(File file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line = reader.readLine();
            if (line == null || line.isEmpty()) {
                throw new IOException("Файл пуст");
            }
            return deserialize(line);
        }
    }

    private String serialize(Document doc) {
        StringBuilder sb = new StringBuilder();
        sb.append(doc.getClass().getSimpleName()).append("|")
                .append(doc.getNumber()).append("|")
                .append(doc.getDate()).append("|")
                .append(doc.getUser()).append("|")
                .append(doc.getSum());

        if (doc instanceof Invoice inv) {
            sb.append("|").append(inv.getCurrency())
                    .append("|").append(inv.getExchangeRate())
                    .append("|").append(inv.getProduct())
                    .append("|").append(inv.getQuantity());
        } else if (doc instanceof Payment pay) {
            sb.append("|").append(pay.getEmployee());
        } else if (doc instanceof PaymentRequest req) {
            sb.append("|").append(req.getContractor())
                    .append("|").append(req.getCurrency())
                    .append("|").append(req.getExchangeRate())
                    .append("|").append(req.getCommission());
        }
        return sb.toString();
    }

    private Document deserialize(String line) {
        String[] p = line.split("\\|");
        String type = p[0];

        return switch (type) {
            case "Invoice" -> new Invoice(p[1], LocalDate.parse(p[2]), p[3],
                    Double.parseDouble(p[4]), p[5], Double.parseDouble(p[6]), p[7], Double.parseDouble(p[8]));

            case "Payment" -> new Payment(p[1], LocalDate.parse(p[2]), p[3],
                    Double.parseDouble(p[4]), p[5]);

            case "PaymentRequest" -> new PaymentRequest(p[1], LocalDate.parse(p[2]), p[3],
                    p[5], Double.parseDouble(p[4]), p[6], Double.parseDouble(p[7]), Double.parseDouble(p[8]));

            default -> throw new IllegalArgumentException("Неизвестный тип документа: " + type);
        };
    }
}