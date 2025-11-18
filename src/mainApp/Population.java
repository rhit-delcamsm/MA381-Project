package mainApp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;

/**
 * The Population class manages an ArrayList of Chromosomes that represent a biological Population.
 * Population can implement different selection methods (Truncation, Roulette Wheel, and Ranked), fitness
 * functions (Simple Fitness, Fitness by Difference, and Consecutiveness), and ideal gene options. The Population
 * can calculate its average fitness. It can run an evolutionary loop wherein Chromosomes are selected and
 * made to create children that are allowed to mutate. It is also able to implement crossover between
 * two Chromosomes and elitism. The Population initializes its Chromosomes using a seeded random number generator.
 */
public class Population {
    private ArrayList<Chromosome> chromosomes = new ArrayList<Chromosome>();
    private ArrayList<Integer> idealGene = new ArrayList<Integer>(); 
    private int size;
    private int fitnessOption; 
    private int selectOption;
    private boolean crossoverPresent;
    private boolean thirdState;
    private int generations;
    private double averageFitness; 
    private int mutationRate;
    private int seed;
    private int elitismNum; 
    private int total1s;
    private int total0s;
    private int total2s;
    private double totalAllele; 

    /**
     * Constructor for a Population
     * @param geneLength the length of the gene in each chromosome
     * @param populationSize the size of the population
     * @param mutationRate the mutation rate
     * @param crossoverPresent if the chromosomes experience crossover during evolution
     * @param thirdPresent if the third state can be used in the simulation  (changes the way the simulation runs in order to reproduce the paper)
     * @param fitnessOption the option for what fitness function will be used
     *                          0 for Simple Fitness
     *                          1 for Fitness by Individual Difference
     * @param selectionOption the option for what selection type will be used
     *                          0 for Truncate Select
     *                          1 for Roulette Wheel Select
     *                          2 for Ranked Select
     * @param idealType the option for the ideal gene's string
     *                          0 for None (all 1s of any genome length)
     *                          1 for All 0s
     *                          2 for Among Us
     *                          3 for Mushroom (requires 3rd state)
     */
    public Population(int geneLength, int populationSize, int mutationRate, 
                    int fitnessOption, int selectionOption, int idealType, boolean crossoverPresent, int elitismPer){
        
        this.size = populationSize;
        this.fitnessOption = fitnessOption;
        this.selectOption = selectionOption;
        this.crossoverPresent = crossoverPresent;
        this.elitismNum = (int)(size * (elitismPer/100.0)); 
        this.averageFitness = 0;
        this.generations = 0;
        this.mutationRate = mutationRate;
        this.crossoverPresent = crossoverPresent;
        this.totalAllele = this.size*geneLength; 

        if(this.selectOption == 3) {
            this.thirdState = true;
            idealType = 0;
            this.fitnessOption = 3;
            this.crossoverPresent = false;
        }
        switch(idealType){
            default:
            break;
            case 0: 
                for(int i = 0; i < geneLength; i++){
                   idealGene.add(1);
                }
                break;
            case 1:
                for(int i = 0; i < geneLength; i++){
                    idealGene.add(0);
                }
                break;
            case 2:
                geneLength = 100;
                idealGene = new ArrayList<Integer>(Arrays.asList(1,1,0,0,0,0,0,1,1,1,1,0,1,1,1,1,1,0,1,1,0,0,0,0,0,1,1,0,0,0,0,1,1,1,0,1,1,0,1,0,0,1,1,1,0,1,1,0,1,0,0,0,0,0,0,1,1,0,1,0,1,0,1,1,1,1,1,0,0,0,1,0,1,0,0,1,1,0,1,1,1,0,1,1,0,1,1,0,1,1,1,0,0,0,0,0,0,0,1,1));
                break;
            case 3:
                geneLength = 100;
                idealGene = new ArrayList<Integer>(Arrays.asList(1,1,1,0,0,0,0,1,1,1,1,1,0,1,1,1,1,0,1,1,1,0,1,0,1,0,1,1,0,1,0,1,0,1,1,1,0,1,1,0,0,1,1,1,0,1,1,1,1,0,1,0,0,1,1,0,1,0,0,1,1,1,1,0,1,1,0,1,1,1,1,1,1,0,1,1,0,1,1,1,1,1,1,0,1,1,0,1,1,1,1,1,1,0,1,1,0,1,1,1));
                break;
        }

        for(int i = 0; i < this.size; i++){
            ArrayList<Integer> individualGene = new ArrayList<Integer>(); 
            Random random = new Random();
            if(this.thirdState == true){
                for(int j = 0; j < geneLength; j++){
                    individualGene.add(random.nextInt(3));
                }
            } else{
                for(int j = 0; j < geneLength; j++){
                    individualGene.add(random.nextInt(2));
                }
            }
            //Increment the seed so that each gene is being randomized based on a different seed.
            //If the seed is not incremented, every chromosome would be the same
            //seed++;
            
            Chromosome individual = new Chromosome(individualGene, this.idealGene, this.fitnessOption);
            chromosomes.add(individual);
        }
        this.getAverageFitness();
    }

