/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import javafx.embed.swing.JFXPanel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import playstation.controller.contollerOfcontrol;
import playstation.dataBase;

/**
 *
 * @author Seha
 */
public class RunningDevice implements LineListener{
    
    private int deviceID ;
    private String deviceName ; 
    private String startTime ; 
    private String endTime ; 
    private int isRunning ;
    int seccond ;
    boolean playCompleted;
    boolean notifiedFlag;
    public RunningDevice(int deviceID, String deviceName, String startTime, String endTime ) {
        this.deviceID           = deviceID;
        this.deviceName        = deviceName;
        this.startTime          = startTime;
        this.endTime             = endTime;
        this.isRunning          = 1;
        seccond                     = 0 ;
        notifiedFlag             = false;
    }
    

    public int getDeviceID() {
        return deviceID;
    }

    public void setDeviceID(int deviceID) {
        this.deviceID = deviceID;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public int getIsRunning() {
        return isRunning;
    }

    public void setIsRunning(int isRunning) {
        this.isRunning = isRunning;
    }

    public boolean isNotifiedFlag() {
        return notifiedFlag;
    }

    public void setNotifiedFlag(boolean notifiedFlag) {
        this.notifiedFlag = notifiedFlag;
    }


public long[] getSignedTimeDifference(LocalTime from, LocalTime to) {

    Duration d = Duration.between(from, to); // ممكن تكون سالبة

    long totalSeconds = d.getSeconds();
    long sign = totalSeconds < 0 ? -1 : 1;
    totalSeconds = Math.abs(totalSeconds);

    long hours = totalSeconds / 3600;
    long minutes = (totalSeconds % 3600) / 60;
    long seconds = totalSeconds % 60;

    return new long[]{
        sign * hours,
        sign * minutes,
        sign * seconds
    };
}        
        
    
public void changeTimeEverySecond(String deviceName, Label timeLabel) {

    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");

    LocalTime now = LocalTime.now();
    LocalTime start = LocalTime.parse(startTime, dtf);
    if (endTime.equals("؟")) {
        long[] t = getSignedTimeDifference(start, now);
        timeLabel.setText(
            "إلى الآن  س: " + Math.abs(t[0]) +
            "  د: " + Math.abs(t[1]) +
            "  ث: " + Math.abs(t[2])
        );
        return;
    }
    // 🔹 لو له وقت نهاية
    LocalTime end = LocalTime.parse(endTime, dtf);
    long[] t = getSignedTimeDifference(now, end);
    if (t[0] < 0 || t[1] < 0 || t[2] < 0) {
        timeLabel.setText(
            "متأخر  س: " + Math.abs(t[0]) +
            "  د: " + Math.abs(t[1]) +
            "  ث: " + Math.abs(t[2])
        );
        if (!notifiedFlag) {
            notifiedFlag = true;
            showNotification(deviceName);
            playSound("buzer");
        }
    } 
    // ✅ متبقي
    else {
        timeLabel.setText(
            "متبقي  س: " + t[0] +
            "  د: " + t[1] +
            "  ث: " + t[2]
        );
    }
}
private void showNotification(String deviceName) {

    Stage stage = new Stage();
    stage.setTitle("إشعار");

    Label label = new Label(deviceName + " انتهى وقته");
    label.setFont(new Font(24));
    label.setStyle("-fx-text-fill: white;");

    Button btn = new Button("إخفاء");
    btn.setFont(new Font(18));
    btn.setOnAction(e -> stage.close());

    VBox box = new VBox(label, btn);
    box.setSpacing(20);
    box.setAlignment(Pos.CENTER);
    box.setStyle("-fx-background-color: #444941;");
    box.setPrefSize(650, 150);

    stage.setScene(playstation.AppResources.scene(box));
    stage.show();
}
        private void centerStage(Stage stage, double width, double height) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        stage.setX((screenBounds.getWidth()) );
        stage.setY((screenBounds.getHeight()));
        stage.centerOnScreen();
    }
        private void playSound(String nameOfMusic){
            try{
                
        try {
            playCompleted = false;
            Clip audioClip = playstation.AppAudio.openClip(nameOfMusic + ".wav", this);
            audioClip.start();
             
            while (!playCompleted) {
                // wait for the playback completes
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }
             
            audioClip.close();
             
        } catch (UnsupportedAudioFileException ex) {
            System.out.println("The specified audio file is not supported.");
            ex.printStackTrace();
        } catch (LineUnavailableException ex) {
            System.out.println("Audio line for playing back is unavailable.");
            ex.printStackTrace();
        } catch (IOException ex) {
            System.out.println("Error playing the audio file.");
            ex.printStackTrace();
        }
            }
            catch(Exception ex){
            dataBase.showMessageJOP(ex.getMessage());
            }
}

    @Override
    public void update(LineEvent event) {

                LineEvent.Type type = event.getType();
         
        if (type == LineEvent.Type.START) {
            System.out.println("Playback started.");
             
        } else if (type == LineEvent.Type.STOP) {
            playCompleted = true;
            System.out.println("Playback completed.");
        }

    }
        
        
}
