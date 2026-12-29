# ARGB Image Editor

## Program Overview
The ARGB Image Editor is a simple terminal based application that allows users to apply filters like greyscale, color inversion and allows users to convert their images into ASCII art. This program directly manipulates each ARGB pixel value of each picture, operating on images from scratch. It is designed for anyone interested in basic image editing or interested in ASCII art experimentation.

## Installation and Launch
### Requirements
- Java Development Kit (JDK) 25
- Visual Studio Code
- Extension Pack for Java in VS Code
- A PNG or JPG image to edit

No external Java libraries are required since the program uses built-in Java libraries.

### Steps to Launch
1. Download the repository by clicking the green "<> Code" button on GitHub and selecting Download ZIP. You can also clone the repository using Git.
2. Extract the ZIP file if downloaded.
3. Open the project folder in VS Code.
4. Make sure Java and the required VS Code extensions are installed.
5. Open the src folder and navigate to main.java.
6. Click Run above the main method.
7. Once the program starts in the terminal, enter the file path of the image you want to edit.
8. Follow the instructions displayed in the terminal.

## User Guide
### Loading an Image
After the program loads it will ask for the file path of the image you want to edit. This means your file location and name. If it's not valid, the program will ask again

Once a valid image is loaded, the program will display its dimensions and a menu with five options.

### 1. Greyscale Filter
Enter 1 to apply a greyscale filter to the original image. The program calculates the brightness of each pixel using a weighted average of its red, green and blue values.

Enter the desired output file name. The edited image will be saved as a PNG file.

### 2. Invert Color Filter
Enter 2 to invert the colors of the original image. The program subtracts each RGB value from 255 to invert the colors.

Enter the desired output file name to save the inverted image as a PNG file.

### 3. ASCII Art Conversion
Enter 3 to convert the original image into ASCII art. The program calculates pixel brightness and assigns characters based on the range of their brightness. It also reduces the number of pixels to keep the output image manageable.

Enter the desired output file name to save the ASCII art as a TXT file.

### 4. Choose a New Image
Enter 4 to load a different image. Enter the new image's file path. If the path is invalid, the previously loaded image will remain available.

### 5. Exit
Enter 5 to terminate the program.

### Saving Files
Users can enter either a file name or a complete file path when exporting. If only a file name is entered, the output will be saved in the current working directory.

The program automatically adds the required .png or .txt extension if it is missing. The original image is not modified. Use a different output filename to avoid overwriting it.

## Features and Proposal Completion
### Completed Features
- Loading PNG and JPG images using their file paths.
- Extracting individual ARGB values using bit shifting and bit masking.
- Storing pixel objects in a 2D array.
- Applying a grayscale filter using weighted RGB values.
- Applying a color inversion filter.
- Converting images into ASCII art based on pixel brightness.
- Exporting edited images as PNG files and ASCII art as TXT files.
- Loading different images without restarting the program.
- Displaying image dimensions whenever a valid image is loaded.
- Handling invalid file paths, menu inputs and export destinations.

### Modified or Unimplemented Features
- ASCII art conversion uses automatic downsampling instead of customizable output dimensions.
- Custom ASCII character sets were not implemented.
- A separate reset option was not implemented because each filter operates on the original loaded image.

## Known Bugs and Limitations
- The application operates entirely through the terminal and does not have a graphical user interface.
- Filters cannot be combined directly without exporting and reloading the edited image.
- ASCII art conversion does not account for pixel transparency.
- The appearance of ASCII art may vary depending on the font and text editor used. High contrast images with clearly defined shapes are recommended for best results. Using  a monospaced font can also help character alignment.
- Invalid export destinations may display Java exception messages, but the program continues running.
- Exporting to an existing file path may overwrite that file.

No major functional bugs were encountered during the final testing of the application.


## Sample Image
A sample JPG image is included in the resources folder for testing the program.

To use it, enter resources/sample.jpg when the program asks for an image file path.



