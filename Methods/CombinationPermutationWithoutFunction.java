import java.util.*;

import java.lang.*;

import java.io.*;



class Codechef

{

public static void main (String[] args) throws java.lang.Exception

{

// your code goes here

Scanner sc = new Scanner(System.in);

int n = sc.nextInt();

int r = sc.nextInt();

int nFact = 1;

for(int i = 1;i<=n;i++)

{

nFact *= i;

}

int rFact = 1;

for(int i = 1;i<=r;i++)

{

rFact *= i;

}

int n_rFact = 1;

for(int i = 1;i<=n-r;i++)

{

n_rFact *= i;

}

int ncr = nFact/(rFact * n_rFact);

System.out.println(ncr);
  
int npr = nFact/n_rFact;

System.out.println(npr);

}

}
