import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class MainWindow {
    private JFrame window;

    public MainWindow() {
        int WIDTH = 1280;
        int HEIGHT = 720;
        int PADDING = 50;

        // window management
        window = new JFrame();
        window.setTitle("Page Replacement");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);
        window.setSize(WIDTH, HEIGHT);
        window.setLocationRelativeTo(null);

        // input comma separated array of positive ints
        JLabel referenceFieldTitle = new JLabel("Reference (comma separated ints e.g. '3,2,4,3,1,2,4,3')");
        referenceFieldTitle.setBounds(PADDING, PADDING / 2, PADDING * 20, PADDING / 2);
        window.add(referenceFieldTitle);

        JTextField referenceField = new JTextField("3,2,4,3,1,2,4,3", 20);
        referenceField.setBounds(PADDING, PADDING, WIDTH - PADDING * 2, PADDING / 2);
        window.add(referenceField);

        // input number of frames
        JLabel numFramesSpinnerTitle = new JLabel("# Frames");
        numFramesSpinnerTitle.setBounds(PADDING, PADDING * 3 / 2, PADDING * 2, PADDING / 2);
        window.add(numFramesSpinnerTitle);

        SpinnerModel numFramesModel = new SpinnerNumberModel(3, 1, Integer.MAX_VALUE, 1);
        JSpinner numFramesSpinner = new JSpinner(numFramesModel);
        numFramesSpinner.setBounds(PADDING, PADDING * 2, PADDING * 2, PADDING / 2);
        window.add(numFramesSpinner);

        // input algorithm
        JRadioButton selectFIFOButton = new JRadioButton("FIFO");
        selectFIFOButton.setBounds(PADDING * 3, PADDING * 3 / 2, PADDING * 2, PADDING / 2);
        window.add(selectFIFOButton);

        JRadioButton selectLRUButton = new JRadioButton("LRU");
        selectLRUButton.setBounds(PADDING * 3, PADDING * 4 / 2, PADDING * 2, PADDING / 2);
        window.add(selectLRUButton);

        JRadioButton selectOptimalButton = new JRadioButton("Optimal");
        selectOptimalButton.setBounds(PADDING * 3, PADDING * 5 / 2, PADDING * 2, PADDING / 2);
        window.add(selectOptimalButton);

        ButtonGroup algorithmButtonGroup = new ButtonGroup();
        algorithmButtonGroup.add(selectFIFOButton);
        algorithmButtonGroup.add(selectLRUButton);
        algorithmButtonGroup.add(selectOptimalButton);
        selectFIFOButton.setSelected(true);

        // run button
        JButton runButton = new JButton();
        runButton.setBounds(PADDING * 5, PADDING * 2, PADDING * 2, PADDING / 2);
        runButton.setText("Run");
        window.add(runButton);


        runButton.addActionListener(new ActionListener() {
            JScrollPane outputScrollPane;

            @Override
            public void actionPerformed(ActionEvent e) {
                // output pane
                if (outputScrollPane != null) {
                    window.remove(outputScrollPane);
                }

                int numFrames = Integer.parseInt(numFramesSpinner.getValue().toString());
                String[] referenceStringArray = referenceField.getText().split(",");
                ArrayList<Integer> reference = new ArrayList<>();
                for (String request : referenceStringArray) {
                    try {
                        reference.add(Math.max(0,Integer.parseInt(request)));
                    } catch (NumberFormatException ex) {
                        reference.add(0);
                    }
                }

                ArrayList<ArrayList<Integer>> frameList;
                ArrayList<ArrayList<Integer>> credit;
                HashSet<Integer> faults;
                AlgorithmOutput algorithmOutput;

                if (selectFIFOButton.isSelected()) {
                    algorithmOutput = FIFO.run(reference, numFrames);
                } else if  (selectLRUButton.isSelected()) {
                    algorithmOutput = LRU.run(reference, numFrames);
                } else {
                    algorithmOutput = Optimal.run(reference, numFrames);
                }
                frameList = algorithmOutput.frameList;
                faults = algorithmOutput.faults;
                credit =  algorithmOutput.credit;

                JPanel outputGridPanel = new JPanel();
                outputGridPanel.setLayout(new GridLayout(numFrames + 3, frameList.size() + 1));
                outputGridPanel.setBounds(PADDING, PADDING * 3, WIDTH - PADDING * 2, numFrames * 25);

                // time
                JLabel timeLabelCell = new JLabel("Time");
                timeLabelCell.setHorizontalAlignment(SwingConstants.CENTER);
                timeLabelCell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                timeLabelCell.setOpaque(true);
                timeLabelCell.setBackground(Color.BLUE);
                timeLabelCell.setForeground(Color.WHITE);
                outputGridPanel.add(timeLabelCell);

                for (int i = 0; i < frameList.size(); i++) {
                    JLabel cell = new JLabel(Integer.toString(i));
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                    cell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                    cell.setOpaque(true);
                    cell.setBackground(Color.BLUE);
                    cell.setForeground(Color.WHITE);
                    outputGridPanel.add(cell);
                }

                // request
                JLabel requestLabelCell = new JLabel("RS");
                requestLabelCell.setHorizontalAlignment(SwingConstants.CENTER);
                requestLabelCell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                requestLabelCell.setOpaque(true);
                requestLabelCell.setBackground(Color.MAGENTA);
                outputGridPanel.add(requestLabelCell);

                JLabel emptyRequestCell = new JLabel("");
                outputGridPanel.add(emptyRequestCell);
                for (int request : reference) {
                    JLabel cell = new JLabel(Integer.toString(request));
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                    cell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                    cell.setOpaque(true);
                    cell.setBackground(Color.MAGENTA);
                    outputGridPanel.add(cell);
                }

                // results
                for (int i = 0; i < frameList.get(0).size(); i++) {
                    JLabel frameLabelCell = new JLabel("Frame " + i);
                    frameLabelCell.setHorizontalAlignment(SwingConstants.CENTER);
                    frameLabelCell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                    outputGridPanel.add(frameLabelCell);

                    for (int j = 0; j < frameList.size(); j++) {
                        String cellText = frameList.get(j).get(i).toString();
                        //String cellText = credit.get(j).get(i).toString();
                        JLabel cell;
                        Color defaultColor;
                        if (!cellText.equals("-1")) {
                            cell = new JLabel(cellText);
                            cell.setOpaque(true);
                            if (j > 0 && !cellText.equals(frameList.get(j-1).get(i).toString())) {
                                defaultColor = Color.YELLOW;
                            } else {
                                defaultColor = Color.WHITE;
                            }
                        } else {
                            cell = new JLabel("");
                            cell.setOpaque(true);
                            defaultColor = Color.DARK_GRAY;
                        }
                        cell.setBackground(defaultColor);

                        final int currentCell = outputGridPanel.getComponentCount() - 1;
                        final int iLocation = i;
                        final int jLocation = j;

                        cell.addMouseListener(new MouseAdapter() {
                            @Override
                            public void mouseEntered(MouseEvent e) {
                                Component creditCell = outputGridPanel.getComponent(currentCell + credit.get(jLocation).get(iLocation) - (jLocation) + 2);

                                if (creditCell instanceof JLabel) {
                                    creditCell.setBackground(((JLabel) creditCell).getBackground().darker());
                                }

                                cell.setBackground(defaultColor.darker());
                            }
                            @Override
                            public void mouseExited(MouseEvent e) {
                                Component creditCell = outputGridPanel.getComponent(currentCell + credit.get(jLocation).get(iLocation) - (jLocation) + 2);

                                if (creditCell instanceof JLabel) {
                                    creditCell.setBackground(((JLabel) creditCell).getBackground().brighter());
                                }

                                cell.setBackground(defaultColor);
                            }
                        });

                        cell.setHorizontalAlignment(SwingConstants.CENTER);
                        cell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                        outputGridPanel.add(cell);
                    }
                }

                // faults
                JLabel faultsLabelCell = new JLabel("Faults");
                faultsLabelCell.setHorizontalAlignment(SwingConstants.CENTER);
                faultsLabelCell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                faultsLabelCell.setOpaque(true);
                faultsLabelCell.setBackground(Color.BLACK);
                faultsLabelCell.setForeground(Color.WHITE);
                outputGridPanel.add(faultsLabelCell);

                for (int i = 0; i < frameList.size(); i++) {
                    JLabel cell = new JLabel(faults.contains(i) ? "!" : "");
                    cell.setHorizontalAlignment(SwingConstants.CENTER);
                    cell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                    cell.setOpaque(true);
                    cell.setBackground(Color.BLACK);
                    cell.setForeground(Color.WHITE);
                    outputGridPanel.add(cell);
                }

                // make output scrollable
                outputScrollPane = new JScrollPane(outputGridPanel);
                outputScrollPane.setBounds(PADDING, PADDING * 3, WIDTH - PADDING * 2, HEIGHT - PADDING * 5);
                window.add(outputScrollPane);

                window.revalidate();
                window.repaint();
            }
        });


    }

    public void show() {
        window.setVisible(true);
    }
}
