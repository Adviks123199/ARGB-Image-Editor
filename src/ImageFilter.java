/*
 * Program Name: ARGB Image Editor
 * Programmer: Advik Sristy
 * Date: December 29, 2026
 * Description: parent class that contains an abstract method, to be implemented by subclasses that apply specific filters to the pixel array.
 * Honor Pledge: AI was not used to write this code. I wrote this code myself, learning from AI permitted for educational purposes like Java Gem
 */

public abstract class ImageFilter {
    private Pixel[][] pixels;

    //original pixel array is passed into the constructor, which its variableis initialized, and used later for the abstract methods.
    public ImageFilter(Pixel[][] pixels){
        this.pixels = pixels;
    }

    public Pixel[][] getPixels(){
        return this.pixels;
    }

    //abstract method that has to be implemented differntly by each subclass specific to the filter it applies. It returns a new pixel array with either greyscale or inverted colors.
    public abstract Pixel[][] applyFilter();
}
