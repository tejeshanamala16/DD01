package org.examples;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
class FlightReservationAppTest {


    private JFrame frame;
    private JTextField txtSource, txtDestination, txtDate;
    private JButton btnBook;
    private JLabel lblStatus;

    private static int testCount = 0;
    private static int passCount = 0;

    public static void main(String[] args) {
        FlightReservationAppTest test = new FlightReservationAppTest();

        System.out.println("Running Flight Reservation App Tests...\n");

        test.testSuccessfulFlightBooking();
        test.testEmptySourceField();
        test.testAllFieldsEmpty();
        test.testWhitespaceOnlyInput();

        System.out.println("\n==================================================");
        System.out.println("Test Results: " + passCount + "/" + testCount + " tests passed");
        if (passCount == testCount) {
            System.out.println("✅ All tests PASSED!");
        } else {
            System.out.println("❌ Some tests FAILED!");
        }
    }

    void setUp() {
        frame = new JFrame("Flight Reservation System Test");
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblSource = new JLabel("Source:");
        txtSource = new JTextField();

        JLabel lblDestination = new JLabel("Destination:");
        txtDestination = new JTextField();

        JLabel lblDate = new JLabel("Travel Date:");
        txtDate = new JTextField();

        btnBook = new JButton("Book Flight");
        lblStatus = new JLabel("");

        btnBook.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (txtSource.getText().isEmpty() ||
                        txtDestination.getText().isEmpty() ||
                        txtDate.getText().isEmpty()) {
                    lblStatus.setText("All fields are required!");
                    lblStatus.setForeground(Color.RED);
                } else {
                    lblStatus.setText("Flight booked successfully!");
                    lblStatus.setForeground(Color.GREEN);
                }
            }
        });

        frame.add(lblSource);
        frame.add(txtSource);
        frame.add(lblDestination);
        frame.add(txtDestination);
        frame.add(lblDate);
        frame.add(txtDate);
        frame.add(new JLabel(""));
        frame.add(btnBook);
        frame.add(new JLabel(""));
        frame.add(lblStatus);
    }

    void testSuccessfulFlightBooking() {
        testCount++;
        System.out.println("Test Case 1: Successful Flight Booking with Valid Input");

        setUp();

        txtSource.setText("New York");
        txtDestination.setText("Los Angeles");
        txtDate.setText("2025-12-25");

        btnBook.doClick();

        boolean testPassed = "Flight booked successfully!".equals(lblStatus.getText()) &&
                Color.GREEN.equals(lblStatus.getForeground());

        if (testPassed) {
            System.out.println("✅ PASSED: Success message displayed correctly");
            passCount++;
        } else {
            System.out.println("❌ FAILED: Expected success message, got: " + lblStatus.getText());
        }
        System.out.println();
    }

    void testEmptySourceField() {
        testCount++;
        System.out.println("Test Case 2: Validation Error - Empty Source Field");

        setUp();

        txtSource.setText("");
        txtDestination.setText("Chicago");
        txtDate.setText("2025-11-15");

        btnBook.doClick();

        boolean testPassed = "All fields are required!".equals(lblStatus.getText()) &&
                Color.RED.equals(lblStatus.getForeground());

        if (testPassed) {
            System.out.println("✅ PASSED: Error message displayed correctly");
            passCount++;
        } else {
            System.out.println("❌ FAILED: Expected error message, got: " + lblStatus.getText());
        }
        System.out.println();
    }

    void testAllFieldsEmpty() {
        testCount++;
        System.out.println("Test Case 3: Validation Error - All Fields Empty");

        setUp();

        txtSource.setText("");
        txtDestination.setText("");
        txtDate.setText("");

        btnBook.doClick();

        boolean testPassed = "All fields are required!".equals(lblStatus.getText()) &&
                Color.RED.equals(lblStatus.getForeground());

        if (testPassed) {
            System.out.println("✅ PASSED: Error message displayed correctly for empty fields");
            passCount++;
        } else {
            System.out.println("❌ FAILED: Expected error message, got: " + lblStatus.getText());
        }
        System.out.println();
    }

    void testWhitespaceOnlyInput() {
        testCount++;
        System.out.println("Test Case 4: Edge Case - Whitespace Only Input");

        setUp();

        txtSource.setText("   ");
        txtDestination.setText("Miami");
        txtDate.setText("2025-10-01");

        btnBook.doClick();

        boolean testPassed = "Flight booked successfully!".equals(lblStatus.getText()) &&
                Color.GREEN.equals(lblStatus.getForeground());

        if (testPassed) {
            System.out.println("✅ PASSED: Whitespace treated as valid input (current behavior)");
            passCount++;
        } else {
            System.out.println("❌ FAILED: Expected success message, got: " + lblStatus.getText());
        }
        System.out.println();
    }
}
