package org.Finite.MicrOS.apps.demos;

import javax.swing.*;
import java.awt.*;
import org.Finite.MicrOS.apps.MicrOSApp;
import org.Finite.MicrOS.apps.AppManifest;
import org.Finite.MicrOS.ui.JavaFXPanel;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.application.Platform;

/**
 * Demo app showing how JavaFX and Swing can coexist in the same app
 */
public class HybridDemoApp extends MicrOSApp {
    private JPanel mainPanel;
    private JavaFXPanel fxPanel;
    private JLabel swingCounter;
    private int count = 0;
    
    public HybridDemoApp() {
        AppManifest manifest = new AppManifest();
        manifest.setName("Hybrid Demo");
        manifest.setIdentifier("org.finite.micros.demos.hybrid");
        manifest.setDescription("Demonstrates JavaFX and Swing coexistence");
        setManifest(manifest);
    }
    
    @Override
    public JComponent createUI() {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create Swing components
        JPanel swingPanel = new JPanel();
        swingPanel.setLayout(new BoxLayout(swingPanel, BoxLayout.Y_AXIS));
        swingCounter = new JLabel("Count: 0");
        JButton swingButton = new JButton("Increment from Swing");
        swingButton.addActionListener(e -> incrementCounter());
        
        swingPanel.add(new JLabel("Swing Components:"));
        swingPanel.add(Box.createVerticalStrut(10));
        swingPanel.add(swingCounter);
        swingPanel.add(Box.createVerticalStrut(5));
        swingPanel.add(swingButton);
        
        mainPanel.add(swingPanel, BorderLayout.WEST);
        
        // Create JavaFX components
        fxPanel = new JavaFXPanel();
        Platform.runLater(() -> {
            VBox vbox = new VBox(10);
            vbox.setStyle("-fx-padding: 10; -fx-background-color: #f4f4f4;");
            
            javafx.scene.control.Label fxLabel = new javafx.scene.control.Label("JavaFX Components:");
            Button fxButton = new Button("Increment from JavaFX");
            fxButton.setOnAction(e -> SwingUtilities.invokeLater(this::incrementCounter));
            
            vbox.getChildren().addAll(fxLabel, fxButton);
            fxPanel.setContent(vbox);
        });
        
        mainPanel.add(fxPanel, BorderLayout.EAST);
        
        return mainPanel;
    }
    
    private void incrementCounter() {
        count++;
        swingCounter.setText("Count: " + count);
    }
    
    @Override
    public void onStart() {
        // Initialize resources
    }
    
    @Override
    public void onStop() {
        // Cleanup resources
    }
}