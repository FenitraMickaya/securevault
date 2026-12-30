package com.securevault.controller;

import java.io.File;

import com.securevault.util.FileSizeFormatter;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Window;

/**
 * Controleur de la coquille principale.
 *
 * <p>Phase 2 : les selecteurs de fichiers sont cables (presentation pure).
 * Le bouton "Start encryption" reste desactive : il sera relie au service
 * de chiffrement en Phase 6, jamais directement a la couche security.</p>
 */
public final class MainController {

    private static final String EMPTY_STYLE = "empty";

    @FXML
    private Label sourceFileLabel;

    @FXML
    private Label destinationLabel;

    private File sourceFile;
    private File destinationFolder;

    @FXML
    private void browseSource() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select a file to encrypt");
        File selected = chooser.showOpenDialog(window());
        if (selected == null) {
            return;
        }
        sourceFile = selected;
        sourceFileLabel.setText(selected.getName()
                + "   ·   " + FileSizeFormatter.format(selected.length()));
        sourceFileLabel.getStyleClass().remove(EMPTY_STYLE);
    }

    @FXML
    private void browseDestination() {
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Select destination folder");
        File selected = chooser.showDialog(window());
        if (selected == null) {
            return;
        }
        destinationFolder = selected;
        destinationLabel.setText(selected.getAbsolutePath());
        destinationLabel.getStyleClass().remove(EMPTY_STYLE);
    }

    /** Fenetre proprietaire du dialogue, pour un modal correctement centre. */
    private Window window() {
        return sourceFileLabel.getScene().getWindow();
    }
}
