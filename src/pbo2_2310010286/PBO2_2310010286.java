/*
 * File ini biasanya dibuat otomatis oleh NetBeans.
 * Sesuaikan nama package di bawah ini sesuai dengan package root proyek Anda.
 */
package pbo2_2310010286; 

// 1. IMPORT FRAME UTAMA
import frame.FrameUtama; 

public class PBO2_2310010286 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Memastikan FrameUtama dijalankan di Event Dispatch Thread (EDT)
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // 2. MEMBUKA FRAME UTAMA
                new FrameUtama().setVisible(true);
            }
        });
    }
}