/*
 * Name: [James Elcik]
 * Class: CS1050
 * Description: Animal Rescue Center Project, Iteration 02
 */
public class AnimalRescueCenter02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		displayProgramSummary();
		
		Animal animal1 = new Animal("Jamie", "Dog", 50, 4);
		
		animal1.displayAnimalAnalysis();
		
		
	}
//	public void rescueSetUp(String filename, RescueCenter rescue){
//			
//	}
//	
//	public void runAnalysis(RescueCenter rescue) {
//		
//	}
//	
	/**
	 * Displays an overview of the program to the output console
	 */
	public static void displayProgramSummary() {
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
	}
	

}

class Animal{
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	
	public Animal(String name, String species, double weight, double dailyFoodAmount) {
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}
	
	public String getName() {
		return name;
	}
	
	public double getDailyFoodAmount() {
		return dailyFoodAmount;
	}
	
	public double getWeight() {
		return weight;
	}
	
	public String getSpecies() {
		return species;
	}
//	
//	public double calculateWeeklyFood() {
//		
//	}
//	
//	public String determineWeightCategory() {
//		
//	}
//	
	public void displayAnimalAnalysis() {
		System.out.print(getName() + " " + getSpecies() + " " + getWeight() + " " + getDailyFoodAmount());
		// 
	}
//	
//	
//	
//}
//
//class RescueCenter{
//	private String rescueName;
//	private Animal[] animals;
//	private int animalCount;
//	
//	public RescueCenter(String rescueName, int maxAnimals) {
//		
//	}
//	
//	public String getRescueName() {
//		return rescueName;
//	}
//	
//	public int getAnimalCount() {
//		return animalCount;
//	}
//	
//	public void addAnimal(Animal animal) {
//		
//	}
//	
//	public void displayAnimalResults() {
//		
//	}
//	
//	public double calculateTotalWeeklyFood() {
//		
//	}
//	
//	public double calculateTotalAverageDailyFood() {
//		
//	}
//	
//	public void displayAnimalsAtOrAboveAverageDailyFood(double average) {
//		
//	}
//	
//	public void writeAnimalsToFile(String fileName){
//		
//	}
	
}



