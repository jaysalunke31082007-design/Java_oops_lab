import java.util.Scanner;
public class StudentEmailOperations{
public static void main (String [] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter student email address: ");
String rawEmail= sc.nextLine();
String email = rawEmail.trim();
System.out.println("Length: "+ email.length());
int pos = email.indexOf('@');
String username = email.substring(0,pos);
System.out.println("Username : " +username);
String domain = email.substring(pos+1);
System.out.println("Domain: "+ domain);
if (domain.equals("bmsce.ac.in"))
System.out.println("Valid BMSCE email");
else
System.out.println("Not valid BMSCE email");

System.out.println("Lowercase: "+ email.toLowerCase());
System.out.println("Enter prefix:");
String prefix=sc.nextLine();
if (email.startsWith(prefix))
System.out.println("Email startwith prefix");
else 
System.out.println("Email does not start with prefix");


if (email.endsWith("bmsce.ac.in"))
System.out.println("Email ends with valid domain");
else
System.out.println("Email not ends with proprer domain");
String updated=email.replace("bmsce.ac.in","cse.bmsce.ac.in");
System.out.println("Updated email:"+ updated);


System.out.println("Enter a charcter:");
String search = sc.nextLine();
if (email.contains(search))
System.out.println("Sequence found");
else
System.out.println("Sequence not found");


System.out.println("Trimmed email:"+ rawEmail.trim());
System.out.println("Enter another email:");
String email2= sc.nextline();
if (email.equalsIgnoreCase(email2.trim())
System.out.println("Both emails are identical");
else
System.out.println("Emails are not identical");


sc.close();
}
}








