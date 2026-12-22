/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;

import javax.swing.*;
import java.awt.*;

/**
 * The main application window. Implements DepotController.DepotListener
 * (the Observer role) so that it is notified, and refreshes its child
 * panels, every time the model changes.
 */
public class DepotManagerFrame extends JFrame implements DepotController.DepotListener {

    private static final long serialVersionUID = 1L;

    private DepotController controller;
    private final ParcelListPanel parcelListPanel = new ParcelListPanel();
    private final CustomerQueuePanel customerQueuePanel = new CustomerQueuePanel();
    private final ProcessingPanel processingPanel = new ProcessingPanel();

    /**
     * Creates the main window: registers itself with the controller as a
     * DepotListener, lays out the parcel list, customer queue, processing and
     * control panels, and displays the initial state of the model.
     *
     * @param controller the application's controller
     */
    public DepotManagerFrame(DepotController controller) {
        // TODO: implement this constructor as described in the Javadoc above.
    	this.controller = controller;
        controller.addListener(this);

        setTitle("Parcel Depot Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel mainPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        mainPanel.add(parcelListPanel);
        mainPanel.add(customerQueuePanel);
        mainPanel.add(processingPanel);

        add(mainPanel, BorderLayout.CENTER);
        add(new ControlPanel(controller, processingPanel), BorderLayout.SOUTH);

        onDepotUpdated();

        setSize(1100, 500);
        setLocationRelativeTo(null);
    }

    /**
     * Called by the controller whenever the model changes: refreshes the
     * parcel list and customer queue panels from the controller's model.
     */
    @Override
    public void onDepotUpdated() {
        // TODO: implement this method as described in the Javadoc above.
    	 parcelListPanel.refresh(controller.getParcelMap());
         customerQueuePanel.refresh(controller.getCustomerQueue());
    }
}
