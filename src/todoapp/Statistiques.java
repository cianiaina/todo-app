package todoapp;

import javax.swing.*;
import java.awt.*;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.StandardChartTheme;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.chart.plot.PiePlot;

public class Statistiques extends JPanel {

    // Nouveau constructeur qui accepte les statistiques calculées
    public Statistiques(int terminees, int enRetard) {
        
        ChartFactory.setChartTheme(StandardChartTheme.createLegacyTheme());
        
        // Création du dataset
        DefaultPieDataset dataset = new DefaultPieDataset();
        dataset.setValue("Terminées", terminees);
        
        dataset.setValue("En retard", enRetard);

        // Création du graphique
        JFreeChart chart = ChartFactory.createPieChart(
                "Répartition des Tâches", dataset, true, true, false
        );
        
        //couleur
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setSectionPaint("Terminées", Color.GREEN);
 
        plot.setSectionPaint("En retard", Color.RED);
        
        plot.setBackgroundPaint(Color.DARK_GRAY);
        plot.setOutlineVisible(false);
        
        

        // Panneau du graphique
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(600, 400));
        setLayout(new BorderLayout());
        add(chartPanel, BorderLayout.CENTER);
    }
}
