import java.util.Scanner;

// ================= ACCOUNT CLASS =================

abstract class Account {

    private String loginId;
    private String password;

    Account(String loginId, String password) {
        this.loginId = loginId;
        this.password = password;
    }

    public String getLoginId() {
        return loginId;
    }

    // Returns the actual stored password
    public String getPassword() {
        return password;
    }

    abstract void displayType();

    // Hides password during normal account viewing
    void displayAccount() {
        System.out.println("Login ID: " + loginId);
        System.out.println("Password: ********");
        displayType();
    }
}

// ================= EMAIL ACCOUNT =================

class EmailAccount extends Account {

    EmailAccount(String loginId, String password) {
        super(loginId, password);
    }

    @Override
    void displayType() {
        System.out.println("Login Type: Email");
    }
}

// ================= USERNAME ACCOUNT =================

class UsernameAccount extends Account {

    UsernameAccount(String loginId, String password) {
        super(loginId, password);
    }

    @Override
    void displayType() {
        System.out.println("Login Type: Username");
    }
}

// ================= WEBSITE CLASS =================

class Website {

    private String websiteName;

    private Account[] accounts = new Account[10];

    private int accountCount = 0;

    Website(String websiteName) {
        this.websiteName = websiteName;
    }

    public String getWebsiteName() {
        return websiteName;
    }

    // Add account
    void addAccount(Account account) {

        if (accountCount < 10) {

            accounts[accountCount] = account;
            accountCount++;

            System.out.println("Account added successfully!");

        } else {

            System.out.println("Maximum accounts reached!");
        }
    }

    // Display accounts with hidden passwords
    void displayAccounts() {

        if (accountCount == 0) {

            System.out.println("No accounts saved.");

        } else {

            for (int i = 0; i < accountCount; i++) {

                System.out.println("\nAccount " + (i + 1));

                accounts[i].displayAccount();
            }
        }
    }

    // Lists only login IDs (used before revealing a password)
    void displayLoginIds() {

        if (accountCount == 0) {

            System.out.println("No accounts saved.");
            return;
        }

        for (int i = 0; i < accountCount; i++) {

            System.out.println((i + 1) + ". " + accounts[i].getLoginId());
        }
    }

    // ========== SHOW ACTUAL PASSWORD ==========

    void showPassword(int number) {

        if (number >= 1 && number <= accountCount) {

            Account account = accounts[number - 1];

            System.out.println("\n========== ACCOUNT DETAILS ==========");

            System.out.println("Login ID: " + account.getLoginId());

            System.out.println("Actual Password: "
                    + account.getPassword());

            System.out.println("=====================================");

        } else {

            System.out.println("Invalid account number!");
        }
    }

    // ========== DELETE ACCOUNT ==========

    void deleteAccount(int number) {

        if (number >= 1 && number <= accountCount) {

            for (int i = number - 1; i < accountCount - 1; i++) {

                accounts[i] = accounts[i + 1];
            }

            accounts[accountCount - 1] = null;

            accountCount--;

            System.out.println("Account deleted successfully!");

        } else {

            System.out.println("Invalid account number!");
        }
    }
}

// ================= MAIN CLASS =================

public class Main {

    static Scanner sc = new Scanner(System.in);

    static Website[] websites = new Website[10];

    static int websiteCount = 0;

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== ACCOUNT MANAGER =====");

            System.out.println("1. Add Website and Accounts");
            System.out.println("2. View All Websites");
            System.out.println("3. View Accounts");
            System.out.println("4. Show Password");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addWebsite();
                    break;

                case 2:
                    viewWebsites();
                    break;

                case 3:
                    viewAccounts();
                    break;

                case 4:
                    showPassword();
                    break;

                case 5:
                    deleteAccount();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ========== ADD WEBSITE ==========

    static void addWebsite() {

        System.out.print("Enter website name: ");
        String name = sc.nextLine();

        Website website = findWebsite(name);

        if (website == null) {

            if (websiteCount >= 10) {

                System.out.println("Maximum websites reached!");
                return;
            }

            website = new Website(name);

            websites[websiteCount] = website;
            websiteCount++;
        }

        System.out.print("How many accounts do you have? ");
        int number = sc.nextInt();
        sc.nextLine();

        if (number <= 0) {

            System.out.println("Enter a valid number!");
            return;
        }

        for (int i = 1; i <= number; i++) {

            System.out.println("\nAccount " + i);

            System.out.println("1. Email");
            System.out.println("2. Username");

            System.out.print("Choose login type: ");
            int type = sc.nextInt();
            sc.nextLine();

            if (type != 1 && type != 2) {

                System.out.println("Invalid login type!");
                continue;
            }

            System.out.print("Enter login ID: ");
            String login = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            Account account;

            if (type == 1) {

                account = new EmailAccount(login, password);

            } else {

                account = new UsernameAccount(login, password);
            }

            website.addAccount(account);
        }
    }

    // ========== FIND WEBSITE ==========

    static Website findWebsite(String name) {

        for (int i = 0; i < websiteCount; i++) {

            if (websites[i].getWebsiteName().equalsIgnoreCase(name)) {

                return websites[i];
            }
        }

        return null;
    }

    // ========== VIEW WEBSITES ==========

    static void viewWebsites() {

        if (websiteCount == 0) {

            System.out.println("No websites saved.");

        } else {

            System.out.println("\nSaved Websites:");

            for (int i = 0; i < websiteCount; i++) {

                System.out.println(
                    (i + 1) + ". " +
                    websites[i].getWebsiteName()
                );
            }
        }
    }

    // ========== VIEW ACCOUNTS ==========

    static void viewAccounts() {

        System.out.print("Enter website name: ");
        String name = sc.nextLine();

        Website website = findWebsite(name);

        if (website != null) {

            website.displayAccounts();

        } else {

            System.out.println("Website not found!");
        }
    }

    // ========== SHOW PASSWORD ==========

    static void showPassword() {

        System.out.print("Enter website name: ");
        String name = sc.nextLine();

        Website website = findWebsite(name);

        if (website != null) {

            website.displayLoginIds();   // changed: lists login IDs only

            System.out.print("\nEnter account number: ");
            int number = sc.nextInt();
            sc.nextLine();

            website.showPassword(number);

        } else {

            System.out.println("Website not found!");
        }
    }

    // ========== DELETE ACCOUNT ==========

    static void deleteAccount() {

        System.out.print("Enter website name: ");
        String name = sc.nextLine();

        Website website = findWebsite(name);

        if (website != null) {

            website.displayAccounts();

            System.out.print("Enter account number to delete: ");
            int number = sc.nextInt();
            sc.nextLine();

            website.deleteAccount(number);

        } else {

            System.out.println("Website not found!");
        }
    }
}
