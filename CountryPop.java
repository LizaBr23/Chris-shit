import java.util.Scanner;

class Country{
   String name;
   int population;
}

public class CountryPop{
   public static void main(String[] args){
      
      String[] c = {"Antrim", "Armagh", "Carlow", "Cavan", "Clare", "Cork", "Derry", "Donegal", "Down", "Dublin", "Fermanagh", "Galway", "Kerry", "Kildare", "Kilkenny", "Laois", "Leitrim", "Limerick", "Longford", "Louth", "Mayo", "Meath", "Monaghan", "Offaly", "Roscommon", "Sligo", "Tipperary", "Tyrone", "Waterford", "Westmeath", "Wexford", "Wicklow"};
      int[] p = {618500, 210000, 56000, 78000, 118000, 542000, 247000, 163000, 531000, 1400000, 120000, 258000, 147000, 222000, 100000, 87000, 32000, 194000, 40000, 130000, 130000, 195000, 62000, 77000, 64000, 65000, 160000, 180000, 116000, 89000, 150000, 140000};
      
      Scanner scanner = new Scanner(System.in);
      Country[] country = new Country[p.length];
      
      System.out.println("Enter population: ");
      int user = scanner.nextInt();
      
      for (int i = 0; i < p.length; i++){
         country[i] = new Country();
      
         country[i].name = c[i];
         country[i].population = p[i];
      }
      

      
      int currentDiff = Math.abs((p[0] - user));
      int currentC = p[0];
      
      for (int i = 1; i < p.length; i++){
      
         int nextDiff = Math.abs((p[i] - user));
         if (nextDiff < currentDiff){
            currentDiff = nextDiff;
            currentC = p[i];
         }
      }
      
      System.out.println("The closest difference is : "+currentDiff);
      System.out.println("The closest population is :"+currentC);
      
      String userC = "";
      
      for (int i = 0; i < p.length; i++) {
          if (p[i] == currentC) {
              userC = c[i];
              break; 
          }
      }
      
      
      
      System.out.println("The targeted country is  :" + userC);
      
   }
}