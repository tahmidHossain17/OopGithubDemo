package cse213.arithmeticoperation;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ArithmeticOperationController
{
    @javafx.fxml.FXML
    private TextField xTextField;
    @javafx.fxml.FXML
    private TextField YtextField;
    @javafx.fxml.FXML
    private Label resultLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void addOnMouseClick(ActionEvent actionEvent) {
        String xStr=xTextField.getText();
//        String x=xTextField.getText();

        String yStr=YtextField.getText();

//        int xInt   =  Integer.parseInt(yStr);



        int xval=Integer.parseInt(xStr);
        int yval=Integer.parseInt(yStr);
        int sum = xval+yval;

        String sumstr=Integer.toString(sum);

        resultLabel.setText("X+y ="+sumstr);
    }

    @javafx.fxml.FXML
    public void SubtractOnMouseClick(ActionEvent actionEvent) {

    }
}