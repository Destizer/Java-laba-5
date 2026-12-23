import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Lab5Task1 {
    private static final String OUTSIDE_MESSAGE = "Курсор вне рабочей области";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Lab5Task1::createAndShowWindow);
    }

    private static void createAndShowWindow() {
        JFrame frame = new JFrame("Координаты мыши");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        JPanel workPanel = new JPanel();
        JLabel coordinates = new JLabel(OUTSIDE_MESSAGE);
        coordinates.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));

        // Координаты отсчитываются от левого верхнего угла рабочей панели.
        MouseAdapter mouseHandler = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent event) {
                updateCoordinates(event);
            }

            @Override
            public void mouseMoved(MouseEvent event) {
                updateCoordinates(event);
            }

            @Override
            public void mouseDragged(MouseEvent event) {
                updateCoordinates(event);
            }

            @Override
            public void mouseExited(MouseEvent event) {
                coordinates.setText(OUTSIDE_MESSAGE);
            }

            private void updateCoordinates(MouseEvent event) {
                if (workPanel.contains(event.getPoint())) {
                    coordinates.setText("X: " + event.getX() + ", Y: " + event.getY());
                } else {
                    // При перетаскивании события могут приходить и за пределами панели.
                    coordinates.setText(OUTSIDE_MESSAGE);
                }
            }
        };
        workPanel.addMouseMotionListener(mouseHandler);
        workPanel.addMouseListener(mouseHandler);

        frame.add(workPanel, BorderLayout.CENTER);
        frame.add(coordinates, BorderLayout.SOUTH);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
