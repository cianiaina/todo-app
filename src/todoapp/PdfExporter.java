/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package todoapp;

/**
 *
 * @author ASUS
 */


import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.JOptionPane;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class PdfExporter {

    public static void exporterTachesTerminees(List<Tache> taches, String cheminFichier) {
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, new FileOutputStream(cheminFichier));
            document.open();

            document.add(new Paragraph("Liste des Tâches Terminées"));
            document.add(new Paragraph(" ")); 

            for (Tache t : taches) {
                if (t.isTerminee()) {
                    document.add(new Paragraph("Description : " + t.getDescription()));
                    document.add(new Paragraph("Date limite : " + t.getDateLimite()));
                    document.add(new Paragraph("Priorité : " + t.getPriorite()));
                    document.add(new Paragraph("------------------------------"));
                }
            }

            document.close();
            JOptionPane.showMessageDialog(null, "PDF généré avec succès : " + cheminFichier);

        } catch (DocumentException | IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erreur lors de la génération du PDF : " + e.getMessage());
        }
    }
}

