package mainApp;

import java.awt.Graphics2D;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;
import java.awt.Graphics;

/**
 * The Component to draw the Graph
 */
public class GraphComponent extends JPanel{  
    private ArrayList<Double> avgFitnessY;
    private ArrayList<Double> bestFitnessY;
    private ArrayList<Double> worstFitnessY;
    private ArrayList<Double> hammingDistance;
    private int totalGen; 
    private double xOffSet; 
    private int width = 1500;  
    private int height = 600; 
    private int rightMargin = 150;
    private int leftMargin = 100; 
    private ArrayList<Double> totalOnes;
    private ArrayList<Double> totalZeroes;
    private ArrayList<Double> totalThirdStates;
    private boolean thirdState; 
    
    /**
     * No-arg constructor
     */
    public GraphComponent (){ 
        this.avgFitnessY = new ArrayList<>();
        this.bestFitnessY = new ArrayList<>();
        this.worstFitnessY = new ArrayList<>();
        this.hammingDistance = new ArrayList<>();
        this.totalOnes = new ArrayList<>();
        this.totalZeroes = new ArrayList<>();
        this.totalThirdStates = new ArrayList<>();
        this.thirdState = false; 
        totalGen = 1; 
    }

    /**
     * Overrides the paintComponent method to paint the Graph on the screen
     */
    @Override
    public void paintComponent(Graphics g ){ 
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g; 
        xOffSet = (width-(leftMargin+rightMargin))/this.totalGen;

        g2.draw(new Line2D.Double(leftMargin, leftMargin, leftMargin, height-leftMargin));  
        g2.draw(new Line2D.Double(leftMargin, height-leftMargin, width-rightMargin, height-leftMargin));  

        for(int i = 0; i < 11; i++) { 
            double x = leftMargin + (((width - leftMargin - rightMargin-40)/10.0)*i); 
            g2.draw(new Line2D.Double(x, height - leftMargin-5, x, height - leftMargin + 5)); 
            g2.drawString("" + i*10, (int)x, height - leftMargin + 20); 
        }
        for(int i = 0; i < 11; i++) { 
            double y = leftMargin + (((height - leftMargin *2)/10.0)*i); 
            g2.draw(new Line2D.Double(leftMargin,y, leftMargin + 5, y)); 
            g2.drawString("" + (100-i*10), leftMargin-20 , (int)y+ 10); 
        }

        g2.setStroke(new BasicStroke(3));

        g2.drawString("Best Fitness", (float)width-rightMargin - 25, (float)(rightMargin*1.5 + 13));
        g2.drawString("Avg Fitness", (float)width-rightMargin - 25, (float)(rightMargin*1.5 + 43)); 
        g2.drawString("Worst Fitness", (float)width-rightMargin - 25, (float)(rightMargin*1.5 + 73));  
        g2.drawString("Hamming Distance", (float)width-rightMargin - 25, (float)(rightMargin*1.5 + 103));
        if(thirdState){ 

            g2.drawString("Total Ones", (float)width-rightMargin - 25,(float)(rightMargin*1.5 + 133)); 
            g2.drawString("Total Zeros", (float)width-rightMargin - 25,(float)(rightMargin*1.5 + 163)); 
            g2.drawString("Total Third State", (float)width-rightMargin - 25,(float)(rightMargin*1.5 + 193)); 

            g2.setColor(new Color(176,224,230));
            drawGraph(g2, totalThirdStates);
            g2.fill(new Rectangle2D.Double(width-rightMargin - 40, rightMargin*1.5 + 123,10,10)); 
            g2.setColor(new Color(0,128,0));
            drawGraph(g2, totalZeroes);
            g2.fill(new Rectangle2D.Double(width-rightMargin - 40, rightMargin*1.5 + 153,10,10)); 
            g2.setColor(new Color(173,255,47));
            drawGraph(g2, totalOnes);
            g2.fill(new Rectangle2D.Double(width-rightMargin - 40, rightMargin*1.5 + 183,10,10)); 

        }

        g2.setColor(Color.BLUE);
        drawGraph(g2, avgFitnessY);

        g2.fill(new Rectangle2D.Double(width-rightMargin - 40, rightMargin*1.5 + 33,10,10) ); 
        g2.setColor(new Color(255, 20, 147)); 
        drawGraph(g2,bestFitnessY); 

        g2.fill(new Rectangle2D.Double(width-rightMargin - 40, rightMargin*1.5 + 3,10,10) ); 
        g2.setColor(new Color(138, 43, 255)); 
        drawGraph(g2, worstFitnessY);

        g2.fill(new Rectangle2D.Double(width-rightMargin - 40, rightMargin*1.5 + 63,10,10) );
        g2.setColor(Color.BLACK); 
        drawGraph(g2, hammingDistance);
        g2.fill(new Rectangle2D.Double(width-rightMargin - 40, rightMargin*1.5 + 93,10,10) );
        
    }

    /**
     * Draws agraph based on the given array list and xOffset defined above-- percentage graph out of 100
     * @param g2 Graphics object that does the drawing
     * @param fitness array list to be graphed
     */
    public void drawGraph(Graphics2D g2, ArrayList<Double> fitness){ 
        for(int i=0; i< fitness.size()-1; i++){  
            double x1 = xOffSet*(i)+leftMargin;  
            double y1 = (height-leftMargin) - (height-(leftMargin*2))*(fitness.get(i)/100);  
            double x2 = xOffSet*(i+1)+leftMargin; 
            double y2 = (height-leftMargin) - (height-(leftMargin*2))*(fitness.get(i+1)/100);  
            g2.draw(new Line2D.Double(x1,y1,x2,y2)); 
        }

    }
    /**
     * Redraws the graph component with the new points for the lines
     * @param numGenerations the new number of generations
     * @param bestFit the next best fitness value
     * @param avgFit the next average fitness value
     * @param worstFit the next worst fitness value
     * @param hammingDistance the next Hamming distance value
     */
    public void updateGraphComponent( int numGenerations ,double bestFit, double avgFit, double worstFit,
                                     double hammingDistance, double totalZeroes, double totalOnes, double totalThirdStates ){ 
        this.totalGen = numGenerations; 
        this.bestFitnessY.add(bestFit); 
        this.avgFitnessY.add(avgFit); 
        this.worstFitnessY.add(worstFit); 
        this.hammingDistance.add(hammingDistance) ;
        if(thirdState){ 
            this.totalZeroes.add(totalZeroes); 
            this.totalOnes.add(totalOnes); 
            this.totalThirdStates.add(totalThirdStates); 
        } 
    
    }

    public void setThirdState(boolean thirdState){ 
        this.thirdState = thirdState; 
    }
        /**
     * Clears the graph so it can be remade
     */
    public void clear(){ 
        bestFitnessY.clear();
        avgFitnessY.clear();
        worstFitnessY.clear();
        hammingDistance.clear(); 
        totalOnes.clear();
        totalZeroes.clear();
        totalThirdStates.clear();
        
    }

}         
