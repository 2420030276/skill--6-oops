package skill6;
import java.util.Scanner;

class prime {
	boolean checkprime(int n) {
if(n <=1) return false;
for(int i = 2; i<=n/2; i++) {
	if(n % i == 0) return false;
}
return true;
	}
}

public class Checkwhetheranumberisprimeornot {
public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
int num = sc.nextInt();

prime p = new prime();
boolean result = p.checkprime(num);

if(result)
	System.out.println(num + " is a Prime number.");
else
	System.out.println(num + " is not a prime number.");
}
}