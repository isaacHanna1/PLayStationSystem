package playstation.controller;

import playstation.dataBase;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import org.controlsfx.control.textfield.TextFields;

public class userController implements Initializable {

    @FXML
    private TextField userName_txt;

    @FXML
    private ComboBox<String> permission_combo;

    @FXML
    private PasswordField password_txt;

    @FXML
    private Label lbl_message;

    @FXML
    private Label lbl_password;

    @FXML
    private Button btn_search;

    @FXML
    private Button btn_add;

    @FXML
    private Button edit_btn;

    private String[] allUsers = {};
    private int userId = 0;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        permission_combo.getItems().add("مشرف");
        permission_combo.getItems().add("مدير للنظام");

        refreshUserAutoComplete();
        connectEnterNavigation();
        edit_btn.setDisable(true);
        userName_txt.requestFocus();
    }

    public void addBtn() {
        clearMessageStyle();
        String userName = clean(userName_txt.getText());
        String password = clean(password_txt.getText());
        int permission = permission_combo.getSelectionModel().getSelectedIndex();

        if (!validateUserForm(userName, password, permission)) {
            return;
        }

        if (dataBase.insertIntoUserTable(userName, password, permission) == 1) {
            lbl_message.setText("تمت الإضافة بنجاح");
            dataBase.inserActions("تمت إضافة حساب جديد باسم " + userName);
            resetForm();
            refreshUserAutoComplete();
        } else {
            showError("هذا المستخدم موجود بالفعل");
            userName_txt.requestFocus();
        }
    }

    public void searchBtn() {
        clearMessageStyle();
        String userName = clean(userName_txt.getText());

        if (userName.isEmpty()) {
            showError("اكتب اسم المستخدم للبحث");
            userName_txt.requestFocus();
            return;
        }

        try {
            String[] userData = dataBase.getUserByUserName(userName);
            if (userData == null) {
                userId = 0;
                edit_btn.setDisable(true);
                lbl_password.setText("كلمة المرور");
                password_txt.clear();
                permission_combo.getSelectionModel().clearSelection();
                lbl_message.setText("المستخدم غير موجود، يمكنك إضافته كحساب جديد");
                password_txt.requestFocus();
                return;
            }

            userId = Integer.parseInt(userData[0]);
            userName_txt.setText(userData[1]);
            password_txt.clear();
            permission_combo.getSelectionModel().select(Integer.parseInt(userData[3]));
            lbl_password.setText("كلمة المرور الجديدة");
            edit_btn.setDisable(false);
            lbl_message.setText("تم تحميل بيانات المستخدم، اكتب كلمة المرور الجديدة ثم اضغط تحديث");
            password_txt.requestFocus();
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    public void editButton() {
        clearMessageStyle();
        String userName = clean(userName_txt.getText());
        String password = clean(password_txt.getText());
        int permission = permission_combo.getSelectionModel().getSelectedIndex();

        if (userId <= 0) {
            showError("ابحث عن المستخدم أولاً قبل التحديث");
            userName_txt.requestFocus();
            return;
        }

        if (!validateUserForm(userName, password, permission)) {
            return;
        }

        try {
            int updatedRows = dataBase.updateUserPasswordAndPermission(userId, password, permission);
            if (updatedRows == 0) {
                showError("لم يتم العثور على المستخدم للتحديث");
                return;
            }

            lbl_message.setText("تم تحديث كلمة المرور والصلاحية");
            dataBase.inserActions("تم تحديث كلمة مرور المستخدم " + userName);
            resetForm();
            refreshUserAutoComplete();
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    private void connectEnterNavigation() {
        userName_txt.setOnAction((event) -> searchBtn());
        moveOnEnter(password_txt, permission_combo);
        permission_combo.setOnKeyPressed((event) -> {
            if (event.getCode() == KeyCode.ENTER) {
                if (userId > 0) {
                    editButton();
                } else {
                    addBtn();
                }
                event.consume();
            }
        });
        btn_search.setOnKeyPressed((event) -> {
            if (event.getCode() == KeyCode.ENTER) {
                searchBtn();
                event.consume();
            }
        });
    }

    private void moveOnEnter(TextField textField, Node nextNode) {
        textField.setOnAction((event) -> nextNode.requestFocus());
    }

    private boolean validateUserForm(String userName, String password, int permission) {
        if (userName.isEmpty() || password.isEmpty() || permission == -1) {
            showError("تأكد من إدخال جميع البيانات المطلوبة");
            if (userName.isEmpty()) {
                userName_txt.requestFocus();
            } else if (password.isEmpty()) {
                password_txt.requestFocus();
            } else {
                permission_combo.requestFocus();
            }
            return false;
        }
        return true;
    }

    private void refreshUserAutoComplete() {
        try {
            allUsers = dataBase.gettingColumnFromDatabaseIntoArray("users", "userName", "id");
            TextFields.bindAutoCompletion(userName_txt, allUsers);
        } catch (RuntimeException ex) {
            showError(ex.getMessage());
        }
    }

    private void resetForm() {
        userId = 0;
        userName_txt.clear();
        password_txt.clear();
        permission_combo.getSelectionModel().clearSelection();
        lbl_password.setText("كلمة المرور");
        edit_btn.setDisable(true);
        userName_txt.requestFocus();
    }

    private void clearMessageStyle() {
        lbl_message.setStyle("");
    }

    private void showError(String message) {
        lbl_message.setStyle("-fx-text-fill:#E64848");
        lbl_message.setText(message);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
