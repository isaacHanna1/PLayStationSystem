/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package playstation.controller;

import playstation.dataBase;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import net.sf.jasperreports.engine.DefaultJasperReportsContext;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

import java.time.ZoneId;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.design.JasperDesign;
/**
 * FXML Controller class
 *
 * @author Seha
 */
public class ProductSalesAndRevenueAnalysisController implements Initializable {

    @FXML
    private DatePicker datePicker_from;
    @FXML
    private DatePicker datePicker_to;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
      datePicker_from.setValue(LocalDate.now());
      datePicker_to.setValue(LocalDate.now());
    }    
    
    
public void printReport() {
    System.out.println("I'm called");
    LocalDate startTime = datePicker_from.getValue();
    LocalDate endTime = datePicker_to.getValue();

    try {
        DefaultJasperReportsContext.getInstance().setProperty(
                "net.sf.jasperreports.compiler.java",
                "net.sf.jasperreports.engine.design.JRJavacCompiler");

        // Parameters for the report
        Map<String, Object> parameters = new HashMap<>();
        
        // Convert LocalDate to java.util.Date
        Date startDate = Date.from(startTime.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date endDate = Date.from(endTime.atStartOfDay(ZoneId.systemDefault()).toInstant());

        parameters.put("startDate", startDate);
        parameters.put("endDate", endDate);

        JasperDesign jd = playstation.AppReports.loadDesign("final_revenue.jrxml");
        JasperReport js = JasperCompileManager.compileReport(jd);
        JasperPrint jp = playstation.AppReports.fillReport(js, parameters);
        JasperViewer.viewReport(jp, false);

    } catch (JRException ex) {
        dataBase.showMessageJOP(ex.getMessage());
    }
}
        
    
    }

