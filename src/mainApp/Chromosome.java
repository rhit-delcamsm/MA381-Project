package mainApp;

import java.util.ArrayList;
import java.util.Random;
import java.awt.*;
import java.util.HashMap;

/**
 * Represents a Chromosome that contains a Gene as an ArrayList of 0s, 1s, and sometimes 2s that
 * represent the alleles in the gene. The gene is tracked as both an ArrayList of integers and 
 * an ArrayList of Rectangles for drawing purposes. The Chromosome can calculate its own fitness
 * by different fitness functions. It can mutate itself (randomly flipping some alleles in the gene)
 * and create its own child chromosomes by deep copying itself. The Chromosme implements the Comparable
 * interface so that it can be compared based on its calculated fitness.
 */
public class Chromosome implements Comparable<Chromosome> {
    private ArrayList<Integer> gene = new ArrayList<>(); 
    private ArrayList<Rectangle> alleles = new ArrayList<>(); 
    private ArrayList<Integer> idealGene = new ArrayList<>(); 
    private HashMap<Integer, Integer> thirdStates = new HashMap<Integer, Integer>();
    private ArrayList<Integer> phenotype;

    private int generation = 1;

    private double fitness = 0.0; 

    /**
     * Constructor for Chromosome class. Uses Strings to initialize both its gene and its ideal gene
     * @param newGene String that will become the ArrayList gene
     * @param newIdealGene String that will become the ArrayList idealGene
     */
    public Chromosome (String newGene, String newIdealGene, int option){        
        for(int i = 0; i < newGene.length(); i++){
            this.gene.add(newGene.charAt(i)-'0');
            if(newGene.charAt(i) - '0' == 2){
                thirdStates.put(i, 2);
            }
        }
        this.phenotype = new ArrayList<Integer>(this.gene);
        for(int i = 0; i < newIdealGene.length(); i++){ 
            this.idealGene.add(newIdealGene.charAt(i)-'0'); 
        }

        if(option == 0){
            this.fitness = calculateSimpleFitness();
        }

        else if(option == 1){
            this.fitness = calculateFitnessByDifference();
        }

        else if(option == 2){
            this.fitness = calculateFitnessConsecutive();
        }
    }

    /**
     * Constructor for Chromosome class. Uses an ArrayList to initialize its gene and a String to 
     * initialize its ideal gene
     * @param newGene String that will become the ArrayList gene
     * @param newIdealGene String that will become the ArrayList idealGene
     */
    public Chromosome (ArrayList<Integer> newGene, String newIdealGene, int option){ 
        this.gene = newGene;
        for(int i = 0; i < this.gene.size(); i++){
            if(newGene.get(i) == 2){
                thirdStates.put(i, 2);
            }
        }
        this.phenotype = new ArrayList<Integer>(this.gene);
        for(int i = 0; i < newIdealGene.length(); i++){ 
            this.idealGene.add(newIdealGene.charAt(i)-'0'); 
        }

        if(option == 0){
            this.fitness = calculateSimpleFitness();
        }

        else if(option == 1){
            this.fitness = calculateFitnessByDifference();
        }

        else if(option == 2){
        this.fitness = calculateFitnessConsecutive();
        }
    }

    /**
     * Constructor for the Chromosome class that uses ArrayLists to initialize both its gene and
     * its ideal gene
     * @param newGene ArrayList that will become its gene
     * @param newIdealGene ArrayList that will become its ideal gene
     * @param thirdState boolean if the third state is active
     */
    public Chromosome(ArrayList<Integer> newGene, ArrayList<Integer> newIdealGene, int option){
        this.gene = newGene;
        this.phenotype = new ArrayList<Integer>(this.gene);
        for(int i = 0; i < this.gene.size(); i++){
            if(newGene.get(i) == 2){
                thirdStates.put(i, 2);
            }
        }
        this.idealGene = newIdealGene;

        if(option == 0){
            this.fitness = calculateSimpleFitness();
        }

        else if(option == 1){
            this.fitness = calculateFitnessByDifference();
        }

        else if(option == 2){
            this.fitness = calculateFitnessConsecutive();
        }
    }

