module cse213.arithmeticoperation {
    requires javafx.controls;
    requires javafx.fxml;


    opens cse213.arithmeticoperation to javafx.fxml;
    exports cse213.arithmeticoperation;
}