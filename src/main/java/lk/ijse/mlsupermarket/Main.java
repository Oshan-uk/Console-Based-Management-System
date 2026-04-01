package lk.ijse.mlsupermarket;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
class Main {
    static String correct_username = "oshan";
    static String correct_password = "1234";
    static String[][] supplier = new String[100][2];
    static int supplierCount = 0;

    static String[] itemCategories = new String[100];
    static int itemCategoryCount = 0;

    static String [] []item=new String[100][6];
    static int itemcount =0;




    public static void main(String[] args) {

        login();
        managementSystem();
    }

    // ------------------ LOGIN ------------------
    public static void login() {
        Scanner input = new Scanner(System.in);

        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                          LOGIN PAGE                                         |");
        System.out.println("+-----------------------------------------------------------------------------+");

        boolean value1=true;
        while (value1) {
            System.out.print("Enter Username: ");
            String username = input.next();

            if (username.equals(correct_username)) {
                while (value1) {
                    System.out.print("Enter Password : ");
                    String password = input.next();

                    if (password.equals(correct_password)) {
                        System.out.println("Login successful!");
                        return;
                    } else {
                        System.out.println("Invalid Password, try again");
                    }
                }
            } else {
                System.out.println("Invalid username, try again");
            }
        }
    }

    // ----------------- MANAGEMENT SYSTEM -----------------


    public static void managementSystem() {
        Scanner input =new Scanner(System.in);

        boolean value2=true;

        while(value2){
            System.out.println();
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("|                 WELCOME TO IJSE STOCK MANAGEMENT SYSTEM                     |");
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("[1] Change the Credentials         [2] Supplier Manage");
            System.out.println("[3] Stock Manage                   [4] Log out");
            System.out.println("[5] Exit the System");

            System.out.print("Enter an option to continue:> ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    change_the_Credentials();
                    break;
                case 2:
                    supplier_manager();
                    break;
                case 3:
                    stock_manage();
                    break;
                case 4:
                    logout();
                    break;
                case 5:
                    exit_the_system();
                    break;

                default:
                    System.out.println("Option not implemented yet. Please choose again!");
                    break;
            }
        }

    }

    //----------------------------------------Management system methods  >>>--------------------------------------------------------


    // ----[1]---Change the credentials----------
    public static void change_the_Credentials(){
        Scanner input =new Scanner(System.in);

        System.out.println();
        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                      CREDENTIAL MANAGE                                      |");
        System.out.println("+-----------------------------------------------------------------------------+");

        boolean value3=true;

        while (value3) {
            System.out.print("Please enter the user name to verify it's you: ");

            String username = input.next();

            if (username.equals(correct_username)) {
                System.out.println("Hey " + username + "!");

                while (value3) {
                    System.out.print("Please enter the password to verify it's you: ");
                    String password = input.next();

                    if (password.equals(correct_password)) {
                        System.out.print("Enter your new password: ");
                        String newpassword = input.next();
                        correct_password = newpassword;

                        System.out.println("Password changed successfully!");

                        System.out.print("Do you want to go to the homepage (Y/N): ");
                        String yorn = input.next();

                        if (yorn.equalsIgnoreCase("Y")) {
                            break;
                        } else {
                            System.out.println("Staying in Credential Manage...");
                        }
                        break;
                    } else {
                        System.out.println("Invalid password, try again!");
                    }
                }
                break;
            } else {
                System.out.println("Invalid username, try again!");
            }
        }
    }


    //---[2]----Supplier Manage-------

    public static void supplier_manager(){
        Scanner input=new Scanner(System.in);

        boolean value4 = true;
        while (value4) {
            System.out.println();
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("|                        SUPPLIER MANAGE                                      |");
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("[1] Add Supplier                    [2] Update Supplier");
            System.out.println("[3] Delete Supplier                 [4] View Supplier");
            System.out.println("[5] Search Supplier                 [6] Home Page");

            System.out.print("Enter option to continue :> ");
            int supplierOption = input.nextInt();


            switch (supplierOption) {
                case 1:
                    add_supplier();
                    break;
                case 2:
                    update_supplier();

                    break;
                case 3:
                    delete_supplier();
                    break;
                case 4:
                    viewsupplier();
                    break;
                case 5:
                    search_supplier();
                case 6:
                    home_page();
                    break;
                default:
                    System.out.println("Option not implemented yet. Please choose again!");
                    break;
            }
        }

    }

