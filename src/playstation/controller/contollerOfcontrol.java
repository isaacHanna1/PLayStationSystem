/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package playstation.controller;

import playstation.dataBase;

import classes.newDevice;
import classes.player;
import classes.safe;
import classes.section;
import classes.RunningDevice;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.ResourceBundle;
import java.util.Timer;
import java.util.TimerTask;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Screen;
import javafx.stage.Stage;
import org.apache.batik.svggen.font.table.Table;
import java.io.*;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.time.Duration;

/**
 *
 * @author Seha
 */
public class contollerOfcontrol implements  Initializable ,  EventHandler<ActionEvent> {
  @FXML
    private Label lbl_activeUser;
        @FXML
    private Label lbl_companyName;
        
    @FXML
    private Label lbl_allDevicesIHave;

    @FXML
    private Label lbl_runningDeviceNow;
        
    @FXML
    private VBox VSectionBox;
    
    @FXML
    private VBox vRoomBox;
    
    @FXML
    private ScrollPane scrorPane;
    @FXML
    private ImageView sehaImageV;
   @FXML
    private ComboBox<String> comboBox_safe;
        section [] allSection = {} ;
        Button [] allSectionButton = {};
       static newDevice [] allDevices = {};
        ArrayList<newDevice> devicesInSectionInRoom =new ArrayList<newDevice>();
        static int deviceID ;
        
        ArrayList<Button> allButtonForFollowingButton = new ArrayList<Button>();
        ArrayList<Label>allactivedevicesName = new ArrayList<Label>();
             @FXML
    private Button liveReceiptButton;
             
   static ArrayList<RunningDevice>allDevicesRunningNow = new ArrayList<RunningDevice>();     
   static ArrayList<RunningDevice>allDevicesClosedNow = new ArrayList<RunningDevice>();     
   String [] allDecivesNameWeHaveInSystem ; // انا عامها علشان تحتوي علي كل اسماء الاجهزة علشان انا بقارن بالاسم 
    public static Timer timer ;
    @Override
    public void initialize(URL location, ResourceBundle resources) {
           try {
            lbl_activeUser.setText(loginController.loginUser.getUserName());
            String companyName = dataBase.gettingOnvalueFromTableByAggregatefunction("select company_name from companydata");
            lbl_companyName.setText(companyName);
            dataBase.putingColumnFromDataBaseIntoCombox( "SELECT nameOfSafe from safe where id > 1 ORDER by id", comboBox_safe);
            String numberOfSafe = dataBase.gettingOnvalueFromTableByAggregatefunction("SELECT count(nameOfSafe) from safe WHERE id> 1 ");
            
            comboBox_safe.getSelectionModel();
            liveReceiptButton.setVisible(false);
            buildingSectionButton();
            allDecivesNameWeHaveInSystem = dataBase.gettingColumnFromDatabaseIntoArray("newdevice", "deviceName", "id");
            gettingAllRunningDevice();
            if(Integer.parseInt(numberOfSafe)==1){
            comboBox_safe.getSelectionModel().selectFirst();
            VSectionBox.setVisible(true);
            comboBox_safe.setDisable(true);
            liveReceiptButton.setVisible(true);
            safe.id = (comboBox_safe.getSelectionModel().getSelectedIndex())+2;             
            }
            else{
              VSectionBox.setVisible(false);
            }
              timer = new Timer();
            Timer timer2 = new Timer();
            timer.schedule(new TimerTask() {
              @Override
              public void run() {
                  Platform.runLater(()->{
                 
                  checkStillRunning();
                  
                  });
                  
              }
            }, 0, 1000);


               
        } catch (SQLException ex) {
           dataBase.showMessageJOP(ex.getMessage());
               System.out.println(ex.getCause());
        }
           
           scrorPane.setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
           scrorPane.setHbarPolicy(ScrollBarPolicy.NEVER);
        comboBox_safe.valueProperty().addListener(new ChangeListener<String>() {
        @Override
        public void changed(ObservableValue ov, String t, String t1) {
          chooseSafe();
        }    

        
            
    });

    }
    
