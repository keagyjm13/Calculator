package apps;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Calculator {
    private static final int X_LOC = 100;
    private static final int Y_LOC = 100;
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final String NAME = "Calculator";
    private static final String RESULT_PREAMBLE = "Result = ";
    private static final String ERROR_MESSAGE = "Error";
    private JFrame frame;
    private JTextField infixExpression;
    private JLabel resultLabel;

    public Calculator(){
        this.createFrame();
        this.initializeComponents();
        this.displayFrame();
    }

    public JFrame getFrame(){
        return frame;
    }

    private void createFrame(){
        frame = new JFrame(NAME);
        frame.setLocation(X_LOC, Y_LOC);
        frame.setSize(WIDTH, HEIGHT);
        frame.setTitle(NAME);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void initializeComponents(){
        this.initializeInput();
        this.initializeResult();
        this.initializeButtons();
    }

    private void displayFrame(){
        frame.pack();
        frame.setVisible(true);
    }

    private void initializeInput(){
        infixExpression = new JTextField(20);
        infixExpression.setName("infixExpression");

        JPanel panel = new JPanel();
        panel.add(infixExpression);
        frame.add(panel, BorderLayout.NORTH);
    }

    private void initializeResult(){
        resultLabel = new JLabel(RESULT_PREAMBLE);
        resultLabel.setName("resultLabel");

        JPanel panel = new JPanel();
        panel.add(resultLabel);
        frame.add(panel, BorderLayout.SOUTH);
    }

    private void initializeButtons(){

        JPanel panel = new JPanel();
        JButton calcB = new JButton("calculateButton");
        calcB.setName("calculateButton");
        calcB.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e) {
                String result = calculate();
                updateResult(result);
            }

        });
        

        JButton clearB = new JButton("clearButton");
        clearB.setName("clearButton");
        clearB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                infixExpression.setText("");
                updateResult(ERROR_MESSAGE);
            }
        });

        panel.add(calcB);
        panel.add(clearB);

        frame.add(panel, BorderLayout.CENTER);
        


    }

    private String calculate(){
        String infix = infixExpression.getText();
        if(infix == ""){
            return ERROR_MESSAGE;
        }

        try{
            //String postFix = ExpressionEvaluator.toPostfix(infix);
            return Double.toString(ExpressionEvaluator.evaluate(infix));
        } catch (Exception e){
            return ERROR_MESSAGE;
        }
    }

    private void updateResult(String result){
        resultLabel.setText(RESULT_PREAMBLE + result);
    }
}
