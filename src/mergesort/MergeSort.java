package mergesort;

import java.util.Random;

public class MergeSort {

    public static void main(String[] args) {
        
        
        Random random = new Random();
        int numbers[] = new int[10];
        
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(10);
        }
        
        System.out.println("Before");
        printArray(numbers);
        
        System.out.println();
        
        mergeSort(numbers);
        
        System.out.println("\nAfter");
        printArray(numbers);
        
    }
    
    private static void printArray(int numbers[]) {
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }

    private static void mergeSort(int array[]) {
        
        int length = array.length;
        if(length <= 1){
            return ;
        }
        
        int middle = length / 2;
        int leftArray[] = new int[middle];
        int rightArray[] = new int[length - middle];
        
        int i = 0, j = 0;
        
        for (; i < length; i++) {
            if(i < middle){
                leftArray[i] = array[i];                
            }
            else{
                rightArray[j] = array[i];
                j++;
            }
        }
        
        mergeSort(leftArray);
        mergeSort(rightArray);
        merge(leftArray, rightArray, array);
           
    }
    
    private static void merge(int leftArray[], int rightArray[], int array[]){
        
        int leftSize = array.length / 2;
        int rightSize = array.length - leftSize;
        int i = 0, l = 0, r = 0;
        
        while(l < leftSize && r < rightSize){
            if(leftArray[l] < rightArray[r]){
                array[i] = leftArray[l];
                i++;
                l++;
            }
            else{
                array[i] = rightArray[r];
                i++;
                r++;
            }
        }
        
        while(l < leftSize){
            array[i] = leftArray[l];
            i++;
            l++;
        }
        
        while(r < rightSize){
            array[i] = rightArray[r];
            i++;
            r++;
        }   
    } 
}