    //---[3]-- Stock Manage---
    public static void stock_manage(){
        Scanner input =new Scanner(System.in);

        boolean value6=true;
        while (value6) {


            System.out.println();
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("|                        STOCK MANAGEMENT                                     |");
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("[1] Manage Item Category                  [2] Add Item ");
            System.out.println("[3] Get Items Supplier Wise               [4] View Items ");
            System.out.println("[5] Rank Items Per Unit Price             [6] Home page ");

            System.out.print("Enter option to continue :> ");
            int stockOption = input.nextInt();

            switch (stockOption) {
                case 1:
                    manage_item_category();
                    break;
                case 2:
                    additem();
                    break;
                case 3:
                    get_item_supplier_wise();
                    break;
                case 4:
                    view_items();
                    break;
                case 5:
                    rank_item_per_unit_price();
                    break;
                case 6:
                    homepage();
                    break;
                default:
                    System.out.println("Option not implemented yet. Please choose again!");
                    break;
            }
        }

    }

    // --[4]--LOgout-----
    public static void logout(){
        System.out.println("Logging out...");
        login();
    }


    //--[5]---- Exit the System---------

    public static void exit_the_system(){
        System.out.println("...............................................");
        System.out.println("(Program exited with code: 0)");
        System.exit(0);

    }


    //-------------------------------Suppier manage system method   >>>>>-------------------------------------------------------


    // ------------[1]- Add Suppliers--------------

    public static void add_supplier() {
        Scanner input = new Scanner(System.in);
        boolean value5 = true;

        while (value5) {
            System.out.println();
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("|                           ADD SUPPLIER                                      |");
            System.out.println("+-----------------------------------------------------------------------------+");

            System.out.print("Supplier ID: ");
            String supplierID = input.next();

            // Check for duplicate IDs
            boolean duplicate = false;
            for (int in = 0; in < supplierCount; in++) {
                if (supplier[in][0].equalsIgnoreCase(supplierID)) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                System.out.println("Supplier ID already exists! Please enter a unique ID.");
                continue;
            }

            System.out.print("Supplier Name: ");
            String supplierName = input.next();

            // Add supplier
            supplier[supplierCount][0] = supplierID;
            supplier[supplierCount][1] = supplierName;
            supplierCount++;

            System.out.println("Supplier added successfully!");

            System.out.print("Do you want to add another supplier? (Y/N): ");
            String addmoresupplier = input.next();
            if (!addmoresupplier.equalsIgnoreCase("Y")) {
                break;
            }
        }
    }

    //---------[2]--Update Supplier -------------------



