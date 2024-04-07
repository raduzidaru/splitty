package client.components;

import client.scenes.MainCtrl;
import client.utils.Translator;
import client.utils.ValueColor;
import commons.Expense;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Optional;

public class ExpenseComponent extends BasicComponent {
    private static final DecimalFormat df = new DecimalFormat("0.00");

    private MainCtrl mainCtrl;
    private Expense expense;
    private double value;

    @FXML
    private Label valueLabel;
    @FXML
    private Label subValueLabel;
    @FXML
    private Label paidByLabel;
    @FXML
    private Label nameLabel;

    private Optional<Double> subValue;

    public ExpenseComponent() {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/client/components/ExpenseComponent.fxml"));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);

        try {
            fxmlLoader.load();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }

        initialize();
        removeSubValue();
    }

    public void onClick() {
        mainCtrl.showExpenseDetails(expense);
    }

    public Optional<Double> getSubValue() {
        return subValue;
    }

    public ExpenseComponent setValue(double value) {
        // Round to 2 decimals and strip minus sign
        String out = df.format(Math.abs(value)) + " EUR";
        valueLabel.setText(out);
        this.value = value;
        return this;
    }

    public ExpenseComponent setSubValue(double value) {
        StringBuilder out = new StringBuilder();
        if (value > 0) {
            out.append("+ ");
            this.subValueLabel.setTextFill(ValueColor.POSITIVE.getColor());
        } else if (value < 0) {
            out.append("- ");
            this.subValueLabel.setTextFill(ValueColor.NEGATIVE.getColor());
        } else {
            this.subValueLabel.setTextFill(ValueColor.NEUTRAL.getColor());
        }
        // Round to 2 decimals and strip minus sign
        out.append(df.format(Math.abs(value)));
        out.append(" EUR");
        subValueLabel.setText(out.toString());

        this.valueLabel.setLayoutY(18.0);

        this.subValue = Optional.of(value);
        return this;
    }

    public ExpenseComponent removeSubValue() {
        this.subValueLabel.setText("");
        this.valueLabel.setLayoutY(23.0);
        this.subValue = Optional.empty();
        return this;
    }

    public Expense getExpense() {
        return this.expense;
    }

    public void setExpense(MainCtrl mainCtrl, Expense expense) {
        this.mainCtrl = mainCtrl;
        this.expense = expense;

        setPrimaryText(expense.getTitle());
        setValue(expense.getAmount());
        nameLabel.setText(expense.getPayer().getName());
        // TODO: Make not random :)
        if (Math.random() > 0.5) setSubValue((Math.random() - 0.5) * expense.getAmount());

        Translator translator = mainCtrl.getTranslator();
        paidByLabel.textProperty().bind(translator.getBinding("expenseComponent.paidBy"));
    }
}