    public void gettingAllSection(){
    
      try {
          Object [] table = dataBase.retrievingTableInArrayOfObject("SELECT * FROM `section` ORDER by id ");
          
          allSection = new section[table.length];
                for (int i = 0; i < table.length; i++) {
              
                    String [] row =(String[]) table[i];
                    int id = Integer.parseInt(row[0]);
                    String name = row[1];
                    float hourPrice = Float.parseFloat(row[2]);
                    float multiPrice = Float.parseFloat(row[3]);
                    float gamePrice  = Float.parseFloat(row[4]);
                    String imagePAth = row[5];
                   allSection[i] = new section(id, name, hourPrice, multiPrice, gamePrice,imagePAth);
                   
          }
                
         
      } catch (SQLException ex) {
          System.out.println(ex.getCause()+"   "+ex.getMessage());
          dataBase.showMessageJOP(ex.getMessage());
      }
        
    }
    public static void gettingallDevices(){
            allDevicesRunningNow.clear();

      try {
          Object [] table = dataBase.retrievingTableInArrayOfObject("SELECT id, section_id, deviceNumber, deviceName, room_id, devicePrice, Note FROM `newdevice` ordered by id");
          allDevices = new newDevice[table.length];
                for (int i = 0; i < table.length; i++) {
              
                    String [] row =(String[]) table[i];
                    int id = Integer.parseInt(row[0]);
                    int section_id = Integer.parseInt(row[1]);
                    String deviceNumber = row[2];
                    String deviceName = row[3];
                    int room_id = Integer.parseInt(row[4]);
                    float devicePrice = Float.parseFloat(row[5]);
                    String note = row[6];
                    newDevice newOne = new newDevice(id, section_id, deviceNumber, deviceName, room_id, devicePrice, note);
                    allDevices[i]= newOne;
                    
          }
                  
      } catch (SQLException ex) {
          dataBase.showMessageJOP(ex.getMessage());
      }
         
    
    }
    public void buildingSectionButton (){
    
        gettingAllSection();
        allSectionButton = new Button[allSection.length];
        
        for (int i = 0; i < allSection.length; i++) {
            
            Button newOne = new Button(allSection[i].getSectionName());
            newOne.getStyleClass().add("control-section-button");
            newOne.setContentDisplay(ContentDisplay.LEFT);
            newOne.setAlignment(Pos.CENTER);
            newOne.setTextAlignment(TextAlignment.CENTER);
            newOne.setGraphicTextGap(8);
            newOne.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
             Image img = playstation.AppResources.imageFromStoredPath(allSection[i].getImagePath(), "games.png");
             ImageView view = new ImageView(img);
             view.setFitHeight(20);
             view.setFitWidth(20);
             newOne.setGraphic(view);           
             VSectionBox.setSpacing(14);
             VSectionBox.getChildren().add(newOne);
             allSectionButton[i]=newOne;
             newOne.setOnAction(this) ;
        
    }
  
}
    
    public void chooseSafe(){
    
        if(comboBox_safe.getSelectionModel().getSelectedIndex()>=0){
        VSectionBox.setVisible(true);
        comboBox_safe.setDisable(true);
        liveReceiptButton.setVisible(true);
        safe.id = (comboBox_safe.getSelectionModel().getSelectedIndex())+2;
            System.out.println(safe.id);
            
        }
        
    
    }

