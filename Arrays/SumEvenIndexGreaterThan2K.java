import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  public static void main(String[] args) throws java.lang.Exception
  {
    // your code goes here
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    long k = sc.nextLong();
    int[] arr = new int[n];
    for (int i = 0; i < n; i++)
    {
      arr[i] = sc.nextInt();
    }
    long sum = 0;
    for (int i = 0; i < n; i+=2)
    {
      if (arr[i] > 2*k)
      {
        sum += arr[i];
      }
    }
    System.out.println(sum);
  }
}
