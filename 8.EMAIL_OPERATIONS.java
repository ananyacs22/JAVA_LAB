import java.util.Scanner;

class EmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Does not belong to BMSCE");

        System.out.println("Lowercase: " + email.toLowerCase());

        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with the prefix");
        else
            System.out.println("Email does not start with the prefix");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Valid domain ending");
        else
            System.out.println("Invalid domain ending");

        String updated = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updated);

        System.out.print("Enter sequence to search: ");
        String seq = sc.nextLine();

        if (email.contains(seq))
            System.out.println("Sequence found");
        else
            System.out.println("Sequence not found");

        String trimmed = email.trim();
        System.out.println("Trimmed Email: " + trimmed);

        System.out.print("Enter another email: ");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2))
            System.out.println("Both emails are identical");
        else
            System.out.println("Emails are different");

        sc.close();
         System.out.println("ANANYA");
        System.out.println("1WA25CS033");
        
    }
}

