import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DigitalClock extends JFrame {
    private JLabel timeLabel;
    private DateTimeFormatter timeFormat;

    public DigitalClock() {
        // Set up the frame
        setTitle("Digital Clock");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null); // Center the window

        // Create and style the time label
        timeLabel = new JLabel();
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        timeLabel.setFont(new Font("Consolas", Font.BOLD, 40));
        add(timeLabel, BorderLayout.CENTER);

        // Time format
        timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");

        // Timer to update every second
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();

        // Initialize the first time display
        updateTime();
    }

    private void updateTime() {
        String currentTime = LocalTime.now().format(timeFormat);
        timeLabel.setText(currentTime);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DigitalClock().setVisible(true);
        });
    }
}
