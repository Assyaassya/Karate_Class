package com.mycompany.eternals_karate_class;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // PERBAIKAN:
            // Tambahkan "/View/" di depan nama file.
            // Tanda "/" di awal berarti "cari dari root classpath (src/main/java)"
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/Eternals_Karate_ClassView.fxml"));
            
            // Jika loader null (file tidak ketemu), beri pesan error
            if (loader.getLocation() == null) {
                throw new IOException("File FXML tidak ditemukan di path: /View/Eternals_Karate_ClassView.fxml");
            }

            Parent root = loader.load();
            Scene scene = new Scene(root);
            
            primaryStage.setTitle("Dojo Eternals Team Karawang");
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("GAGAL MEMUAT FXML! Pastikan file FXML ada di package 'View'.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}