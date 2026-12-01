package playstation;

import java.io.File;
import java.net.URL;
import java.util.Objects;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.geometry.NodeOrientation;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ButtonBase;
import javafx.scene.control.ComboBoxBase;
import javafx.scene.control.Control;
import javafx.scene.control.Labeled;
import javafx.scene.control.TextInputControl;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public final class AppResources {

    private static final String FXML_PATH = "/playstation/fxml/";
    private static final String IMAGE_PATH = "/playstation/images/";
    private static final String THEME_PATH = "/playstation/app-theme.css";
    private static final String APP_FONT_FAMILY = "Segoe UI";

    private AppResources() {
    }

    public static URL fxml(String fileName) {
        return resource(FXML_PATH + fileName);
    }

    public static Parent loadFXML(String fileName) throws IOException {
        Parent root = FXMLLoader.load(fxml(fileName));
        applyTheme(root);
        return root;
    }

    public static Parent loadResponsiveFXML(String fileName) throws IOException {
        return ResponsiveView.wrap(loadFXML(fileName));
    }

    public static URL imageUrl(String fileName) {
        return resource(IMAGE_PATH + fileName);
    }

    public static Image image(String fileName) {
        return new Image(imageUrl(fileName).toExternalForm());
    }

    public static Image imageFromStoredPath(String storedPath, String fallbackFileName) {
        if (storedPath != null && !storedPath.trim().isEmpty()) {
            File file = new File(storedPath);
            if (file.isFile()) {
                return new Image(file.toURI().toString());
            }

            String fileName = fileNameFromPath(storedPath);
            URL bundledImage = AppResources.class.getResource(IMAGE_PATH + fileName);
            if (bundledImage != null) {
                return new Image(bundledImage.toExternalForm());
            }
        }

        return image(fallbackFileName);
    }

    public static Scene scene(Parent root) {
        Scene scene = new Scene(root);
        applyTheme(scene);
        return scene;
    }

    public static Scene scene(Parent root, double width, double height) {
        Scene scene = new Scene(root, width, height);
        applyTheme(scene);
        return scene;
    }

    public static void applyTheme(Parent root) {
        String theme = themeStylesheet();
        root.getStylesheets().remove(theme);
        root.getStylesheets().add(0, theme);
        normalizeArabicControls(root);
    }

    public static void applyTheme(Scene scene) {
        String theme = themeStylesheet();
        scene.getStylesheets().remove(theme);
        scene.getStylesheets().add(0, theme);
        if (scene.getRoot() != null) {
            normalizeArabicControls(scene.getRoot());
        }
    }

    public static String themeStylesheet() {
        return resource(THEME_PATH).toExternalForm();
    }

    private static URL resource(String path) {
        return Objects.requireNonNull(
                AppResources.class.getResource(path),
                "Missing application resource: " + path
        );
    }

    private static String fileNameFromPath(String path) {
        String normalizedPath = path.replace('\\', '/');
        int lastSlash = normalizedPath.lastIndexOf('/');
        return lastSlash >= 0 ? normalizedPath.substring(lastSlash + 1) : normalizedPath;
    }

    private static void normalizeArabicControls(Node node) {
        if (node == null) {
            return;
        }

        if (node.getNodeOrientation() == NodeOrientation.INHERIT) {
            node.setNodeOrientation(NodeOrientation.RIGHT_TO_LEFT);
        }

        if (node instanceof Labeled) {
            normalizeLabeled((Labeled) node);
        } else if (node instanceof TextInputControl) {
            normalizeTextInput((TextInputControl) node);
        } else if (node instanceof ComboBoxBase) {
            normalizeControl((Control) node, 42);
        } else if (node instanceof Control) {
            normalizeControl((Control) node, 0);
        }

        if (node instanceof Parent) {
            for (Node child : ((Parent) node).getChildrenUnmodifiable()) {
                normalizeArabicControls(child);
            }
        }
    }

    private static void normalizeLabeled(Labeled labeled) {
        labeled.setFont(arabicFont(labeled.getFont()));
        labeled.setTextAlignment(TextAlignment.CENTER);
        if (hasText(labeled)) {
            labeled.setWrapText(true);
        }
        if (labeled instanceof ButtonBase && hasText(labeled)) {
            normalizeControl((Control) labeled, 42);
        }
    }

    private static void normalizeTextInput(TextInputControl textInput) {
        textInput.setFont(arabicFont(textInput.getFont()));
        normalizeControl(textInput, 38);
    }

    private static void normalizeControl(Control control, double minHeight) {
        if (minHeight <= 0) {
            return;
        }
        if (control.getPrefHeight() > 0 && control.getPrefHeight() < minHeight) {
            control.setPrefHeight(minHeight);
        }
        if (control.getMinHeight() < minHeight) {
            control.setMinHeight(minHeight);
        }
    }

    private static Font arabicFont(Font currentFont) {
        double size = currentFont == null || currentFont.getSize() <= 0 ? 14 : currentFont.getSize();
        boolean bold = currentFont != null && currentFont.getStyle() != null
                && currentFont.getStyle().toLowerCase().contains("bold");
        return Font.font(APP_FONT_FAMILY, bold ? FontWeight.BOLD : FontWeight.NORMAL, size);
    }

    private static boolean hasText(Labeled labeled) {
        return labeled.getText() != null && !labeled.getText().trim().isEmpty();
    }
}
