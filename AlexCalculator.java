public class AlexCalculator {
    /*
     * this below function is used to add two integers a and b
     */
    public void calculateAddition(int a, int b){
        System.out.print("Testing Addition ");
        System.out.println("Adding integers:" + a + " " + b);
        System.out.println("Sum : " + (a+b));

    }
    /*
     * this below function is used to multiply two integers a and b
     * via using and represting addition whose logic is aapplies using for loop
     * for example: 6*6 = 6+6+6+6+6+6 (6 added 6 times)
     */
    public void calculateMuliplication(int a, int b){
        System.out.println("Testing Multiplication ");
        int sum = 0 ;
        for (int i=1; i<b; i++){
            
            System.out.println("Adding integers: "+ (sum += a) + "  " + a);
        }
        sum = sum + a;
        System.out.println("Product: "+ sum);
    }

    /*
     * main function : execution of program start here
     * creating object of class and calling functions
     * for example: calculateAddition(6,6) will add 6 and 6
     * calculateMultiplication(6,6) will multiply 6 and 6
     */
    public static void main(String[] args){
        AlexCalculator obj = new AlexCalculator();
        obj.calculateAddition(6,6);
        obj.calculateMuliplication(6,6);
    }
}
