import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  public static int fact(int x)
  {
    int xFact = 1;
    for (int i = 1; i <= x; i++)
    {
      xFact *= i;
    }
    return xFact;
  }
  public static void main(String[] args) throws java.lang.Exception
  {
    // your code goes here
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    for (int i = 0; i <= n; i++)
    {
      for (int j = 0; j <= i; j++)
      {
        int icj = fact(i) / (fact(j) * fact(i - j));
        System.out.print(icj + " ");
      }
      System.out.println();
    }
  }
}