    public static void update_supplier() {
        Scanner input = new Scanner(System.in);

        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                         UPDATE SUPPLIER                                     |");
        System.out.println("+-----------------------------------------------------------------------------+");

        while (true) {
            System.out.print("Enter Supplier ID to update: ");
            String iD = input.nextLine();

            boolean found = false;
            for (int in = 0; in < supplierCount; in++) {
                if (supplier[in][0].equalsIgnoreCase(iD)) {
                    System.out.println("Current Supplier Name: " + supplier[in][1]);
                    System.out.print("Enter new Supplier Name: ");
                    String newName = input.nextLine();
                    supplier[in][1] = newName;

                    System.out.println("Supplier name updated successfully!");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Supplier ID not found. Try again!");
            }

            System.out.print("Do you want to update another supplier? (Y/N): ");
            String again = input.nextLine();
            if (!again.equalsIgnoreCase("Y")) {
                break;
            }
        }
    }



    //----[3]-Delete Supplier------

    public static void delete_supplier() {
        Scanner input = new Scanner(System.in);

        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                         DELETE SUPPLIER                                     |");
        System.out.println("+-----------------------------------------------------------------------------+");

        System.out.print("Enter Supplier ID to delete: ");
        String delete = input.next();

        boolean found = false;
        for (int in = 0; in < supplierCount; in++) {
            if (supplier[in][0].equalsIgnoreCase(delete)) {

                for (int j = in; j < supplierCount - 1; j++) {
                    supplier[j][0] = supplier[j + 1][0];
                    supplier[j][1] = supplier[j + 1][1];
                }

                supplier[supplierCount - 1][0] = null;
                supplier[supplierCount - 1][1] = null;

                supplierCount--;
                found = true;
                System.out.println("Supplier deleted successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println("Supplier ID not found.");
        }
    }

//-----------[4]--View Supplier-----------

    public static void viewsupplier() {
        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                             VIEW SUPPLIERS                                  |");
        System.out.println("+-----------------------------------------------------------------------------+");




        if (supplierCount == 0) {
            System.out.println("No suppliers found.");
            return;
        }


        System.out.println("+-----------------------+----------------------+");
        System.out.println("|          SUPPLIER ID  |   SUPPLIER NAME      |");
        System.out.println("+-----------------------+----------------------+");


        for (int index = 0; index < supplierCount; index++) {
            System.out.printf("|   %-17s | %-20s |\n", index + 1, supplier[index][0], supplier[index][1]);
        }

        System.out.println("+-----------------------+----------------------+");

    }


    //--------[5]-Search Supplier----
    public static void search_supplier() {
        Scanner input = new Scanner(System.in);

        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                           SEARCH SUPPLIER                                   |");
        System.out.println("+-----------------------------------------------------------------------------+");

        boolean repeat = true;

        while (repeat) {
            System.out.print("Supplier ID: ");
            String search_id = input.next();

            boolean found = false;

            for (int i = 0; i < supplierCount; i++) {
                if (supplier[i][0].equalsIgnoreCase(search_id)) {
                    System.out.println("Supplier Name : " + supplier[i][1]);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Can't find supplier id. try again!");
            } else {
                System.out.print("Added successfully! Do you want to add another find(Y/N)? ");
                String choice = input.next();
                if (!choice.equalsIgnoreCase("Y")) {
                    repeat = false;
                }
            }
        }
    }

//-----[6]--Homepage----------

    public static void home_page(){
        managementSystem();
    }



//------------------------------Stock manage methods----------------------------------------------------------------------------------


//-------[1]---------Manage item category-----------

    public static void manage_item_category(){
        Scanner input =new Scanner(System.in);

        boolean value7=true;

        while (value7) {

            System.out.println();
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("|                         MANAGE ITEM CATEGORY                                |");
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("[1] Add New Item Category              [2] Delete Item Category ");
            System.out.println("[3] Update Item Category               [4] Stock Management ");

            System.out.print("Enter option to continue :> ");
            int manage_category_Option = input.nextInt();

            switch (manage_category_Option) {
                case 1:
                    add_new_item_category();
                    break;
                case 2:
                    delete_item_category();
                    break;
                case 3:
                    update_item_category();
                    break;
                case 4:
                    stock_manage();
                    break;
                default:
                    break;
            }


        }

    }

//------[2]- Add items-------------------

    public static void additem(){

        Scanner input =new Scanner(System.in);

        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                                ADD ITEM                                     |");
        System.out.println("+-----------------------------------------------------------------------------+");

        if (itemCategoryCount==0){
            System.out.println("OOPS! It seems that you don't have any item categories in the system.");
            System.out.print("Do you want to add a new item category? (Y/N): ");
            String choice = input.nextLine();

            if(choice.equalsIgnoreCase("Y")){
                add_new_item_category();
            }else{
                System.out.println("Cannot add item without category.");
                return;
            }
        }

        if (supplierCount==0) {
            System.out.println("OOPS! It seems that you don't have any suppliers in the system.");
            System.out.print("Do you want to add a new supplier? (Y/N): ");

            String choice =input.nextLine();

            if (choice.equalsIgnoreCase("Y")){
                add_supplier();
            }else{
                System.out.println("Cannot add item without supplier");
                return;
            }
        }

        System.out.print("Enter item code: ");
        String itemCode = input.nextLine();

        System.out.println("Supplier list : ");

        if (supplierCount == 0) {
            System.out.println("No suppliers found.");
            return;
        }


        System.out.println("+--------+---------------+----------------------+");
        System.out.println("|    #   |  SUPPLIER ID  |   SUPPLIER NAME      |");
        System.out.println("+--------+---------------+----------------------+");


        for (int index = 0; index < supplierCount; index++) {
            System.out.printf("| %-6d | %-13s | %-20s |\n", index + 1, supplier[index][0], supplier[index][1]);
        }


        System.out.println("+--------+---------------+----------------------+");

        //  supplier number

        System.out.print("Enter the supplier number > ");
        int choice =input.nextInt();

        if (choice < 1 || choice > supplierCount) {
            System.out.println("Invalid supplier number. Please try again.");
            return;
        }
        String chosenSupplierID = supplier[choice - 1][0];
        System.out.println("Item Categories:");

        if (choice==0){
            System.out.println("No item categories found.");
            return;
        }

        System.out.println("+--------+----------------------+");
        System.out.println("|   #    |   CATEGORY NAME      |");
        System.out.println("+--------+----------------------+");
        for (int i = 0; i < itemCategoryCount; i++) {
            System.out.printf("| %-6d | %-20s |\n", i + 1, itemCategories[i]);
        }
        System.out.println("+--------+----------------------+");

        //   Category numbers
        System.out.print("Enter the category number > ");
        int categoryChoice = input.nextInt();
        input.nextLine();

        if (categoryChoice < 1 || categoryChoice > itemCategoryCount) {
            System.out.println("Invalid category number. Please try again.");
            return;
        }


        String chosenCategoryName = itemCategories[categoryChoice - 1];

        System.out.print("Description : ");
        String description = input.nextLine();

        System.out.print("Unit price : ");
        String unitPrice = input.nextLine();

        System.out.print("Qty on hand : ");
        String quantityOnHand = input.nextLine();

        if (itemcount < item.length) {
            item[itemcount][0] = itemCode;
            item[itemcount][1] = chosenSupplierID;
            item[itemcount][2] = chosenCategoryName;
            item[itemcount][3] = description;
            item[itemcount][4] = unitPrice;
            item[itemcount][5] = quantityOnHand;
            itemcount++;
            System.out.println("Item added successfully!");
        } else {
            System.out.println("Cannot add more items. Storage limit reached.");
        }

        System.out.print("Do you want to add another item? (Y/N): ");
        String addAnotherItem = input.nextLine();
        if (!addAnotherItem.equalsIgnoreCase("Y")) {
            return;
        }



    }

//------[3]--Get item suppplier wise--------

    public static void get_item_supplier_wise() {
        Scanner input = new Scanner(System.in);
        boolean supplierwise = true;

        while (supplierwise) {
            System.out.println();
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("|                           SEARCH ITEM SUPPLIER WISE                         |");
            System.out.println("+-----------------------------------------------------------------------------+");

            System.out.print("Enter Supplier ID: ");
            String searchSupplierID = input.nextLine();

            boolean found = false;
            System.out.println("+---------+-------------+------------+-------------+-------------+");
            System.out.println("| ITEM CODE | DESCRIPTION | UNIT PRICE | QTY ON HAND | CATEGOR   |");
            System.out.println("+---------+-------------+------------+-------------+-------------+");

            for (int i = 0; i < itemcount; i++) {
                if (item[i][1] != null && item[i][1].equalsIgnoreCase(searchSupplierID)) {
                    System.out.printf("| %-9s | %-11s | %-10s | %-11s | %-9s |\n",
                            item[i][0], item[i][3], item[i][4], item[i][5], item[i][2]);
                    found = true;
                }
            }

            System.out.println("+---------+-------------+------------+-------------+-------------+");

            if (!found) {
                System.out.println("No items found for supplier ID: " + searchSupplierID);
            } else {
                System.out.println("Search successful! Do you want to another search?(Y/N) ");
                String choice = input.nextLine();
                if (!choice.equalsIgnoreCase("Y")) {
                    supplierwise = false;
                }
            }
        }
    }




//------[4]-View Item-------------------

    public static void view_items(){

        Scanner input=new Scanner (System.in);


        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                                   VIEW ITEMS                                |");
        System.out.println("+-----------------------------------------------------------------------------+");

        if(itemCategoryCount==0){
            System.out.println("No item categories available.");
            return;
        }
        if(itemcount==0){
            System.out.println("No items available. Please add items first.");
            return;
        }

        for(int index=0;index<itemCategoryCount;index++){
            String category= itemCategories[index];

            System.out.println("\n" + category + ":");

            System.out.println("+-------+-------+-------------+----------+-------+");
            System.out.println("| SID   | CODE  | DESC        | PRICE    | QTY   |");
            System.out.println("+-------+-------+-------------+----------+-------+");

            boolean find_item_category=false;

            for(int j=0;j<itemcount;j++){

                if(item[j][2] != null && item[j][2].equalsIgnoreCase(category)){

                    System.out.printf("| %-5s | %-5s | %-11s | %-8s | %-5s |\n",
                            item[j][1], // Supplier ID
                            item[j][0], // Item Code
                            item[j][3], // Description
                            item[j][4], // Unit Price
                            item[j][5]  // Quantity on Hand
                    );

                    find_item_category=true;

                }
            }

            if (!find_item_category) {
                System.out.println("| No items found in this category.                            |");
            }
            System.out.println("+-------+-------+-------------+----------+-------+");

        }

        System.out.print("Press Enter to return to Stock Management...");
        input.nextLine();

    }

//------[5]--Rank Item Per Unit Price------

    public static void rank_item_per_unit_price(){
        Scanner input=new Scanner(System.in);

        if (itemcount == 0) {
            System.out.println("No items to rank");
            return;
        }

        ArrayList<String[]> itemsList = new ArrayList<>();
        for (int i = 0; i < itemcount; i++) {
            itemsList.add(item[i]);
        }


        itemsList.sort(new Comparator<String[]>() {

            public int compare(String[] item1, String[] item2) {
                try {
                    double price1 = Double.parseDouble(item1[4]);
                    double price2 = Double.parseDouble(item2[4]);
                    return Double.compare(price1, price2);
                } catch (NumberFormatException e) {


                    return 0;
                }
            }
        });

        System.out.println("+-------+-------+-------------+----------+-------+----------+");
        System.out.println("| SID   | CODE  | DESC        | PRICE    | QTY   | CAT      |");
        System.out.println("+-------+-------+-------------+----------+-------+----------+");

        for (String[] sortedItem : itemsList) {
            System.out.printf("| %-5s | %-5s | %-11s | %-8s | %-5s | %-8s |\n",
                    sortedItem[1], // Supplier ID
                    sortedItem[0], // Item Code
                    sortedItem[3], // Description
                    sortedItem[4], // Unit Price
                    sortedItem[5], // Quantity on Hand
                    sortedItem[2]  // Category
            );
        }
        System.out.println("+-------+-------+-------------+----------+-------+----------+");

        System.out.print("Do you want to go stock manage page?(Y/N) ");
        String choice = input.nextLine();
        if (choice.equalsIgnoreCase("Y")) {
            stock_manage();
        }

    }



//------[6] Home Page--------------------------

    public static void homepage(){
        supplier_manager();
    }


// ------------------------------------Manage Item Category methods------------------------------------------------------------

//-----[1]------Add New Item Category----------

    public static void add_new_item_category() {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("+-----------------------------------------------------------------------------+");
            System.out.println("|                         ADD ITEM CATEGORY                                   |");
            System.out.println("+-----------------------------------------------------------------------------+");

            if (itemCategoryCount >= itemCategories.length) {
                System.out.println("Cannot add more categories. Maximum limit reached.");
                break;
            }

            System.out.print("Enter category name: ");
            String newCategory = input.nextLine();

            //  duplicates
            boolean exists = false;
            for (int i = 0; i < itemCategoryCount; i++) {
                if (itemCategories[i].equalsIgnoreCase(newCategory)) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.println("Category already exists!");
            } else {
                itemCategories[itemCategoryCount] = newCategory;
                itemCategoryCount++;
                System.out.println("Category added successfully!");
            }

            System.out.print("Do you want to add another category? (Y/N): ");
            String again = input.nextLine();
            if (!again.equalsIgnoreCase("Y")) {
                break;
            }
        }
    }




//----[2]----Delete item category--------------

    public static void delete_item_category(){
        Scanner input=new Scanner(System.in);

        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                         DELETE ITEM CATEGORY                                |");
        System.out.println("+-----------------------------------------------------------------------------+");

        System.out.print("Enter item category to delete: ");
        String delete_category = input.next();


        for (int in = 0; in < itemCategoryCount; in++) {
            if (itemCategories[in].equalsIgnoreCase(delete_category)) {

                itemCategories[itemCategoryCount-1]=null;


                itemCategoryCount--;

                System.out.println("item category deleted successfully.");
                break;
            }

        }

    }

//-----[3]--Update item category-------------

    public static void update_item_category(){

        Scanner input=new Scanner(System.in);

        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                         UPDATE ITEM CATEGORY                                |");
        System.out.println("+-----------------------------------------------------------------------------+");

        while (true) {
            System.out.print("Enter item category to update: ");
            String update_category= input.nextLine();

            boolean found = false;
            for (int in = 0; in < itemCategoryCount; in++) {
                if (itemCategories[in].equalsIgnoreCase(update_category)) {
                    System.out.println("Current item category: " + itemCategories[in]);
                    System.out.print("Enter new item category: ");
                    String new_update_category = input.nextLine();
                    itemCategories[in] = new_update_category;

                    System.out.println("Item category updated successfully!");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Item category not found. Try again!");
            }

            System.out.print("Do you want to update another item category? (Y/N): ");
            String update_more_catecory = input.nextLine();
            if (!update_more_catecory.equalsIgnoreCase("Y")) {
                break;
            }
        }




    }

//----[4]--Stock Manegement------------------

    public static void stock_manegement(){
        stock_manage();
    }

}