import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class calculator extends Frame implements ActionListener {

    TextField display;
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, plus, minus, multiply, divide, equals, clear;

    calculator() {
        display = new TextField("0");
        display.setBounds(50, 50, 300, 30);

        btn0 = new Button("0");
        btn0.setBounds(50, 400, 80, 80);
        btn0.addActionListener(this);

        btn1 = new Button("1");
        btn1.setBounds(50, 300, 80, 80);
        btn1.addActionListener(this);

        btn2 = new Button("2");
        btn2.setBounds(150, 300, 80, 80);
        btn2.addActionListener(this);

        btn3 = new Button("3");
        btn3.setBounds(250, 300, 80, 80);
        btn3.addActionListener(this);

        btn4 = new Button("4");
        btn4.setBounds(50, 200, 80, 80);
        btn4.addActionListener(this);

        btn5 = new Button("5");
        btn5.setBounds(150, 200, 80, 80);
        btn5.addActionListener(this);

        btn6 = new Button("6");
        btn6.setBounds(250, 200, 80, 80);
        btn6.addActionListener(this);

        btn7 = new Button("7");
        btn7.setBounds(50, 100, 80, 80);
        btn7.addActionListener(this);

        btn8 = new Button("8");
        btn8.setBounds(150, 100, 80, 80);
        btn8.addActionListener(this);

        btn9 = new Button("9");
        btn9.setBounds(250, 100, 80, 80);
        btn9.addActionListener(this);

        plus = new Button("+");
        plus.setBounds(350, 300, 80, 80);
        plus.addActionListener(this);

        minus = new Button("-");
        minus.setBounds(350, 200, 80, 80);
        minus.addActionListener(this);

        multiply = new Button("*");
        multiply.setBounds(350, 100, 80, 80);
        multiply.addActionListener(this);

        divide = new Button("/");
        divide.setBounds(350, 400, 80, 80);
        divide.addActionListener(this);

        equals = new Button("=");
        equals.setBounds(150, 400, 80, 80);
        equals.addActionListener(this);

        clear = new Button("C");
        clear.setBounds(250, 400, 80, 80);
        clear.addActionListener(this);

        add(display);
        add(btn0);
        add(btn1);
        add(btn2);
        add(btn3);
        add(btn4);
        add(btn5);
        add(btn6);
        add(btn7);
        add(btn8);
        add(btn9);
        add(plus);
        add(minus);
        add(multiply);
        add(divide);
        add(clear);
        add(equals);

        setSize(500, 700);
        setLayout(null);
        setTitle("calc");
        setBackground(Color.GRAY);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GRAY);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = getSize();
        int x = (screenSize.width - frameSize.width) / 2;
        int y = (screenSize.height - frameSize.height) / 2;
        setLocation(x, y);

        Color btnColor = new Color(173, 216, 230);
        Color textColor = Color.BLACK;
        Font btnFont = new Font("Arial", Font.BOLD, 18);

        Button[] allButtons = {
            btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9,
            plus, minus, multiply, divide, equals, clear
        };

        for (Button btn : allButtons) {
            btn.setBackground(btnColor);
            btn.setForeground(textColor);
            btn.setFont(btnFont);
        }

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String expression = display.getText();

        if (expression.equals("0")) {
            expression = "";
        }
        if (e.getSource() == btn0) {
            display.setText(expression + "0");
        }
        if (e.getSource() == btn1) {
            display.setText(expression + "1");
        }
        if (e.getSource() == btn2) {
            display.setText(expression + "2");
        }
        if (e.getSource() == btn3) {
            display.setText(expression + "3");
        }
        if (e.getSource() == btn4) {
            display.setText(expression + "4");
        }
        if (e.getSource() == btn5) {
            display.setText(expression + "5");
        }
        if (e.getSource() == btn6) {
            display.setText(expression + "6");
        }
        if (e.getSource() == btn7) {
            display.setText(expression + "7");
        }
        if (e.getSource() == btn8) {
            display.setText(expression + "8");
        }
        if (e.getSource() == btn9) {
            display.setText(expression + "9");
        }

        if (e.getSource() == plus) {
            display.setText(expression + "+");
        }
        if (e.getSource() == minus) {
            display.setText(expression + "-");
        }
        if (e.getSource() == multiply) {
            display.setText(expression + "*");
        }
        if (e.getSource() == divide) {
            display.setText(expression + "/");
        }

        if (e.getSource() == clear) {
            display.setText("0");
        }

        if (e.getSource() == equals) {
            try {
                String expr = display.getText();
                char op = ' ';
                int opIndex = -1;

                for (int i = 0; i < expr.length(); i++) {
                    char ch = expr.charAt(i);
                    if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                        op = ch;
                        opIndex = i;
                        break;
                    }
                }

                if (opIndex == -1) {
                    return;
                }

                int a = Integer.parseInt(expr.substring(0, opIndex));
                int b = Integer.parseInt(expr.substring(opIndex + 1));
                int result = 0;

                switch (op) {
                    case '+':
                        result = a + b;
                        break;
                    case '-':
                        result = a - b;
                        break;
                    case '*':
                        result = a * b;
                        break;
                    case '/':
                        if (b == 0) {
                            display.setText("Error: Divide by 0");
                            return;
                        }
                        result = a / b;
                        break;
                }

                display.setText(String.valueOf(result));
            } catch (Exception ex) {
                display.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        new calculator();
    }
}