    /**
     * Constructor for Chromosome class. Uses a String to initialize the gene and an
     * ArrayList to initialize its ideal gene
     * @param newGene String that will become the ArrayList gene
     * @param newIdealGene ArrayList that will become the ArrayList idealGene
     */
    public Chromosome (String newGene, ArrayList<Integer> idealGene, int option){        
        for(int i = 0; i < newGene.length(); i++){
            this.gene.add(newGene.charAt(i)-'0');
            if(newGene.charAt(i) - '0' == 2){
                thirdStates.put(i, 2);
            }
        }
        this.phenotype = new ArrayList<Integer>(this.gene);
        this.idealGene = idealGene;

        if(option == 0){
            this.fitness = calculateSimpleFitness();
        }

        else if(option == 1){
            this.fitness = calculateFitnessByDifference();
        }

        else if(option == 2){
            this.fitness = calculateFitnessConsecutive();
        }
    }

    /**
     * Calculates the simple fitness of the Chromosome by counting the number of 1s in the gene
     * @return
     */
    public double calculateSimpleFitness(){
        int count = 0;
        for(int i = 0; i < this.gene.size(); i++){
            if(this.gene.get(i) == 1){
                count++;
            }
        }
        this.fitness = 1.0*count/gene.size() * 100;
        return this.fitness;
    }

    /**
     * Calculates the fitness of the phenotype by counting the number of 1s in it
     * @param phenotype the phenotype
     * @return fitness the fitness of the phenotype
     */
    public int calculatePhenotypeFitness(ArrayList<Integer> phenotype){
        int count = 0;
        for(int i = 0; i < phenotype.size(); i++){
            if(phenotype.get(i) == 1){
                count++;
            }
        }
        return count;
    }
    
    /**
     * Calculates the fitness of the Chromosome by comparing each index in the Chromosome's gene
     * to the same index in the idealGene, increasing the count if they are the same
     * @return fitness the count of identical alleles between the Chromosome's gene
     * and the idealGene
     */
    public double calculateFitnessByDifference(){ 
        int count = 0; 
        for( int i = 0; i < this.gene.size() - 1; i++){ 
            if(this.gene.get(i) == this.idealGene.get(i)){ 
                count++; 
            }
        }
        this.fitness = count;
        return this.fitness;
    }

    /**
     * Calculates the fitness of the Chromosome by counting the number of consecutive 1s in
     * the Chromosome's gene
     * @return fitness the count of consecutive ones
     */
    public double calculateFitnessConsecutive(){
        int count = 0;
        int countOnesConsec = 0;
        for(int i = 0; i < this.gene.size() - 1; i++){
            if(this.gene.get(i) == 1){
                count++;
            }else{
                if(count > countOnesConsec){
                    countOnesConsec = count;
                }
            }
        }
        this.fitness = countOnesConsec;
        return this.fitness;
    }

    /**
     * Returns the fitness as calculated by the fitness function
     * @return double : the fitness
     */
    public double getFitness(){ 
        return this.fitness; 
    }

    /**
     * Updates the ideal gene for the goal of the chromosome's evolution
     * @param newIdealGene the updated ideal gene
     */
    public void updateIdealGene(String newIdealGene){
        this.idealGene.clear(); 
        for(int i = 0; i < newIdealGene.length(); i++){ 
            this.idealGene.add((int)newIdealGene.charAt(i)); 
        }
    }

    /**
     * Updates the current gene of this Chromosome
     * @param newGene the new state of the current gene
     */
    public void updateCurrentGene(String newGene){ 
        this.gene.clear(); 
         for(int i = 0; i < newGene.length(); i++){ 
            this.idealGene.add((int)newGene.charAt(i)); 
        } 
    }

