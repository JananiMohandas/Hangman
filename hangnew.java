

/* Created on 5th,August,2024
      It generates random words from a list for the user to guess, for each wrong guess the hangman is updated.
*/


import java.util.*;


class hangman{
  
   public static void main(String args[]){
   Scanner in = new Scanner(System.in);


      String words[] = {"Adventure", "Elephant", "Galaxy", "Horizon", "Jigsaw", "Ketchup", "Library", "Mountain", "Notebook", "Ocean", "Puzzle", "Quarantine", "Rainbow", "Satellite", "Telescope", "Umbrella", "Volcano", "Whisper", "Xylophone", "Yacht", "Zeppelin", "Acrobat", "Blueprint", "Chocolate", "Dragonfly", "Echo", "Fireworks", "Giraffe", "Harmony", "Icicle", "Jukebox", "Kangaroo", "Lighthouse", "Magnet", "Nightfall", "Octopus", "Paradox", "Quasar", "Rocket", "Sunset", "Thunder", "Unicorn", "Vortex", "Wavelength", "Yardstick", "Zephyr", "Algorithm", "Carousel"};
      String w = words[(int)(Math.random()*words.length)].toLowerCase();
      //String w = "missbufallo";
      char original[] = w.toCharArray();
      String word = "";
     
      for(int j=0; j<w.length(); j++){
           word += "_";
      }
     
      char answer[] = word.toCharArray();


     System.out.println("guess the word below :"); 


          for(int i = 0; i<w.length(); i++)
          System.out.print(answer[i] + " ");
       
      System.out.println();   
   


      boolean f = true;
      char g = 0; // to store the guess from user
      int i=0;
      String guesses = ""; //to store all the guesses till then
      int count = 0;


      while(f==true){


       System.out.println("Enter your guess");
       g = in.next().charAt(0);
       //guesses = guesses + g;
       String str = Character.toString(g);
       if(guesses.contains(str)){
           System.out.println("already enterd this letter");
       }
       else{
       guesses = guesses + g;


       if(w.contains(str)){
       for(i=0; i<original.length; i++){
          
             if(g == original[i]){
               answer[i] = g;
           }
       }
   }   
      
       else{
               System.out.println("try another letter :/ ");
               count++;
               // call print(count)
               print(count);
           }
       }


       if(String.valueOf(answer).contains("_") == false){
           System.out.println("Congradulations, you have found the word : " + w );
           f = false;
       }


       if(count==10){
           System.out.println("Oops, there goes your last chance.The word was " + w);
           //call print(count)
           print(count);
           f = false;
       }


       for(i=0; i<w.length(); i++)
          System.out.print(answer[i] + " ");
      
       System.out.println();


       System.out.print("Your Guesses : ");
       for(i=0; i<guesses.length();i++){
          System.out.print(guesses.charAt(i) + " ");  
       }
       System.out.println();


      }






   }


   public static void print(int count){
       switch(count){


           case 1 :
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println("           ");
               System.out.println(" _________ ");
               break;


            case 2 :
              System.out.println("           ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|_________ ");
              break;
           
            case 3 :
              System.out.println("______     ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|          ");
              System.out.println("|_________ ");
              break;


           case 4 :
             System.out.println("______     ");
             System.out.println("|    |     ");
             System.out.println("|    |      ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|_________ ");
             break;


             case 5 :
             System.out.println("______     ");
             System.out.println("|    |     ");
             System.out.println("|   _|_    ");
             System.out.println("|  /   \\  ");
             System.out.println("|  \\___/  ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|_________ ");
             break;


             case 6 :
             System.out.println("______     ");
             System.out.println("|    |     ");
             System.out.println("|   _|_    ");
             System.out.println("|  /   \\  ");
             System.out.println("|  \\___/  ");
             System.out.println("|    |     ");
             System.out.println("|    |     ");
             System.out.println("|    |     ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|_________ ");
             break;


             case 7 :
             System.out.println("______     ");
             System.out.println("|    |     ");
             System.out.println("|   _|_    ");
             System.out.println("|  /   \\  ");
             System.out.println("|  \\___/  ");
             System.out.println("|   /|     ");
             System.out.println("|  / |     ");
             System.out.println("|    |     ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|_________ ");
             break;


             case 8 :
             System.out.println("______     ");
             System.out.println("|    |     ");
             System.out.println("|   _|_    ");
             System.out.println("|  /   \\  ");
             System.out.println("|  \\___/  ");
             System.out.println("|   /|\\   ");
             System.out.println("|  / | \\  ");
             System.out.println("|    |     ");
             System.out.println("|           ");
             System.out.println("|          ");
             System.out.println("|          ");
             System.out.println("|_________ ");
             break;


             case 9 :
             System.out.println("______     ");
             System.out.println("|    |     ");
             System.out.println("|   _|_    ");
             System.out.println("|  /   \\  ");
             System.out.println("|  \\___/  ");
             System.out.println("|   /|\\   ");
             System.out.println("|  / | \\  ");
             System.out.println("|    |     ");
             System.out.println("|   /      ");
             System.out.println("|  /       ");
             System.out.println("|          ");
             System.out.println("|_________ ");
             break;


             case 10 :
             System.out.println("______     ");
             System.out.println("|    |     ");
             System.out.println("|   _|_    ");
             System.out.println("|  /   \\  ");
             System.out.println("|  \\___/  ");
             System.out.println("|   /|\\   ");
             System.out.println("|  / | \\  ");
             System.out.println("|    |     ");
             System.out.println("|   / \\   ");
             System.out.println("|  /   \\  ");
             System.out.println("|          ");
             System.out.println("|_________ ");
             break;
           
       }
   }
}

