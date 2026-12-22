
package com.unpri.charactermanager.view;

import java.util.ArrayList;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private Label nameCounter;

    @FXML
    private Button saveButton;

    @FXML
    private Button deleteButton;

    @FXML
    private ComboBox<CharacterType> typeCombo;

    @FXML
    private ComboBox<CharacterType> filterCombo;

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

    private Character selectedCharacter;

    // Inisialisasi komponen aplikasi
    @FXML
    public void initialize() {

        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        filterCombo.getItems().setAll(CharacterType.values());
        filterCombo.setPromptText("Semua Role");
        filterCombo.getSelectionModel().clearSelection();

        filterCombo.setOnAction(event -> handleFilter());

        deleteButton.setDisable(true);

        levelSpinner.setValueFactory(
            new SpinnerValueFactory.IntegerSpinnerValueFactory(
                0, Integer.MAX_VALUE, 1
            )
        );

        levelSpinner.setEditable(true);

        // ChangeListener penghitung nama
        nameField.textProperty().addListener(
            (observable, oldValue, newValue) -> {

                int length = newValue.length();

                nameCounter.setText(length + "/20");

                saveButton.setDisable(
                    newValue.trim().isEmpty()
                );

                clearMessage();
            }
        );

        nameCounter.setText("0/20");
        saveButton.setDisable(true);
    }

    // Menghubungkan Controller dengan Model
    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    // Menyimpan karakter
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

        selectedCharacter = null;
        filterCombo.getSelectionModel().clearSelection();

        resetForm();

        showSuccess(
            "Karakter " + character.getName()
            + " berhasil disimpan!"
        );

        refreshList();
    }

    // Menangani tombol Escape
    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            event.consume();
        }
    }

    // Mengembalikan form ke kondisi awal
    private void resetForm() {

        nameField.clear();

        typeCombo.getSelectionModel().selectFirst();

        levelSpinner.getValueFactory().setValue(1);

        clearMessage();
    }

    // Handler tombol Reset
    @FXML
    private void handleReset() {
        resetForm();
    }

    // Menangani perubahan Filter Role
    @FXML
    private void handleFilter() {

        if (manager == null) {
            return;
        }

        selectedCharacter = null;

        refreshList();
    }

    // Menghapus karakter melalui Model
    @FXML
    private void handleDelete() {

        if (manager == null || selectedCharacter == null) {
            return;
        }

        String deletedName = selectedCharacter.getName();

        boolean removed = manager.removeCharacter(deletedName);

        if (removed) {

            selectedCharacter = null;

            refreshList();

            showSuccess(
                "Karakter " + deletedName
                + " berhasil dihapus."
            );

        } else {

            showError("Karakter gagal dihapus.");
        }
    }

    // Memperbarui daftar karakter
    private void refreshList() {

        if (manager == null) {
            deleteButton.setDisable(true);
            return;
        }

        cardsBox.getChildren().clear();

        CharacterType selectedType = filterCombo.getValue();

        ArrayList<Character> displayedCharacters;

        if (selectedType == null) {
            displayedCharacters = manager.getAllCharacters();
        } else {
            displayedCharacters = manager.findByType(selectedType);
        }

        if (selectedCharacter != null
                && !displayedCharacters.contains(selectedCharacter)) {
            selectedCharacter = null;
        }

        deleteButton.setDisable(selectedCharacter == null);

        for (Character character : displayedCharacters) {
            cardsBox.getChildren().add(createCard(character));
        }

        int total = manager.getTotalCharacters();
        int displayed = displayedCharacters.size();

        countLabel.setText(
            displayed + " dari " + total + " karakter"
        );

        avgLevelLabel.setText(
            String.format(
                "Rata-rata level: %.1f",
                manager.getAverageLevel()
            )
        );

        if (selectedCharacter != null) {

            statusLabel.setText(
                "Dipilih: " + selectedCharacter.getName()
                + " | " + selectedCharacter.getType()
                + " | Lv." + selectedCharacter.getLevel()
            );

        } else {

            statusLabel.setText(
                "Total: " + total + " karakter | Siap"
            );
        }
    }

    // Membuat kartu karakter dengan tampilan baru
    private VBox createCard(Character character) {

        VBox card = new VBox(12.0);

        card.setMaxWidth(Double.MAX_VALUE);
        card.setMinHeight(125.0);

        // Nama karakter
        Label nameLabel = new Label(character.getName());

        nameLabel.setStyle(
            "-fx-font-size: 17px;"
            + "-fx-font-weight: bold;"
            + "-fx-text-fill: white;"
        );

        // Role karakter
        Label roleLabel = new Label(
            character.getType().toString()
        );

        roleLabel.setStyle(
            "-fx-background-color: " + getRoleColor(character.getType()) + ";"
            + "-fx-text-fill: white;"
            + "-fx-font-size: 11px;"
            + "-fx-font-weight: bold;"
            + "-fx-background-radius: 12px;"
            + "-fx-padding: 5px 11px;"
        );

        // Bagian atas kartu
        HBox header = new HBox(12.0);
        header.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        header.getChildren().addAll(nameLabel, roleLabel);

        // Informasi statistik
        HBox statistics = new HBox(10.0);

        statistics.getChildren().addAll(
            createStatLabel("LEVEL", character.getLevel()),
            createStatLabel("HP", character.getHp()),
            createStatLabel("ATK", character.getAtk()),
            createStatLabel("MANA", character.getMana())
        );

        // Deskripsi singkat
        Label description = new Label(
            "Informasi karakter " + character.getName()
        );

        description.setStyle(
            "-fx-font-size: 11px;"
            + "-fx-text-fill: #cbd5e1;"
        );

        card.getChildren().addAll(
            header,
            statistics,
            description
        );

        // Tooltip HP dan ATK
Tooltip tooltip = new Tooltip(
    "Informasi Karakter"
    + "\nNama: " + character.getName()
    + "\nRole: " + character.getType()
    + "\nHP: " + character.getHp()
    + "\nATK: " + character.getAtk()
    + "\nMana: " + character.getMana()
);

Tooltip.install(card, tooltip);

        // Style kartu
        String normalStyle =
            "-fx-background-color: #303b50;"
            + "-fx-padding: 16px;"
            + "-fx-background-radius: 12px;"
            + "-fx-border-color: #46536b;"
            + "-fx-border-radius: 12px;"
            + "-fx-border-width: 1px;"
            + "-fx-cursor: hand;";

        String hoverStyle =
            "-fx-background-color: #40516d;"
            + "-fx-padding: 16px;"
            + "-fx-background-radius: 12px;"
            + "-fx-border-color: #82b8ed;"
            + "-fx-border-radius: 12px;"
            + "-fx-border-width: 1.5px;"
            + "-fx-cursor: hand;";

        String selectedStyle =
            "-fx-background-color: #1e5f9f;"
            + "-fx-padding: 16px;"
            + "-fx-background-radius: 12px;"
            + "-fx-border-color: #8ec5ff;"
            + "-fx-border-radius: 12px;"
            + "-fx-border-width: 2px;"
            + "-fx-cursor: hand;";

        if (selectedCharacter == character) {
            card.setStyle(selectedStyle);
        } else {
            card.setStyle(normalStyle);
        }

        // Mouse Entered
        card.setOnMouseEntered(event -> {

            if (selectedCharacter != character) {
                card.setStyle(hoverStyle);
            }
        });

        // Mouse Exited
        card.setOnMouseExited(event -> {

            if (selectedCharacter != character) {
                card.setStyle(normalStyle);
            }
        });

        // Mouse Clicked dan Double-click
        card.setOnMouseClicked(event -> {

            // Double-click memasukkan nama ke form
            if (event.getClickCount() == 2) {

                selectedCharacter = character;

                nameField.setText(character.getName());

                nameField.requestFocus();

                nameField.positionCaret(
                    nameField.getText().length()
                );

                showSuccess(
                    "Nama " + character.getName()
                    + " berhasil dimasukkan ke form."
                );

                refreshList();

                event.consume();
                return;
            }

            // Single-click memilih atau membatalkan pilihan
            if (selectedCharacter == character) {
                selectedCharacter = null;
            } else {
                selectedCharacter = character;
            }

            refreshList();
        });

        return card;
    }

    // Membuat label statistik
    private Label createStatLabel(String title, int value) {

        Label stat = new Label(title + "\n" + value);

        stat.setMinWidth(75.0);
        stat.setAlignment(javafx.geometry.Pos.CENTER);

        stat.setStyle(
            "-fx-background-color: #263449;"
            + "-fx-text-fill: #e5edf7;"
            + "-fx-font-size: 12px;"
            + "-fx-font-weight: bold;"
            + "-fx-padding: 8px;"
            + "-fx-background-radius: 8px;"
        );

        return stat;
    }

    // Menentukan warna berdasarkan role
    private String getRoleColor(CharacterType type) {

        switch (type) {
            case WARRIOR:
                return "#b45309";

            case MAGE:
                return "#7c3aed";

            case ARCHER:
                return "#15803d";

            case ROGUE:
                return "#475569";

            default:
                return "#526575";
        }
    }

    // Menampilkan pesan kesalahan
    private void showError(String message) {
        messageLabel.setStyle("-fx-text-fill: #c0392b;");
        messageLabel.setText(message);
    }

    // Menampilkan pesan keberhasilan
    private void showSuccess(String message) {
        messageLabel.setStyle("-fx-text-fill: #218c54;");
        messageLabel.setText(message);
    }

    // Menghapus pesan
    private void clearMessage() {
        messageLabel.setText("");
    }
}
