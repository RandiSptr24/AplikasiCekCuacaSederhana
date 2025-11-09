import java.awt.Image;
import java.io.*;
import java.net.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;


public class AplikasiCekCuacaSederhana extends javax.swing.JFrame {

     // 🔹 Variabel global
    DefaultTableModel model;
    String API_KEY = "9a5274b88be842021e30c108ca19adb3"; // ganti dengan API key kamu

    public AplikasiCekCuacaSederhana() {
        initComponents();
        
        
        // 🔹 Tambahkan di sini
    setTitle("Aplikasi Cek Cuaca Sederhana");
    setIconImage(new ImageIcon(getClass().getResource("/images/cerah.jpg")).getImage());
    setLocationRelativeTo(null);

        // 🔹 Inisialisasi tabel
        model = new DefaultTableModel(new String[]{"Kota", "Suhu (°C)", "Kondisi"}, 0);
        tblRiwayat.setModel(model);
    }
    
    private String terjemahkanKondisi(String kondisiInggris) {
    String k = kondisiInggris.toLowerCase();
    if (k.contains("clear")) return "Cerah";
    if (k.contains("cloud") || k.contains("overcast")) return "Berawan";
    if (k.contains("rain") || k.contains("drizzle") || k.contains("shower")) return "Hujan";
    if (k.contains("snow")) return "Salju";
    if (k.contains("thunderstorm")) return "Petir";
    if (k.contains("mist") || k.contains("fog") || k.contains("haze")) return "Kabut";
    return "Tidak diketahui";
    }
    
    private void cekCuaca(String kota) {
    try {
        if (kota.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan atau pilih nama kota terlebih dahulu!");
            return;
        }

        // URL API OpenWeather
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" + kota + "&appid=" + API_KEY + "&units=metric";

        // Buka koneksi HTTP
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);

        if (conn.getResponseCode() != 200) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data cuaca. Periksa koneksi internet!");
            return;
        }

