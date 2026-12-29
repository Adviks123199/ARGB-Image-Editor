/*
 * Program Name: ARGB Image Editor
 * Programmer: Advik Sristy
 * Date: December 29, 2026
 * Description: subclass of ImageFilter that implements the applyFilter method to invert the pixel colors
 * Honor Pledge: AI was not used to write this code. I wrote this code myself, learning from AI permitted for educational purposes like Java Gem
 */

public class InvertFilter extends ImageFilter{
    public InvertFilter(Pixel[][] pixels){
        //calls the constructor of the superclass ImageFilter to initialize the pixel array
        super(pixels);
    }

    @Override
    public Pixel[][] applyFilter(){
        //creates a new 2D array of Pixel objects to store the inverted pixel values. This is made using the same dimensions. The user can apply different filters to the same image, so the original pixel array is not modified
        Pixel[][] invertPixels = new Pixel[getPixels().length][getPixels()[0].length];
        for (int i = 0; i < getPixels().length; i++){
            for (int j = 0; j < getPixels()[i].length; j++){
                int alpha = getPixels()[i][j].getAlpha();
                
                //inverts the red, green, and blue values by subtracting them from 255. This is because the maximum value for each color component is 255, so subtracting the original value from 255 gives the inverted value
                int red = 255 - getPixels()[i][j].getRed();
                int green = 255 - getPixels()[i][j].getGreen();
                int blue = 255 - getPixels()[i][j].getBlue();

                //creates a new Pixel object with the same alpha value and the inverted red, green, and blue values. This Pixel object is stored in the new 2D array of Pixel objects
                invertPixels[i][j] = new Pixel(alpha, red, green, blue);
            }
        }
        return invertPixels;
    }
}