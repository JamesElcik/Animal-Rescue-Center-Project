///*
// * Name: [James Elcik]
// * Class: CS1050
// * Description: Animal Rescue Center Project, Iteration 02
// */
//
//import java.io.File;
//import java.io.FileNotFoundException;
//import java.io.PrintWriter;
//import java.util.Scanner;
//
//public class AnimalRescueCenter02 {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		
//		displayProgramSummary();
//		
//		//Center 1
//		RescueCenter center1 = new RescueCenter("Good Animals", 3);
//		rescueSetUp("rescue1.txt", center1);
//		center1.displayAnimalResults();
//		
//		//Center 2
//		RescueCenter center2 = new RescueCenter("Amazing Animals", 4);
//		rescueSetUp("rescue2.txt", center2);
//		center2.displayAnimalResults();
//		
//	}
//	
//	/**
//	 * Reads from a file and assigns data to a rescue center
//	 * @param filename The name of the file
//	 * @param rescue The rescue center
//	 */
//	public static void rescueSetUp(String filename, RescueCenter rescue){
//		try {
//		File inputFile = new File(filename);
//		Scanner readFile = new Scanner(inputFile);
//		
//		while (readFile.hasNext())
//		{
//			String name = readFile.next();
//			String species = readFile.next();
//			double weight = readFile.nextDouble();
//			double food = readFile.nextDouble();
//			Animal animal = new Animal(name, species, weight, food);
//			rescue.addAnimal(animal);
//		}
//		
//	readFile.close();
//		}catch(FileNotFoundException e){
//			System.out.println("Error: Unable to read from this file.");
//		}
//		
//	}
//	
////	public void runAnalysis(RescueCenter rescue) {
////		
////	}
////	
//	/**
//	 * Displays an overview of the program to the output console
//	 */
//	public static void displayProgramSummary() {
//		System.out.println("**************************************");
//		System.out.println("Animal Rescue Center Analysis");
//		System.out.println("**************************************");
//		System.out.println("Reads animal information from a text file");
//		System.out.println("Displays each animal's weight category and weekly food");
//		System.out.println("Calculates average daily and total weekly food");
//		System.out.println("Writes rescue information and analysis to a file\n");
//	}
//	
//
//}
//
//class Animal{
//	private String name;
//	private String species;
//	private double weight;
//	private double dailyFoodAmount;
//	
//	/**
//	 * Displays an overview of the program to the output console
//	 * @param name First name of the animal
//	 * @param species The species of the animal
//	 * @param weight The weight of the animal in lb's
//	 * @param dailyFoodAmount The daily amount of food given the animal eats in cups
//	 */
//	public Animal(String name, String species, double weight, double dailyFoodAmount) {
//		this.name = name;
//		this.species = species;
//		this.weight = weight;
//		this.dailyFoodAmount = dailyFoodAmount;
//	}
//	
//	/**
//	 * Retrieves the animals name
//	 * @return The animals first name
//	 */
//	public String getName() {
//		return name;
//	}
//	
//	/**
//	 * Retrieves the animal's daily food amount
//	 * @return The amount of daily food the animal eats in cups
//	 */
//	public double getDailyFoodAmount() {
//		return dailyFoodAmount;
//	}
//	
//	
//	/**
//	 * Retrieves the animal's weight
//	 * @return The animal's weight in lb's
//	 */
//	public double getWeight() {
//		return weight;
//	}
//	
//	
//	/**
//	 * Returns the animal's species name
//	 * @return The animal's species
//	 */
//	public String getSpecies() {
//		return species;
//	}
//	
//	
//	/**
//	 * Calculates the weekly amount of food the animal needs
//	 * @return The amount of food the animal needs in a week in cups
//	 */
//	public double calculateWeeklyFood() {
//		double weeklyFoodAmount = dailyFoodAmount * 7;
//		return weeklyFoodAmount;
//	}
//	
//	
//	/**
//	 * Determines the weight category of the animal depending on its weight
//	 * @return The weight category of the animal
//	 */
//	public String determineWeightCategory() {
//		String weightCategory;
//		if (weight < 20)
//		{
//			weightCategory = "SMALL";
//
//		} else if (weight >= 20 && weight < 50)
//		{
//			weightCategory = "MEDIUM";
//		} else if (weight >= 50 && weight < 100)
//		{
//			weightCategory = "LARGE";
//		} else
//		{
//			weightCategory = "EXTRA LARGE";
//		}
//		return weightCategory;
//	}
//	
//	
//	/**
//	 * Prints an animal analysis to the console
//	 */
//	public void displayAnimalAnalysis() {
//		//System.out.println(getName() + " " + getSpecies() + " " + getWeight() + " " + getDailyFoodAmount());
//		System.out.println("Name: " + name);
//		System.out.println("Species: " + species);
//		System.out.println("Weight: " + weight);
//		System.out.println("Daily Food Amount: " + dailyFoodAmount);
//		System.out.println("weeklyFood: " + calculateWeeklyFood());
//		System.out.println("weightCategory: " + determineWeightCategory()+"\n");
//		
//	}
//}
//
//class RescueCenter{
//	private String rescueName;
//	private Animal[] animals;
//	private int animalCount;
//	
//	
//	/**
//	 * Constructs a new rescue center
//	 * @param rescueName The name of the animal rescue
//	 * @param maxAnimals The maximum number of animals for the animal rescue center
//	 */
//	public RescueCenter(String rescueName, int maxAnimals) {
//		this.rescueName = rescueName;
//		animals = new Animal[maxAnimals];
//	}
//	
//	/**
//	 * Retrieves the animal rescue's name
//	 * @return The name of the animal rescue
//	 */
//	public String getRescueName() {
//		return rescueName;
//	}
//	
//	/**
//	 * Retrieves the amount of animals currently in the rescue center
//	 * @return The number of animals in the rescue center
//	 */
//	public int getAnimalCount() {
//		return animalCount;
//	}
//	
//	/**
//	 * Adds an animal to the rescue center
//	 * @param animal The animal object being added to the rescue center
//	 */
//	public void addAnimal(Animal animal) {
//		if (animalCount < animals.length) {
//			animals[animalCount] = animal;
//			animalCount++;
//			}
//		else
//			System.out.println("This animal center is full, " + animals.length + "/" + animals.length + " spots have been filled\n");
//	}
//	
//	/**
//	 * Prints resulting data of all the animals in the rescue center
//	 */
//	public void displayAnimalResults() {
//		System.out.println("==========" + getRescueName() + "==========");
//		System.out.println("Rescue Name: " + getRescueName());
//		System.out.println("Maximum Number of Animals: " + animals.length);
//		System.out.println("Current Number of Animals: " + animalCount + "\n");
//		for (int index = 0; index < animalCount; index++) {
//			animals[index].displayAnimalAnalysis();
//			System.out.println("----------------------------------------");
//		}
//
//	}
//	
//	/**
//	 * Calculates the total weekly food for the animal center
//	 * @return The total weekly food value in cups
//	 */
//	public double calculateTotalWeeklyFood() {
//		double totalWeeklyFood = 0;
//		for (int index = 0; index < animalCount; index++) {
//			totalWeeklyFood += animals[index].calculateWeeklyFood();
//		}
//		return totalWeeklyFood;
//	}
//	
//	/**
//	 * Calculates the average daily food for the rescue center
//	 * @return The average daily food value in cups
//	 */
//	public double calculateAverageDailyFood() {
//		double averageDailyFood = 0;
//		for (int index = 0; index < animalCount; index++) {
//			averageDailyFood += (animals[index].getDailyFoodAmount()/animalCount);
//		}
//		return averageDailyFood;
//	}
//	
//	/**
//	 * Prints all animals in the center at or above the average daily food amount
//	 * @param average The average daily food of the rescue center animals
//	 */
//	public void displayAnimalsAtOrAboveAverageDailyFood(double average) {
//		int index = 0;
//		for (index = 0; index < animalCount; index++) {
//			if (animals[index].getDailyFoodAmount() >= average) {
//				System.out.println("Animals At Or Above Average Daily Food: " + animals[index].getName() + " " + animals[index].getDailyFoodAmount());
//			}
//		}
//	}
//	
//	/**
//	 * Writes animal data to a file
//	 * @param fileName The name of the file
//	 */
//	public void writeAnimalsToFile(String fileName){
//		try
//		{
//			File outputFile = new File(fileName);
//			PrintWriter writer = new PrintWriter(outputFile);
//			String absoluteFilePath = outputFile.getAbsolutePath();
//			System.out.println("File Path: " + absoluteFilePath + "\n");
//			for (int index = 0; index < animalCount; index++)
//				{
//					writer.print(animals[index].getName() + " ");
//					writer.print(animals[index].getSpecies()+ " ");
//					writer.print(animals[index].getWeight() + " ");
//					writer.println(animals[index].getDailyFoodAmount());
//				}
//
//			writer.close();
//		} catch (FileNotFoundException e)
//		{
//			System.out.println("Error: Unable to create or write to file.");
//		}
//	}
//	
//}
//
//
//
