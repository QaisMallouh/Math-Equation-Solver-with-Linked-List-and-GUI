import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUICalc extends JFrame {
    JComboBox comboBox;
    JTextField txtEQ1, txtEQ2, txtAns, txtX, txtafx;
    JLabel lblEQ1, lblEQ2, lblOperator, lblAns, lblX, lblafx;
    JRadioButton rdoInfix, rdoPostfix, rdoPrefix;
    ButtonGroup notationGroup;
    JButton btnCalc, btnClear, btnans;

    public GUICalc(String title) {
        super(title);
        this.setSize(500, 500);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocation(500, 500);
        this.setLayout(new BorderLayout());


        JPanel panelEq = new JPanel(new GridLayout(1, 3));

        JPanel eq1Panel = new JPanel(new BorderLayout());
        lblEQ1 = new JLabel("Equation 1");
        txtEQ1 = new JTextField();
        eq1Panel.add(lblEQ1, BorderLayout.NORTH);
        eq1Panel.add(txtEQ1, BorderLayout.CENTER);

        JPanel operatorPanel = new JPanel(new BorderLayout());
        lblOperator = new JLabel("Operator");
        comboBox = new JComboBox(new String[]{"+", "-", "*"});
        operatorPanel.add(lblOperator, BorderLayout.NORTH);
        operatorPanel.add(comboBox, BorderLayout.CENTER);

        JPanel eq2Panel = new JPanel(new BorderLayout());
        lblEQ2 = new JLabel("Equation 2");
        txtEQ2 = new JTextField();
        eq2Panel.add(lblEQ2, BorderLayout.NORTH);
        eq2Panel.add(txtEQ2, BorderLayout.CENTER);

        panelEq.add(eq1Panel);
        panelEq.add(operatorPanel);
        panelEq.add(eq2Panel);

        JPanel panelveiw = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelveiw.setBorder(BorderFactory.createTitledBorder("Choose one"));
        rdoInfix = new JRadioButton("Infix");
        rdoPostfix = new JRadioButton("Postfix");
        rdoPrefix = new JRadioButton("Prefix");
        notationGroup = new ButtonGroup();
        notationGroup.add(rdoInfix);
        notationGroup.add(rdoPostfix);
        notationGroup.add(rdoPrefix);
        panelveiw.add(rdoInfix);
        panelveiw.add(rdoPostfix);
        panelveiw.add(rdoPrefix);

        JPanel panelBtn = new JPanel(new FlowLayout());
        btnCalc = new JButton("Calculate");
        btnClear = new JButton("Clear");
        panelBtn.add(btnCalc);
        panelBtn.add(btnClear);

        JPanel panelans = new JPanel(new GridLayout(1, 2, 5, 5));
        lblAns = new JLabel("Answer");
        txtAns = new JTextField();
        txtAns.setEditable(false);
        panelans.add(lblAns);
        panelans.add(txtAns);

        JPanel panelx = new JPanel(new GridLayout(2, 2, 5, 5));
        lblX = new JLabel("Enter X");
        txtX = new JTextField();
        btnans = new JButton("Calculate");
        lblafx = new JLabel("Answer");
        txtafx = new JTextField();
        txtafx.setEditable(false);
        panelx.add(lblX);
        panelx.add(txtX);
        panelx.add(btnans);
        panelx.add(txtafx);

        JPanel panelFinal = new JPanel(new GridLayout(6, 1, 10, 10));
        panelFinal.add(panelEq);
        panelFinal.add(panelveiw);
        panelFinal.add(panelBtn);
        panelFinal.add(panelans);
        panelFinal.add(panelx);
        this.add(panelFinal);
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtEQ1.setText("");
                txtEQ2.setText("");
                txtAns.setText("");
                txtX.setText("");
                txtafx.setText("");

                notationGroup.clearSelection();



            }
        });
        btnCalc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String eq1 = txtEQ1.getText();
                    String eq2 = txtEQ2.getText();

                    LinkedList poly1 = convertP(eq1);
                    LinkedList poly2 = convertP(eq2);

                    poly1 = sortP(poly1);
                    poly2 = sortP(poly2);

                    LinkedList result = null;

                    String op = comboBox.getSelectedItem().toString();

                    if (op.equals("+")) {
                        result = sumPoly(poly1, poly2);
                    } else if (op.equals("-")) {
                        result = subPoly(poly1, poly2);
                    } else if (op.equals("*")) {
                        result = mulPoly(poly1, poly2);
                    } else {
                        txtAns.setText("Operation not supported yet.");
                        return;
                    }

                    result = sortP(result);

                    String output = "";

                    if (rdoInfix.isSelected()) {
                        output = Infix(result);
                    } else if (rdoPostfix.isSelected()) {
                        output = Postfix(result);
                    } else if (rdoPrefix.isSelected()) {
                        output = Prefix(result);
                    } else {
                        output = "Please select a notation.";
                    }

                    txtAns.setText(output);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });
        btnans.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String answerText = txtAns.getText();
                    if (answerText.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please calculate an equation first.");
                        return;
                    }


                    double x = Double.parseDouble(txtX.getText());


                    LinkedList poly1 = convertP(txtEQ1.getText());
                    LinkedList poly2 = convertP(txtEQ2.getText());

                    poly1 = sortP(poly1);
                    poly2 = sortP(poly2);

                    LinkedList result = null;
                    String op = comboBox.getSelectedItem().toString();

                    if (op.equals("+")) {
                        result = sumPoly(poly1, poly2);
                    } else if (op.equals("-")) {
                        result = subPoly(poly1, poly2);
                    } else if (op.equals("*")) {
                        result = mulPoly(poly1, poly2);
                    }


                    double value = findX(result, x);
                    txtafx.setText(String.valueOf(value));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        this.setVisible(true);
    }
    public static boolean Checkemail() {
        String email = "";
        boolean valid = false;

        while (!valid) {
            email = JOptionPane.showInputDialog(null, "Please enter your email:");
            if (email == null) {
                System.exit(0);
            }

            if (email.contains("@") && email.contains(".") && email.indexOf("@") < email.lastIndexOf(".")) {
                valid = true;
            } else {
                JOptionPane.showMessageDialog(null, "Invalid email, Try again like: user@example.com");
            }
        }

        return true;
    }
    public LinkedList sumPoly(LinkedList poly1, LinkedList poly2) {
        LinkedList sum = new LinkedList();
        int i = 0, j = 0;

        while (i < poly1.size() && j < poly2.size()) {
            double[] term1 = (double[]) poly1.get(i);
            double[] term2 = (double[]) poly2.get(j);

            if (term1[1] > term2[1]) {
                sum.addLast(term1);
                i++;
            } else if (term1[1] < term2[1]) {
                sum.addLast(term2);
                j++;
            } else {
                double coefSum = term1[0] + term2[0];
                if (coefSum != 0) {
                    sum.addLast(new double[] {coefSum, term1[1]});
                }
                i++;
                j++;
            }
        }

        while (i < poly1.size()) {
            sum.addLast(poly1.get(i));
            i++;
        }
        while (j < poly2.size()) {
            sum.addLast(poly2.get(j));
            j++;
        }

        return sum;
    }
    public LinkedList subPoly(LinkedList poly1, LinkedList poly2) {
        LinkedList sub = new LinkedList();
        int i = 0, j = 0;

        while (i < poly1.size() && j < poly2.size()) {
            double[] term1 = (double[]) poly1.get(i);
            double[] term2 = (double[]) poly2.get(j);

            if (term1[1] > term2[1]) {
                sub.addLast(term1);
                i++;
            } else if (term1[1] < term2[1]) {
                sub.addLast(new double[] { -term2[0], term2[1] });
                j++;
            } else {
                double coefSub = term1[0] - term2[0];
                if (coefSub != 0) {
                    sub.addLast(new double[] { coefSub, term1[1] });
                }
                i++;
                j++;
            }
        }

        while (i < poly1.size()) {
            sub.addLast(poly1.get(i));
            i++;
        }

        while (j < poly2.size()) {
            double[] term = (double[]) poly2.get(j);
            sub.addLast(new double[] { -term[0], term[1] });
            j++;
        }

        return sub;
    }
    public LinkedList mulPoly(LinkedList poly1, LinkedList poly2) {
        LinkedList mul = new LinkedList();

        for (int i = 0; i < poly1.size(); i++) {
            double[] term1 = (double[]) poly1.get(i);
            LinkedList temp = new LinkedList();

            for (int j = 0; j < poly2.size(); j++) {
                double[] term2 = (double[]) poly2.get(j);
                double coefMul = term1[0] * term2[0];
                double expSum = term1[1] + term2[1];
                temp.addLast(new double[] { coefMul, expSum });
            }

            mul = sumPoly(mul, temp);
        }

        return mul;
    }
    public static String Infix(LinkedList poly) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < poly.size(); i++) {
            double[] term = (double[]) poly.get(i);
            double m = term[0];
            double exp = term[1];

            if (m == 0) continue;

            if (i != 0) {
                result.append(m >= 0 ? " + " : " - ");
                m = Math.abs(m);
            } else if (m < 0) {
                result.append("-");
                m = Math.abs(m);
            }

            if (exp == 0) {
                result.append(m);
            } else if (exp == 1) {
                result.append(m + "x");
            } else {
                result.append(m + "x^" + (int)exp);
            }
        }

        return result.toString();
    }
    public static String Postfix(LinkedList poly) {
        Stack stack = new Stack();

        for (int i = 0; i < poly.size(); i++) {
            double[] term = (double[]) poly.get(i);
            double coeff = term[0];
            double exp = term[1];

            String expr = "";

            if (exp == 0) {
                expr = String.valueOf(coeff);
            } else if (exp == 1) {
                expr = coeff + " x *";
            } else {
                expr = coeff + " x " + (int) exp + " ^ *";
            }

            stack.push(expr.trim());
        }

        while (stack.size() > 1) {
            String term1 = (String) stack.pop();
            String term2 = (String) stack.pop();

            String combined = term2 + " " + term1 + " +";
            stack.push(combined);
        }

        return stack.isEmpty() ? "" : (String) stack.pop();
    }
    public static String Prefix(LinkedList poly) {
        Queue e = new Queue();

        for (int i = poly.size() - 1; i >= 0; i--) {
            double[] term = (double[]) poly.get(i);
            double m = term[0];
            double exp = term[1];

            String expr = "";
            if (exp == 0) {
                expr = String.valueOf(m);
            } else if (exp == 1) {
                expr = "* " + m + " x";
            } else {
                expr = "* " + m + " ^ x " + (int) exp;
            }

            e.enQueue(expr.trim());
        }

        String result = (String) e.deQueue();

        while (!e.isEmpty()) {
            String term = (String) e.deQueue();
            result = "+ " + result + " " + term;
        }

        return result;
    }
    public LinkedList convertP(String poly) {
        LinkedList list = new LinkedList();

        poly = poly.replaceAll(" ", "");
        if (!poly.startsWith("+") && !poly.startsWith("-")) {
            poly = "+" + poly;
        }
        String[] terms = poly.split("(?=[+-])");

        for (String termStr : terms) {
            if (termStr.isEmpty()) continue;

            int sign = termStr.charAt(0) == '-' ? -1 : 1;
            termStr = termStr.substring(1);

            int m = 0;
            int exp = 0;

            if (termStr.contains("x")) {
                int xIndex = termStr.indexOf('x');
                String coeffStr = termStr.substring(0, xIndex);
                m = coeffStr.isEmpty() ? 1 : Integer.parseInt(coeffStr);

                if (termStr.contains("^")) {
                    int caretIndex = termStr.indexOf('^');
                    exp = Integer.parseInt(termStr.substring(caretIndex + 1));
                } else {
                    exp = 1;
                }
            } else {
                m = Integer.parseInt(termStr);
                exp = 0;
            }
            m = m * sign;

            list.addLast(new double[] {m, exp});
        }

        return list;
    }
    public LinkedList sortP(LinkedList poly) {
        int n = poly.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                double[] term1 = (double[]) poly.get(j);
                double[] term2 = (double[]) poly.get(j + 1);

                if (term1[1] < term2[1]) {
                    Object temp = poly.get(j);
                    poly.set(j, poly.get(j + 1));
                    poly.set(j + 1, temp);
                }
            }
        }
        return poly;
    }
    public static double findX(LinkedList poly, double X) {
        double result = 0;

        for (int i = 0; i < poly.size(); i++) {
            double[] term = (double[]) poly.get(i);
            double m = term[0];
            double exp = term[1];
            result += m * Math.pow(X, exp);
        }

        return result;
    }


}




