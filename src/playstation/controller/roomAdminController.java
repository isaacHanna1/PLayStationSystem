package playstation.controller;

import playstation.dataBase;

import classes.Room;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import org.controlsfx.control.textfield.TextFields;

public class roomAdminController implements Initializable {

    @FXML
    private TextField txt_roomNum;

    @FXML
    private TextField txt_roomName;

    @FXML
    private CheckBox radioIsVip;

    @FXML
    private TextField txt_roomVipPrice;

    @FXML
    private TextField txt_roomVipPriceMulti;

    @FXML
    private Label lbl_message;

    @FXML
    private Label lblPrice;

    @FXML
    private Label lblPriceMulti;

    @FXML
    private Button btn_edit;

    @FXML
    private VBox vipSingleBox;

    @FXML
    private VBox vipMultiBox;

    @FXML
    private TableView<Room> table_room;

    @FXML
    private TableColumn<Room, String> col_roomNumber;

    @FXML
    private TableColumn<Room, String> col_roomName;

    @FXML
    private TableColumn<Room, Integer> col_roomType;

    @FXML
    private TableColumn<Room, Integer> col_roomDevice;

    @FXML
    private TableColumn<Room, Float> col_workingHours;

    @FXML
    private TableColumn<Room, Float> col_vipSingle;

    @FXML
    private TableColumn<Room, Float> col_vipMulti;