    @Override
    public void handle(ActionEvent event) {
        
        Pane contentPane = new Pane();
         int roomNameCounter = 0 ;
        for (int i = 0; i <allSectionButton.length; i++) {
            
            
            //gettingAllRunningDevice();
            if(event.getSource().equals(allSectionButton[i])){
                ObservableList<Node> children = vRoomBox.getChildren();
           
                children.remove(1, children.size());
                allButtonForFollowingButton.clear();
                devicesInSectionInRoom.clear();
                //allactivedevicesName.clear();
                //السطر الجاي بيجيب كل الاجهزة اللي موجودة في الغرف باسم الغرفة ونوع القسم
                String[] column = dataBase.gettingColumnFromDatabaseIntoArray("rooms", "DISTINCT roomName ", "newdevice"," ( newdevice.section_id = "+allSection[i].getId()+" ) and rooms.Id = newdevice.room_id");
                for (int j = 0; j < column.length; j++) {
                    VBox newRoom = new VBox();
                    newRoom.getStyleClass().add("room-panel");
                    newRoom.setSpacing(12);
                    newRoom.setAlignment(Pos.CENTER);

                    contentPane.getChildren().add(newRoom);
                    Label roomNameLabel = new Label(column[j]);
                    roomNameLabel.getStyleClass().add("room-name");
                    roomNameLabel.setMaxWidth(Double.MAX_VALUE);
                    roomNameLabel.setAlignment(Pos.CENTER);
                    FlowPane roomDevices = new FlowPane();
                    roomDevices.getStyleClass().add("room-devices");
                    roomDevices.setVgap(10);
                    roomDevices.setHgap(10);
                    roomDevices.setAlignment(Pos.CENTER);
                    newRoom.getChildren().addAll(roomNameLabel, roomDevices);
                    try {
                        String room_id = dataBase.gettingOnvalueFromTableByAggregatefunction("SELECT id from rooms WHERE roomName = '"+column[j]+"'");
                        
                        Object [] table = dataBase.retrievingTableInArrayOfObject("SELECT id, section_id, deviceNumber, deviceName, room_id, devicePrice, Note FROM `newdevice` WHERE room_id = "+room_id+" and section_id = "+allSection[i].getId());
                   
                for (int m = 0; m < table.length; m++) {
              
                    String [] row =(String[]) table[m];
                    int id = Integer.parseInt(row[0]);
                    int section_id = Integer.parseInt(row[1]);
                    String deviceNumber = row[2];
                    String deviceName = row[3];
                    int roomId = Integer.parseInt(row[4]);
                    float devicePrice = Float.parseFloat(row[5]);
                    String note = row[6];
                    newDevice newOne = new newDevice(id, section_id, deviceNumber, deviceName, roomId, devicePrice, note);
                    devicesInSectionInRoom.add(newOne);
                    
                }
                 
                    
                        for (int k = 0; k <table.length ; k++) {

                            StackPane NewDevice = new StackPane();
                            
                            NewDevice.setMinHeight(120);
                            NewDevice.setMinWidth(130);
                            NewDevice.setAlignment(Pos.CENTER);
                            NewDevice.getStyleClass().add("device-card");
                            setDeviceCardRunning(NewDevice, false);
                            
                            VBox eachDevice = new VBox();
                            eachDevice.getStyleClass().add("device-card-content");
                            eachDevice.setPadding(new Insets(10, 10, 10, 10));
                            eachDevice.setSpacing(10);
                            eachDevice.setAlignment(Pos.CENTER);
                            NewDevice.getChildren().add(eachDevice);
                            Image img = playstation.AppResources.imageFromStoredPath(allSection[i].getImagePath(), "games.png");
                            ImageView view = new ImageView(img);
                            view.setFitHeight(40);
                            view.setFitWidth(40);         
                            eachDevice.getChildren().add(view);
                            Label activeDeviceName = new Label(devicesInSectionInRoom.get(roomNameCounter).getDeviceName());
                            roomNameCounter++;
                            activeDeviceName.setPrefWidth(130);
                            
                            allactivedevicesName.add(activeDeviceName);
                            Label time = new Label("00:00");
                            time.setPrefWidth(160);
                            time.setAlignment(Pos.CENTER);
                            time.setTextAlignment(TextAlignment.CENTER);
                            Button newCustomer = new Button("فتح");
                            newCustomer.getStyleClass().add("device-open-button");
                            allButtonForFollowingButton.add(newCustomer);
                            newCustomer.setOnAction(this);
                            newCustomer.setMinWidth(100);
                            newCustomer.setAlignment(Pos.CENTER);
                            newCustomer.setTextAlignment(TextAlignment.CENTER);
                            time.getStyleClass().add("device-time");
                            activeDeviceName.setPrefWidth(160);
                            activeDeviceName.setAlignment(Pos.CENTER);
                            activeDeviceName.setTextAlignment(TextAlignment.CENTER);
                            activeDeviceName.getStyleClass().add("device-name");
                            eachDevice.getChildren().addAll(time,activeDeviceName,newCustomer);
                            roomDevices.getChildren().add(NewDevice);
                           
                        }
                    
                    }catch (SQLException ex) {
                        Logger.getLogger(contollerOfcontrol.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    vRoomBox.getChildren().add(newRoom);

                }
                
            }

    }
                    
            for (int j = 0; j < allButtonForFollowingButton.size(); j++) {
                if(event.getSource().equals(allButtonForFollowingButton.get(j))&&allButtonForFollowingButton.get(j).getText().equals("فتح")){
                  deviceID = devicesInSectionInRoom.get(j).getId();
                    playerController.currentPlayer = new player(0, devicesInSectionInRoom.get(j).getDeviceName(), "", 0);
                    openNewWindow("following", "الصفحة الحجز");
                  
                }
                else if(event.getSource().equals(allButtonForFollowingButton.get(j))&&allButtonForFollowingButton.get(j).getText().equals("متابعة")){
                 Parent root;
                  deviceID = devicesInSectionInRoom.get(j).getId();

                 try{
                                root = playstation.AppResources.loadResponsiveFXML("following.fxml");
                                Stage stage = new Stage();
                                stage.setTitle("الصفحة الحجز");
                                stage.setScene(playstation.AppResources.scene(root));
                                stage.setMaximized(false);
                                stage.show();
                                
                        } catch (IOException ex) {
                            dataBase.showMessageJOP(ex.getMessage());
                            ex.getMessage();
                            System.out.println(ex.getCause());
                        }
                }
            }
            

    }
    public void openNewWindow(String name , String title){
    Parent root;
        try {
            root = playstation.AppResources.loadResponsiveFXML(name + ".fxml");
                Stage stage = new Stage();
                stage.setTitle(title);
                stage.setScene(playstation.AppResources.scene(root));
                stage.show();
        } catch (IOException ex) {
            dataBase.showMessageJOP(ex.getMessage());
        }
  
    
    }
    
    
    public static void gettingAllRunningDevice(){
        allDevicesRunningNow.clear();
        
      try {
          Object [] table = dataBase.retrievingTableInArrayOfObject("SELECT  Device_id , newdevice.deviceName , startTime , endTime FROM followingdevice JOIN newdevice " +
                  "WHERE followingdevice.Device_id = newdevice.id and stillRunning = 1");

      
            for (int i = 0; i < table.length; i++) {
                
                String [] row  = (String[]) table[i];
                 int DeviceID  = Integer.parseInt(row[0]);
                 String deviceName = row[1];    
                 String startTime = row[2];
                 String endTime   = row[3];
                 RunningDevice newOne = new RunningDevice(DeviceID, deviceName, startTime, endTime);
                 allDevicesRunningNow.add(newOne);
            }
             
      } catch (SQLException ex) {
          dataBase.showMessageJOP(ex.getMessage());
      }
    
    }
    
    
    public void checkStillRunning(){
        lbl_allDevicesIHave.setText(allDecivesNameWeHaveInSystem.length+"");
        lbl_runningDeviceNow.setText(allDevicesRunningNow.size()+"");
        long startNano                      = System.nanoTime();
        getClosedDevices();
        for (int i = 0; i < allDevicesRunningNow.size(); i++) {
            for (int j = 0; j < allactivedevicesName.size(); j++) {
                if(allDevicesRunningNow.get(i).getDeviceName().equals(allactivedevicesName.get(j).getText())){
                    setDeviceCardRunning(allactivedevicesName.get(j).getParent().getParent(), true);
                    ObservableList<Node> childernOfNewDevice = allactivedevicesName.get(j).getParent().getChildrenUnmodifiable();
                    Node changeButton = childernOfNewDevice.get(3);
                    Node changeLabel   = childernOfNewDevice.get(1);
                    Button name           = (Button)changeButton;
                    setDeviceButtonRunning(name, true);
                    Label time             = (Label)changeLabel ;
                    name.setText("متابعة");
                    String startTime = allDevicesRunningNow.get(i).getStartTime();
                    String end = allDevicesRunningNow.get(i).getEndTime();
                    allDevicesRunningNow.get(i).changeTimeEverySecond(allDevicesRunningNow.get(i).getDeviceName(), time );
                }
            }
        }        
        }
    
    public void getClosedDevices(){
    
        for (int i = 0; i < allactivedevicesName.size(); i++) {
            boolean found = false ;
            int index = -1 ;
            for (int j = 0; j < allDevicesRunningNow.size(); j++) {
                if(allactivedevicesName.get(i).equals(allDevicesRunningNow.get(j).getDeviceName())){
                    found = true ;
                    continue;
                }
            }
            if(!found){
             ObservableList<Node> childernOfNewDevice = allactivedevicesName.get(i).getParent().getChildrenUnmodifiable();
                    setDeviceCardRunning(allactivedevicesName.get(i).getParent().getParent(), false);
                    Node changeButton = childernOfNewDevice.get(3);
                    Button name = (Button)changeButton;
                    setDeviceButtonRunning(name, false);
                    name.setText("فتح"); 
                    Node changeLabel = childernOfNewDevice.get(1);
                    Label time = (Label)changeLabel ;
                    time.setText("00:00");
                    name.setText("فتح");
            }
            
        }
    
    }

    private void setDeviceCardRunning(Node card, boolean running) {
        card.getStyleClass().remove("device-card-free");
        card.getStyleClass().remove("device-card-running");
        card.getStyleClass().add(running ? "device-card-running" : "device-card-free");
    }

    private void setDeviceButtonRunning(Button button, boolean running) {
        button.getStyleClass().remove("device-open-button");
        button.getStyleClass().remove("device-follow-button");
        button.getStyleClass().add(running ? "device-follow-button" : "device-open-button");
    }
 
public float[] getDifferenceBetweenTwoTime(String time2, String time1) {

    float[] times = new float[3];

    // لو الوقت جاي بصيغة 12-hour مع AM/PM
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss a");

    try {
        LocalTime t1 = LocalTime.parse(time1, formatter);
        LocalTime t2 = LocalTime.parse(time2, formatter);

        // لو عدينا midnight
        if (t2.isBefore(t1)) {
            t2 = t2.plusHours(24);
        }

        Duration duration = Duration.between(t1, t2);

        times[0] = duration.toHours();                     // hours
        times[1] = (duration.toMinutes() % 60);           // minutes
        times[2] = (duration.getSeconds() % 60);          // seconds

    } catch (Exception e) {
        e.printStackTrace();
    }

    return times;
}
   public void changeTimeEverySecond(String deviceName, Label timeLabel) {

    try {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime now = LocalTime.now();

        String endTimeStr = dataBase.gettingOnvalueFromTableByAggregatefunction(
            "SELECT followingdevice.endTime FROM followingdevice " +
            "JOIN newdevice WHERE followingdevice.Device_id = newdevice.id " +
            "AND newdevice.deviceName = '"+deviceName+"' " +
            "AND followingdevice.stillRunning = 1"
        );

        String startTimeStr = dataBase.gettingOnvalueFromTableByAggregatefunction(
            "SELECT followingdevice.startTime FROM followingdevice " +
            "JOIN newdevice WHERE followingdevice.Device_id = newdevice.id " +
            "AND newdevice.deviceName = '"+deviceName+"' " +
            "AND followingdevice.stillRunning = 1"
        );

        LocalTime startTime = LocalTime.parse(startTimeStr, dtf);

        // الجهاز شغال
        if (endTimeStr.equals("؟")) {

            long[] t = getTimeDifference(startTime, now);
            timeLabel.setText(
                "إلى الآن  س: " + t[0] + "  د: " + t[1] + "  ث: " + t[2]
            );

        } else {
            LocalTime endTime = LocalTime.parse(endTimeStr, dtf);

            long[] t = getTimeDifference(now, endTime);

            timeLabel.setText(
                "متبقي  س: " + t[0] + "  د: " + t[1] + "  ث: " + t[2]
            );

            if (Duration.between(now, endTime).isZero()
                || Duration.between(now, endTime).isNegative()) {

                showFinishDialog(deviceName);
            }
        }

    } catch (Exception ex) {
        dataBase.showMessageJOP(ex.getMessage());
    }
}
   public long[] getTimeDifference(LocalTime from, LocalTime to) {

    // لو عدّينا midnight
    if (to.isBefore(from)) {
        to = to.plusHours(24);
    }

    Duration d = Duration.between(from, to);

    long hours = d.toHours();
    long minutes = d.toMinutes() % 60;
    long seconds = d.getSeconds() % 60;

    return new long[]{hours, minutes, seconds};
}
   private void showFinishDialog(String deviceName) {
    Stage dialog = new Stage();
    Label label = new Label(deviceName + " قد انتهى الوقت");

    label.setFont(Font.font("Times New Roman", FontWeight.BOLD, 25));
    label.setTextFill(Color.BROWN);

    VBox content = new VBox(label);
    content.setAlignment(Pos.CENTER);
    content.setStyle("-fx-background-color: #fff7ed; -fx-padding: 24px;");
    Scene scene = playstation.AppResources.scene(content, 595, 150);

    dialog.setTitle("إشعار جديد");
    dialog.setScene(scene);
    dialog.show();

    playSound();
}
        private void centerStage(Stage stage, double width, double height) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        stage.setX((screenBounds.getWidth() - width) );
        stage.setY((screenBounds.getHeight() - height));
    }
        private void playSound(){
      try {
          Clip audioClip = playstation.AppAudio.openClip("timeOut.mp3", null);
          audioClip.start();
      } catch (UnsupportedAudioFileException ex) {
          Logger.getLogger(contollerOfcontrol.class.getName()).log(Level.SEVERE, null, ex);
      } catch (IOException ex) {
          Logger.getLogger(contollerOfcontrol.class.getName()).log(Level.SEVERE, null, ex);
      } catch (LineUnavailableException ex) {
          Logger.getLogger(contollerOfcontrol.class.getName()).log(Level.SEVERE, null, ex);
      }
        }
    public void checkNotRunning(){

//            if(running.length == 0){
//            for (int i = 0; i < allactivedevicesName.size(); i++) {
//                ObservableList<Node> childernOfNewDevice = allactivedevicesName.get(i).getParent().getChildrenUnmodifiable();
//                    allactivedevicesName.get(i).getParent().setStyle("-fx-background-color:#7952B3;"+"-fx-background-radius: 20px;");
//                    Node changeButton = childernOfNewDevice.get(3);
//                    Button name = (Button)changeButton;
//                    name.setText("فتح");    
//            }
//        
//        }
             
        }
         public void openTableWindo(){
               openNewWindow("tables", "الطاولات");
     
    }
         
    public Calendar minisorAddTime(int minints){
                Calendar now = Calendar.getInstance();
                SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");
                now.setTime(new Date());
                now.add(Calendar.MINUTE, minints);
                return now ;
    
    }
     public void openReceiveMoney(){
         
         openNewWindow("receivingMoneyFrom", "استلام نقود ضمن الحساب");
     
     }
     
    
     public void openLiveWindow(){
           
            Parent root;
        try {
            root = playstation.AppResources.loadResponsiveFXML("liveReceipt.fxml");
                Stage stage = new Stage();
                stage.setTitle("فاتورة بيع مباشر");
                stage.setScene(playstation.AppResources.scene(root));
                stage.show();
        } catch (IOException ex) {
            dataBase.showMessageJOP(ex.getMessage());
        }

           
    }
        
}
                