    /**
     * Draws the Chromosome to the screen as rows of 10 boxes of width and height 60.
     * Each box is black if the gene's value at its index is 1, and blue if it is 0.
     * Once drawn, each box is added to the Chromosome's alleles field so that they can
     * be used for collision. The alleles field is cleared at the beginning of the method
     * call to clear the memory of excess boxes.
     * 
     * BIOLOGICAL NOTE: The boxes may not actually be alleles, but I'm a computer science
     *                  major, not a biologist, so it's not my job to know that ¯\_(ツ)_/¯
     * 
     * @param g2 the Graphics2D object that will do the drawing
     */
    public void drawOn(Graphics2D g2, int startingX, int startingY, int dimension, boolean numbers){
        alleles.clear();
        int x = startingX;
        int y = startingY;
        int dX = dimension;
        int dY = dimension;
        for(int i = 0; i < this.gene.size(); i+=10){
            for(int j = 0; j < 10; j++){
                if(this.gene.get(i+j) == 0){
                    g2.setColor(Color.BLUE);
                }
                else if(this.gene.get(i+j) == 1){
                    g2.setColor(Color.BLACK);
                }
                else if(this.gene.get(i+j) == 2){
                    g2.setColor(new Color(153, 50, 204));
                }
                Rectangle allele = new Rectangle(x, y, dimension, dimension);
                g2.fill(allele);
                this.alleles.add(allele);
                g2.setColor(Color.WHITE);
                if(numbers)g2.drawString("" + alleles.size(), x, y+10);
                x += dX;

            }
            x -= dX * 10;
            y += dY;
        }
    }

    /**
     * Randomly mutates Chromosome based on an entered mutation rate percentage
     * (entered as an integer 0 through 100)
     * Allows for different allele values based on if the third state flag is
     * active or not
     * @param percMutate the mutation rate percentage
     */
    public void mutate(int percMutate){
        if(percMutate > 0){ 
            Random random = new Random();
            for(int i = 0; i <= gene.size()-1; i++){ 
                double chanceToChange = (random.nextDouble() * 100);
                if(chanceToChange < percMutate){
                    if(gene.get(i) == 1){
                        gene.set(i, 0);
                    } else if(gene.get(i) == 0){
                        gene.set(i, 1);
                    }
                }
            }
        }
    }

    /**
     * Simulates a chromosome's lifetime wherein it can learn by randomly flipping all of the 2s in its genotype
     * Calculates the fitness according to the formula 1 + 19*n/1000, where n is the number of days that remain
     * after the organism has hit its target of all 1s. Returns the fitness as a percentage out of 100.
     * @return the fitness as a percentage out of 100
     */
    public double lifetime(){
        int days = 0;

        //Check for a 0 (break condition: fitness will always be 1 if the gene contains any 0s)
        for(int allele : this.gene){
            if(allele == 0){
                return 1.0;
            }
        }

        phenotype = new ArrayList<Integer>(gene);
        Random random = new Random();
        while(days <= 1000){
            //Change the phenotype by flipping the third state alleles
            for(int index : thirdStates.keySet()){ 
                int chanceToChange = random.nextInt(2);
                if(chanceToChange == 0){
                    phenotype.set(index, 1);
                }else{
                    phenotype.set(index, 0);
                }
            }

            if(calculatePhenotypeFitness(phenotype) == 100){
                break;
            }
            days++;
        }
        return (((1.0 + 19.0*(1000 - (days-1)))/1000.0)/20)*100;
    }

    /**
     * Flips the allele that contains the Point passed into the method
     * @param p the Point
     */
    public void flip(Point p){
        for(int i = 0; i <= alleles.size()-1; i++){
            if(alleles.get(i).contains(p)){
                if(gene.get(i) == 0){ 
                    gene.set(i, 1);
                }
                else if(gene.get(i) == 1){
                    gene.set(i, 2);
                }
                else if(gene.get(i) == 2){
                    gene.set(i, 0);
                }
            }
        }
    }

