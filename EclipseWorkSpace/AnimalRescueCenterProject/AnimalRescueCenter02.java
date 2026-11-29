/*
 * Name: [James Elcik]
 * Class: CS1050
 * Description: Animal Rescue Center Project, Iteration 02
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class AnimalRescueCenter02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		displayProgramSummary();
		
		Animal animal1 = new Animal("Jamie", "Dog", 50, 4);
		Animal animal2 = new Animal("Carl", "Cat", 15, 2);
		
		animal1.displayAnimalAnalysis();
		animal2.displayAnimalAnalysis();
		
		RescueCenter center1 = new RescueCenter("Good Animals", 2);
		
		center1.addAnimal(animal1);
		center1.addAnimal(animal2);
		center1.addAnimal(animal2);
		System.out.println("Rescue Name: "+center1.getRescueName() + "Animal Count: " + center1.getAnimalCount());
		System.out.println("Total Weekly Food: " +center1.calculateTotalWeeklyFood());
		
		center1.displayAnimalResults();
		
		System.out.println("Average Daily Food: " + center1.calculateAverageDailyFood());
		
		center1.displayAnimalsAtOrAboveAverageDailyFood(center1.calculateAverageDailyFood());
		
		center1.writeAnimalsToFile("animaltestfile.txt");
		
		RescueCenter center2 = new RescueCenter("Amazing Animals", 3);
		
		rescueSetUp("rescuetest.txt", center2);
		
		center2.displayAnimalResults();
		
	}
	public static void rescueSetUp(String filename, RescueCenter rescue){
		try {
		File inputFile = new File(filename);
		Scanner readFile = new Scanner(inputFile);
		
		while (readFile.hasNext())
		{
			String name = readFile.next();
			String species = readFile.next();
			double weight = readFile.nextDouble();
			double food = readFile.nextDouble();
			Animal animal = new Animal(name, species, weight, food);
			rescue.addAnimal(animal);
		}
		
	readFile.close();
		}catch(FileNotFoundException e){
			System.out.println("Error: Unable to read from this file.");
		}
		
		
	}
	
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
		System.out.println("Writes rescue information and analysis to a file\n");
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
	
	public double calculateWeeklyFood() {
		double weeklyFoodAmount = dailyFoodAmount * 7;
		return weeklyFoodAmount;
	}
	
	public String determineWeightCategory() {
		String weightCategory;
		if (weight < 20)
		{
			weightCategory = "SMALL";

		} else if (weight >= 20 && weight < 50)
		{
			weightCategory = "MEDIUM";
		} else if (weight >= 50 && weight < 100)
		{
			weightCategory = "LARGE";
		} else
		{
			weightCategory = "EXTRA LARGE";
		}
		return weightCategory;
	}
	
	public void displayAnimalAnalysis() {
		System.out.println(getName() + " " + getSpecies() + " " + getWeight() + " " + getDailyFoodAmount());
		System.out.println("weeklyFood: " + calculateWeeklyFood());
		System.out.println("weightCategory: " + determineWeightCategory()+"\n");
		
	}
}

class RescueCenter{
	private String rescueName;
	private Animal[] animals;
	private int animalCount;
	
	public RescueCenter(String rescueName, int maxAnimals) {
		this.rescueName = rescueName;
		animals = new Animal[maxAnimals];
	}
	
	public String getRescueName() {
		return rescueName;
	}
	
	public int getAnimalCount() {
		return animalCount;
	}
	
	public void addAnimal(Animal animal) {
		if (animalCount < animals.length) {
			animals[animalCount] = animal;
			animalCount++;
			}
		else
			System.out.print("This animal center is full");
	}
	
	public void displayAnimalResults() {
		for (int index = 0; index < animalCount; index++) {
			animals[index].displayAnimalAnalysis();
		}
	}
	
	public double calculateTotalWeeklyFood() {
		double totalWeeklyFood = 0;
		for (int index = 0; index < animalCount; index++) {
			totalWeeklyFood += animals[index].calculateWeeklyFood();
		}
		return totalWeeklyFood;
	}
	
	public double calculateAverageDailyFood() {
		double averageDailyFood = 0;
		for (int index = 0; index < animalCount; index++) {
			averageDailyFood += (animals[index].getDailyFoodAmount()/animalCount);
		}
		return averageDailyFood;
	}
	
	public void displayAnimalsAtOrAboveAverageDailyFood(double average) {
		int index = 0;
		for (index = 0; index < animalCount; index++) {
			if (animals[index].getDailyFoodAmount() >= average) {
				System.out.println("Animals At Or Above Average Daily Food: " + animals[index].getName() + " " + animals[index].getDailyFoodAmount());
			}
		}
	}
	
	public void writeAnimalsToFile(String fileName){
		try
		{
			File outputFile = new File(fileName);
			PrintWriter writer = new PrintWriter(outputFile);
			String absoluteFilePath = outputFile.getAbsolutePath();
			System.out.println(absoluteFilePath);
			for (int index = 0; index < animalCount; index++)
				{
					writer.print(animals[index].getName() + " ");
					writer.print(animals[index].getWeight() + " ");
					writer.println(animals[index].getDailyFoodAmount());
				}

			writer.close();
		} catch (FileNotFoundException e)
		{
			System.out.println("Error: Unable to create or write to file.");
		}
	}
	
}



