module com.example.loveguru {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.loveguru to javafx.fxml;
    exports com.example.loveguru;
}