
public class Chromosome extends JComponet {
    private static final Random rand = new Random();
    private ArrayList<Integer> getGeneticSequence;
    private int fitness;

    public Chromosome() {
        this.geneticSequence = new ArrayList<>();
        this.fitness = 0;
    }

    public Chromosome(Chromosome other) {
        this.geneticSequence = new ArrayList<>(other.geneticSequence);
        this.fitness = other.fitness;
    }

    public void calculteFitness(FitnessFunction ff) {
        this.fitness = ff.calculteFitness();
    }

    public int getFitness() {
        return this.fitness;
    }

    private int calculateTotalFitness() {
        int sum = 0; 
        for (int i = 0; i < geneticSequence.size(); i++) {
            sum += this.fitness;
        }
        return sum;
    }

    public int getTotalFitness() {
        return calculateTotalFitness();
    }

    public void mutate(double mutationRate) {
        for(int i = 0; i < geneticSequence.size(); i++) {
            if (rand.nextDouble() < mutationRate) {
                int currentBit = geneticSequence.get(i);
                if(currentBit == 0) {
                    geneticSequence.set(i, 1);
                }
                else {
                    geneticSequence.set(i, 0);
                }
            }
        }
    }

    public void toggleBit(int index) {
        if (index >=  0 && index < geneticSequence.size()) {
            geneticSequence.set(index, geneticSequence.get(index));
        }
    }

    public ArrayList<Integer> getGeneticSequence() {
        return this.geneticSequence;
    }

    public void setGeneticSequence(ArrayList<Integer> sequence) {
        this.geneticSequence = sequence;
    }
}