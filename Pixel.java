public class Pixel{
    private int alpha;
    private int red;
    private int green;
    private int blue;

    public Pixel(int alpha, int red, int green, int blue){
        setAlpha(alpha);
        setRed(red);
        setGreen(green);
        setBlue(blue);
    }

    //sets values, useful for ImageEditor class methods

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