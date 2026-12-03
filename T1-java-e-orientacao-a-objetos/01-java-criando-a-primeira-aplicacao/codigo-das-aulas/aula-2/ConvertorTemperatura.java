public class ConvertorTemperatura { 
   public static void main(String[] args) { 
      double celsius = 37.0; 
      double fahrenheit = (celsius * 1.8) + 32; 
      System.out.printf("%.1f graus Celsius é igual a %.2f graus Fahrenheit.%n", celsius, fahrenheit);
   }
}