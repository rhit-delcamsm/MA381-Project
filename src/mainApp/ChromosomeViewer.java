package mainApp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * ChromosomeViewer presents a frame that displays a Chromosome whose alleles can be manually
 * changed by the user by clicking on the allele box. 
 */
public class ChromosomeViewer{

    private JFrame frame;
    private final String idealGene = "101000101011010101000101011010101000001000010101100010100010000001001001110010010101110101000101010";
    private File readFile;
    private Chromosome child;
    private JLabel loadedFile;
    private JFileChooser chooser = new JFileChooser();
    private ChromosomeComponent chromosomeComponent;

    /**
     * Constructor for ChromosomeViewer
     * @throws FileNotFoundException Exception if the file can't be found
     * @throws UnsupportedFileFormatException Custom exception type (see childFromFile() method's JavaDoc for description)
     * @throws IOException General IOException from BufferedWriter or Scanner
     */
    public ChromosomeViewer() throws FileNotFoundException, UnsupportedFileFormatException, IOException {
        this.frame = new JFrame();
        final String frameTitle = "Chromosome Viewer/Editor";
        frame.setSize(500, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocation(100, 100);
        frame.setTitle(frameTitle);
        frame.setLayout(new BorderLayout());

        child = this.childFromFile();
        chromosomeComponent = new ChromosomeComponent(child,60,true);
        frame.add(chromosomeComponent,BorderLayout.CENTER);
        
        frame.addMouseListener(new MouseListener(){
            private Point point;

            @Override
            public void mouseClicked(MouseEvent e){
                this.point = e.getPoint();
                chromosomeComponent.flipAtPoint(this.point);
                chromosomeComponent.repaint();
                frame.repaint();
            }

            /**
             * Methods needed to implement MouseListener, but only mouseClicked is used, so these methods
        	 * must appear in the class, but don't need to have method bodies
             */
            @Override
            public void mousePressed(MouseEvent e){}
            @Override
        	public void mouseReleased(MouseEvent e) {}
        	@Override
        	public void mouseEntered(MouseEvent e) {}
        	@Override
        	public void mouseExited(MouseEvent e) {}	
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(2,3));

        JButton mutateButton = new JButton("Mutate");
        JLabel mutationRateLabel = new JLabel("Mutation Rate(Rate/N):");
        JTextField mutateTextField = new JTextField(10);
        mutateButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                int mutationRate = Integer.parseInt(mutateTextField.getText());
                child.mutate(mutationRate);
                chromosomeComponent.repaint();
                frame.repaint();
            }
        });
        bottomPanel.add(mutateButton);
        bottomPanel.add(mutationRateLabel);
        bottomPanel.add(mutateTextField);
        
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                try {
                    saveFile(child);
                } catch (IOException ioE) {
                    System.err.println("Error: IOException thrown in Save");
                }
            }
        });
        bottomPanel.add(saveButton);

        JButton loadButton = new JButton("Load");
        loadButton.addActionListener(new ActionListener(){
             @Override
             public void actionPerformed(ActionEvent e){
                 while(true){
                     try {
                         child = childFromFile();
                         chromosomeComponent.setChild(child);
                         chromosomeComponent.repaint();
                         frame.repaint();
                         break;
                     } catch (IOException e1) {
                         System.err.println("IOException found from Load. Try a different file.");
                     }
                 }
             }
         });
        bottomPanel.add(loadButton);
        
        frame.add(loadedFile,BorderLayout.NORTH);
        frame.add(bottomPanel,BorderLayout.SOUTH);
        frame.pack();
        frame.setSize(700, 1000);
        frame.setLocation(100, 100);
        frame.setVisible(true);

    }

    /**
     * Loads a child chromosome from a file selcted by JFileChooser. 
     * @return Chromosome the chromosome to initiate ChromosomeComponent
     * @throws IOException General IOException from Scanner
     * @throws UnsupportedFileFormatException Custom exception type if the file a) has more than 1 line 
     *                                                                          b) has an unsupported character
     *                                                                          c) contains text whose length is not a multiple of 10
     */
    public Chromosome childFromFile() throws IOException, UnsupportedFileFormatException{
        chooser.setDialogTitle("Select a file to load");
        int selectOption = chooser.showOpenDialog(null);
        readFile = chooser.getSelectedFile();
        this.loadedFile = new JLabel(readFile.getName());
        String gene;
        if(selectOption == JFileChooser.APPROVE_OPTION){}
        if(selectOption == JFileChooser.CANCEL_OPTION){
            frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
        }
        while(true){
            try{
                Scanner reader = new Scanner(readFile);
                gene = reader.next();

                if(reader.hasNext()){
                    throw new UnsupportedFileFormatException(readFile, 1);
                }

                for(int i = 0; i < gene.length(); i++){
                    if(gene.charAt(i) < '0' || gene.charAt(i) > '2'){
                        throw new UnsupportedFileFormatException(readFile, 2);
                    }
                }

                if(gene.length()%10 != 0){
                    throw new UnsupportedFileFormatException(readFile, 3);
                }
                reader.close();

                break;
            }catch(FileNotFoundException fnfE){
                System.err.println("Error: File not found in ChromosomeViewer");
            }
        }
        return new Chromosome(gene, idealGene,0);
    }

    /**
     * Saves the current chromosome to a file whose path and name are dictated
     * by the JFileChooser
     * @param chromosomeToSave The Chromosome to save
     * @throws IOException if there is an error with BufferedWriter
     */
    public void saveFile(Chromosome chromosomeToSave) throws IOException{
        chooser.setDialogTitle("Select where to save the file");
        int selectOption = chooser.showSaveDialog(null);    
        if(selectOption == JFileChooser.APPROVE_OPTION){
            File writeFile = chooser.getSelectedFile();
            BufferedWriter writer = new BufferedWriter(new FileWriter(writeFile));
            writer.write(child.getGeneAsString());
            writer.close();
        }
        if(selectOption == JFileChooser.CANCEL_OPTION){
            frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
        }
    }
}
