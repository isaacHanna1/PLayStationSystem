package playstation;

import javafx.beans.binding.Bindings;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public final class ResponsiveView {

    private static final double DEFAULT_WIDTH = 800;
    private static final double DEFAULT_HEIGHT = 600;

    private ResponsiveView() {
    }

    public static Parent wrap(Parent content) {
        double designWidth = designWidth(content);
        double designHeight = designHeight(content);

        if (content instanceof Region) {
            Region region = (Region) content;
            region.setMinSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
            region.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        }

        Group scaledContent = new Group(content);
        StackPane wrapper = new StackPane(scaledContent);
        wrapper.setPrefSize(designWidth, designHeight);

        scaledContent.scaleXProperty().bind(Bindings.divide(wrapper.widthProperty(), designWidth));
        scaledContent.scaleYProperty().bind(Bindings.divide(wrapper.heightProperty(), designHeight));

        return wrapper;
    }

    private static double designWidth(Parent content) {
        if (content instanceof Region) {
            double prefWidth = ((Region) content).getPrefWidth();
            if (prefWidth > 0) {
                return prefWidth;
            }
        }
        double boundsWidth = content.getLayoutBounds().getWidth();
        return boundsWidth > 0 ? boundsWidth : DEFAULT_WIDTH;
    }

    private static double designHeight(Parent content) {
        if (content instanceof Region) {
            double prefHeight = ((Region) content).getPrefHeight();
            if (prefHeight > 0) {
                return prefHeight;
            }
        }
        double boundsHeight = content.getLayoutBounds().getHeight();
        return boundsHeight > 0 ? boundsHeight : DEFAULT_HEIGHT;
    }
}
