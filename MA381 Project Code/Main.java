// this is from csse220 garp classes
// need to make classes for chromosomes, chromosome viewer,
// display chromosome, evolution, fitness function, individual chromosome format
// population viewer, random population component, random population main, selection strat

// This is the main GUI class
public class Main {

    // sets up the dimenisons of the window
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    private JFrame frame; // main frame

    private JTextField mutationRate;
    private boolean hasMutated;
    public JLabel frameLabel;
    public JFileChooser fileChooser;

    public Main() {
        // initalize chromosome object

    }

    public void makeWindow() {
        // main GUI section
        frame = new JFrame("Chromosome Viewer");
        frame.setLayout(new BorderLayout());

        // make panel to store where the buttons will live
        JPanel mainPanel = new JPanel();

        // buttons that will go on the panel
        JButton mutateButton = new JButton("mutate");
        // can and will add more buttons to the panel

        mainPanel.add(mutateButton);


        // attach listener to mutate button
        mutateButton.addActionListener(new ActionListener() {
            
        })


        frame.pack();
        frame.setVisible(true);

    }

    public static void main(String[] args) {

    }
}