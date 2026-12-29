/*
 * Program Name: ARGB Image Editor
 * Programmer: Advik Sristy
 * Date: December 29, 2026
 * Description: subclass of ImageFilter that implements the applyFilter method to convert the pixel array to grayscale
 * Honor Pledge: AI was not used to write this code. I wrote this code myself, learning from AI permitted for educational purposes like Java Gem
 */

public class GrayscaleFilter extends ImageFilter{
    public GrayscaleFilter(Pixel[][] pixels){
        //calls the constructor of the superclass ImageFilter to initialize the pixel array
        super(pixels);
    }

    @Override
    public Pixel[][] applyFilter(){
        //creates a new 2D array of Pixel objects to store the grayscale pixel values. This is made using the same dimensions. The user can apply different filters to the same image, so the original pixel array is not modified
        Pixel[][] grayPixels = new Pixel[getPixels().length][getPixels()[0].length];
        for (int i = 0; i < getPixels().length; i++){
            for (int j = 0; j < getPixels()[i].length; j++){
                int alpha = getPixels()[i][j].getAlpha();
                int red = getPixels()[i][j].getRed();
                int green = getPixels()[i][j].getGreen();
                int blue = getPixels()[i][j].getBlue();

                //calculates the grayscale value using the luminosity method, which takes into account the human perception of color. 
                // The formula is a weighted average of the red, green, and blue components. Green is the heaviest weight because the human eye is most sensitive to green light, followed by red and blue.
                // The resulting value is rounded to the nearest integer and used to create a new Pixel object with the same alpha value and the calculated grayscale value for all three color integers
                int gray = (int) Math.round((0.299 * red) + (0.587 * green) + (0.114 * blue));

                grayPixels[i][j] = new Pixel(alpha, gray, gray, gray);
            }
        }
        return grayPixels; 
    }
}
