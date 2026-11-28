
public class AnimalRescueCenter02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	}
	public void rescueSetUp(String filename, RescueCenter rescue){
			
	}
	
	public void runAnalysis(RescueCenter rescue) {
		
	}
	
	public static void displayProgramSummary() {
		
	}
	
	

}

class Animal{
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	
	public Animal(String name, String species, double weight, double dailyFoodAmount) {
		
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
	
	public double calculateWeeklyFood() {
		
	}
	
	public String determineWeightCategory() {
		
	}
	
	public void displayAnimalAnalysis() {
		
	}
	
	
	
}

class RescueCenter{
	private String rescueName;
	private Animal[] animals;
	private int animalCount;
	
	public RescueCenter(String rescueName, int maxAnimals) {
		
	}
	
	public String getRescueName() {
		return rescueName;
	}
	
	public int getAnimalCount() {
		return animalCount;
	}
	
	public void addAnimal(Animal animal) {
		
	}
	
	public void displayAnimalResults() {
		
	}
	
	public double calculateTotalWeeklyFood() {
		
	}
	
	public double calculateTotalAverageDailyFood() {
		
	}
	
	public void displayAnimalsAtOrAboveAverageDailyFood(double average) {
		
	}
	
	public void writeAnimalsToFile(String fileName){
		
	}
	
}



