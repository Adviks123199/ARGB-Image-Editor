import java.util.Scanner;
public static void main(String[] args) {
    Scanner sc =  new Scanner(System.in);
    System.out.println("_______________________________________________________________\nImage Filter and ASCII converter.\n_______________________________________________________________\n\n\n\n\nPlease enter your file path so I can access your png file.\n\n\nFile Path:    ");
    String filePath = sc.nextLine();
    ImageEditor editImage = new ImageEditor(filePath);
    while (editImage.getPixels() == null){
        System.out.println("\n\n\nPlease enter a valid Image.\n\n\nFile Path:    ");
        filePath = sc.nextLine();
        if (editImage.setFilePath(filePath)){
                System.out.println("\n\nFile Uploaded\n\n");
            }
            else{
                System.out.println("\n\nInvalid Image\n\n");
            }
    }

    while (true){
        System.out.println("Alright, let's get started. \n\nChoose one of the following numbers for the operation you would like to perform on the image you just uploaded.\n\n\n\n\n_______________________________________________________________\n1. Apply Greyscale Filter\n2. Apply Invert Color Filter\n3. Convert Image into ASCII Characters\n4. Choose a New Image\n5. EXIT\n_______________________________________________________________\n");
        int choice;
        try {
            choice = Integer.parseInt(sc.nextLine());
        }
        catch(NumberFormatException e){
            System.out.println("Invalid input. Enter a number.");
            continue;
        }
        
        
        if (choice == 1){
            System.out.println("Now enter what you want to name the new image as:\n");
            String fileName = sc.nextLine();
            if ((!fileName.endsWith(".png"))){
                fileName+=".png";
            }
            System.out.println("\n\nWorking...\n");
            if (editImage.applyGrayscale(fileName)){
                System.out.println("Uploaded into computer successfully.\n\n\n\n");
            }
            else {
                System.out.println("Failed to upload into computer.\n\n\n\n");
            }
            
        }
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
        else if (choice == 4){
            System.out.println("\n\nPlease enter your file path so I can access your png file.\n\n\nFile Path:    ");
            String newfilePath = sc.nextLine();
            if (editImage.setFilePath(newfilePath)){
                System.out.println("\n\nFile Uploaded\n\n");
            }
            else{
                System.out.println("\n\nInvalid Image\n\n");
            }
            
        }
        
        else if (choice == 5){
            System.out.println("\n\nThank you for using the Image converter.\n\n END\n\n");
            break;  
        }

        else {
            System.out.println("\n\nINVALID OPTION\n\n\n\n");
        }
    }
}