    /**
     * Displays all of the Chromosomes in the Population and their Simple Fitness values
     */
    public void displayChromosomes(){
        for(int i = 0; i < this.chromosomes.size(); i++){
        }
    }

    /**
     * Displays an individual chromosome and its Fitness value
     * @param index the index of the individual
     * @param fitnessOption the option for the fitness function that the individual calculates
     */
    public void displayIndividual(int index, int fitnessOption){
    }

    /**
     * Simple evolutionary loop that selects using the selection option and truncates using
     * the truncation option
     * 0 for Simple Selection
     * 1 for Selection by Difference
     * 2 for Selection by Consecutiveness
     * @param mutationRate the mutation rate of the offspring produced by the selected chromosomes
     */
    public void evolve(){
        this.total1s = 0;
        this.total0s = 0;
        this.total2s = 0;

        if(this.selectOption == 0){
            truncateSelect();
        }

        else if(this.selectOption == 1){
            rouletteWheel();
        }

        else if(this.selectOption == 2){
             rankedSelect();
        }

        else if(this.selectOption == 3){
            researchSelect();
        }

         if(this.crossoverPresent){
            crossover();
        }
    }
    
    /**
     * Performs truncation selection by eliminating the bottom half of the chromosomes and
     * making new chromosomes based on the remaining top half
     */
    public void truncateSelect(){
        selectByFitness();
        ArrayList<Chromosome> newChromosomes = new ArrayList<Chromosome>();
        for (int i = 0; i< elitismNum; i++){ 
            newChromosomes.add(chromosomes.get(i)); 
        }
        int numToKill = this.chromosomes.size()/2;
        for(int i = 0; i < numToKill; i++){
            this.chromosomes.remove(numToKill);
        }

        int numParents = this.chromosomes.size(); 
        for(int i = 0; i < numParents; i++){
            newChromosomes.add(this.chromosomes.get(i).spawnOffspring(this.mutationRate, this.fitnessOption));
            newChromosomes.add(this.chromosomes.get(i).spawnOffspring(this.mutationRate, this.fitnessOption));
        }
        
        this.chromosomes = newChromosomes; 
        for(int i= chromosomes.size()-1; i > size-1; i--){ 
            chromosomes.remove(i); 
        }
        selectByFitness(); 
        this.generations++;
    }

