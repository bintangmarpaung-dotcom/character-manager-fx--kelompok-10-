
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeCombo;

    @FXML
    private Spinner<Integer> levelSpinner;

    @FXML
    private Label messageLabel;

    @FXML
    private VBox cardsBox;

    @FXML
    private Label countLabel;

    @FXML
    private Label avgLevelLabel;

    @FXML
    private Label statusLabel;

    private CharacterManager manager;

    @FXML
    public void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        levelSpinner.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0, Integer.MAX_VALUE, 1
            )
        );

        levelSpinner.setEditable(true);
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    @FXML
    private void handleSave() {
        clearMessage();

        if (manager == null) {
            showError("Character Manager belum tersedia.");
            return;
        }

        String name = nameField.getText();
        CharacterType type = typeCombo.getValue();

        int level;

        try {
            level = Integer.parseInt(
                levelSpinner.getEditor().getText().trim()
            );
        } catch (NumberFormatException e) {
            showError("Level harus berupa angka.");
            return;
        }

        Character character;

        try {
            character = new Character(name, type, level);
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
            return;
        }

        boolean added = manager.addCharacter(character);

        if (!added) {
            showError("Nama karakter sudah digunakan.");
            return;
        }

        handleReset();

        showSuccess(
            "Karakter " + character.getName()
            + " berhasil disimpan!"
        );

        refreshList();
    }

    @FXML
    private void handleReset() {
        nameField.clear();

        if (!typeCombo.getItems().isEmpty()) {
            typeCombo.getSelectionModel().selectFirst();
        }

        levelSpinner.getValueFactory().setValue(1);

        clearMessage();
    }

    private void refreshList() {
        if (manager == null) {
            return;
        }

        cardsBox.getChildren().clear();

        for (Character character : manager.getAllCharacters()) {
            cardsBox.getChildren().add(createCard(character));
        }

        int total = manager.getTotalCharacters();

        countLabel.setText(total + " karakter");

        avgLevelLabel.setText(
            String.format(
                "Rata-rata level: %.1f",
                manager.getAverageLevel()
            )
        );

        statusLabel.setText(
            "Total: " + total + " karakter | Siap"
        );
    }

    private Label createCard(Character character) {
        Label card = new Label(
            "Nama: " + character.getName()
            + "\nRole: " + character.getType()
            + "\nLevel: " + character.getLevel()
            + "\nHP: " + character.getHp()
            + "\nATK: " + character.getAtk()
            + "\nMana: " + character.getMana()
        );

        card.setMaxWidth(Double.MAX_VALUE);
        card.setWrapText(true);

        card.setStyle(
            "-fx-background-color: #303648;"
            + "-fx-text-fill: white;"
            + "-fx-padding: 12;"
            + "-fx-background-radius: 10;"
            + "-fx-font-size: 13px;"
        );

        return card;
    }

    private void showError(String message) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-text-fill: #e74c3c;");
    }

    private void showSuccess(String message) {
        messageLabel.setText(message);
        messageLabel.setStyle("-fx-text-fill: #2ecc71;");
    }

    private void clearMessage() {
        messageLabel.setText("");
    }
}