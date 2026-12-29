/*
 * Program Name: ARGB Image Editor
 * Programmer: Advik Sristy
 * Date: December 29, 2026
 * Description: main method that handles user input and allows the user to choose between the different filters and operations
 * Honor Pledge: AI was not used to write this code. I wrote this code myself, learning from AI permitted for educational purposes like Java Gem
 */
import java.util.Scanner;

public static void main(String[] args) {
    Scanner sc =  new Scanner(System.in);
    System.out.println("_______________________________________________________________\n\nImage Filter and ASCII converter.\n_______________________________________________________________\n\n\n\n\nPlease enter your file path so I can access your PNG or JPG file.\n\n\nFile Path:    ");
    String filePath = sc.nextLine();
    ImageEditor editImage = new ImageEditor(filePath);

    //if the pixel array is null, the image was not loaded successfully. Keeps asking the user for a file path until a valid image is loaded
    while (editImage.getPixels() == null){
        System.out.println("\n\n\nPlease enter a valid Image. PNG or JPG.\n\n\nFile Path:    ");
        filePath = sc.nextLine();
        if (editImage.setFilePath(filePath)){
                System.out.println("\n\nFile Uploaded\n\n");    
            }
            else{
                System.out.println("\n\nInvalid Image\n\n");
            }
    }
    System.out.println("Image Dimensions: " + editImage.getWidth() + " x " + editImage.getHeight() + "\n\n\n\n");
    //keeps the program running so the user can apply multiple filters or choose different images without having to restart the program
    while (true){
        System.out.println("Alright, let's get started. \n\nChoose one of the following numbers for the operation you would like to perform on the image you just uploaded.\n\n\n\n\n_______________________________________________________________\n\n1. Apply Greyscale Filter\n2. Apply Invert Color Filter\n3. Convert Image into ASCII Characters\n4. Choose a New Image\n5. EXIT\n_______________________________________________________________\n");
        int choice;
        //converts the String input into an integer. If the input cannot be converted, the exception is caught and the program goes back to the menu instead of crashing
        try {
            choice = Integer.parseInt(sc.nextLine());
        }
        catch(NumberFormatException e){
            System.out.println("Invalid input. Enter a number.");
            continue;
        }
        
        //applies the grayscale filter and exports the image
        if (choice == 1){
            System.out.println("Now enter what you want to name the new image as:\n");
            String fileName = sc.nextLine();
            //automatically adds the png extension if the user did not include it in the file name
            if ((!fileName.endsWith(".png"))){
                fileName+=".png";
            }
            System.out.println("\n\nWorking...\n");
            //uses the boolean returned by the method to determine if the image was successfully exported
            if (editImage.applyGrayscale(fileName)){
                System.out.println("Uploaded into computer successfully.\n\n\n\n");
            }
            else {
                System.out.println("Failed to upload into computer.\n\n\n\n");
            }
            
        }
        //same process as grayscale but calls the method for color inversion instead
        else if (choice == 2){
            System.out.println("Now enter what you want to name the new image as:\n");
            String fileName = sc.nextLine();
            if ((!fileName.endsWith(".png"))){
                fileName+=".png";
            }
            System.out.println("\n\nWorking...\n");
            if (editImage.applyInvert(fileName)){
                System.out.println("Uploaded into computer successfully.\n\n\n\n");
            }
            else {
                System.out.println("Failed to upload into computer.\n\n\n\n");
            }
        }
        //converts the image into ASCII art. Uses a txt extension instead of png since the output is a string of characters
        else if (choice == 3){
            System.out.println("Now enter what you want to name the new text file as:\n");
            String fileName = sc.nextLine();
            if ((!fileName.endsWith(".txt"))){
                fileName+=".txt";
            }
            System.out.println("\n\nWorking...\n");
            if (editImage.applyAscii(fileName)){
                System.out.println("Uploaded into computer successfully.\n\n\n\n");
            }
            else {
                System.out.println("Failed to upload into computer.\n\n\n\n");
            }
        }
        //allows the user to load a different image. If the new file path is invalid, the original loaded image is still available
        else if (choice == 4){
            System.out.println("\n\nPlease enter your file path so I can access your PNG or JPG file.\n\n\nFile Path:    ");
            String newfilePath = sc.nextLine();
            if (editImage.setFilePath(newfilePath)){
                System.out.println("\n\nFile Uploaded\n\n");
                System.out.println("Image Dimensions: " + editImage.getWidth() + " x " + editImage.getHeight() + "\n\n\n\n");
            }
            else{
                System.out.println("\n\nInvalid Image\n\n");
            }
            
        }
         //breaks out of the while loop to end the program
        else if (choice == 5){
            System.out.println("\n\nThank you for using the Image converter.\n\n END\n\n");
            break;  
        }
        //handles integer inputs that are not one of the 5 available options
        else {
            System.out.println("\n\nINVALID OPTION\n\n\n\n");
        }
    }
}