    /**
     * Performs Roulette Wheel Selection by giving all the chromosomes in a population a certain chance of being
     * selected based on their fitness. Then chromosomes are randomly selected, with more fit chromosomes having a higher
     * chance of being selected
     */
    public void rouletteWheel(){
        selectByFitness();
        ArrayList<Chromosome> elite = new ArrayList<>(); 
        for(int i = 0; i <elitismNum; i++){ 
            elite.add(chromosomes.get(i)); 
        }
        
        ArrayList<Chromosome> newChromosomes = new ArrayList<Chromosome>();
        for(int i = 0; i< size/2; i++){ 
            double max = 0; 
            double rouletteSelect = 100;
            HashMap<Double, Chromosome> percentages = new HashMap<Double, Chromosome>();
            for(int k = 0; k < chromosomes.size(); k++){
                double key = this.chromosomes.get(i).getFitness() / selectByFitness(); 
                percentages.put(key, this.chromosomes.get(i));
                if(key>max){ 
                    max = key; 
                }
            }
            double rouletteChance = Math.random() * max;
            for(double fitness : percentages.keySet()){
                if(fitness >= rouletteChance && rouletteSelect > fitness){
                    rouletteSelect = fitness; 
                    
                }
            }
            newChromosomes.add(percentages.get(rouletteSelect)); 
            chromosomes.remove(percentages.get(rouletteSelect)); 
        }
        chromosomes = newChromosomes; 

        int numParents = this.chromosomes.size(); 
        for(int i =0; i < numParents; i++){
            elite.add(this.chromosomes.get(i).spawnOffspring(this.mutationRate, this.fitnessOption));
            elite.add(this.chromosomes.get(i).spawnOffspring(this.mutationRate, this.fitnessOption));
        }
        this.chromosomes = elite; 
        for(int i= chromosomes.size()-1; i > size-1; i--){ 
            chromosomes.remove(i); 
        }
        selectByFitness();
        
        this.generations++;
    } 

    /**
     * Performs ranked selection by taking in the population and assigning them a chance of being selected
     * based on where they are in the list, instead of fitness like Roulette Wheel would
     */
    public void rankedSelect(){
        ArrayList<Chromosome> newChromosomes = new ArrayList<>(); 
        selectByFitness();
        ArrayList<Chromosome> elite = new ArrayList<>(); 
        for(int i = 0; i <elitismNum; i++){ 
            elite.add(chromosomes.get(i)); 
        }
        for(int k = 0; k< size/2; k++){ 
            double total = (chromosomes.size()* (chromosomes.size()+ 1))/2; 
            HashMap<Double,Chromosome> rankedChromosomes = new HashMap<>(); 
            for(int i = 0; i< chromosomes.size(); i++){ 
                rankedChromosomes.put((i)/total *100, this.chromosomes.get(i)); 
            }
            double rankSelect = 100; 
            double rankedChance = Math.random()*(1.0*chromosomes.size()/total); 
            for(double key: rankedChromosomes.keySet()){ 
                if(key>= rankedChance && key<rankSelect){ 
                    rankSelect = key;
                }
            }
            chromosomes.remove(rankedChromosomes.get(rankSelect)); 
            newChromosomes.add(rankedChromosomes.get(rankSelect)); 
            }
            this.chromosomes = newChromosomes; 

            int numParents = this.chromosomes.size(); 
        for(int i = 0; i < numParents; i++){
                elite.add(this.chromosomes.get(i).spawnOffspring(this.mutationRate, this.fitnessOption));
                elite.add(this.chromosomes.get(i).spawnOffspring(this.mutationRate, this.fitnessOption));
            }
        
            this.chromosomes = elite; 
            for(int i= chromosomes.size()-1; i > size-1; i--){ 
                chromosomes.remove(i); 
            }
            selectByFitness(); 
            this.generations++;
    }

