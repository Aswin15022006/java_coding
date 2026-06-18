import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int salary=sc.nextInt();
	    int allowance=sc.nextInt();
	    int detection=sc.nextInt();
	    int cross,net;
	    cross=salary+allowance;
	    net=cross-detection;
	    System.out.println("Gross Salary ="+cross);
	    System.out.println("Net Salary = "+net);
	}
}
	   