    private String[] allRoomName = {};
    private int roomID = 0;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureTable();
        refreshRoomAutoComplete();
        connectEnterNavigation();
        setVipFieldsVisible(false);
        loadRoomSummary();
        btn_edit.setDisable(true);
        txt_roomName.requestFocus();
    }

    public void radioSelected() {
        setVipFieldsVisible(radioIsVip.isSelected());
        if (!radioIsVip.isSelected()) {
            txt_roomVipPrice.setText("0");
            txt_roomVipPriceMulti.setText("0");
        }
    }

    public void btnAdd() {
        clearMessageStyle();
        RoomForm form = readAndValidateForm();
        if (form == null) {
            return;
        }

        String result = dataBase.insertDataOfRoom(
                form.roomNumber,
                form.roomName,
                form.isVip,
                form.vipSinglePrice,
                form.vipMultiPrice
        );

        if (result.contains("Duplicate") || result.contains("Duplicate entry")) {
            showError("هذا الرقم أو الاسم موجود بالفعل");
            txt_roomName.requestFocus();
            return;
        }

        lbl_message.setText(result);
        dataBase.inserActions(loginController.loginUser.getUserName() + " قام بإضافة غرفة جديدة");
        resetForm();
        refreshRoomAutoComplete();
        loadRoomSummary();
    }

    public void SearchBtn() {
        clearMessageStyle();
        String roomName = clean(txt_roomName.getText());
        if (roomName.isEmpty()) {
            showError("اكتب اسم الغرفة للبحث");
            txt_roomName.requestFocus();
            return;
        }

        try {
            String[] roomData = dataBase.getRoomByName(roomName);
            if (roomData == null) {
                roomID = 0;
                btn_edit.setDisable(true);
                clearRoomFields();
                lbl_message.setText("الغرفة غير موجودة، يمكنك إضافتها كغرفة جديدة");
                txt_roomNum.requestFocus();
                return;
            }

            roomID = Integer.parseInt(roomData[0]);
            txt_roomNum.setText(roomData[1]);
            txt_roomName.setText(roomData[2]);
            boolean isVip = Integer.parseInt(roomData[3]) == 1;
            radioIsVip.setSelected(isVip);
            setVipFieldsVisible(isVip);
            txt_roomVipPrice.setText(roomData[4]);
            txt_roomVipPriceMulti.setText(roomData[5]);
            btn_edit.setDisable(false);
            lbl_message.setText("تم تحميل بيانات الغرفة، يمكنك التعديل");
            txt_roomNum.requestFocus();
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    public void editBtn() {
        clearMessageStyle();
        if (roomID <= 0) {
            showError("ابحث عن الغرفة أولاً قبل التعديل");
            txt_roomName.requestFocus();
            return;
        }

        RoomForm form = readAndValidateForm();
        if (form == null) {
            return;
        }

        try {
            int updatedRows = dataBase.updateRoom(
                    roomID,
                    form.roomNumber,
                    form.roomName,
                    form.isVip,
                    form.vipSinglePrice,
                    form.vipMultiPrice
            );
            if (updatedRows == 0) {
                showError("لم يتم العثور على الغرفة للتعديل");
                return;
            }

            lbl_message.setText("تم التعديل");
            dataBase.inserActions(loginController.loginUser.getUserName() + " قام بتعديل غرفة " + form.roomName);
            resetForm();
            refreshRoomAutoComplete();
            loadRoomSummary();
        } catch (SQLException ex) {
            if (ex.getMessage().contains("Duplicate")) {
                showError("هناك غرفة بهذا الاسم أو هذا الرقم من قبل");
            } else {
                showError(ex.getMessage());
            }
        }
    }

    private void configureTable() {
        col_roomNumber.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        col_roomName.setCellValueFactory(new PropertyValueFactory<>("roomName"));
        col_roomType.setCellValueFactory(new PropertyValueFactory<>("isVip"));
        col_roomDevice.setCellValueFactory(new PropertyValueFactory<>("numberOfDevices"));
        col_workingHours.setCellValueFactory(new PropertyValueFactory<>("workingHours"));
        col_vipSingle.setCellValueFactory(new PropertyValueFactory<>("vipHourPrice"));
        col_vipMulti.setCellValueFactory(new PropertyValueFactory<>("vipPriceMulti"));
    }

    private void loadRoomSummary() {
        try {
            ObservableList<Room> rooms = FXCollections.observableArrayList();
            Object[] table = dataBase.getRoomSummaryRows();
            for (Object rowObject : table) {
                String[] row = (String[]) rowObject;
                rooms.add(new Room(
                        Integer.parseInt(row[0]),
                        row[1],
                        row[2],
                        Integer.parseInt(row[3]),
                        parseFloat(row[4]),
                        parseFloat(row[5]),
                        Integer.parseInt(row[6]),
                        parseFloat(row[7])
                ));
            }
            table_room.setItems(rooms);
        } catch (SQLException ex) {
            showError(ex.getMessage());
        }
    }

    private void refreshRoomAutoComplete() {
        allRoomName = dataBase.gettingColumnFromDatabaseIntoArray("rooms", "roomName", "Id");
        TextFields.bindAutoCompletion(txt_roomName, allRoomName);
    }

    private void connectEnterNavigation() {
        txt_roomName.setOnAction((event) -> SearchBtn());
        moveOnEnter(txt_roomNum, radioIsVip);
        radioIsVip.setOnKeyPressed((event) -> {
            switch (event.getCode()) {
                case ENTER:
                    if (radioIsVip.isSelected()) {
                        txt_roomVipPrice.requestFocus();
                    } else {
                        saveCurrentForm();
                    }
                    event.consume();
                    break;
                case SPACE:
                    radioSelected();
                    break;
                default:
                    break;
            }
        });
        moveOnEnter(txt_roomVipPrice, txt_roomVipPriceMulti);
        txt_roomVipPriceMulti.setOnAction((event) -> saveCurrentForm());
    }

    private void moveOnEnter(TextField textField, Node nextNode) {
        textField.setOnAction((event) -> nextNode.requestFocus());
    }

    private void saveCurrentForm() {
        if (roomID > 0) {
            editBtn();
        } else {
            btnAdd();
        }
    }

    private RoomForm readAndValidateForm() {
        String roomName = clean(txt_roomName.getText());
        String roomNumber = clean(txt_roomNum.getText());
        int isVip = radioIsVip.isSelected() ? 1 : 0;

        if (roomName.isEmpty() || roomNumber.isEmpty()) {
            showError("لابد من إدخال اسم الغرفة ورقم الغرفة");
            if (roomName.isEmpty()) {
                txt_roomName.requestFocus();
            } else {
                txt_roomNum.requestFocus();
            }
            return null;
        }

        try {
            float vipSinglePrice = isVip == 1 ? parseFloat(txt_roomVipPrice.getText()) : 0;
            float vipMultiPrice = isVip == 1 ? parseFloat(txt_roomVipPriceMulti.getText()) : 0;

            if (isVip == 1 && (vipSinglePrice <= 0 || vipMultiPrice <= 0)) {
                showError("لابد من إدخال أسعار VIP بشكل صحيح");
                txt_roomVipPrice.requestFocus();
                return null;
            }

            return new RoomForm(roomNumber, roomName, isVip, vipSinglePrice, vipMultiPrice);
        } catch (NumberFormatException ex) {
            showError("لابد من إدخال الأسعار بشكل صحيح");
            txt_roomVipPrice.requestFocus();
            return null;
        }
    }

    private void setVipFieldsVisible(boolean visible) {
        vipSingleBox.setVisible(visible);
        vipSingleBox.setManaged(visible);
        vipMultiBox.setVisible(visible);
        vipMultiBox.setManaged(visible);
    }

    private void resetForm() {
        roomID = 0;
        txt_roomName.clear();
        clearRoomFields();
        btn_edit.setDisable(true);
        txt_roomName.requestFocus();
    }

    private void clearRoomFields() {
        txt_roomNum.clear();
        radioIsVip.setSelected(false);
        setVipFieldsVisible(false);
        txt_roomVipPrice.setText("0");
        txt_roomVipPriceMulti.setText("0");
    }

    private void clearMessageStyle() {
        lbl_message.setStyle("");
    }

    private void showError(String message) {
        lbl_message.setStyle("-fx-text-fill:#E64848");
        lbl_message.setText(message);
    }

    private float parseFloat(String value) {
        return Float.parseFloat(clean(value));
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private static class RoomForm {

        private final String roomNumber;
        private final String roomName;
        private final int isVip;
        private final float vipSinglePrice;
        private final float vipMultiPrice;

        private RoomForm(String roomNumber, String roomName, int isVip, float vipSinglePrice, float vipMultiPrice) {
            this.roomNumber = roomNumber;
            this.roomName = roomName;
            this.isVip = isVip;
            this.vipSinglePrice = vipSinglePrice;
            this.vipMultiPrice = vipMultiPrice;
        }
    }
}
