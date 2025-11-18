package mainApp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GraphViewer {

    private GraphComponent graphComponent;

    private int maxGenerations = 200;
    private Double maxFitness = 95.0;
    private int elitismPer = 0; 
    private boolean ended = false;
    private PopulationComponent populationComponent; 
    private Population population;
    private Timer evoTimer;
    private ChromosomeComponent bestChromosome = new ChromosomeComponent(); 
    JFrame bestChromosomeFrame = new JFrame();  
    JFrame populationFrame = new JFrame("Population"); 

    public GraphViewer(String thePopulationName){
        JFrame frame = new JFrame();
        populationFrame.setSize(700,1000);
        populationFrame.setLocation(1000,0);
        populationComponent = new PopulationComponent(null, populationFrame); 
        populationFrame.add(populationComponent);
        frame.setTitle("Population Visualization");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocation(250,200);
        frame.setLayout(new BorderLayout());

        
        bestChromosomeFrame.setSize(510,540);
        bestChromosomeFrame.add(bestChromosome); 
        bestChromosomeFrame.setTitle("Best Chromosome");
        
        JLabel populationName = new JLabel(thePopulationName);
        frame.add(populationName,BorderLayout.NORTH);

        JPanel firstLowerPanel = new JPanel();
        JPanel secondLowerPanel = new JPanel();
        JPanel lowerPanel = new JPanel();
        lowerPanel.setLayout(new GridLayout(2,1));

        JLabel fitnessFunctionLabel = new JLabel("Fitness Function: ");
        firstLowerPanel.add(fitnessFunctionLabel);
        String[] fitnessOptions = {"Simple", "Difference", "Consecutiveness"};
        JComboBox<String> fitnessFunctionDropDown = new JComboBox<String>(fitnessOptions);
        firstLowerPanel.add(fitnessFunctionDropDown);
        fitnessFunctionDropDown.setSelectedIndex(0); 

        JLabel mutationLabel = new JLabel("Mutation Rate (N/size): ");
        firstLowerPanel.add(mutationLabel);
        JTextField mutationTextField = new JTextField(4);
        firstLowerPanel.add(mutationTextField);
        mutationTextField.setText("1");

        JLabel selectionTypeLabel = new JLabel("Selection Type: ");
        firstLowerPanel.add(selectionTypeLabel);
        String[] selectionOptions = {"Truncate", "Roulette Wheel", "Ranked", "Research"};
        JComboBox<String> selectionTypeDropDown = new JComboBox<String>(selectionOptions);
        firstLowerPanel.add(selectionTypeDropDown);
        selectionTypeDropDown.setSelectedIndex(0);

        JLabel crossoverCheckLabel = new JLabel("Crossover: ");
        secondLowerPanel.add(crossoverCheckLabel);
        JCheckBox crossoverCheckBox = new JCheckBox();
        secondLowerPanel.add(crossoverCheckBox);

        JLabel populationSizeLabel = new JLabel("Population Size: ");
        firstLowerPanel.add(populationSizeLabel);
        JTextField populationSizeTextField = new JTextField(7);
        firstLowerPanel.add(populationSizeTextField);
        populationSizeTextField.setText("100");

        JLabel numGenerationsLabel = new JLabel("Generations: ");
        firstLowerPanel.add(numGenerationsLabel);
        JTextField numGenerationsTextField = new JTextField(7);
        firstLowerPanel.add(numGenerationsTextField);
        numGenerationsTextField.setText("100");

        JLabel genomeLengthLabel = new JLabel("Genome Length: ");
        firstLowerPanel.add(genomeLengthLabel);
        JTextField genomeLengthTextField = new JTextField(7);
        firstLowerPanel.add(genomeLengthTextField);
        genomeLengthTextField.setText("100");

        JLabel elitismLabel = new JLabel("Elitism %: ");
        secondLowerPanel.add(elitismLabel);
        JTextField elitismTextField = new JTextField(3);
        secondLowerPanel.add(elitismTextField);
        elitismTextField.setText("0");

        JLabel maxFitnessLabel = new JLabel("Target Fitness (1 to 100): ");
        secondLowerPanel.add(maxFitnessLabel);
        JTextField maxFitnessTextField = new JTextField(3);
        secondLowerPanel.add(maxFitnessTextField);
        maxFitnessTextField.setText("95.0");

        JLabel idealFunctionLabel = new JLabel("Ideal Gene: ");
        secondLowerPanel.add(idealFunctionLabel);
        String[] idealOptions = {"All 1s", "All 0s", "AmongUs", "Mushroom"};
        JComboBox<String> idealDropDown = new JComboBox<String>(idealOptions);
        secondLowerPanel.add(idealDropDown);
        fitnessFunctionDropDown.setSelectedIndex(0); 
        
        JButton startButton = new JButton("Start");
        int delay = 1; 
        ActionListener timerListener = new ActionListener(){
            public void actionPerformed(ActionEvent e){
                population.evolve();
                populationComponent.setChromosomes(population.getChromosomes());
                updateGraph(false, population.getBest().getFitness(), 
                                                    population.getAverageFitness(), population.getWorst().getFitness(), population.getHammingDistance(),false, 
                                                    population.getTotalOnes(), population.getTotalZeroes(), population.getTotalThirdStates()); 
                updateBestChromosome(population.getBest());
               
                populationComponent.repaint(); 
                populationFrame.repaint(); 
              
                if(population.getGenerations() == maxGenerations || (population.getBest().getFitness() >= maxFitness && maxFitness > 0)){ 
                    startButton.setText("Start");
                    evoTimer.stop();
                    ended = true;
                }
                frame.repaint();
            }
        };
        evoTimer = new Timer(delay, timerListener);
        evoTimer.stop();
        startButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                if(startButton.getText().equals("Start")){
                    int mutationRate = Integer.parseInt(mutationTextField.getText());
                    int populationSize = Integer.parseInt(populationSizeTextField.getText());
                    maxGenerations = Integer.parseInt(numGenerationsTextField.getText());
                    maxFitness = Double.parseDouble(maxFitnessTextField.getText());
                    int geneLength = Integer.parseInt(genomeLengthTextField.getText());
                    int fitnessType = fitnessFunctionDropDown.getSelectedIndex();
                    int selectionType = selectionTypeDropDown.getSelectedIndex();
                    int idealType = idealDropDown.getSelectedIndex();
                    int elitismPer = Integer.parseInt(elitismTextField.getText());
                    boolean crossover = crossoverCheckBox.isSelected();

                    population = new Population(geneLength, populationSize, mutationRate, 
                                                    fitnessType, selectionType, idealType, crossover, elitismPer); 
                    populationComponent.setChromosomes(population.getChromosomes());
                    populationComponent.repaint(); 
                    populationFrame.repaint();
                    populationFrame.setVisible(true);
                    updateGraph(true, population.getBest().getFitness(), 
                                population.getAverageFitness(), population.getWorst().getFitness(), population.getHammingDistance(), (selectionType == 3), 
                                population.getTotalOnes(), population.getTotalZeroes(), population.getTotalThirdStates());
                    updateBestChromosome(population.getBest());

                    startButton.setText("Pause");
                    evoTimer.start();
                    return;
                }
                else if(startButton.getText().equals("Pause")){
                    startButton.setText("Continue");
                    evoTimer.stop();
                    return;
                }
                else if(startButton.getText().equals("Continue")){
                    startButton.setText("Pause");
                    evoTimer.start();
                    return;
                }
            }
        });
        secondLowerPanel.add(startButton);

        this.graphComponent = new GraphComponent();
   
        
        frame.add(graphComponent, BorderLayout.CENTER);
        lowerPanel.add(firstLowerPanel);
        lowerPanel.add(secondLowerPanel);

        frame.add(lowerPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setSize(1500,700);
        frame.setVisible(true);

    }

    public void updateGraph(boolean firstGen , double bestFit, double avgFit, double worstFit,
                             double hammingDistance,boolean thirdState,  double totalOnes, double totalZeroes, double totalThirdStates) {
        if(firstGen){ 
            graphComponent.clear(); 
            graphComponent.setThirdState(thirdState);
        } 
        graphComponent.removeAll();
        graphComponent.updateGraphComponent(this.maxGenerations, bestFit, avgFit, worstFit, hammingDistance, totalZeroes,totalOnes, totalThirdStates);
        graphComponent.repaint();

    }
    public void updateBestChromosome(Chromosome chrom){ 
        int dim = (bestChromosomeFrame.getWidth()/chrom.getGeneAsString().length())*10; 
        this.bestChromosome.setChromosome(chrom, dim);
        this.bestChromosome.repaint();
        bestChromosomeFrame.repaint();
        bestChromosomeFrame.setVisible(true); 
    }

}
