import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * FileHandler
 * Creates survey_results.csv and appends survey rows to it.
 
 */
public class FileHandler {

    private String surveyFile;

    /**
     * Creates survey_results.csv (replacing any existing file)
     * and writes the header line.
     */
    public FileHandler() {
        surveyFile = "survey_results.csv";

        // TODO 1: Write the header line to the file.
        //   Header: DateTime,Name,StudyTime,Hours,Confidence,Flashcards,StudyGroup,Spot
        //   - This constructor must OVERWRITE the file, so do NOT use append mode here.
        try (PrintWriter writer = new PrintWriter(new FileWriter(surveyFile, false))) {
            // write the header line here
        	writer.print("DateTime,Name,StudyTime,Hours,Confidence,Flashcards,StudyGroup,Spot");
        	writer.close();
        } catch (IOException e) {
            // TODO: report the problem, for example with System.err.println(...)
        	System.err.println(e.getMessage());
        }
    }

    /**
     * Appends one line of survey data to the file.
     *
     * @param surveyData one complete CSV row (no trailing newline needed)
     */
    public void writeResults(String surveyData) {
        // TODO 2: Append surveyData to the file as ONE new line.
        //   - This time the FileWriter MUST be in APPEND mode.
        //   - Use println so each row ends with a line break.
    	try (PrintWriter writer = new PrintWriter(new FileWriter(surveyFile, true))) {
            // write the header line here
        	writer.print(surveyData);
        	writer.close();
        } catch (IOException e) {
            // TODO: report the problem, for example with System.err.println(...)
        	System.err.println(e.getMessage());
        }
    }
}