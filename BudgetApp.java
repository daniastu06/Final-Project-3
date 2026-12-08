import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class BudgetApp extends Application {

    
    double total = 0;                                    
    TextField descriptionField = new TextField();
    TextField amountField = new TextField();
    TextField categoryField = new TextField();
    TextArea expenseList = new TextArea();               
    TextField display = new TextField();                  

    @Override
    public void start(Stage primaryStage) {
        
        display.setEditable(false);
        display.setStyle("-fx-font-size: 18px;");
        display.setText("Total spent: $0.0");
        expenseList.setEditable(false); 

       
        Button addButton = new Button("Add Expense");
        Button clearButton = new Button("C");
        addButton.setPrefSize(120, 40);
        clearButton.setPrefSize(60, 40);

        addButton.setOnAction(event -> addExpense());
        clearButton.setOnAction(event -> clearAll());

       
        GridPane grid = new GridPane();
        grid.setHgap(10); 
        grid.setVgap(10); 

        //       item                         column  row
        grid.add(new Label("Description:"),   0,      0);
        grid.add(descriptionField,            1,      0);
        grid.add(new Label("Amount:"),        0,      1);
        grid.add(amountField,                 1,      1);
        grid.add(new Label("Category:"),      0,      2);
        grid.add(categoryField,               1,      2);
        grid.add(addButton,                   0,      3);
        grid.add(clearButton,                 1,      3);

      
        VBox vbox = new VBox(10, display, grid, new Label("Expenses:"), expenseList);
        vbox.setStyle("-fx-padding: 10;");

        // Set up the Scene and Stage
        Scene scene = new Scene(vbox, 350, 500);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Budget Tracker");
        primaryStage.show();
    }


    private void addExpense() {
        try {
            String description = descriptionField.getText();
            double amount = Double.parseDouble(amountField.getText());
            String category = categoryField.getText();

            if (description.isEmpty() || category.isEmpty()) {
                display.setText("Fill in all the boxes");
                return; // stop here
            }
            if (amount <= 0) {
                display.setText("Amount must be more than 0");
                return; // stop here
            }

           
            Transaction t = new Transaction(description, amount, category);
            expenseList.appendText(t.toString() + "\n"); // "\n" starts a new line

           
            total = total + amount;
            display.setText("Total spent: $" + total);

            descriptionField.clear();
            amountField.clear();
            categoryField.clear();

        } catch (NumberFormatException e) {
          
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Amount");
            alert.setHeaderText("That is not a number");
            alert.setContentText("Please write a number in the Amount box, like 25 or 12.50");
            alert.showAndWait(); 

            amountField.clear();
        }
    }

    private void clearAll() {
        total = 0;
        expenseList.clear();
        descriptionField.clear();
        amountField.clear();
        categoryField.clear();
        display.setText("Total spent: $0.0");
    }

    public static void main(String[] args) {
        launch(args);
    }
}