    /**
     * Implements the selection as specified in the research paper "How Learning can Guide Evolution"
     * by using each Chromosome's lifetime fitness, as well as a modified version of Roulette Wheel selection
     * and Crossover
     */
    public void researchSelect(){
        double totalFitness = 0.0;
        for(Chromosome organism : this.chromosomes){
            double lifetimeFitness = organism.lifetime();
            totalFitness += lifetimeFitness;
            organism.setFitness(lifetimeFitness);
            this.total1s += organism.getOnesInPhenotype();
            this.total0s += organism.getZeroesInPhenotype();
            this.total2s += organism.getThirdStatesInPhenotype();
        }
        Collections.sort(this.chromosomes);

        //Roulette Wheel(ish) select
        Random rouletteRandom = new Random();
        ArrayList<Double> percentages = new ArrayList<Double>();
        ArrayList<Integer> chromosomeIndexes = new ArrayList<Integer>();
        int k = 0;
        double runningKey = 0;
        while(k < chromosomes.size()){
            runningKey += (this.chromosomes.get(k).getFitness() / totalFitness)*100; 
            percentages.add(runningKey);
            chromosomeIndexes.add(k);
            if(runningKey > 100.0){ 
                break; 
            }
            k++;
        }   

        ArrayList<Chromosome> children = new ArrayList<Chromosome>();
        for(int i = 0; i< size/2; i++){  
            int parent1Index = 0;
            int parent2Index = -1;
            double spinVal = rouletteRandom.nextDouble()*100;
            for(int s = 0; s < percentages.size(); s++){
                if(spinVal < percentages.get(s)){
                    parent1Index = chromosomeIndexes.get(s); 
                }
            }
            while(true){
                spinVal = rouletteRandom.nextDouble()*100;
                for(int z = 0; z < percentages.size(); z++){
                    if(spinVal < percentages.get(z) && chromosomeIndexes.get(z) != parent1Index){
                        parent2Index = chromosomeIndexes.get(z); 
                        break;
                    }
                }
                if(parent2Index != -1){
                    break;
                }
            }

            Chromosome parent1 = this.chromosomes.get(parent1Index);
            Chromosome parent2 = this.chromosomes.get(parent2Index);
            Random random = new Random();
            int crossoverAmount = random.nextInt(this.idealGene.size());

            String kid1 = parent1.getGeneAsString().substring(0, crossoverAmount) + parent2.getGeneAsString().substring(crossoverAmount, parent2.getGeneLength());
            String kid2 = parent2.getGeneAsString().substring(0, crossoverAmount) + parent1.getGeneAsString().substring(crossoverAmount, parent2.getGeneLength());
            Chromosome chromoKid1 = new Chromosome(kid1, this.idealGene, 0);
            // chromoKid1.mutate(this.mutationRate);
            Chromosome chromoKid2 = new Chromosome(kid2, this.idealGene, 0);
            // chromoKid2.mutate(this.mutationRate);
            children.add(chromoKid1);
            children.add(chromoKid2);
        }
        this.chromosomes = new ArrayList<Chromosome>(children);
        this.generations++; 
    }

    /**
     * Performs crossover between Chromosomes by selecting a random location in the parent Chromosome, 
     * cutting each parent at that point, and swapping the cut parts to make new child chromosomes
     */
    public void crossover(){
        int crossoverAmount = (int) (Math.random() * this.idealGene.size());

        ArrayList<Integer> child0 = new ArrayList<Integer>();
        ArrayList<Integer> child1 = new ArrayList<Integer>();
        Chromosome chromosomeParent0 = chromosomes.get((int) (Math.random() * (chromosomes.size() - 1)));
        Chromosome chromosomeParent1 = chromosomes.get((int) (Math.random() * (chromosomes.size() - 1)));
        for(int i = 0; i < crossoverAmount; i++){
            child0.add(chromosomeParent1.getGeneAsArrayList().get(i));
            child1.add(chromosomeParent0.getGeneAsArrayList().get(i));
        }
        for(int k = crossoverAmount; k < this.idealGene.size(); k++){
            child0.add(chromosomeParent0.getGeneAsArrayList().get(k));
            child1.add(chromosomeParent1.getGeneAsArrayList().get(k));
        }
        Chromosome childChromosome0 = new Chromosome(child0, this.idealGene, this.fitnessOption);
        Chromosome childChromosome1 = new Chromosome(child1, this.idealGene, this.fitnessOption);
        chromosomes.remove(chromosomeParent0);
        chromosomes.remove(childChromosome1);
        chromosomes.add(childChromosome0);
        chromosomes.add(childChromosome1);
    }