    /**
     * Returns the Chromosome's gene formatted as a single continuous String of 1s or 0s
     * @return geneString the gene as a String
     */
    public String getGeneAsString(){
        String geneString = "";
        for(int allele : gene){
            geneString = geneString + (char) (allele + '0');
        }
        return geneString;
    }

    /**
     * Returns the Chromosome's gene as an ArrayList of Integers either 1 or 0 
     * (or 2 if the third state is implemented)
     * @return gene the gene as an ArrayList of Integers
     */
    public ArrayList<Integer> getGeneAsArrayList(){
        return this.gene;
    }

    /**
     * Returns the Chromosome's ideal gene as a String of character 1s or 0s
     * @return idealString the Chromosome's ideal gene represented as a String
     */
    public String getIdealGeneAsString(){
        String idealString = "";
        for(int allele : idealGene){
            idealString = idealString + (char)(allele + '0');
        }
        return idealString;
    }

    /**
     * Makes a Chromosome able to be compared to another Chromosome. By the design of Comparable objects,
     * if a < b, a negative number is returned
     * if a > b, a positive number is returned
     * if a == b, a 0 is returned
     * @param other the other Chromosome to compare to
     * @return a number according to the comparing specifications above
     */
    @Override
    public int compareTo(Chromosome other) {
        if(this.fitness > other.fitness){
            return -1;
        }else if(this.fitness < other.fitness){
            return 1;
        }
        return 0;
    }

    /**
     * Creates an offpsring Chromosome by deep copying the existing Chromosome's gene and ideal gene,
     * then mutating the offpring according to the defined mutation rate
     * @param mutationRate the mutation rate of the offspring
     * @return the new offspring Chromosome
     */
    public Chromosome spawnOffspring(int mutationRate, int selectionOption){
        Chromosome offspring = new Chromosome(this.getGeneAsString(), this.getIdealGeneAsString(), selectionOption);
        offspring.mutate(mutationRate); 
        offspring.setGeneration(this.generation + 1);
        return offspring;
    }

    /**
     * Sets the generation number of the Chromosome
     * @param newGen the new generation number
     */
    public void setGeneration(int newGen){
        this.generation = newGen; 
    }

    /**
     * Returns the length of the gene
     * @return gene.size() the length of the gene ArrayList
     */
    public int getGeneLength(){
        return this.gene.size();
    }

    /**
     * Returns the Chromosome's generation number
     * @return generation the generation number
     */
    public int getGeneration(){ 
        return this.generation; 
    }

    /**
     * Returns the Y dimension of the Chromosome
     * @return gene.size()/10 the Y dimension
     */
    public int getYDim(){ 
        return gene.size()/10; 
    }

    /**
     * Overrides the Object class's toString method to give a more descriptive String
     * representation of the Chromosome
     */
    @Override
    public String toString(){ 
        return "Chromosome" + generation + "Fitness: " + this.fitness + ";  ";  
    }

    /**
     * Returns the number of ones in the phenotype
     * @return the number of 1s in the phenotype
     */
    public int getOnesInPhenotype(){
        int count = 0;
        for(int allele : this.phenotype){
            if(allele == 1){
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the number of zeroes in the phenotype
     * @return the number of 0s in the phenotype
     */
    public int getZeroesInPhenotype(){
        int count = 0;
        for(int allele : this.phenotype){
            if(allele == 0){
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the number of third states (in our case 2s) in the phenotype
     * @return the number of third states in the phenotype
     */
    public int getThirdStatesInPhenotype(){
        int count = 0;
        for(int allele : this.phenotype){
            if(allele == 2){
                count++;
            }
        }
        return count;
    }

    /**
     * Sets the Chromosome's fitness (needed for third state implementation)
     * @param newFitness the new fitness
     */
    public void setFitness(double newFitness){
        this.fitness = newFitness;
    }

}