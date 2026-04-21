import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import java.util.ArrayList;

public class GadgetShop extends Application {
    // Output areas for logs and purchased items
    private final TextArea logArea = new TextArea();
    private final TextArea boughtArea = new TextArea();
    
    // Lists to store available gadgets and purchased items
    private final ArrayList<Gadget> gadget = new ArrayList<>();
    private final ArrayList<Gadget> boughtItems = new ArrayList<>();

    // Counter for numbering displayed itemsfrom 1 instead of 0 makes it easier for the user to select the rigt index
    private int itemCount = 1;

    @Override
    public void start(Stage stage) {

        // ===== MAIN LAYOUT =====
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        //TOP  BUTTONS
        Button phoneButton = new Button("Phone"); //adding buttons to the top to let the user decide what they want to do on the GUI
        Button mp3Button = new Button("MP3");
        Button boughtButton = new Button("Bought");
        Button exitButton = new Button("Exit");
        Button themeToggle = new Button("🌙 Dark Mode");

        //DARK MODE TOGGLE
        final boolean[] darkMode = {false};// 

        themeToggle.setOnAction(e -> {
            darkMode[0] = !darkMode[0];

            if (darkMode[0]) {
                // Apply dark theme styles
                root.setStyle("-fx-background-color:#2b2b2b;");
                logArea.setStyle("-fx-control-inner-background:#1e1e1e; -fx-text-fill:white;");
                boughtArea.setStyle("-fx-control-inner-background:#1e1e1e; -fx-text-fill:white;");
                themeToggle.setText("☀Light Mode");
            } else {
                // Reset to default theme
                root.setStyle("");
                logArea.setStyle("");
                boughtArea.setStyle("");
                themeToggle.setText("🌙 Dark Mode");
            }
        });

        //PHONE AND MP3 CONTROLS 
        Button addPhoneButton = new Button("Add Phone");
        Button callButton = new Button("Make Call");
        Button historyButton = new Button("Show Call History");
        Button addCreditButton = new Button("Add Credit");
        Button clearPhoneButton = new Button("Clear");
        
        Button addMP3Button = new Button("Add MP3");
        Button clearMP3Button = new Button("Clear");
        Button downloadButton = new Button("Download Music");
        Button deleteMusicButton = new Button("Delete Music");
        Button showMusicButton = new Button("Show Music");

        // ===== GENERAL CONTROLS =====
        Button showAllButton = new Button("Show All");
        Button clearLogButton = new Button("Clear Log");

        // Top navigation layout
        HBox buttonRow = new HBox(10, phoneButton, mp3Button, boughtButton, //the Hbox means that i am creatig a horizontal box and how the items willbe order, these are going from left -> Right
                showAllButton, clearLogButton, themeToggle, exitButton);

        //PHONE INPUT FIELDS----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        TextField modelP = new TextField();
        TextField priceP = new TextField();
        TextField weightP = new TextField();
        TextField sizeP = new TextField();
        TextField creditP = new TextField();
        TextField itemNumberField = new TextField();
        TextField phoneNumberField = new TextField(); //the Hbox means that i am creatig a horizontal box and how the items willbe order, these are going from left -> Right
        TextField durationField = new TextField();
        TextField addCreditField = new TextField();
        // Phone buttons layout
        HBox phoneButtons = new HBox(10,
                addPhoneButton, callButton, historyButton,
                addCreditButton, clearPhoneButton);
        // Phone view layout
        VBox phoneView = new VBox(5,
                new Label("Model:"), modelP,
                new Label("Price:"), priceP,
                new Label("Weight:"), weightP,
                new Label("Size:"), sizeP,
                new Label("Credit:"), creditP,
                new Label("Phone Index:"), itemNumberField, //the Vbox means that i am creatig a Vertical box and how the items willbe order, these are going from Top -> Bottom
                new Label("Phone Number:"), phoneNumberField,
                new Label("Duration (mins):"), durationField,
                new Label("Add Credit:"), addCreditField,
                phoneButtons);

        //MP3 INPUT FIELDS------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        TextField modelM = new TextField();
        TextField priceM = new TextField();
        TextField weightM = new TextField();
        TextField sizeM = new TextField();
        TextField memoryM = new TextField();
        TextField mp3IndexField = new TextField();
        TextField musicSizeField = new TextField();
        // MP3 buttons layout
        HBox mp3Buttons = new HBox(10,
                addMP3Button, downloadButton,
                deleteMusicButton, showMusicButton, clearMP3Button);
        // MP3 view layout
        VBox mp3View = new VBox(5,
                new Label("Model:"), modelM,
                new Label("Price:"), priceM,
                new Label("Weight:"), weightM,
                new Label("Size:"), sizeM,
                new Label("Memory:"), memoryM,
                new Label("MP3 Index:"), mp3IndexField,
                new Label("Music Size (MB):"), musicSizeField,
                mp3Buttons
        );

        //BOUGHT ITEMS VIEW-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        TextField buyIndexField = new TextField();
        Button buyButton = new Button("Buy Item");
        boughtArea.setEditable(false); // stating anything in the log area cannont be changed by the userno matter what
        VBox boughtView = new VBox(10,
                new Label("Enter Item Index to Buy:"),
                buyIndexField,
                buyButton,
                new Label("Bought Items:"),
                boughtArea);

        //VIEW SWITCHING--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        StackPane mainArea = new StackPane(phoneView, mp3View, boughtView);

        mp3View.setVisible(false);
        boughtView.setVisible(false);

        // Switch to phone because phones button is pressed
        phoneButton.setOnAction(e -> { // e-> mean on event 
            phoneView.setVisible(true);//only the phone code  will show 
            mp3View.setVisible(false);// visibility if mp3 and bought will not show 
            boughtView.setVisible(false);
        });
        // Switch to MP3 because Mp3 button is pressed
        mp3Button.setOnAction(e -> {
            phoneView.setVisible(false);
            mp3View.setVisible(true);
            boughtView.setVisible(false);
        });
        // Switch to Bought Items because Bought Items button is pressed
        boughtButton.setOnAction(e -> {
            phoneView.setVisible(false);
            mp3View.setVisible(false);
            boughtView.setVisible(true);
        });

        // BUY ITEM LOGIC-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        buyButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(buyIndexField.getText()) - 1;
                Gadget g = gadget.get(index);
                boughtItems.add(g);//adding the bought item to the bought array
                gadget.remove(index);//removing the bought item from the  gadget array
                boughtArea.appendText("Bought: " + g + "\n"); // removal of the bought time
                logArea.appendText("Item purchased\n");
            } catch (Exception ex) {
                logArea.appendText("Invalid buy\n");
            }
        });

        //PHONE FUNCTIONALITY---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        // Clear phone inputs
        clearPhoneButton.setOnAction(e -> {
            modelP.clear(); priceP.clear(); weightP.clear(); sizeP.clear();
            creditP.clear(); itemNumberField.clear(); phoneNumberField.clear();
            durationField.clear(); addCreditField.clear();
        });
        // Add new phone to list
        addPhoneButton.setOnAction(e -> {
            try { // run the code and if an error shows up handle it
                Phone p = new Phone(
                        modelP.getText(),
                        Double.parseDouble(priceP.getText()),
                        Integer.parseInt(weightP.getText()),
                        sizeP.getText(),
                        Integer.parseInt(creditP.getText()));

                gadget.add(p);
                logArea.appendText(itemCount++ + ". [PHONE] " + p + "\n");

            } catch (Exception ex) { //error has shown up,how should i deal with this error 
                logArea.appendText("Invalid phone or empty field\n");
            }
        });
        // Make a phone call
        callButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(itemNumberField.getText()) - 1;

                if (gadget.get(index) instanceof Phone p) {
                    p.makeCall(phoneNumberField.getText(),
                            Integer.parseInt(durationField.getText()));

                    logArea.appendText("Call made. Credit: " + p.getCredit() + "\n");
                }

            } catch (Exception ex) {
                logArea.appendText("Invalid call\n");
            }
        });
        // Add credit to phone
        addCreditButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(itemNumberField.getText()) - 1;

                if (gadget.get(index) instanceof Phone p) {
                    p.addCredit(Integer.parseInt(addCreditField.getText()));
                    logArea.appendText("Credit added: " + p.getCredit() + "\n");
                }

            } catch (Exception ex) {
                logArea.appendText("Invalid credit\n");
            }
        });
        // Show call history
        historyButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(itemNumberField.getText()) - 1;

                if (gadget.get(index) instanceof Phone p) {
                    logArea.appendText("=== CALL HISTORY FOR: " + p.getModel() + " ===\n");
                    logArea.appendText(p.showCallHistory());
                } else {
                    logArea.appendText("Not a phone\n");
                }

            } catch (Exception ex) {
                logArea.appendText("Invalid history\n");
            }
        });
        //MP3 FUNCTIONALITY-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        clearMP3Button.setOnAction(e -> {
            modelM.clear(); priceM.clear(); weightM.clear(); sizeM.clear();
            memoryM.clear(); mp3IndexField.clear(); musicSizeField.clear();
        });

        // Add MP3 player
        addMP3Button.setOnAction(e -> {
            try {
                MP3 m = new MP3(
                        modelM.getText(),
                        Double.parseDouble(priceM.getText()),
                        Integer.parseInt(weightM.getText()),
                        sizeM.getText(),
                        Integer.parseInt(memoryM.getText())
                );

                gadget.add(m);
                logArea.appendText(itemCount++ + ". [MP3] " + m + "\n");

            } catch (Exception ex) {
                logArea.appendText("Invalid MP3\n");
            }
        });
        // Download music to MP3
        downloadButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(mp3IndexField.getText()) - 1;

                if (gadget.get(index) instanceof MP3 m) {
                    logArea.appendText(m.downloadMusic(
                            Integer.parseInt(musicSizeField.getText())) + "\n");
                }

            } catch (Exception ex) {
                logArea.appendText("Invalid download\n");
            }
        });
        // Delete music
        deleteMusicButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(mp3IndexField.getText()) - 1;

                if (gadget.get(index) instanceof MP3 m) {
                    logArea.appendText(m.deleteMusic(
                            Integer.parseInt(musicSizeField.getText())) + "\n");
                }

            } catch (Exception ex) {
                logArea.appendText("Invalid delete\n");
            }
        });
        // Show stored music
        showMusicButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(mp3IndexField.getText()) - 1;

                if (gadget.get(index) instanceof MP3 m) {
                    logArea.appendText("=== MUSIC ON: " + m.getModel() + " ===\n");
                    logArea.appendText(m.showMusic() + "\n");
                } else {
                    logArea.appendText("Not an MP3 player\n");
                }

            } catch (Exception ex) {
                logArea.appendText("Invalid show\n");
            }
        });
        // ===== SHOW ALL GADGETS =====
        showAllButton.setOnAction(e -> {
            logArea.appendText("=== ALL GADGETS ===\n");

            for (int i = 0; i < gadget.size(); i += i) {
                Gadget g = gadget.get(i);

                if (g instanceof Phone) {
                    logArea.appendText((i + 1) + ". [PHONE] " + g + "\n");
                } else if (g instanceof MP3) {
                    logArea.appendText((i + 1) + ". [MP3] " + g + "\n");
                } else {
                    logArea.appendText((i + 1) + ". " + g + "\n");
                }
            }
        });
        // Clear log output
        clearLogButton.setOnAction(e -> logArea.clear());
        // Exit application
        exitButton.setOnAction(e -> stage.close());
        // Add UI elements to scene
        root.getChildren().addAll(buttonRow, mainArea, logArea);
        stage.setScene(new Scene(root, 600, 750));//setting of how big the window should be
        stage.setTitle("Gadget Shop");
        stage.show();
    }

    public static void main(String[] args) {
        launch(); //launches myjava fx
    }
    /*
     * public tells java it can be called upon from anywhere
     * static tells java that this method runswithout creating an object 
     * voidtells java that this method will not return any sort of values 
     * main is telling the program to start execution
     * string[] args tells java that it should let it pass data while the program is running
     * so this method flows like main → launch → start(Stage stage) which is my UI
     */
}