import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: James Elcik
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 */
public class Project02AnimalRescue
{
	public static void main(String[] args)
	{
		displayProgramSummary();

		// ===== TEST 1 =====
		String fileName = "rescue1.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		displayProgramSummary();

		// ===== TEST 2 =====
		fileName = "rescue2.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 3);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		System.out.println("\nEnd of program");
	}

	// ================= SETUP =================
	/**
	 * Reads from a file and, constructs animals from it, and adds them to a new rescue center
	 * @param fileName The name of the file
	 * @param rescue The rescue center object
	 * @throws FileNotFoundException
	 */
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);

		while (fileScanner.hasNext())
		{
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();

			Animal animal = new Animal(name, species, weight, dailyFoodAmount);
			rescue.addAnimal(animal);
		}

		fileScanner.close();
	}

	// ================= ANALYSIS =================
	/**
	 * Prints an animal rescue center analysis consisting of calculated and determined information regarding all animals in the center
	 * @param rescue The rescue center object
	 * @throws FileNotFoundException
	 */
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();

		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

		double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");
		
		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}

	// ================= DISPLAY =================
	/**
	 * Prints to the console a summary of what's to be expected from the program
	 */
	public static void displayProgramSummary()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
	}
}

//================= ANIMAL CLASS =================
/**
 * This class represents an animal that holds and stores its own details, calculates its weekly food needs, and determines its own weight category
 */
class Animal{
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	
	/**
	 * Constructs an animal object with its details
	 * @param name First name of the animal
	 * @param species The species of the animal
	 * @param weight The weight of the animal in lb's
	 * @param dailyFoodAmount The daily amount of food given the animal eats in cups
	 */
	public Animal(String name, String species, double weight, double dailyFoodAmount) {
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}
	
	/**
	 * Retrieves the animals name
	 * @return The animals first name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Retrieves the animal's daily food amount
	 * @return The amount of daily food the animal eats in cups
	 */
	public double getDailyFoodAmount() {
		return dailyFoodAmount;
	}
	
	/**
	 * Retrieves the animal's weight
	 * @return The animal's weight in lb's
	 */
	public double getWeight() {
		return weight;
	}
	
	/**
	 * Returns the animal's species name
	 * @return The animal's species
	 */
	public String getSpecies() {
		return species;
	}
	
	/**
	 * Calculates the weekly amount of food the animal needs
	 * @return The amount of food the animal needs in a week in cups
	 */
	public double calculateWeeklyFood() {
		double weeklyFoodAmount = dailyFoodAmount * 7;
		return weeklyFoodAmount;
	}
	
	/**
	 * Determines the weight category of the animal depending on its weight
	 * @return The weight category of the animal
	 */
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
	
	/**
	 * Prints an animal analysis to the console
	 */
	public void displayAnimalAnalysis() {
		System.out.println("Name: " + name);
		System.out.println("Species: " + species);
		System.out.printf("Weight: %.2f lbs%n", weight);
		System.out.println("Weight Category: " + determineWeightCategory());
		System.out.printf("Daily Food Amount: %.2f cups%n", dailyFoodAmount);
		System.out.printf("Weekly Food: %.2f cups%n", calculateWeeklyFood(), "\n");
		
	}
}

//================= RESCUE CENTER CLASS =================
/**
 * This class represents a rescue center that holds its own name, amount of animals being stored, and which animals are currently occupying space within it.
 * It has the capacity to add animals to it, calculate the total animal food needs and average daily food needed.
 */
class RescueCenter{
	private String rescueName;
	private Animal[] animals;
	private int animalCount;
	
	/**
	 * Constructs a new rescue center
	 * @param rescueName The name of the animal rescue
	 * @param maxAnimals The maximum number of animals for the animal rescue center
	 */
	public RescueCenter(String rescueName, int maxAnimals) {
		this.rescueName = rescueName;
		animals = new Animal[maxAnimals];
	}
	
	/**
	 * Retrieves the animal rescue's name
	 * @return The name of the animal rescue
	 */
	public String getRescueName() {
		return rescueName;
	}
	
	/**
	 * Retrieves the amount of animals currently in the rescue center
	 * @return The number of animals in the rescue center
	 */
	public int getAnimalCount() {
		return animalCount;
	}
	
