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
    int r = sc.nextInt();
    int ncr = fact(n) / (fact(r) * fact(n - r));
    System.out.println(ncr);
    int npr = fact(n) / fact(n-r);
    System.out.println(npr);
  }
}
