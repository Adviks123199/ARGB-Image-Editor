/*
 * Program Name: ARGB Image Editor
 * Programmer: Advik Sristy
 * Date: December 29, 2026
 * Description: Creates Pixel objects and stores and validates individual ARGB values.
 * Honor Pledge: AI was not used to write this code. I wrote this code myself, learning from AI permitted for educational purposes like Java Gem
 */
public class Pixel{
    private int alpha;
    private int red;
    private int green;
    private int blue;

    //creates pixel object with ARGB values. It calls setters to ensure values are within 0-255 range
    public Pixel(int alpha, int red, int green, int blue){
        setAlpha(alpha);
        setRed(red);
        setGreen(green);
        setBlue(blue);
    }

    //sets ARGB int values, useful for filter class methods to change pixel object values based on functions. Values are capped at 0-255 range because each ARGB value's component is represented by 8 bits, which can only represent values from 0-255.

    public void setAlpha(int alpha){
        if (alpha < 0){
            alpha = 0;
        }
        else if (alpha > 255){
            alpha = 255;
        }
        this.alpha = alpha;
    }

    public void setRed(int red){
        if (red < 0){
            red = 0;
        }
        else if (red > 255){
            red = 255;
        }
        this.red = red;
    }

    public void setGreen(int green){
        if (green < 0){
            green = 0;
        }
        else if (green > 255){
            green = 255;
        }
        this.green = green;
    }

    public void setBlue(int blue){
        if (blue < 0){
            blue = 0;
        }
        else if (blue > 255){
            blue = 255;
        }
        this.blue = blue;
    }
    
    
    //returns values
    public int getAlpha(){
        return alpha;
    }

    public int getRed(){
        return red;
    }

    public int getGreen(){
        return green;
    }

    public int getBlue(){
        return blue;
    }
}