
import java.util.Random;

 public class Part_1
 {
     public static void main(String[] args)
     {
         int[] dataPoints = new int[100];

         Random rnd = new Random();

         for (int i = 0; i < dataPoints.length; i++)
         {
             dataPoints[i] = rnd.nextInt(100) + 1;
         }

         System.out.println("The values in the dataPoints array are:");

         for (int i = 0; i < dataPoints.length; i++)
         {
             System.out.print(dataPoints[i]);

             if (i < dataPoints.length - 1)
             {
                 System.out.print(" | ");
             }
         }

         System.out.println();

         int sum = 0;

         for (int i = 0; i < dataPoints.length; i++)
         {
             sum += dataPoints[i];
         }

         double average = (double) sum / dataPoints.length;

         System.out.println("\nThe sum of all values in the dataPoints array is: " + sum);
         System.out.printf("The average of all values in the dataPoints array is: %.2f%n", average);
     }
 }
