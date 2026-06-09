/*Programmer: Wan, 235, 28 Feb 2026
1. Display Bil, coffeeMenu[], totalSale[], index location. Repeat for N times
2. Determine to display message, coffeeMenu[], totalSale[], Index location repeatedly for N
    times or display message based on nameSearch
3. Determine to display coffeeMenu[], totalSale[], index location repeatedly for N times or display
    message based on salesSearch*/
import java.util.Scanner;//import scanner class
class assignmentArray_wan{//class declaration
public static void main (String [] args)//main method
{//start main

   Scanner wan = new Scanner (System.in);//create object
   
   //variable declaration
   int N;
   
   System.out.println("==========================================================");
   System.out.println("==   RECORD OF COFFEE MENU AND TOTAL SALES MARCH 2026   ==");
   System.out.println("==  GEROBOK KOPI CAFE BANTING BARU SELANGOR DARULEHSAN  ==");
   System.out.println("==========================================================");
   
   //read N
   System.out.print ("Enter number of coffee(s) to record: ");//user prompt
   N = wan.nextInt();//input statement
   
   String coffeeMenu[];//declare array
   coffeeMenu = new String [N];//create array
   double totalSale[] = new double [N];//declare and create array
   
   int d = 0;//INITIALIZATION
   while (d < N){//CONDITION
      System.out.print ("\n"+(d + 1)+ ". "+"Enter the coffee menu: ");
      coffeeMenu[d] = new Scanner (System.in).nextLine();
   
      System.out.print ("Total sales for a month: RM ");
      totalSale[d] = wan.nextDouble();
      
      d = d + 1;
      
      }//end while
      
      System.out.printf ("\n%-5s %-25s %-17s %-9s\n", "BIL", "COFFEE MENU", "TOTAL SALES", "INDEX LOCATION");
      System.out.println ("==================================================================");
      
      for (int dd = 0; dd < N; dd++){
         System.out.printf ("%-5s %-25s %-17s %-9s\n", (dd + 1), coffeeMenu[dd], "\t"+totalSale[dd], "\t\t"+dd);
         
      }//end while
      
      System.out.println ("\n++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
      System.out.println ("+++                L I N E A R  S E A R C H                    +++"); 
      System.out.println ("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");    
      
      int mokel = 0;
      boolean found = false;
      String nameSearch;
      
      System.out.print ("Search the coffee by menu: ");
      nameSearch = new Scanner (System.in).nextLine();//input statement
      
         while (mokel < N){
            if (nameSearch.equalsIgnoreCase(coffeeMenu[mokel])){
               System.out.println ("FOUND! Total sale for " + coffeeMenu[mokel] + " coffee is : " + totalSale[mokel] + " Index Location [" + mokel + "]");
               found = true;}
            //end if
            mokel = mokel + 1;}
            //end while
            if (found == false)
                  System.out.println ("THE ELEMENT YOU SEARCH IS NOT FOUND IN THE ARRAY");
                  
       int puasa = 0;
       boolean exist = false;
       double salesSearch;
       
       System.out.print ("\nSearch the total sale: RM ");
       salesSearch = new Scanner (System.in).nextDouble();//input statement
       
         while (puasa < N){
            if (salesSearch == totalSale[puasa]){
               System.out.println ("FOUND! " + coffeeMenu[puasa] + " was sold RM " + totalSale[puasa] + " on March 2026." + " Index Location [" + puasa + "]");
               exist = true;}
            //end if
            puasa = puasa + 1;}
            //end while
            if (exist == false)
               System.out.println ("THE ELEMENT YOU SEARCH IS NOT FOUND IN THE ARRAY");
                  
       System.out.print ("\n::::::::  E N D  O F  P R O G R A M  ::::::::");
            
   }//stop main
}//end main
