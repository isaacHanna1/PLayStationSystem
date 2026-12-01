package playstation.controller;

import playstation.dataBase;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import org.controlsfx.control.textfield.TextFields;

public class sonController implements Initializable {

    @FXML
    private TextField txt_fatherAccount;

    @FXML
    private TextField txt_sonAccount;

    @FXML
    private TreeView<String> treeViewAccounts;

    @FXML
    private Label lbl_mesage;

    String[] allFatherAccount = {};

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        txt_fatherAccount.requestFocus();
        txt_fatherAccount.setOnKeyReleased((event) -> {
            if (event.getCode().toString().equals("ENTER")) {
                txt_sonAccount.requestFocus();
            }
        });

        txt_sonAccount.setOnKeyReleased((event) -> {
            if (event.getCode().toString().equals("ENTER")) {
                addSonAccount();
            }
        });

        refreshFatherAutocomplete();
        ShowTree();
    }

    public void addSonAccount() {
        String fatherAccountName = txt_fatherAccount.getText();
        String sonAccountName = txt_sonAccount.getText();
        if (isBlank(fatherAccountName) || isBlank(sonAccountName)) {
            lbl_mesage.setText("\u0627\u062f\u062e\u0644 \u0627\u0644\u0628\u064a\u0627\u0646\u0627\u062a");
            return;
        }
        try {
            int id = Integer.parseInt(dataBase.gettingOnvalueFromTableByAggregatefunction(
                    "SELECT id FROM father WHERE Name = '" + fatherAccountName + "' AND account_status = 'ACTIVE'"
            ));
            String result = dataBase.addSonAccout(id, sonAccountName);
            lbl_mesage.setText(result);
            refreshFatherAutocomplete();
            ShowTree();
        } catch (SQLException ex) {
            dataBase.showMessageJOP(ex.getMessage());
        }
    }

    public void ShowTree() {
        TreeItem<String> root = new TreeItem<>("\u0634\u062c\u0631\u0629 \u0627\u0644\u062d\u0633\u0627\u0628\u0627\u062a");
        treeViewAccounts.setRoot(root);
        try {
            Object[] fathers = dataBase.retrievingTableInArrayOfObject(
                    "SELECT ID, Name, COALESCE(account_code, ''), account_status "
                            + "FROM father ORDER BY display_order, ID"
            );
            allFatherAccount = new String[fathers.length];
            for (int i = 0; i < fathers.length; i++) {
                String[] father = (String[]) fathers[i];
                int id = Integer.parseInt(father[0]);
                allFatherAccount[i] = father[1];
                TreeItem<String> fatherItem = new TreeItem<>(formatAccountLabel(father[2], father[1], father[3]));
                root.getChildren().add(fatherItem);

                Object[] sons = dataBase.retrievingTableInArrayOfObject(
                        "SELECT COALESCE(account_code, ''), name, account_status "
                                + "FROM son WHERE father_id = '" + id + "' ORDER BY display_order, Id"
                );
                for (int j = 0; j < sons.length; j++) {
                    String[] son = (String[]) sons[j];
                    TreeItem<String> sonItem = new TreeItem<>(formatAccountLabel(son[0], son[1], son[2]));
                    fatherItem.getChildren().add(sonItem);
                }
            }
        } catch (SQLException ex) {
            dataBase.showMessageJOP(ex.getMessage());
        }
    }

    private void refreshFatherAutocomplete() {
        allFatherAccount = dataBase.retrivingColumnFromDataBase(
                "SELECT Name FROM father WHERE account_status = 'ACTIVE' ORDER BY display_order, ID"
        );
        TextFields.bindAutoCompletion(txt_fatherAccount, allFatherAccount);
    }

    private String formatAccountLabel(String code, String name, String status) {
        String prefix = isBlank(code) ? "" : code + " - ";
        String suffix = "ARCHIVED".equals(status) ? " (ARCHIVED)" : "";
        return prefix + name + suffix;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
