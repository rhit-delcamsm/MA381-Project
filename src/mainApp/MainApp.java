package mainApp;
import java.io.*;

/**
 * Class: MainApp
 * @author w24_r102 (Katie Borromeo, Tori James, and Basil Grimes)
 * <br>Purpose: Top level class for CSSE220 Project containing main method 
 * <br>Restrictions: None
 */
public class MainApp {
	
	
	private void runApp() {
	System.out.println("It's GARPing time!");

		//OLD CODE FROM MILESTONE 1
		//Create and run a ChromosomeViewer on an individual Chromosome
		// while(true){
		// 	try{
		// 		ChromosomeViewer viewer = new ChromosomeViewer();
		// 		break;
		// 	}catch(UnsupportedFileFormatException uffE){
		// 		uffE.printReport();

		// 	}catch(FileNotFoundException fnfE){
		// 		System.err.println("Error: Could not find the selected file.");
		// 	}
		// 	catch(IOException ioE){
		// 		System.err.println("Error: General IOException from ChromosomeViewer");
		// 	}
		// }

		GraphViewer viewer = new GraphViewer("Fitness Over Generations"); 
		
	} 

	/**
	 * ensures: runs the application
	 * @param args unused
	 */
	public static void main(String[] args) {
		MainApp mainApp = new MainApp();
		mainApp.runApp();
			
	} 
}
