package it.unicam.cs.followme.app;

import it.unicam.cs.followme.model.Coordinates;
import it.unicam.cs.followme.model.Robot;
import it.unicam.cs.followme.model.shape.CircleShape;
import it.unicam.cs.followme.model.shape.RectangleShape;
import it.unicam.cs.followme.model.shape.Shape;
import it.unicam.cs.followme.controller.Controller;
import it.unicam.cs.followme.utilities.FollowMeParserException;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * JavaFX controller dell'app.
 */
public class RobotsAppController {

    public static final int WIDTH = 800;

    public static final int HEIGHT = 600;

    @FXML
    private AnchorPane field;

    @FXML
    private Button clearButton;

    @FXML
    private Button uploadProgramButton;

    @FXML
    private Button uploadShapesCommand;

    @FXML
    private Button nextStepButton;

    @FXML
    private Button scrollLeft;

    @FXML
    private Button scrollRight;

    @FXML
    private Button scrollUp;

    @FXML
    private Button scrollDown;

    private Group robots;

    private List<Label> r;

    private List<javafx.scene.shape.Shape> shapes;
    private final Controller<Robot, Coordinates> controller = Controller.getRobotsController();

    private double offsetX;

    private double offsetY;

    /**
     * Metodo usato per inizializzare questo controller.
     */
    public void initialize(){
        r = new ArrayList<>();
        shapes = new ArrayList<>();
        this.offsetX = 0;
        this.offsetY = 0;
        field.setPrefSize(800, 750);
        field.setBackground(new Background(new BackgroundFill(Color.WHITE, CornerRadii.EMPTY, Insets.EMPTY)));
        field.setBorder(new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderStroke.THIN)));
        clipChildren(field, RobotsAppController.WIDTH, 550);
    }


    /**
     *Metodo usato per gestire un comando clear.
     * @param event triggering event.
     */
    @FXML
    private void onClearCommand(Event event){
        clear();
    }

    /**
     * Elimina tutti i robot e tutte le figure.
     */
    private void clear(){
        this.field.getChildren().clear();
        this.robots = null;
        this.r.clear();
        this.controller.clear();
    }

    /**
     * Metodo usato per gestire un comando di apertura file contenente un programma.
     * @param event triggering event.
     */
    @FXML
    private void onProgramCommand(Event event){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Program File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Txt Files", "*.txt"),
                new FileChooser.ExtensionFilter("All Files", "*.*"));
        File selectedFile = fileChooser.showOpenDialog(((Node) event.getSource()).getScene().getWindow());
        if (selectedFile != null) {
            try {
                controller.createRobots(selectedFile);
                drawRobots();
            } catch (IOException | FollowMeParserException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error with the file containing the program");
                alert.setHeaderText(e.getMessage());
                alert.show();
            }
        }
    }


    /**
     * Metodo usato per gestire un comando di apertura file contenente la descrizione delle figure.
     * @param event triggering event.
     */
    @FXML
    private void onShapeCommand(Event event){
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Shapes File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Txt Files", "*.txt"),
                new FileChooser.ExtensionFilter("All Files", "*.*"));
        File selectedFile = fileChooser.showOpenDialog(((Node) event.getSource()).getScene().getWindow());
        if (selectedFile != null) {
            try {
                clear();
                controller.createShapes(selectedFile);
                drawShapes();
            } catch (IOException | FollowMeParserException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error with the file of the shapes");
                alert.setHeaderText(e.getMessage());
                alert.show();
            }
        }
    }

    /**
     * Metodo usato per gestire un comando di nextStep.
     * @param event triggering event.
     */
    @FXML
    private void onNextStepCommand(Event event){
        onNextStep();
    }

    /**
     * Effettua un nextStep sull'ambiente tramite il controller dell'app e aggiorna la visualizzazione dei robot
     */
    private void onNextStep(){
        controller.forwardStep();
        drawRobots();
    }

    /**
     * Metodo usato per gestire il comando di scroll a sinistra.
     * @param event triggering event.
     */
    @FXML
    private void onScrollLeft(Event event){
        scrollLeft();
    }

    /**
     * Sposta a sinistra i robot e le figure di 10, memorizzando l'offset.
     */
    private void scrollLeft(){
        this.offsetX += 10;
        drawShapes();
        drawRobots();
    }

    /**
     * Metodo usato per gestire il comando di scroll a destra.
     * @param event triggering event.
     */
    @FXML
    private void onScrollRight(Event event){
        scrollRight();
    }

    /**
     * Sposta a destra i robot e le figure di 10, memorizzando l'offset.
     */
    private void scrollRight(){
        this.offsetX -= 10;
        drawShapes();
        drawRobots();
    }

    /**
     * Metodo usato per gestire il comando di scroll verso l'alto.
     * @param event triggering event.
     */
    @FXML
    private void onScrollUp(Event event){
        scrollUp();
    }

    /**
     * Sposta in alto i robot e le figure di 10, memorizzando l'offset.
     */
    private void scrollUp(){
        this.offsetY += 10;
        drawShapes();
        drawRobots();
    }

    /**
     * Metodo usato per gestire il comando di scroll verso l'alto.
     * @param event triggering event.
     */
    @FXML
    private void onScrollDown(Event event){
        scrollDown();
    }

    /**
     * Sposta in basso i robot e le figure di 10, memorizzando l'offset.
     */
    private void scrollDown(){
        this.offsetY -= 10;
        drawShapes();
        drawRobots();
    }

    /**
     * Metodo usato per gestire un key event.
     * @param event triggering event.
     */
    @FXML
    private void onKeyPressed(KeyEvent event){
        if (event.getCode() == KeyCode.UP) {
            scrollUp();
        }
        if (event.getCode() == KeyCode.DOWN) {
            scrollDown();
        }
        if (event.getCode() == KeyCode.LEFT) {
            scrollLeft();
        }
        if (event.getCode() == KeyCode.RIGHT) {
            scrollRight();
        }
        if (event.getCode() == KeyCode.N) {
            onNextStep();
        }
    }


    /**
     * Rappresenta i robot.
     */
    private void drawRobots() {
        this.field.getChildren().removeAll(r);
        this.r.clear();
        List<Robot> list = controller.getRobots();
        r = list.stream().map(robot -> {
            Label l = new Label(robot.getLabel(), new Circle(3, Color.RED));
            l.setLayoutX(controller.getCoordinates(robot).getX() + offsetX);
            l.setLayoutY(controller.getCoordinates(robot).getY() + offsetY);
            return l;
        }).collect(Collectors.toList());
        robots = new Group();
        r.stream().forEach(rob->robots.getChildren().add(rob));
        this.field.getChildren().addAll(r);
    }

    /**
     * Rappresenta le figure.
     */
    private void drawShapes(){
        this.field.getChildren().removeAll(shapes);
        shapes.clear();
        List<Shape<Coordinates>> s = controller.getShapes();
        shapes.addAll(s.stream()
                .filter(sh -> (sh instanceof CircleShape))
                .map(sh -> new Circle(sh.getCenter().getX() + offsetX,
                        sh.getCenter().getY() + offsetY, sh.getDimensions()[0])).collect(Collectors.toList()));
        shapes.addAll(s.stream()
                .filter(sh -> (sh instanceof RectangleShape))
                .map(sh -> new Rectangle(sh.getCenter().getX() + offsetX - sh.getDimensions()[0]/2,
                        sh.getCenter().getY() + offsetY - sh.getDimensions()[1], sh.getDimensions()[0], sh.getDimensions()[1]))
                .collect(Collectors.toList()));
        this.shapes.stream().forEach(shape -> shape.setOpacity(0.3));
        this.field.getChildren().addAll(shapes);
    }

    /**
     * Non mostra i children della specificata Region fuori dalla dimensione della Region.
     *JavaFx non offre questa funzione, quindi è implmentata in questo metodo.
     *
     * @param region la regione.
     * @param w la larghezza della regione in cui mostrare i children.
     * @param h l'altezza della regione in cui mostrare i children.
     */
    private static void clipChildren(Region region, double w, double h) {

        final Rectangle outputClip = new Rectangle();
        outputClip.setWidth(w);
        outputClip.setHeight(h);
        region.setClip(outputClip);
    }




}