	/**
	 * Adds an animal to the rescue center
	 * @param animal The animal object being added to the rescue center
	 */
	public void addAnimal(Animal animal) {
		if (animalCount < animals.length) {
			animals[animalCount] = animal;
			animalCount++;
			}
		else
			System.out.println("This animal center is full, " + animals.length + "/" + animals.length + " spots have been filled, can't add " + animal.getName());
	}
	
	/**
	 * Prints resulting data of all the animals in the rescue center
	 */
	public void displayAnimalResults() {
		System.out.println("==========" + getRescueName() + "==========");
		System.out.println("Rescue Name: " + getRescueName());
		System.out.println("Maximum Number of Animals: " + animals.length);
		System.out.println("Current Number of Animals: " + animalCount + "\n");
		for (int index = 0; index < animalCount; index++) {
			animals[index].displayAnimalAnalysis();
			System.out.println("----------------------------------------");
		}

	}
	
	/**
	 * Calculates the total weekly food for the animal center
	 * @return The total weekly food value in cups
	 */
	public double calculateTotalWeeklyFood() {
		double totalWeeklyFood = 0;
		for (int index = 0; index < animalCount; index++) {
			totalWeeklyFood += animals[index].calculateWeeklyFood();
		}
		return totalWeeklyFood;
	}
	
	/**
	 * Calculates the average daily food for the rescue center
	 * @return The average daily food value in cups
	 */
	public double calculateAverageDailyFood() {
		double averageDailyFood = 0;
		for (int index = 0; index < animalCount; index++) {
			averageDailyFood += (animals[index].getDailyFoodAmount()/animalCount);
		}
		return averageDailyFood;
	}
	
	/**
	 * Prints all animals in the center at or above the average daily food amount
	 * @param average The average daily food of the rescue center animals
	 */
	public void displayAnimalsAtOrAboveAverageDailyFood(double average) {
		int index = 0;
		System.out.println("Animals At Or Above Average Daily Food: ");
		for (index = 0; index < animalCount; index++) {
			if (animals[index].getDailyFoodAmount() >= average) {
				System.out.print(animals[index].getName() + ": ");
				System.out.printf("%.2f cups%n",animals[index].getDailyFoodAmount());
			}
		}
	}
	
	/**
	 * Writes animal data to a file
	 * @param fileName The name of the file
	 * @throws FileNotFoundException
	 */
	public void writeAnimalsToFile(String fileName) throws FileNotFoundException
		{
			File outputFile = new File(fileName);
			PrintWriter writer = new PrintWriter(outputFile);
			String absoluteFilePath = outputFile.getAbsolutePath();
			System.out.println("Results Written to file: " + absoluteFilePath + "\n");
			writer.println("==========" + getRescueName() + " Summary ==========");
			writer.println("Rescue Name: " + getRescueName());
			writer.println("Maximum Number of Animals: " + animals.length);
			writer.println("Current Number of Animals: " + animalCount + "\n");
			for (int index = 0; index < animalCount; index++)
				{
					writer.println("Name: " + animals[index].getName());
					writer.println("Species: " + animals[index].getSpecies());
					writer.printf("Weight: %.2f lbs%n", animals[index].getWeight());
					writer.println("Weight Category: " + animals[index].determineWeightCategory());
					writer.printf("Daily food amount: %.2f cups%n", animals[index].getDailyFoodAmount());
					writer.printf("Weekly food amount: %.2f cups%n", animals[index].calculateWeeklyFood());
					writer.println("----------------------------------------");
				}
			writer.println("\n==========" + getRescueName() + " Food Analysis ==========");
			writer.println("Total number of animals: " + animalCount);
			writer.printf("Total weekly food required: %.2f cups%n", calculateTotalWeeklyFood());
			writer.printf("Average daily food amount: %.2f cups%n", calculateAverageDailyFood());
			writer.println("Animals at or above the average daily food amount: ");
			int index = 0;
			for (index = 0; index < animalCount; index++) {
				if (animals[index].getDailyFoodAmount() >= calculateAverageDailyFood()) {
					writer.print(animals[index].getName() + ": ");
					writer.printf("%.2f cups%n",animals[index].getDailyFoodAmount());
				}
			}
			writer.println("========================================");
			writer.close();
		} 
	
	
}