    /**
     * Measures the diversity of the whole population of chromosomes, which is then graphed
     */
    public double measureDiversity(){
        double count = 0;
        double indexes = 0;
        for(int k = 0; k < this.chromosomes.size(); k++){
            int record = k;
            for(int i = record; i < this.chromosomes.size(); i++){
                for(int j = 0; j < this.idealGene.size() - 1; j++){
                    if(chromosomes.get(k).getGeneAsArrayList().get(j) != chromosomes.get(i).getGeneAsArrayList().get(j)){
                        count++;
                    }
                    indexes++;
                }
            }
        }
        return ((count / indexes) / this.chromosomes.size()) * 100 * 100 ;
    }

    /**
     * Calculates the fitness of each Chromosome in the list of chromosomes using the fitness option, then sorts
     * the Chromosomes using Collections.sort
     * 0 for Simple Fitness
     * 1 for Fitness by Difference
     * 2 for Fitness by Consecutiveness 
     */
    public double selectByFitness(){
        double total = 0;
        if(fitnessOption == 0){

            for(Chromosome individual : this.chromosomes){
                total += individual.calculateSimpleFitness();
            }

            Collections.sort(this.chromosomes);
        }
        
        else if(fitnessOption == 1){
            for(Chromosome individual : this.chromosomes){
                total += individual.calculateFitnessByDifference();
            }
        }

        else if(fitnessOption == 2){
            for(Chromosome individual : this.chromosomes){
                total += individual.calculateFitnessConsecutive();
            }
        }
        Collections.sort(this.chromosomes);
        return total;
    }

    /**
     * Sets the fitness option
     * @param newFitnessOption the fitness function option
     */
    public void setFitnessOption(int newFitnessOption){
        this.fitnessOption = newFitnessOption;
    }

    /**
     * Sets the selection type option
     * @param newSelectionOption the selection type option
     */
    public void setSelectionOption(int newSelectionOption){
        this.selectOption = newSelectionOption;
    }

    /**
     * Returns the average fitness of the population as stored in 
     * the averageFitness field
     * @return the average fitness field
     */
    public double getAverageFitness(){
        double avFitness = 0.0;
        for(Chromosome individual : this.chromosomes){
            avFitness += individual.getFitness();
        }
        this.averageFitness = avFitness / this.size;
        return this.averageFitness;
    }

    /**
     * Returns the number of generations the population has gone through
     * @return the generations field
     */
    public int getGenerations(){
        return this.generations;
    }

    /**
     * Sets the population's mutation rate
     * @param newMutationRate
     */
    public void setMutationRate(int newMutationRate){
        this.mutationRate = newMutationRate/this.size;
    }

    /**
     * Returns the best chromosome, which should be the one in the first index
     * after sorting
     * @return the best chromosome
     */
    public Chromosome getBest(){
        return this.chromosomes.get(0);
    }

    /**
     * Returns the worst chromosome, wihc should be the one in the last index
     * after sorting
     * @return the worst chromosome
     */
    public Chromosome getWorst(){
        return this.chromosomes.get(this.chromosomes.size()-1);
    }

    /**
     * Returns the Hamming Distance of the Population as a double
     * @return the Hamming Distance
     */
    public Double getHammingDistance(){
        return this.measureDiversity();
    }

    /**
     * Resets the Population's generation count
     */

    public void resetGenerations(){ 
        this.generations  = 0; 
    }

    /**
     * Returns the Population's Chromosomes as an ArrayList
     * @return
     */
    public ArrayList<Chromosome> getChromosomes(){ 
        return chromosomes; 
    }
    
    /**
     * Returns the total number of ones in the Populations total1s field
     * @return the total number of 1s in the Population
     */
    public double getTotalOnes(){
        return total1s/this.totalAllele * 100;
    }

    /**
     * Returns the total number of zeroes in the Populations total0s field
     * @return the total number of 0s in the Population
     */
    public double getTotalZeroes(){
        return total0s/this.totalAllele * 100 ;
    }

    /**
     * Returns the total third states in the Populations total2s field
     * @return the total number of third states in the Population
     */
    public double getTotalThirdStates(){
        return total2s/this.totalAllele *100;
    }
}