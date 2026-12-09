import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * SurveyFrame
 * The window for the Study Habits Survey. Inherits from JFrame.
 * Contains the inner class InnerActionListener.
 
 */
public class SurveyFrame extends JFrame {

    // ---------- Labels ----------
    private JLabel headingLabel;
    private JLabel nameLabel;
    private JLabel studyTimeLabel;
    private JLabel hoursLabel;
    private JLabel confidenceLabel;
    private JLabel methodsLabel;
    private JLabel spotLabel;
    private JLabel submissionCounter;
    private int numSubmissions;

    // ---------- Input components ----------
    private JTextField nameTextField;
    private JRadioButton morningRadioButton;
    private JRadioButton afternoonRadioButton;
    private JRadioButton nightRadioButton;
    private ButtonGroup radioButtonGroup;
    private JSpinner hoursSpinner;
    private JSlider confidenceSlider;
    private JCheckBox flashcardsCheckBox;
    private JCheckBox groupCheckBox;
    private JComboBox<String> spotComboBox;
    private String[] spotOptions = {"Library", "Home", "Coffee shop"};

    // ---------- Buttons and helper object ----------
    private JButton clearButton;
    private JButton submitButton;
    private FileHandler fileHandler;

    // ---------- Constants (use them in the constructor AND in clearForm) ----------
    private static final int DEFAULT_HOURS = 10;
    private static final int DEFAULT_CONFIDENCE = 5;
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");

    /**
     * Builds the survey window.
     */
    public SurveyFrame() {
        super("Study Habits Survey");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // TODO 1: Create the FileHandler object (ONCE, here in the constructor).
        // fileHandler = ...
        this.fileHandler = new FileHandler();
        // STEP A: create and configure components

        // ----- WORKED EXAMPLE (done for you) -----
        headingLabel = new JLabel("Study Habits Survey", SwingConstants.CENTER);
        headingLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        nameLabel = new JLabel("Name:");
        nameTextField = new JTextField(20);
        // TODO 2: Create the remaining labels (studyTimeLabel, hoursLabel,
        //         confidenceLabel, methodsLabel, spotLabel).
        //         Suggested text:
        //           "When do you study best?"
        //           "Hours studied per week:"
        //           "Confidence in this course (0-10):"
        //           "Which study methods do you use?"
        //           "Where do you usually study?"
        studyTimeLabel = new JLabel("When do you study best?");
        hoursLabel = new JLabel("Hours studied per week:");
        confidenceLabel = new JLabel( "Confidence in this course (0-10):");
        methodsLabel = new JLabel("Which study methods do you use?");
        spotLabel = new JLabel("Where do you usually study?");
        // TODO 3: Create the three radio buttons ("Morning", "Afternoon", "Night"),
        //         create radioButtonGroup, and add all three buttons to the group.
        //         (Remember: the group makes them exclusive, but you will still add
        //          the BUTTONS to the form panel so they appear on screen.)
        morningRadioButton = new JRadioButton("Morning");
        afternoonRadioButton = new JRadioButton("Afternoon");
        nightRadioButton = new JRadioButton("Night");
        radioButtonGroup = new ButtonGroup();
        radioButtonGroup.add(morningRadioButton);
        radioButtonGroup.add(afternoonRadioButton);
        radioButtonGroup.add(nightRadioButton);
        // TODO 4: Create hoursSpinner: min 0, max 40, step 1, start at DEFAULT_HOURS.
        //         Hint: new JSpinner(new SpinnerNumberModel(start, min, max, step))
        hoursSpinner = new JSpinner(new SpinnerNumberModel(DEFAULT_HOURS, 0, 40, 1));
        // TODO 5: Create confidenceSlider: min 0, max 10, start at DEFAULT_CONFIDENCE.
        //         Then turn on major tick marks (spacing 1), paint ticks, and paint labels.
        //         Tip: confidenceSlider.setPreferredSize(new Dimension(300, 45));
        confidenceSlider = new JSlider(0,10,DEFAULT_CONFIDENCE);
        confidenceSlider.setPreferredSize(new Dimension(300, 45));
        confidenceSlider.setMajorTickSpacing(1);
        confidenceSlider.setPaintTicks(true);
        confidenceSlider.setPaintLabels(true);
        // TODO 6: Create flashcardsCheckBox ("Flashcards") and groupCheckBox ("Study group").
        flashcardsCheckBox = new JCheckBox("FlashCards");
        groupCheckBox = new JCheckBox("Study group");
        // TODO 7: Create spotComboBox using the spotOptions array.
        spotComboBox = new JComboBox<>(spotOptions);
        spotComboBox.setSelectedItem(0);
        // TODO 8: Create clearButton ("Clear") and submitButton ("Submit"), then create ONE
        //         InnerActionListener and register it on BOTH buttons.
        clearButton = new JButton("Clear");
        submitButton = new JButton("Submit");
        
        InnerActionListener listener = new InnerActionListener();
        clearButton.addActionListener(listener);
        submitButton.addActionListener(listener);
        
        // STEP B: layout
        setLayout(new BorderLayout(10, 10));
        add(headingLabel, BorderLayout.NORTH);
        add(buildFormPanel(), BorderLayout.CENTER);

        // uncomment the next line to show the buttons.
        add(buildButtonPanel(), BorderLayout.SOUTH);
        
        pack();
        setLocationRelativeTo(null);
        
        
        
    }

