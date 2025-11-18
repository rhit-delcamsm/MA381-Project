package mainApp;

import javax.swing.JComponent;
import javax.swing.JFrame;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

/**
 * Draws a view of the entire Population's chromosomes by holding a Population
 */
public class PopulationComponent extends JComponent{
    private ArrayList<Chromosome> chromosomes = new ArrayList<>();
    private JFrame frame; 

    /**
     * Constructor for the PopulationComponent
     * @param chromosomes the chromosomes in the Population
     * @param frame the frame to draw on
     */
    public PopulationComponent(ArrayList<Chromosome> chromosomes, JFrame frame){
        this.frame = frame; 
        this.chromosomes = chromosomes; 
        this.frame.setVisible(false);
    }

    /**
     * Overrides the paintComponent method to display the Population as an nx10 display of
     * the Chromosomes in the population, capped if the frame is not tall enough
     */
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        int len = chromosomes.get(0).getGeneLength();
        int cap = getCap(chromosomes.size(), len);
        int x = 5; 
        int y = 15; 
        int dim = 5;
        int yOffSet = 5 + (len/10)*dim;
       
        for(int i = 0; i < cap ; i++){ 
            for (int k = 0; k < 10; k++){ 
                chromosomes.get(i*10 + k).drawOn(g2, x, y, dim, false);
                x+= 55; 
            }
            x=5; 
            y += yOffSet; 


        }
        
    }

    /**
     * Determine if there should be a cap (maximum number of rows of Chromosomes drawn)
     * on the PopulationComponent. If there should be a cap, calculates what that cap is
     * and returns it
     * @param size the size of the Population
     * @param geneLen the length of each Chromosome's gene
     * @return the maximum number of rows that can be displayed (size/10 if there is no cap)
     */
    public int getCap(int size, int geneLen){
        int sizeNeeded = (geneLen/10)*5;
        if(frame.getHeight() < sizeNeeded*(size/10)+(size/10)*5){
            return frame.getHeight()/(sizeNeeded+5)-1;
        }
        return size/10;
       
    } 

    /**
     * Sets the ArrayList of Chromosomes in the PopulationComponent
     * @param chromosomes
     */
    public void setChromosomes(ArrayList<Chromosome>chromosomes){ 
        this.chromosomes = chromosomes;
    }



}