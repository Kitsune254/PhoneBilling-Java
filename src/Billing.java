import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Billing {
    private JFrame frame;
    private JButton startButton, stopButton;
    private JLabel timerLabel, resultLabel, currentTime, totalAmount;
    private Timer swingTimer;

    private Instant startTime;
    private long elapsedSeconds = 0;
    private float bill;
//    private LocalTime time;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

//    Initialize radio buttons and radio group
    private JRadioButton sameNetwork;
    private JRadioButton differentNetwork;
    private ButtonGroup group;

    private LocalTime clock = LocalTime.now();
    private LocalTime day = LocalTime.of(6, 0);
    private LocalTime night = LocalTime.of(18, 0);

    public Billing() {
//        Set up the Frame
        frame = new JFrame("Billing System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null);

//        Buttons
        startButton = new JButton("Make Call / Receive Call");
        stopButton = new JButton("End Call");

//        Clock
        currentTime = new JLabel();
        currentTime.setHorizontalAlignment(SwingConstants.CENTER);
        currentTime.setFont(new Font("Consolas", Font.BOLD, 40));

//        Call Duration Label
        timerLabel = new JLabel("Call Duration: 0s", SwingConstants.CENTER);
        resultLabel = new JLabel("", SwingConstants.CENTER);
        totalAmount = new JLabel("", SwingConstants.CENTER);

//        Radio buttons
        sameNetwork = new JRadioButton("Same Network");
        differentNetwork = new JRadioButton("Different Network");

//        Add the radio buttons to a group
        group = new ButtonGroup();
        group.add(sameNetwork);
        group.add(differentNetwork);

//        Add everything to the panel
        JPanel panel = new JPanel(new GridLayout(7, 1));
        panel.add(currentTime);
        panel.add(timerLabel);
        panel.add(sameNetwork);
        panel.add(differentNetwork);
        panel.add(resultLabel);
        panel.add(startButton);
        panel.add(stopButton);

        frame.add(panel);
        frame.setVisible(true);

//        Functionality for call duration
        swingTimer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedSeconds++;
                timerLabel.setText("Call Duration: " + elapsedSeconds + "s");
            }
        });

//        Functionality for receiving or starting the call
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startTime = Instant.now();
                elapsedSeconds = 0;
                resultLabel.setText("");
//                swingTimer.start();
                if (sameNetwork.isSelected() || differentNetwork.isSelected()){
                    swingTimer.start();
                } else {
                    resultLabel.setText("Please select the Network type");
                }
            }
        });

//        Functionality for ending the call
        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                swingTimer.stop();
                Instant endTime = Instant.now();
                Duration duration = Duration.between(startTime, endTime);
                network();
                long seconds = duration.getSeconds();
//                resultLabel.setText("The duration of the call was: " + seconds + " seconds");
            }
        });

        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();

        updateTime();
    }
    private void updateTime(){
        String time = LocalTime.now().format(formatter);
        currentTime.setText(time);
    }
    private void network(){
        if (sameNetwork.isSelected()){
            if (clock.isAfter(day) && clock.isBefore(night)){
                if (elapsedSeconds > 120){
                    bill = (float) (4 * ((float) elapsedSeconds / 60) + 0.16 * (4 * ((float) elapsedSeconds / 60)));
                    resultLabel.setText("The cost of the call is ____A____ "+bill+" Ksh");
                } else {
                    bill = 4 * (float) elapsedSeconds / 60;
                    resultLabel.setText("The cost of your call is ____B____ " +bill+" Ksh");
                }
            } else {
                if (elapsedSeconds > 120){
                    bill = (float) (3 * ((float) elapsedSeconds / 60) + 0.16 * (3 * ((float) elapsedSeconds / 60)));
                    resultLabel.setText("The cost of the call is ____C____ " +bill+" Ksh");
                } else {
                    bill = 3 * (float) elapsedSeconds / 60;
                    resultLabel.setText("The cost of your call is ____D____ " +bill+" Ksh");
                }
            }
        } else if (differentNetwork.isSelected()) {
            if (elapsedSeconds > 120){
                bill = (float) (5 * ((float) elapsedSeconds / 60) + 0.16 * (5 * ((float) elapsedSeconds / 60)));
                resultLabel.setText("The cost of the call is ____E____ " +bill+" Ksh");
            } else {
                bill = 5 * (float) elapsedSeconds / 60;
                resultLabel.setText("The cost of your call is ____F____" +bill+" Ksh");
            }
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            new Billing();
        });
    }
}