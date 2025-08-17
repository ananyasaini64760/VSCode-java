import java.util.Scanner;

public class tax {
    static void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter salary: ");
        double salary = sc.nextDouble();
        compute(salary);
        sc.close();
    }
    static void compute(double salary){
        double hra = salary * 0.50;
        double ta = salary * 0.40;
        double ma = salary * 0.25;
        double da = salary * 0.20;
        double pf = salary * 0.05;
        double gs = salary + hra + ta + ma + da;
        double tax = computeTax(gs);
        double ns = gs - pf - tax;
        print(gs, hra, ta, ma, da, pf, tax, ns);
    }
    static double computeTax(double gs){
        double annual = gs * 12;
        if(annual > 500000 && annual < 700000){
            return gs * 0.10;
        }
        else if(annual > 700000 && annual < 900000){
            return gs * 0.20;
        }
        else if(annual > 900000){
            return gs * 0.30;
        }
        else{
            return 0.0;
        }
    }

    static void print(double gs, double hra, double ta, double ma, double da, double pf, double tax, double ns){
        System.out.println("Earning allowances:  \t Deduction:");
        System.out.println("HRA: "+hra+"\t\t PF: " + pf);
        System.out.println("TA: "+ta+" \t\t Tax: "+tax);
        System.out.println("DA: "+da);
        System.out.println("MA: "+ma);
        System.out.println("DF: "+da);
        System.out.println("GS: "+gs);
        System.out.println("NS: "+ns);
    }

    public static void main(String[] args) {
        input();
    }
}
