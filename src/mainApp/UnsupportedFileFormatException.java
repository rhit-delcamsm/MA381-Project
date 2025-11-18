package mainApp;
import java.io.*;

/**
 * Custom exception type if the file is in the wrong format. The format is wrong if it:
 * a) Is more than 1 line
 * b) Contains an unknown character (not a 0, 1, or 2)
 * c) Contains text of a length that is not a multiple of 10
 */
public class UnsupportedFileFormatException extends IOException{
    private File origin;
    private int option;

    /**
     * Constructor
     * @param originFile the file the error originated from
     * @param throwOption the reason for the throw, passed in from the constructor call
     */
    public UnsupportedFileFormatException(File originFile, int throwOption){
        this.origin = originFile;
        this.option = throwOption;
    }

    /**
     * Prints the origin of the excepption and the reason for it to the console
     */
    public void printReport(){

        switch(option){
            case 1:
                System.err.println("Error: The file " + origin + " is more than 1 line. Reformat the file in order to run.");
                break;
            case 2:
                System.err.println("Error: The file " + origin + " contains an unknown character. Reformat the file in order to run.");
                break;
            case 3:
                System.err.println("Error: The file " + origin + "'s length is not a multiple of 10. Reformat the file in order to run.");
            default:
                break;
        }
    }
}
