public class BusinessLogic {

    public static void main(String[] args) {

        double p = 9842051;   // principal
        double annualRate = 9.5;
        double emi = 79785;

        double r = annualRate / (12 * 100);  // monthly interest rate

        // Correct tenure formula (months)
        double n = -Math.log(1 - (p * r / emi)) / Math.log(1 + r);

        System.out.println("Remaining Tenure (months): " + Math.ceil(n));
    }

}
