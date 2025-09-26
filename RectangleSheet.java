public class RectangleSheet {

    // Function to count minimum folds for one side
    public static long countFolds(long originalLength, long targetLength) {
        long foldCount = 0; // count how many folds we do
        while (originalLength > targetLength) { // while current length is bigger than target
            if (originalLength / 2 >= targetLength) { 
                // if folding in half still bigger or equal to target
                // we fold in half
                originalLength = (originalLength + 1) / 2; // divide by 2, round up
            } else {
                // if folding in half is too small
                // we fold exactly to target
                originalLength = targetLength;
            }
            foldCount++; // we did one fold
        }
        return foldCount; // return total folds for this side
    }

    // Function to calculate minimum folds for both height and width
    public static int minimumFolds(long startHeight, long startWidth, long endHeight, long endWidth) {
        // count folds for height + count folds for width
        return (int)(countFolds(startHeight, endHeight) + countFolds(startWidth, endWidth));
    }

    public static void main(String[] args) {
        

        long heightStart = 8; 
        long widthStart =  4;
        long heightTarget = 6;
        long widthTarget = 1;
        // call function to calculate min folds
        int totalFolds = minimumFolds(heightStart, widthStart, heightTarget, widthTarget);

        // print result
        System.out.println("Minimum number of folds needed: " + totalFolds);

    }
}