    /**
     * Builds the center panel: a single column of "question" blocks.
     */
    private JPanel buildFormPanel() {
        JPanel form = new JPanel(new GridLayout(0, 1, 0, 6));   // any rows, 1 column
        form.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        // DONE for you:
        form.add(createQuestion(nameLabel, nameTextField));
        
        // TODO 9a: Add the remaining questions IN THIS ORDER using createQuestion(...):
        //   1. studyTimeLabel   + the 3 radio buttons      (pass all three)
        form.add(createQuestion(studyTimeLabel,morningRadioButton,afternoonRadioButton,nightRadioButton));
        //   2. hoursLabel       + hoursSpinner
        form.add(createQuestion(hoursLabel,hoursSpinner));
        //   3. confidenceLabel  + confidenceSlider
        form.add(createQuestion(confidenceLabel,confidenceSlider));
        //   4. methodsLabel     + the 2 check boxes
        form.add(createQuestion(methodsLabel,flashcardsCheckBox,groupCheckBox));
        //   5. spotLabel        + spotComboBox
        form.add(createQuestion(spotLabel,spotComboBox));
        return form;
    }

    /**
     * HELPER (provided): builds one question block, with the label on top
     * and the input component(s) underneath.
     */
    private JPanel createQuestion(JLabel label, JComponent... controls) {
        JPanel panel = new JPanel(new BorderLayout(0, 3));
        panel.add(label, BorderLayout.NORTH);

        JPanel controlRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        for (JComponent control : controls) {
            controlRow.add(control);
        }
        panel.add(controlRow, BorderLayout.CENTER);
        return panel;
    }

    /**
     * HELPER (provided): Clear on the left, Submit on the right.
     */
    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(5, 15, 10, 15));
        panel.add(clearButton, BorderLayout.WEST);
        panel.add(submitButton, BorderLayout.EAST);
        return panel;
    }

    
    //  Inner class: reacts to both buttons

    private class InnerActionListener implements ActionListener {

        /**
         * Called when either button is clicked.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            // TODO 10: If the SUBMIT button was the source (e.getSource() == submitButton):
            //   a) Gather the form data:
            //        timestamp : LocalDateTime.now().format(DATE_FORMAT)
            //        name      : nameTextField.getText().trim()
            //        studyTime : "Morning", "Afternoon", "Night", or "none"   (isSelected())
            //        hours     : hoursSpinner.getValue()      <- returns an Object, so convert it
            //        confidence: confidenceSlider.getValue()
            //        flashcards, group : isSelected()
            //        spot      : spotComboBox.getSelectedItem()  <- returns an Object, so convert it
            //   b) Join them with commas, in the EXACT column order of the header
            //   c) Call fileHandler.writeResults(thatString)
        	if (e.getSource() == submitButton){
        		// Gather the form data
        		String timestamp = LocalDateTime.now().format(DATE_FORMAT);
        		String name = nameTextField.getText().trim();
        		String studyTime = "";
        		if (morningRadioButton.isSelected()) {
        			studyTime = "Morning";
        		} else if (afternoonRadioButton.isSelected()) {
        			studyTime = "Afternoon";
        		} else if (nightRadioButton.isSelected()) {
        			studyTime = "Night";
        		}
        		String hours = hoursSpinner.getValue().toString();
        		int confidence = confidenceSlider.getValue();
        		Boolean flashcards = flashcardsCheckBox.isSelected();
        		Boolean group = groupCheckBox.isSelected();
        		String spot = spotComboBox.getSelectedItem().toString();
        		// join with commas
        		String ret = "\n";
        	//   Header: DateTime,Name,StudyTime,Hours,Confidence,Flashcards,StudyGroup,Spot
        		ret += timestamp	+",";
        		ret += name			+",";
        		ret += studyTime	+",";
        		ret += hours		+",";
        		ret += confidence	+",";
        		ret += flashcards	+",";
        		ret += group		+",";
        		ret += spot;
        		// call fileHandler.writeResults(thatString)
        		fileHandler.writeResults(ret);
        	}
            // TODO 11: For BOTH buttons, call clearForm() at the end.
        	clearForm();
        }

        /**
         * Resets every input to its default value.
         */
        private void clearForm() {        	
            // TODO 12: Reset ALL of these:
            //   - name text field      (empty text)
        	nameTextField.setText("");;
            //   - radio buttons        (nothing selected: look at ButtonGroup.clearSelection())
        	radioButtonGroup.clearSelection();
            //   - hours spinner        (DEFAULT_HOURS)
        	hoursSpinner.setValue(DEFAULT_HOURS);
            //   - confidence slider    (DEFAULT_CONFIDENCE)
        	confidenceSlider.setValue(DEFAULT_CONFIDENCE);
            //   - both check boxes     (unchecked)
        	flashcardsCheckBox.setSelected(false);
        	groupCheckBox.setSelected(false);
            //   - combo box            (first option)
        	spotComboBox.setSelectedIndex(0);
        }
    }
}