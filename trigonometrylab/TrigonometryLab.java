/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trigonometrylab; 

import java.util.Scanner;
import static java.lang.Math.*;

public class TrigonometryLab {
    
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Lab 3: Trigonometric Calculations ---");
            System.out.println("1. Problem 1: Trigonometric Function Calculator");
            System.out.println("2. Problem 2: Angle Quadrant Detector");
            System.out.println("3. Problem 3: Right Triangle Solver");
            System.out.println("4. Problem 4: Trigonometric Identity Verifier");
            System.out.println("5. Problem 5: Wave Properties Analyzer");
            System.out.println("0. Exit");
            System.out.print("Select a problem to run: ");
            
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    solveProblem1();
                    break;
                case 2:
                    solveProblem2();
                    break;
                case 3:
                    solveProblem3();
                    break;
                case 4:
                    solveProblem4();
                    break;
                case 5:
                    solveProblem5();
                    break;
                case 0:
                    running = false;
                    System.out.println("Exiting Lab...");
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }
        input.close();
    }

    public static void solveProblem1() {
        System.out.println("\n--- Problem 1: Trig Calculator ---");
        System.out.print("Enter angle in degrees: ");
        double degrees = input.nextDouble();
        double radians = toRadians(degrees);

        System.out.println("Select function: 1.Sine 2.Cosine 3.Tangent 4.All");
        int funcChoice = input.nextInt();

        switch (funcChoice) {
            case 1:
                System.out.printf("Sin(%.2f) = %.4f%n", degrees, sin(radians));
                break;
            case 2:
                System.out.printf("Cos(%.2f) = %.4f%n", degrees, cos(radians));
                break;
            case 3:
                handleTangent(degrees, radians);
                break;
            case 4:
                System.out.printf("Sin(%.2f) = %.4f%n", degrees, sin(radians));
                System.out.printf("Cos(%.2f) = %.4f%n", degrees, cos(radians));
                handleTangent(degrees, radians);
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void handleTangent(double deg, double rad) {
        double norm = deg % 360; 
        if (norm < 0) norm += 360;

        if (abs(norm - 90) < 1.0 || abs(norm - 270) < 1.0) {
            System.out.println("Tangent: Warning - Angle is close to undefined (90 or 270 degrees). Result may be extremely large.");
        }
        System.out.printf("Tan(%.2f) = %.4f%n", deg, tan(rad));
    }

    public static void solveProblem2() {
        System.out.println("\n--- Problem 2: Quadrant Detector ---");
        System.out.print("Enter angle in degrees: ");
        double angle = input.nextDouble();

        double normAngle = angle % 360;
        if (normAngle < 0) normAngle += 360;

        System.out.println("Normalized angle: " + normAngle + "°");

        if (normAngle == 0 || normAngle == 360) {
            System.out.println("Location: Positive X-Axis");
            System.out.println("Sin: 0, Cos: +, Tan: 0");
        } else if (normAngle == 90) {
            System.out.println("Location: Positive Y-Axis");
            System.out.println("Sin: +, Cos: 0, Tan: Undefined");
        } else if (normAngle == 180) {
            System.out.println("Location: Negative X-Axis");
            System.out.println("Sin: 0, Cos: -, Tan: 0");
        } else if (normAngle == 270) {
            System.out.println("Location: Negative Y-Axis");
            System.out.println("Sin: -, Cos: 0, Tan: Undefined");
        } else if (normAngle > 0 && normAngle < 90) {
            System.out.println("Quadrant I");
            System.out.println("Signs -> Sin: +, Cos: +, Tan: +");
        } else if (normAngle > 90 && normAngle < 180) {
            System.out.println("Quadrant II");
            System.out.println("Signs -> Sin: +, Cos: -, Tan: -");
        } else if (normAngle > 180 && normAngle < 270) {
            System.out.println("Quadrant III");
            System.out.println("Signs -> Sin: -, Cos: -, Tan: +");
        } else {
            System.out.println("Quadrant IV");
            System.out.println("Signs -> Sin: -, Cos: +, Tan: -");
        }
    }

    public static void solveProblem3() {
        System.out.println("\n--- Problem 3: Right Triangle Solver ---");
        System.out.println("Choose known values:");
        System.out.println("1. Two Sides");
        System.out.println("2. One Side and One Angle (not the 90°)");
        int type = input.nextInt();

        double a = 0, b = 0, c = 0; 
        double A = 0, B = 0;        

        switch (type) {
            case 1: 
                System.out.print("Enter side 1: ");
                double s1 = input.nextDouble();
                System.out.print("Enter side 2: ");
                double s2 = input.nextDouble();
                
                System.out.println("Are these 1. Both legs or 2. One leg and Hypotenuse?");
                int sidesType = input.nextInt();
                
                if (sidesType == 1) {
                    a = s1; b = s2;
                    c = sqrt(pow(a, 2) + pow(b, 2));
                    A = toDegrees(atan(a/b));
                    B = 90 - A;
                } else {
                    double leg = s1;
                    double hyp = s2;
                    if(s1 > s2) { hyp = s1; leg = s2; } 
                    
                    if(leg >= hyp) {
                        System.out.println("Error: Leg cannot be >= Hypotenuse");
                        return;
                    }
                    a = leg; c = hyp;
                    b = sqrt(pow(c, 2) - pow(a, 2));
                    A = toDegrees(asin(a/c));
                    B = 90 - A;
                }
                break;

            case 2: 
                System.out.print("Enter side length: ");
                double s = input.nextDouble();
                System.out.print("Enter angle (degrees): ");
                double ang = input.nextDouble();

                if (ang <= 0 || ang >= 90) {
                    System.out.println("Error: Acute angle must be between 0 and 90.");
                    return;
                }

                System.out.println("Is the side 1. Adjacent or 2. Opposite to the angle or 3. Hypotenuse?");
                int sideRel = input.nextInt();
                
                A = ang;
                B = 90 - A;
                
                if (sideRel == 1) { 
                    b = s;
                    a = b * tan(toRadians(A));
                    c = b / cos(toRadians(A));
                } else if (sideRel == 2) { 
                    a = s;
                    b = a / tan(toRadians(A));
                    c = a / sin(toRadians(A));
                } else { 
                    c = s;
                    a = c * sin(toRadians(A));
                    b = c * cos(toRadians(A));
                }
                break;
                
            default:
                System.out.println("Invalid selection.");
                return;
        }

        double area = 0.5 * a * b;
        System.out.println("\n--- Solution ---");
        System.out.printf("Side a: %.2f, Side b: %.2f, Side c (Hyp): %.2f%n", a, b, c);
        System.out.printf("Angle A: %.2f°, Angle B: %.2f°, Angle C: 90.00°%n", A, B);
        System.out.printf("Area: %.2f%n", area);
    }

    public static void solveProblem4() {
        System.out.println("\n--- Problem 4: Identity Verifier ---");
        System.out.print("Enter angle theta (degrees): ");
        double thetaDeg = input.nextDouble();
        double t = toRadians(thetaDeg);
        
        double epsilon = 1e-10;

        double id1LHS = pow(sin(t), 2) + pow(cos(t), 2);
        double id1RHS = 1.0;
        verifyIdentity("sin^2 + cos^2 = 1", id1LHS, id1RHS, epsilon);

        if (abs(cos(t)) > epsilon) {
            double id2LHS = 1 + pow(tan(t), 2);
            double id2RHS = pow(1.0/cos(t), 2); 
            verifyIdentity("1 + tan^2 = sec^2", id2LHS, id2RHS, epsilon);
        } else {
            System.out.println("1 + tan^2 = sec^2 : Undefined at this angle (cos is 0).");
        }

        double id3LHS = sin(2 * t);
        double id3RHS = 2 * sin(t) * cos(t);
        verifyIdentity("sin(2theta) = 2sin(theta)cos(theta)", id3LHS, id3RHS, epsilon);
    }

    private static void verifyIdentity(String name, double lhs, double rhs, double tol) {
        double diff = abs(lhs - rhs);
        if (diff < tol) {
            System.out.printf("[PASS] %s (Diff: %e)%n", name, diff);
        } else {
            System.out.printf("[FAIL] %s (LHS: %f, RHS: %f, Diff: %f)%n", name, lhs, rhs, diff);
        }
    }

    public static void solveProblem5() {
        System.out.println("\n--- Problem 5: Wave Analyzer ---");
        
        System.out.print("Enter Amplitude (A): ");
        double A = input.nextDouble();
        
        System.out.print("Enter Frequency (Hz): ");
        double f = input.nextDouble();
        
        System.out.print("Enter Phase Shift (degrees): ");
        double phiDeg = input.nextDouble();
        double phi = toRadians(phiDeg);
        
        System.out.print("Enter Time (t) in seconds: ");
        double t = input.nextDouble();

        double omega = 2 * PI * f;
        
        double argument = omega * t + phi;
        double y = A * sin(argument);
        
        System.out.printf("Instantaneous Value y(%.2f): %.4f%n", t, y);

        double sinVal = y / A;
        double tolerance = 0.01;

        if (abs(sinVal - 1.0) < tolerance) {
            System.out.println("State: PEAK");
        } else if (abs(sinVal + 1.0) < tolerance) {
            System.out.println("State: TROUGH");
        } else if (abs(sinVal) < tolerance) {
            System.out.println("State: ZERO-CROSSING");
        } else {
            System.out.println("State: Intermediate value");
        }

        double period = 1.0 / f;
        
        double currentCyclePos = (argument % (2*PI)) / (2*PI); 
        if (currentCyclePos < 0) currentCyclePos += 1.0;
        
        double timeToNextPeak;
        double targetPos = 0.25; 
        
        if (currentCyclePos < targetPos) {
            timeToNextPeak = (targetPos - currentCyclePos) * period;
        } else {
            timeToNextPeak = ((1.0 - currentCyclePos) + targetPos) * period;
        }
        
        System.out.printf("Next peak will occur at t = %.4f seconds%n", t + timeToNextPeak);
    }
}