        // Baca response
        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            response.append(line);
        }
        br.close();

        // Parsing JSON
        JSONParser parser = new JSONParser();
        JSONObject json = (JSONObject) parser.parse(response.toString());

        int cod = Integer.parseInt(json.get("cod").toString());
        if (cod != 200) {
            JOptionPane.showMessageDialog(this, "Kota tidak ditemukan atau terjadi error API!");
            return;
        }

        // Ambil data suhu
        JSONObject main = (JSONObject) json.get("main");
        double suhu = Double.parseDouble(main.get("temp").toString());

        // Ambil kondisi cuaca
        JSONArray weatherArray = (JSONArray) json.get("weather");
        JSONObject weather = (JSONObject) weatherArray.get(0);
        String kondisiInggris = weather.get("description") != null ? weather.get("description").toString() : "Tidak diketahui";

        // Terjemahkan kondisi ke bahasa Indonesia
        String kondisi = terjemahkanKondisi(kondisiInggris);

        // Tampilkan di label
        lblCuacaSaatIni.setText("Cuaca Saat Ini di " + kota + " :");
        lblSuhu.setText("Suhu : " + suhu + " °C");
        lblKondisi.setText("Kondisi : " + kondisi);

        // Pilih ikon berdasarkan kondisi
        ImageIcon icon = null;
        switch (kondisi) {
            case "Cerah": icon = loadIcon("/images/cerah.jpg"); break;
            case "Berawan": icon = loadIcon("/images/berawan.jpg"); break;
            case "Hujan": icon = loadIcon("/images/hujan.jpg"); break;
            case "Salju": icon = loadIcon("/images/salju.jpg"); break;
            case "Petir": icon = loadIcon("/images/petir.jpg"); break;
            case "Kabut": icon = loadIcon("/images/kabut.jpg"); break;
            default: icon = loadIcon("/images/cerah.jpg"); break;
        }

        if (icon != null) {
            Image image = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            lblGambarCuaca.setIcon(new ImageIcon(image));
        } else {
            lblGambarCuaca.setIcon(null);
        }

        // Tambahkan ke tabel riwayat
        model.addRow(new Object[]{kota, suhu + " °C", kondisi});

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
        e.printStackTrace();
    }
    
}

        

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelUtama = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        cmbKota = new javax.swing.JComboBox<>();
        lblPilihKota = new javax.swing.JLabel();
        btnCekCuaca = new javax.swing.JButton();
        txtKotaBaru = new javax.swing.JTextField();
        lblTambahKota = new javax.swing.JLabel();
        btnTambahFavorit = new javax.swing.JButton();
        btnSimpanCSV = new javax.swing.JButton();
        btnMuatData = new javax.swing.JButton();
        lblRiwayat = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRiwayat = new javax.swing.JTable();
        lblFooter = new javax.swing.JLabel();
        lblCuacaSaatIni = new javax.swing.JLabel();
        lblSuhu = new javax.swing.JLabel();
        lblKondisi = new javax.swing.JLabel();
        lblGambarCuaca = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelUtama.setBackground(new java.awt.Color(153, 255, 255));

        lblJudul.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lblJudul.setText("Aplikasi Cek Cuaca Sederhana");

        cmbKota.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Jakarta", "Surabaya", "Bandung", "Medan" }));
        cmbKota.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbKotaItemStateChanged(evt);
            }
        });

        lblPilihKota.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblPilihKota.setText("Pilih Kota");

        btnCekCuaca.setText("Cek Cuaca");
        btnCekCuaca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCekCuacaActionPerformed(evt);
            }
        });

        txtKotaBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKotaBaruActionPerformed(evt);
            }
        });

        lblTambahKota.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblTambahKota.setText("Tambah Kota");

        btnTambahFavorit.setText("Tambah Favorit");
        btnTambahFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahFavoritActionPerformed(evt);
            }
        });

        btnSimpanCSV.setText("Simpan ke CSV");
        btnSimpanCSV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanCSVActionPerformed(evt);
            }
        });

        btnMuatData.setText("Muat Data");
        btnMuatData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatDataActionPerformed(evt);
            }
        });

        lblRiwayat.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblRiwayat.setText("Daftar Riwayat Cuaca :");

        tblRiwayat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblRiwayat);

        lblFooter.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblFooter.setText("© 2025 | Tugas PBO2 | NetBeans Java   ");

        lblCuacaSaatIni.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lblCuacaSaatIni.setText(" Cuaca Saat Ini :");

        lblSuhu.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblSuhu.setText("Suhu      :");

        lblKondisi.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        lblKondisi.setText(" Kondisi   :");

        javax.swing.GroupLayout panelUtamaLayout = new javax.swing.GroupLayout(panelUtama);
        panelUtama.setLayout(panelUtamaLayout);
        panelUtamaLayout.setHorizontalGroup(
            panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelUtamaLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblFooter)
                .addGap(178, 178, 178))
            .addGroup(panelUtamaLayout.createSequentialGroup()
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelUtamaLayout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelUtamaLayout.createSequentialGroup()
                                .addComponent(lblCuacaSaatIni)
                                .addGap(35, 35, 35)
                                .addComponent(lblGambarCuaca))
                            .addComponent(lblRiwayat)
                            .addGroup(panelUtamaLayout.createSequentialGroup()
                                .addGap(171, 171, 171)
                                .addComponent(btnMuatData))
                            .addGroup(panelUtamaLayout.createSequentialGroup()
                                .addGap(48, 48, 48)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelUtamaLayout.createSequentialGroup()
                                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblPilihKota)
                                    .addComponent(lblTambahKota))
                                .addGap(31, 31, 31)
                                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblJudul)
                                    .addGroup(panelUtamaLayout.createSequentialGroup()
                                        .addComponent(txtKotaBaru, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(32, 32, 32)
                                        .addComponent(btnTambahFavorit))
                                    .addGroup(panelUtamaLayout.createSequentialGroup()
                                        .addComponent(cmbKota, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(50, 50, 50)
                                        .addComponent(btnCekCuaca))))))
                    .addGroup(panelUtamaLayout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnSimpanCSV)
                            .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblKondisi)
                                .addComponent(lblSuhu)))))
                .addContainerGap(79, Short.MAX_VALUE))
        );
        panelUtamaLayout.setVerticalGroup(
            panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelUtamaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJudul)
                .addGap(60, 60, 60)
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbKota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPilihKota)
                    .addComponent(btnCekCuaca))
                .addGap(18, 18, 18)
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtKotaBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTambahKota)
                    .addComponent(btnTambahFavorit))
                .addGap(51, 51, 51)
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCuacaSaatIni)
                    .addComponent(lblGambarCuaca))
                .addGap(55, 55, 55)
                .addComponent(lblSuhu)
                .addGap(18, 18, 18)
                .addComponent(lblKondisi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 115, Short.MAX_VALUE)
                .addGroup(panelUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpanCSV)
                    .addComponent(btnMuatData))
                .addGap(44, 44, 44)
                .addComponent(lblRiwayat)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblFooter)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelUtama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCekCuacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCekCuacaActionPerformed
         String kota = cmbKota.getSelectedItem().toString();
    cekCuaca(kota);
    }//GEN-LAST:event_btnCekCuacaActionPerformed

    private void btnTambahFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahFavoritActionPerformed
        String kotaBaru = txtKotaBaru.getText().trim();
    if (!kotaBaru.isEmpty()) {
        cmbKota.addItem(kotaBaru);
        txtKotaBaru.setText("");
        JOptionPane.showMessageDialog(this, kotaBaru + " berhasil ditambahkan ke daftar kota!");
    } else {
        JOptionPane.showMessageDialog(this, "Masukkan nama kota terlebih dahulu!");
    }
    }
    
    private ImageIcon loadIcon(String path) {
    try {
        return new ImageIcon(getClass().getResource(path));
    } catch (Exception e) {
        System.out.println("Gagal load ikon: " + path);
        return null;
    }
    

    }//GEN-LAST:event_btnTambahFavoritActionPerformed

    private void txtKotaBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKotaBaruActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtKotaBaruActionPerformed

    private void btnSimpanCSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanCSVActionPerformed
        try (FileWriter writer = new FileWriter("data_cuaca.csv")) {
        for (int i = 0; i < model.getRowCount(); i++) {
            writer.append('"').append(model.getValueAt(i, 0).toString()).append('"').append(",");
            writer.append('"').append(model.getValueAt(i, 1).toString()).append('"').append(",");
            writer.append('"').append(model.getValueAt(i, 2).toString()).append('"').append("\n");
        }
        JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke data_cuaca.csv!");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Gagal menyimpan data ke CSV!");
        e.printStackTrace();
    }
    }//GEN-LAST:event_btnSimpanCSVActionPerformed

    private void btnMuatDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatDataActionPerformed
        try (BufferedReader reader = new BufferedReader(new FileReader("data_cuaca.csv"))) {
        model.setRowCount(0); // hapus data lama
        String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",");
            model.addRow(data);
        }
        JOptionPane.showMessageDialog(this, "Data berhasil dimuat dari file!");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data dari file!");
        e.printStackTrace();
    }
    }//GEN-LAST:event_btnMuatDataActionPerformed

    private void cmbKotaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbKotaItemStateChanged
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
        String kota = cmbKota.getSelectedItem().toString();
        cekCuaca(kota); // langsung panggil metode modular
    }
    }//GEN-LAST:event_cmbKotaItemStateChanged

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AplikasiCekCuacaSederhana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AplikasiCekCuacaSederhana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AplikasiCekCuacaSederhana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AplikasiCekCuacaSederhana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AplikasiCekCuacaSederhana().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCekCuaca;
    private javax.swing.JButton btnMuatData;
    private javax.swing.JButton btnSimpanCSV;
    private javax.swing.JButton btnTambahFavorit;
    private javax.swing.JComboBox<String> cmbKota;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCuacaSaatIni;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblGambarCuaca;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKondisi;
    private javax.swing.JLabel lblPilihKota;
    private javax.swing.JLabel lblRiwayat;
    private javax.swing.JLabel lblSuhu;
    private javax.swing.JLabel lblTambahKota;
    private javax.swing.JPanel panelUtama;
    private javax.swing.JTable tblRiwayat;
    private javax.swing.JTextField txtKotaBaru;
    // End of variables declaration//GEN-END:variables
}
