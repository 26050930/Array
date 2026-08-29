/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author 26050930 Segogela Selome Necia
 */
import java.util.Scanner;
import java.util.InputMismatchException;

 public class Product {
     
      static Scanner input = new Scanner(System.in);
     static ReportData[] storeItems = new ReportData[10];
     
     public static void InitialMenuPrompt(){
         System.out.println("");
         System.out.println("Enter (1) to launch menu or any other key to exit ");
         String number = input.nextLine();
         System.out.println("");
         if ("1".equals(number.trim())){
             ShowMenu();
         }
         else {
             ExitApplication();
         }
     }
     public static void ShowMenu(){
         System.out.println("Please select one of the following menu items:");
         System.out.println("(1) Capture a new product.");
         System.out.println("(2) Search for a product.");
         System.out.println("(3) Update a product.");
         System.out.println("(4) Delete a product.");
         System.out.println("(5) Print report.");
         System.out.println("(6) Exit Application");
         int option = 0;
         System.out.println("choice >> ");
         while(true){
             try{
                 option=input.nextInt();
                 input.nextLine();
                 if(!(option>0 && option<7)){
                     System.out.print("choose a number  between 1 and 6");
                     continue;
                 }
             }
             catch(InputMismatchException e ){
                 System.out.println("Enter a number between 1 and 6 ");
                 input.nextLine();
                 continue;
             }
             System.out.println("");
             switch(option){
                 case 1 -> CaptureProduct();
                 case 2 -> SearchProduct();
                 case 3 -> UpdateProduct();
                 case 4 -> DeleteProduct();
                 case 5 -> PrintProductReport();
                 case 6 -> ExitApplication();
             }
             }
         }
     public static void CaptureProduct(){
         if(ReportData.index >= storeItems.length){
             System.out.println("You have exceeded the product limit");
             InitialMenuPrompt();
         }
         else {
             System.out.println("CAPTURE A NEW PRODUCT");
             System.out.println("***********************");
             System.out.println("Enter the product code:");
             String prodCode = input.nextLine();
             for (int i = 0;i<ReportData.index;i++){
                 if(storeItems[i]!=null && storeItems[i].getProductCode().equalsIgnoreCase(prodCode)){
              System.out.println("Product "+storeItems[i].getProductName()+" is already captured in the system");
                    InitialMenuPrompt();
                    return;
                }
            }
            
            System.out.print("Enter the product name:");
            String prodName = input.nextLine();
            
            System.out.println("");
            System.out.println("Select the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("Product category >> ");
            int category;
            while(true){
                try{
                    category = input.nextInt();
                    input.nextLine();
                    if(category < 1 || category > 5){
                        System.out.println("Category has to be between 1 and 5");
                        continue;
                    }
                    break;
                }
                catch(InputMismatchException e){
                    System.out.println("Input has to be a valid number between  1 and 5");
                    input.nextLine();
                }
            }
            System.out.println("");
            System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years. ");
            String warranty = input.nextLine();
            double warrantyMonths;
            if("1".equals(warranty.trim())){
                warrantyMonths = 6.0;
            }
            else{
                warrantyMonths = 24.0;
            }
            System.out.println("");
            System.out.print("Enter the price for " + prodName + " >> ");
            double price;
            while(true){
                try{
                    price = input.nextDouble();
                    input.nextLine();
                    break;
                }
                catch(InputMismatchException e){
                    System.out.println("Price is supposed to be a valid numeric calculation format.");
                    input.nextLine();
                    System.out.print("Enter price >> ");
                }
            }
            
            int stock;
            while(true){
                try{
                    System.out.print("Enter Stock level for " + prodName + " >> ");
                    stock = input.nextInt();
                    input.nextLine();
                    if(stock < 0){
                        System.out.println("Stock cannot be negative");
                        continue;
                    }
                    break;
                }
                catch(InputMismatchException e){
                    System.out.println("Input has to be a valid number.");
                    input.nextLine();
                }
            }
            
            System.out.print("Enter the supplier for " + prodName + " >> ");
            String supplier = input.nextLine();
            
            ReportData i1 = new ReportData(prodCode.trim(), prodName.trim(), warrantyMonths, category, price, stock, supplier);
            SaveProduct(i1);
        }
    }
   
    public static void SaveProduct(ReportData i1){
     
        storeItems[ReportData.index] = i1;  
        ReportData.index++; 
        System.out.println("Product details has been saved successfully!!!");
        InitialMenuPrompt();
    }

    public static void SearchProduct(){
        System.out.print("Please enter the product code to search: ");
        String prodCode = input.nextLine();
        
        for(int i = 0; i < ReportData.index; i++){
            if(storeItems[i] != null && storeItems[i].getProductCode().equals(prodCode)){
                System.out.println("*************************************************");
                System.out.println("PRODUCT SEARCH RESULTS");
                System.out.println("*************************************************");
                System.out.println("PRODUCT CODE: " + storeItems[i].getProductCode());
                System.out.println("PRODUCT NAME: " + storeItems[i].getProductName());
                System.out.println("PRODUCT WARRANTY: " + (storeItems[i].getWarranty() / 12) + " years");
                System.out.println("PRODUCT CATEGORY: " + CategName(storeItems[i].getCategory()));
                System.out.println("PRODUCT PRICE: " + storeItems[i].getPrice());
                System.out.println("PRODUCT STOCK LEVELS: " + storeItems[i].getstockLevels());
                System.out.println("PRODUCT SUPPLIER: " + storeItems[i].getSupplier());
                InitialMenuPrompt();
                return;
            }   
        }
        System.out.println("The product cannot be found. Invalid Product");
        InitialMenuPrompt();
    }
    
    public static void DeleteProduct(){
        System.out.print("Please enter the product code to delete: ");
        String prodCode = input.nextLine();
        boolean found = false;
        
        for(int i = 0; i < ReportData.index; i++){//loop condition is used to prevent  going out of bounds
            if(storeItems[i] != null && storeItems[i].getProductCode().equals(prodCode)){
                found = true;
                System.out.println("Are you sure that you want to delete? (y) for yes, any other key to cancel");
                String confirm = input.nextLine();
                if("y".equalsIgnoreCase(confirm.trim())){
                    
                    //loop for moving the  other parts of the code to left 
                    for (int j = i; j < ReportData.index - 1; j++) {
                        storeItems[j] = storeItems[j + 1];//replaces item on the recent index with item from next index
                    }
                    //deleting the last index duplicate so it can be reused for another product
                    storeItems[ReportData.index - 1] = null;
                    
                    ReportData.index--; // Static variable for tracking number of objects in ReportData class is reduced by 1
                    System.out.println("Deletion was successful");
                    break;
                }
                else{//this block will be executed if any other key is entered
                    System.out.println("Cancellation successful");
                }
            } 
        } 
        if(!found){//will only be true  if variable found is still false
            System.out.println("The product was not found in the system");
        }
        InitialMenuPrompt();
    }
    
    
    
    public static void UpdateProduct(){
    System.out.print("Please enter the product code to update: ");
    String prodCod = input.nextLine().trim();
    boolean code = false;
    
    for(int i = 0; i < ReportData.index; i++){
        if(storeItems[i] != null && storeItems[i].getProductCode().equals(prodCod)){
            code = true;
            
            // --- WARRANTY UPDATE PORTION ---
            System.out.print("Update the warranty? (y) Yes, (n) No ");
            while(true){
                String warrInput = input.nextLine().trim().toLowerCase();
                if(warrInput.isEmpty()){
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                char warr = warrInput.charAt(0);
                
                if(warr == 'y'){
                    System.out.print("Indicate the new product warranty. Enter (1) for 6 months or any other key for 2 years. ");
                    String warranty = input.nextLine();
                    if("1".equals(warranty.trim())){
                        storeItems[i].setWarranty(6);
                    }
                    else{
                        storeItems[i].setWarranty(24);
                    }
                    break;
                }
                else if(warr == 'n'){
                    System.out.println("It won't be changed ");
                    break;
                }
                else{
                    System.out.print("Invalid character entered! Try again (y/n): ");
                }
            }
            
            // -------------------- PRICE UPDATE  PORTION  ------------------------------
            System.out.print("Update the price? (y) Yes, (n) No ");
            while(true){
                String costInput = input.nextLine().trim().toLowerCase();
                if(costInput.isEmpty()){
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                char cost = costInput.charAt(0);
                
                if(cost == 'y'){
                    while(true){
                         try{
                            System.out.print("Enter the new price for >> " + storeItems[i].getProductName() + " ");
                            double p = input.nextDouble();
                            input.nextLine(); // Clear scanner buffer
                            storeItems[i].setPrice(p);
                            break;
                        }
                        catch(InputMismatchException e){
                            System.out.println("Price has to be a number.");
                            input.nextLine(); // Clear invalid input
                        }
                    } 
                    break;
                }
                else if(cost == 'n'){
                    System.out.println("Okay, Moving on");
                    break;
                }
                else{
                    System.out.print("Invalid character entered! Try again (y/n): ");
                }
            }
            
            // --------------- STOCK LEVEL UPDATE PORTION ----------------
            System.out.print("Update the stock level? (y) Yes, (n) No ");
            while(true){
                String choiceInput = input.nextLine().trim().toLowerCase();
                
                if (choiceInput.isEmpty()) {
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                
                char stok = choiceInput.charAt(0);
                
                if(stok == 'y'){
                    while(true){
                        System.out.print("Enter the new stock level for " + storeItems[i].getProductName() + " >> ");
                        try{
                            int st = input.nextInt();
                            input.nextLine(); 
                            
                            if(st >= 0){
                                storeItems[i].setStockLevels(st);
                                break; 
                            }
                            else{
                                System.out.println("Stock cannot be negative.");
                            }
                        }
                        catch(InputMismatchException e){
                            System.out.println("You should enter only valid integers.");
                            input.nextLine(); 
                        }
                    }
                    break; 
                }
                else if(stok == 'n'){
                    System.out.println("Stock level left unchanged.");
                    break; 
                }
                else{
                    System.out.print("Invalid character entered! Enter (y) for Yes or (n) for No: ");
                } 
            }
            
            
            System.out.println("Product details updated successfully.");
            InitialMenuPrompt();
            return; 
        }
    } 
    
    
    if(!code){
        System.out.println("Product not found");
        InitialMenuPrompt();//launches
    }
}
    public static void PrintProductReport(){
        System.out.println("PRODUCT REPORT");
        System.out.println("=====================================================================================");
        
        if(ReportData.index == 0){
            System.out.println("No products available.");
            System.out.println("");
            InitialMenuPrompt();
            return;
        }
        double total = 0;
        for(int i = 0; i < ReportData.index; i++){
            total += storeItems[i].getPrice() * storeItems[i].getstockLevels();
            System.out.println("PRODUCT " + (i + 1));
            System.out.println("-------------------------------------------------------------------------------------");
            System.out.println("PRODUCT CODE >> " + storeItems[i].getProductCode());
            System.out.println("PRODUCT NAME >> " + storeItems[i].getProductName());
            System.out.println("PRODUCT WARRANTY >> " + (storeItems[i].getWarranty() / 12) + " years");
            System.out.println("PRODUCT CATEGORY >> " + CategName(storeItems[i].getCategory()));
            System.out.println("PRODUCT PRICE >> " + storeItems[i].getPrice());
            System.out.println("PRODUCT STOCK LEVELS >> " + storeItems[i].getstockLevels());
            System.out.println("PRODUCT SUPPLIER >> " + storeItems[i].getSupplier());
            System.out.println("-------------------------------------------------------------------------------------");  
        }
        System.out.println("==================================================================================");
        System.out.println("TOTAL PRODUCT COUNT: " + ReportData.index);
        System.out.println("TOTAL PRODUCT VALUE: R " + total);
        System.out.println("AVERAGE PRODUCT VALUE: R " + (total / ReportData.index));
        System.out.println("==================================================================================");
        InitialMenuPrompt();
    }
    public static String CategName(int category){
        switch (category) {
            case 1:
                return "Desktop Computer";
            case 2:
                return "Laptop";
            case 3:
                return "Tablet";
            case 4:
                return "Printer";
            case 5:
                return "Gaming Console";
            default:
                break;
        }
        return "";
    }
    public static void ExitApplication(){
        System.exit(0);
    }
}
    


                     
                 
             
             
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
         
     
    

