
public class DisplayChromosome extends JComponet {
    protected Chromosome chromosome;
    protected JPanel chromosomePanel;
    protected boolean hasMutated;
    public JLabel frameLabel;
    public JFileChooser fileChooser;

    public DisplayChromosome() {
        chromosome = new Chromosome();
        this.hasMutated = false;
        this.frameLabel = new JLabel("");
        this.fileChooser = new JFileChooser();
    }

    public void DisplayChromosome() {
        // will add in specifics soon-ish
    }
}