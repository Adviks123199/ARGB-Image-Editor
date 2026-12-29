/*
 * Program Name: ARGB Image Editor
 * Programmer: Advik Sristy
 * Date: December 29, 2026
 * Description: class that handles the image editing and exporting of the image
 * Honor Pledge: AI was not used to write this code. I wrote this code myself, learning from AI permitted for educational purposes like Java Gem
 */
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;

public class ImageEditor {
    private BufferedImage image;
    private Pixel[][] pixels;
    private String filePath;

    public ImageEditor(String filePath){
        imageLoad(filePath);
    }

    //private method that loads the image from the file path and extracts the pixel values into a 2D array of Pixel objects. Returns true if the image was successfully loaded, false otherwise.
    private boolean imageLoad(String filePath){
        File file = new File(filePath);
        if (file.isFile() && file.canRead()){
            try {
                //uses a temporary variable to read the file so it doesnt rewrite the previous image if the new file is invalid.
                BufferedImage tempImage = ImageIO.read(file);
                if (tempImage != null){
                    this.image = tempImage;
                    this.filePath = filePath;
                    this.pixels = new Pixel[getHeight()][getWidth()];
                    extractPixel();
                    return true;
                }
            } 
            catch (IOException e) {
                e.printStackTrace();
            }
        }
        return false;
    }
    
    //private method that extracts the pixel values from the BufferedImage and stores them in a 2D array of Pixel objects. 
    private void extractPixel(){
        //Iterates through each pixel in the image, retrieves its ARGB values, and creates a new Pixel object with those values. The Pixel objects are stored in a 2D array for easy access and manipulation.
        for (int i = 0; i < getHeight(); i++){
            for (int j = 0; j < getWidth(); j++){
                int argb = image.getRGB(j, i);

                // Extracts the alpha, red, green, and blue components from the ARGB integer using bitwise operations. 
                // The alpha integer is gained by shifting the bits 24 places to the right and masking with 0xFF. 
                // same thing for the red, green, and blue components, but with different shifts of16, 8, and 0 respectively.
                int alpha = (argb >>> 24) & 0xFF;
                int red = (argb >>> 16) & 0xFF;
                int green = (argb >>> 8) & 0xFF;
                int blue = (argb) & 0xFF;

                pixels[i][j] = new Pixel(alpha, red, green, blue);
            }
        }
    }
    public boolean setFilePath(String filePath){ 
        return imageLoad(filePath);
    }

    public int getHeight() {
        return image.getHeight();
    }

    public int getWidth() {
        return image.getWidth();
    }

    public Pixel[][] getPixels(){
        return pixels;
    }

    //methods that apply filters to the image and export the new image file. Each method takes in a file name for the new image file and returns true if the image was successfully exported, false otherwise.
    public boolean applyGrayscale(String fileName){
        ImageFilter gray = new GrayscaleFilter(pixels);
        return exportPixel(gray.applyFilter(), fileName);
    }

    public boolean applyInvert(String fileName){
        ImageFilter invert = new InvertFilter(pixels);
        return exportPixel(invert.applyFilter(), fileName);
    }

    //method that applies the ASCII conversion to the image and exports the new text file. It takes in a file name for the new text file and returns true if the text file was successfully exported, false otherwise.
    public boolean applyAscii(String fileName){
        AsciiConversion ascii = new AsciiConversion(pixels);
        try(FileWriter writer = new FileWriter(fileName)) {
            writer.write(ascii.applyFilter());
        } 
        catch (IOException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    //private method that exports the pixel values from a 2D array of Pixel objects into a new image file. It uses 2D for ease of conversion since images are also 2D. Returns true if the image was successfully exported, false otherwise.
    private boolean exportPixel(Pixel[][] finalPixels, String fileName){
        BufferedImage newImage = new BufferedImage(getWidth(), getHeight(), 2);
        for (int i = 0; i < getHeight(); i++){
            for (int j = 0; j < getWidth(); j++){
                int alpha = finalPixels[i][j].getAlpha();
                int red = finalPixels[i][j].getRed();
                int green = finalPixels[i][j].getGreen();
                int blue = finalPixels[i][j].getBlue();

                // Convert ARGB values to a single integer 32-bit representation using bitwise operations. 
                // The alpha value is shifted left by 24 bits, the red value is shifted left by 16 bits, 
                // the green value is shifted left by 8 bits, and the blue value remains in the least significant byte. 
                // Each component is masked with 0xFF to ensure it fits within the 8-bit range.
                int rgb = (alpha & 0xFF) << 24  | (red & 0xFF) << 16 | (green & 0xFF) << 8 | (blue & 0xFF);
                
                newImage.setRGB(j, i, rgb);
            }
        }
        File destination = new File(fileName);
        try {
            // Write the new image to the specified file in PNG format. The ImageIO.write method takes the BufferedImage,format, and the destination file as parameters. It returns a boolean whether the write was succesful or not.
            return ImageIO.write(newImage, "png", destination);
        } 
        catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
