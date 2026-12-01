package playstation;

import java.io.InputStream;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.DefaultJasperReportsContext;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;

public final class AppReports {

    private static final String REPORT_PATH = "/playstation/reports/";

    static {
        DefaultJasperReportsContext context = DefaultJasperReportsContext.getInstance();
        context.setProperty(
                "net.sf.jasperreports.compiler.java",
                "net.sf.jasperreports.engine.design.JRJavacCompiler"
        );
        context.setProperty(
                "net.sf.jasperreports.compiler.classpath",
                System.getProperty("java.class.path")
        );
    }

    private AppReports() {
    }

    public static JasperDesign loadDesign(String fileName) throws JRException {
        String path = REPORT_PATH + fileName;
        InputStream reportStream = AppReports.class.getResourceAsStream(path);
        if (reportStream == null) {
            throw new JRException("Missing Jasper report resource: " + path);
        }
        return JRXmlLoader.load(reportStream);
    }

    public static JasperPrint fillReport(JasperReport report, Map<String, Object> parameters) throws JRException {
        Map<String, Object> reportParameters = parameters == null ? new HashMap<>() : parameters;
        addShopInfo(reportParameters);
        return JasperFillManager.fillReport(report, reportParameters, dataBase.setConnectionReport());
    }

    public static void addShopInfo(Map<String, Object> parameters) {
        String companyName = "";
        String address = "";
        String contact = "";
        try {
            String[] shopData = dataBase.retrievingRowIntableInArray(
                    "SELECT company_name, address, tel FROM companydata WHERE id = 1"
            );
            companyName = valueAt(shopData, 0);
            address = valueAt(shopData, 1);
            contact = valueAt(shopData, 2);
        } catch (SQLException | RuntimeException ex) {
            // Report generation should continue even if optional shop data cannot be read.
        }

        putIfPresent(parameters, "companyName", companyName);
        putIfPresent(parameters, "P_companyName", companyName);
        putIfPresent(parameters, "shopName", companyName);
        putIfPresent(parameters, "address", address);
        putIfPresent(parameters, "contact", contact);
        putIfPresent(parameters, "contacts", contact);
        putIfPresent(parameters, "p_address", address);
        putIfPresent(parameters, "p_contact", contact);
        putIfPresent(parameters, "shopInfoLine", joinShopInfo(address, contact));
    }

    private static String valueAt(String[] values, int index) {
        if (values == null || index >= values.length || values[index] == null) {
            return "";
        }
        return values[index];
    }

    private static void putIfPresent(Map<String, Object> parameters, String key, String value) {
        if (value != null && !value.trim().isEmpty()) {
            parameters.put(key, value);
        }
    }

    private static String joinShopInfo(String address, String contact) {
        if (address == null || address.trim().isEmpty()) {
            return contact == null ? "" : contact;
        }
        if (contact == null || contact.trim().isEmpty()) {
            return address;
        }
        return address + " - " + contact;
    }
}
