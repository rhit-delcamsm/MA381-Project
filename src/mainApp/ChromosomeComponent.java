package mainApp;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import javax.swing.JComponent;

/**
 * Creates a chromosome to be drawn and displayed to the screen
 */
public class ChromosomeComponent extends JComponent { 
    private Chromosome chromosome;
    private boolean editable = true; 
    private int dimension; 
    private boolean numbers; 

    /**
     * Constructor
     * @param chromosome the chromosome
     */
    public ChromosomeComponent(Chromosome chromosome, int dim, boolean numbers){
        this.dimension = dim; 
        this.numbers = numbers; 

        this.chromosome = chromosome;
    }

    /**
     * No-arg contructor
     */
    public ChromosomeComponent(){ 
        this.numbers = true; 
        String gene = "111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111111"; 
        this.chromosome = new Chromosome(gene,gene, 1); 
        dimension = 1;
    }

    /**
     * Displays the chromosomeComponent
     */
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        this.chromosome.drawOn(g2,0, 10, dimension,numbers );
    }

    /**
     * Calls the Chromosome's flip method to flip the chromosome at the point passed
     * into the method (have to subtract 60 to account for the height of each box)
     * @param p the Point
     */
    public void flipAtPoint(Point p){
        if(editable){
        this.chromosome.flip(new Point((int)p.getX(), (int)(p.getY()-60)));
        }
    }

    /**
     * Sets the child to be drawn
     * @param child the Chromosome
     */
    public void setChild(Chromosome child){
        this.chromosome = child;
    }
    public void setChromosome(Chromosome chrom, int dim){ 
        this.chromosome = chrom; 
        this.dimension = dim; 
    }
}
