import java.io.File;
import java.util.Scanner;


public class App {

    /**
     * 
     * @param numbers an array of numbers
     * will be sorted in increasing order using the bubble sort algorithm
     */
    public static void bubbleSort (int[] numbers){


        int size = numbers.length; //variable that represents the size of the array


        for (int p = 0; p < (size - 1); p++){ // represent the number of passes
            //outside loop pushes the largest value to the end
           
            for (int c = 0; c < (size - 1)-p; c++){ //Inner loop compares adjacent elements in the unsorted portion

                if (numbers[c] > numbers[c+1]){ //if the current number is greater than the next one
                    
                    //swap the elements
                    int a = numbers[c];
                    numbers[c] = numbers[c+1];
                    numbers[c+1] = a;
                }


            }


        }


    }


    public static void selectionSort(int[] numbers){


        int size = numbers.length; //variable that represents the size of the array


        //Selection Sort
        for (int p = 0; p < size - 1; p++) { // each pass places the smallest value at position p

            for (int c = p + 1; c < size; c++) { //Inner loops finds the smallest element in the remaining positions

                //if element is smaller
                if (numbers[p] > numbers[c]) {
                    // swap
                    int temp = numbers[p];
                    numbers[p] = numbers[c];
                    numbers[c] = temp;
                }
            }
        }  
    }

    /**
     * 
     * @param numbers
     */

    public static void insertionSort(int[] numbers){


        int size = numbers.length; //variable that represents the size of the array


        for (int p = 1; p < size; p++) // start from second element, as it assumes the first is already sorted
        {
            int key = numbers[p];   //The value we want to insert into the sorted portion
            int c = p - 1;

            
            // Start comparing with the element before p

            while (c >= 0 && numbers[c] > key) //if key is smaller than the value before it
            {
                numbers[c + 1] = numbers[c]; //Move element to the right
                c--; //Now check to the previous element, until c reaches 0
            }


            // insert the key into its correct position
            numbers[c + 1] = key;
        }


    }






    public static void main(String[] args) throws Exception {
       
        //File
        File rand_medium = new File ("reverse_sorted_medium.txt");

        Scanner reading = new Scanner(rand_medium);
        Scanner counter = new Scanner(rand_medium);

        int count = 0;

        //Counter to determine how many integers each file has
        while (counter.hasNextInt()) {
            counter.nextInt();
            count++;
        }
        
        counter.close();

        // Create array with correct size
        int[] numbers = new int[count];

        int i = 0;

        while (reading.hasNext()){ //Uses a while loop to go through every line in the array, and add it to the array
            numbers[i] = reading.nextInt();
            i++;
        }
        reading.close();

        //Clones of main array
        int[] bubbleArray = numbers.clone();
        int[] selectionArray = numbers.clone();
        int[] insertionArray = numbers.clone();


        //Bubble Sort Timing
        long start = System.nanoTime(); //Time when it starts
        bubbleSort(bubbleArray);
        long end = System.nanoTime(); //time when it ends
        double bubbleTime = (end - start) / 1_000_000.0; //change in time


        //Selection Sort Timing
        start = System.nanoTime();
        selectionSort(selectionArray);
        end = System.nanoTime();
        double selectionTime = (end - start) / 1_000_000.0;


        //Insertion Sort Timing
        start = System.nanoTime();
        insertionSort(insertionArray);
        end = System.nanoTime();
        double insertionTime = (end - start) / 1_000_000.0;

        //outputs all time values

        System.out.printf("Bubble Sort Time: %.3f ms\n", bubbleTime);
        System.out.printf("Selection Sort Time: %.3f ms\n", selectionTime);
        System.out.printf("Insertion Sort Time: %.3f ms\n", insertionTime);


        //prints the sorted array

        for (int num : insertionArray) {
            System.out.print(num + ", ");
        }


    }
}


