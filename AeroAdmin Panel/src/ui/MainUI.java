package ui;

public class MainUI {
    public static void main(String[] args) {
        printHeader();
        AdminUi.mainMenu();
    }

    private static void printHeader() {
        System.out.println("\n========================================================================");
        System.out.println("                 ✈ WELCOME TO AEROADMIN PANEL ✈                          ");
        System.out.println("==========================================================================");
    }
}
