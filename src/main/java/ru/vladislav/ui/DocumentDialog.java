package ru.vladislav.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import ru.vladislav.model.*;
import java.time.LocalDate;

public class DocumentDialog extends Dialog<Document> {
    private final String type;

    private final TextField numField = new TextField();
    private final DatePicker dateField = new DatePicker(LocalDate.now());
    private final TextField userField = new TextField();
    private final TextField sumField = new TextField();

    private final TextField currencyField = new TextField("RUB");
    private final TextField rateField = new TextField("1.0");
    private final TextField productField = new TextField();
    private final TextField qtyField = new TextField();
    private final TextField employeeField = new TextField();
    private final TextField contractorField = new TextField();
    private final TextField commissionField = new TextField("0");

    public DocumentDialog(Stage owner, String type) {
        this.type = type;
        initOwner(owner);
        setTitle("Создание: " + type);
        setHeaderText("Введите данные документа");

        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        grid.add(new Label("Номер:"), 0, 0);
        grid.add(numField, 1, 0);
        grid.add(new Label("Дата:"), 0, 1);
        grid.add(dateField, 1, 1);
        grid.add(new Label("Пользователь:"), 0, 2);
        grid.add(userField, 1, 2);
        grid.add(new Label("Сумма:"), 0, 3);
        grid.add(sumField, 1, 3);

        switch (type) {
            case "Накладная" -> {
                grid.add(new Label("Валюта:"), 0, 4); grid.add(currencyField, 1, 4);
                grid.add(new Label("Курс:"), 0, 5); grid.add(rateField, 1, 5);
                grid.add(new Label("Товар:"), 0, 6); grid.add(productField, 1, 6);
                grid.add(new Label("Количество:"), 0, 7); grid.add(qtyField, 1, 7);
            }
            case "Платёжка" -> {
                grid.add(new Label("Сотрудник:"), 0, 4); grid.add(employeeField, 1, 4);
            }
            case "Заявка на оплату" -> {
                grid.add(new Label("Контрагент:"), 0, 4); grid.add(contractorField, 1, 4);
                grid.add(new Label("Валюта:"), 0, 5); grid.add(currencyField, 1, 5);
                grid.add(new Label("Курс:"), 0, 6); grid.add(rateField, 1, 6);
                grid.add(new Label("Комиссия:"), 0, 7); grid.add(commissionField, 1, 7);
            }
        }

        getDialogPane().setContent(grid);

        setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                try {
                    String num = numField.getText();
                    LocalDate date = dateField.getValue();
                    String user = userField.getText();
                    double sum = Double.parseDouble(sumField.getText().replace(",", "."));

                    return switch (type) {
                        case "Накладная" -> new Invoice(num, date, user, sum,
                                currencyField.getText(), Double.parseDouble(rateField.getText()),
                                productField.getText(), Double.parseDouble(qtyField.getText()));
                        case "Платёжка" -> new PaymentOrder(num, date, user, sum, employeeField.getText());
                        case "Заявка на оплату" -> new PaymentRequest(num, date, user, sum,
                                contractorField.getText(), currencyField.getText(),
                                Double.parseDouble(rateField.getText()), Double.parseDouble(commissionField.getText()));
                        default -> null;
                    };
                } catch (Exception e) {
                    return null;
                }
            }
            return null;
        });
    }
}