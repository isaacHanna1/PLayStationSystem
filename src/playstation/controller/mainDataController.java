
package playstation.controller;

import playstation.dataBase;

import java.io.File;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;


public class mainDataController implements Initializable {

    
    @FXML
    private TextField txt_companyName;

    @FXML
    private TextField txt_address;

    @FXML
    private TextField txt_telephone;

    @FXML
    private TextField txt_welcome;

    @FXML
    private TextField txt_tail;

    @FXML
    private TextField txt_logoPath;

    @FXML
    private TextField txt_instaLink;

    @FXML
    private TextField txt_faceBookLink;
    
    @FXML
    private Label lbl_message;
    
    @FXML
    private BorderPane container;
    
    

    @FXML
    private Button btn_edit;
    
    @FXML
    private Button btn_chooseLogo;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        connectEnterNavigation();

        System.out.println("done");
        try {
            System.out.println("here we start 1 ");
            String[] row = dataBase.retrievingRowIntableInArray("SELECT * FROM `companydata` WHERE 1");
            System.out.println("here we start 2 ");
               txt_companyName.setText(row[1]);
               System.out.println("here we start 3 ");
               txt_address.setText(row[2]);
               System.out.println("here we start 4 ");
               txt_telephone.setText(row[3]);
               System.out.println("here we start 5 ");
               txt_welcome.setText(row[4]);
               System.out.println("here we start 6 ");
               txt_tail.setText(row[5]);
               System.out.println("here we start 7 ");
               txt_logoPath.setText(row[6]);
               System.out.println("here we start 8 ");
               txt_faceBookLink.setText(row[7]);
               System.out.println("here we start 9");
               txt_instaLink.setText(row[8]);
               System.out.println("here we start 10 ");
            
        } catch (SQLException ex) {
            lbl_message.setText("حدث خطأ عند الاتصال بقواعد البيانات");
            
        }
    }
    
    private void connectEnterNavigation() {
        moveOnEnter(txt_companyName, txt_address);
        moveOnEnter(txt_address, txt_telephone);
        moveOnEnter(txt_telephone, txt_welcome);
        moveOnEnter(txt_welcome, txt_tail);
        moveOnEnter(txt_tail, txt_logoPath);
        moveOnEnter(txt_logoPath, btn_chooseLogo);
        moveOnEnter(txt_faceBookLink, txt_instaLink);
        saveOnEnter(txt_instaLink);
        btn_chooseLogo.setOnKeyPressed((event) -> {
            if (event.getCode() == KeyCode.ENTER) {
                choosePathOfLogo();
                txt_faceBookLink.requestFocus();
                event.consume();
            }
        });
    }
    
    private void moveOnEnter(TextField textField, Node nextNode) {
        textField.setOnAction((event) -> nextNode.requestFocus());
    }
    
    private void saveOnEnter(TextField textField) {
        textField.setOnAction((event) -> addBtn());
    }
    
    public void addBtn(){
    
      String result = dataBase.insertMainData(txt_companyName.getText(), txt_address.getText(), txt_telephone.getText(), txt_welcome.getText(), txt_tail.getText(), txt_logoPath.getText(), txt_faceBookLink.getText(), txt_instaLink.getText(), loginController.loginUser.getID());
      dataBase.inserActions("قام "+loginController.loginUser.getUserName() + " بتعديل بيانات المحل");
      lbl_message.setText(result);
      txt_companyName.requestFocus();
    }
     public void choosePathOfLogo (){
     
        
        
    FileChooser fileChooser = new FileChooser();
     File file = fileChooser.showOpenDialog(container.getScene().getWindow());
     if (file != null) {
        txt_logoPath.setText(file.getPath());
     }
     txt_faceBookLink.requestFocus();
    
    }
}
