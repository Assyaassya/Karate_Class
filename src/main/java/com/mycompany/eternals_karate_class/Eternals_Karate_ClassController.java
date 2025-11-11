package com.mycompany.eternals_karate_class;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.application.Platform;
import javafx.scene.control.TextInputDialog;
import java.util.Optional;

public class Eternals_Karate_ClassController implements Initializable {

    // Menghubungkan ke FXML
    @FXML private Button basicClassButton;
    @FXML private Button intermediateClassButton;
    @FXML private Button advanceClassButton;
    @FXML private Button competitionClassButton;
    @FXML private Button createButton;
    @FXML private Button readButton;
    @FXML private Button updateButton;
    @FXML private Button deleteButton;
    @FXML private Button exitButton;
    @FXML private Text contentTitleText; // Menghubungkan ke Text title

    // Ini adalah "model" atau "logika" kita
    private Eternals_Basic_Class basic;
    private Eternals_Intermediate_Class intermediate;
    private Eternals_Advance_Class advance;
    private Eternals_Competition_Class competition;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Buat instance dari kelas logika kita
        basic = new Eternals_Basic_Class();
        intermediate = new Eternals_Intermediate_Class();
        advance = new Eternals_Advance_Class();
        competition = new Eternals_Competition_Class();
        
        System.out.println("Controller FXML berhasil dimuat!");
        // Saat pertama kali jalan, tampilkan info Competition Class
        handleCompetitionClass(null); 
    }

    // --- Handler Tombol Navigasi Kiri ---

    @FXML
    private void handleBasicClass(ActionEvent event) {
        System.out.println("Tombol Basic Class diklik");
        // Arahkan output System.out.println ke terminal NetBeans
        basic.tampilkanInfo(); 
        contentTitleText.setText("=== ETERNALS BASIC CLASS ===");
    }

    @FXML
    private void handleIntermediateClass(ActionEvent event) {
        System.out.println("Tombol Intermediate Class diklik");
        intermediate.tampilkanInfo();
        contentTitleText.setText("=== ETERNALS INTERMEDIATE CLASS ===");
    }

    @FXML
    private void handleAdvanceClass(ActionEvent event) {
        System.out.println("Tombol Advance Class diklik");
        advance.tampilkanInfo();
        contentTitleText.setText("=== ETERNALS ADVANCE CLASS ===");
    }

    @FXML
    private void handleCompetitionClass(ActionEvent event) {
        System.out.println("Tombol Competition Class diklik");
        competition.tampilkanInfo();
        contentTitleText.setText("=== ETERNALS COMPETITION CLASS ===");
    }

    // --- Handler Tombol CRUD (Competition) ---

    @FXML
    private void handleCreateAction(ActionEvent event) {
        System.out.println("Tombol CREATE diklik");
        
        TextInputDialog dialog = new TextInputDialog("Nama Peserta");
        dialog.setTitle("Tambah Peserta");
        dialog.setHeaderText("Masukkan nama peserta baru:");
        dialog.setContentText("Nama:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(nama -> {
            competition.tambahPeserta(nama);
            competition.tampilkanPeserta();
        });
    }

    @FXML
    private void handleReadAction(ActionEvent event) {
        System.out.println("Tombol READ diklik");
        competition.tampilkanPeserta();
    }

    @FXML
    private void handleUpdateAction(ActionEvent event) {
        System.out.println("Tombol UPDATE diklik");
        
        TextInputDialog dialog = new TextInputDialog("1");
        dialog.setTitle("Ubah Peserta");
        dialog.setHeaderText("Masukkan nomor peserta (mulai dari 1) yang ingin diubah:");
        dialog.setContentText("Nomor:");
        
        Optional<String> resultIdx = dialog.showAndWait();
        if (resultIdx.isPresent()) {
            try {
                int index = Integer.parseInt(resultIdx.get()) - 1; // Konversi ke index 0
                
                TextInputDialog dialogNama = new TextInputDialog();
                dialogNama.setTitle("Ubah Peserta");
                dialogNama.setHeaderText("Masukkan nama baru:");
                dialogNama.setContentText("Nama Baru:");
                
                Optional<String> resultNama = dialogNama.showAndWait();
                resultNama.ifPresent(namaBaru -> {
                    competition.ubahPeserta(index, namaBaru);
                    competition.tampilkanPeserta();
                });
                
            } catch (NumberFormatException e) {
                System.out.println("Input nomor tidak valid!");
            }
        }
    }

    @FXML
    private void handleDeleteAction(ActionEvent event) {
        System.out.println("Tombol DELETE diklik");
        
        TextInputDialog dialog = new TextInputDialog("1");
        dialog.setTitle("Hapus Peserta");
        dialog.setHeaderText("Masukkan nomor peserta (mulai dari 1) yang ingin dihapus:");
        dialog.setContentText("Nomor:");
        
        Optional<String> resultIdx = dialog.showAndWait();
        if (resultIdx.isPresent()) {
            try {
                int index = Integer.parseInt(resultIdx.get()) - 1; // Konversi ke index 0
                competition.hapusPeserta(index);
                competition.tampilkanPeserta();
            } catch (NumberFormatException e) {
                System.out.println("Input nomor tidak valid!");
            }
        }
    }

    // --- Handler Tombol Keluar ---

    @FXML
    private void handleExitAction(ActionEvent event) {
        System.out.println("Tombol KELUAR diklik. Menutup aplikasi.");
        Platform.exit();
    }
}