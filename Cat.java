package LabOne;
import java.util.Scanner;

class Cat {
  int size;
  String breed;
  String name;
  
  void mrr() {
    System.out.println(name);
  }
}

class Shelter {
  int capasity;
  int count;
  Cat[] cats;
  
  public Shelter() {
    this.capasity = 0;
    this.count = 0;
    this.cats = new Cat[0];
  }
  
  public Shelter(int n) {
    this.capasity = n;
    this.count = 0;
    this.cats = new Cat[capasity];
  }
  
  void add() {
	  if(count >= capasity) {
		  System.out.println("\nПриют переполнен :(\n");
		  return;
	  }
    newCat cat = new newCat();
    cats[count] = cat.nCat();
    count++;
    
    return;

  }
  void view(){
	  if(count == 0) {
		  System.out.println("\nВ приюте нет котиков :(\n");
		  return;
	  }
	  System.out.println("\nКотики в приюте:\n");
	  for(int i = 0; i < count; i++) {
		  System.out.println((i + 1) + "." + " " + "Кличка: " + cats[i].name + ";" + " "+ "Порода: " + cats[i].breed + ";" + " " + "Вес: "+ cats[i].size + "\n");
	  }
  }
  void viewOne(Scanner scanner) {
	  if(count == 0) {
		  System.out.println("\nВ приюте нет котиков, кого удалять?\n");
	       return;
	  }
	  System.out.println("\nВыберите котика, которого хотите посмотреть: \n");
	  for(int i = 0; i < count; i++) {
		  System.out.println((i + 1) + "." + " " + cats[i].name);
	  }
	  System.out.println("\n0. Отмена действия\n");
	  
	  System.out.print("Кого выбрать: \n");
	  
	  int choice = scanner.nextInt() - 1;
	  
	  if(choice == -1) {
		  System.out.println("\nДействие отменено\n");
		  return;
	  }
	  if(choice < 0 || choice >= count) {
		  System.out.println("\nНет такого котика\n");
		  return;
	  }
	  
	  Cat selectedCat = cats[choice];
	  
	  System.out.println("\n" + "=".repeat(30));
	  System.out.println("Характеристики котика:");
	  System.out.println("Имя: " + selectedCat.name);
	  System.out.println("Попрода: " + selectedCat.breed);
	  System.out.println("Вес: " + selectedCat.size);
	  System.out.println("=".repeat(30) + "\n");
	  
	  return;
	  
  }
  void remove(Scanner scanner) {
	  if(count == 0) {
		  System.out.println("\nВ приюте нет котиков, кого удалять?\n");
	       return;
	  }
	  System.out.println("\nВыберите котика, которого хотите прогнать из приюта: \n");
	  for(int i = 0; i < count; i++) {
		  System.out.println((i + 1) + "." + " " + cats[i].name);
	  }
	  System.out.println("\n0. Отмена действия\n");
	  
	  System.out.println("Кого выгать: \n");
	  
	  int choice = scanner.nextInt() - 1;
	  
	  if(choice == -1) {
		  System.out.println("\nДействие отменено\n");
		  return;
	  }
	  if(choice < 0 || choice >= count) {
		  System.out.println("\nНет такого котика\n");
		  return;
	  }
	  
	  Cat removeCat = cats[choice];
	  String removedName = cats[choice].name;
	  String removedBreed = cats[choice].breed;
	  int removedSize = cats[choice].size;
	  
	  for (int i = choice; i < count - 1; i++) {
		    cats[i] = cats[i + 1]; 
		}
	  cats[count - 1] = null;
	  
	  count--;
	  
	  System.out.println("\nКотик удален\n");
  }
}
class newCat {
  
  Cat nCat() {
    
    Scanner scanner = new Scanner(System.in);
    
    Cat cat = new Cat();
    
    System.out.print("Кличка: ");
    cat.name = scanner.next();
    System.out.print("Вес: ");
    cat.size = scanner.nextInt();
    System.out.print("Порода: ");
    cat.breed = scanner.next();
    
    return cat;
    
  }
  
}

class CatTestDrive {
  public static void main(String [] args) {
    
    Scanner scanner = new Scanner(System.in);
    
    int n = 0;
    System.out.print("Назначьте вместимость приюта: ");
    n = scanner.nextInt();
    Shelter cats = new Shelter(n);      
    
    boolean running = true;
    
    while(running) {
    	 System.out.println("Вы в главном меню. Какой действие хотите выполнить?");
         System.out.println("1. Добавить котика");
         System.out.println("2. Удалить котика");
         System.out.println("3. Посмотреть котиков");
         System.out.println("4. Посмотреть котика");
         System.out.println("0. Выйти из программы");
         System.out.print("Выберите действие: ");
         
         int menu = scanner.nextInt();    
         
         switch(menu) {
         case 0: 
        	 System.out.print("Выход из программы...");
        	 running = false;
        	 break;
          
         case 1:
           cats.add();
           break;
         case 2:
        	 cats.remove(scanner);
        	 break;
         case 3:
           cats.view();
           break;
         case 4:
             cats.viewOne(scanner);
             break;
         }
    }
    
    
    
  }
}