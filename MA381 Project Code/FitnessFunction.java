
public interface FitnessFunction {
    int calculteFitness(Chromosome chromosome);
}

class SimpleFitnessFunction implements FitnessFunction {
    @Override 
    public int calculteFitness(Chromosome chromosome) {
        int onesCount = 0;
        for(Integer bit : chromosome.getGeneticSequence()) {
            if(bit == 1) {
                onesCount++;
            }
        }
        return onesCount;
    }
}