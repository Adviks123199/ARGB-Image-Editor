/*
 * Program Name: ARGB Image Editor
 * Programmer: Advik Sristy
 * Date: December 29, 2026
 * Description: class that converts the original pixel array into ASCII art based on pixel brightness
 * Honor Pledge: AI was not used to write this code. I wrote this code myself, learning from AI permitted for educational purposes like Java Gem
 */

public class AsciiConversion {
    private Pixel[][] pixels;

    //initializes the instance variable with the original pixel array
    public AsciiConversion(Pixel[][] pixels){
        this.pixels = pixels;
    }

    
    public Pixel[][] getPixels(){
        return this.pixels;
    }

    public String applyFilter(){
        //uses StringBuilder since characters are constantly being added to the text
        StringBuilder txt = new StringBuilder();
        
        //reduces the number of pixels being sampled based on the width of the image. This prevents the ASCII art from being extremely large. Math.max ensures the step is never 0
        int step = Math.max(1, getPixels()[0].length / 100);
       
        //iterates through the pixel array, skipping pixels based on the step value
        for (int i = 0; i < getPixels().length; i+=step){
            for (int j = 0; j < getPixels()[i].length; j+=step){
                int alpha = getPixels()[i][j].getAlpha();
                int red = getPixels()[i][j].getRed();
                int green = getPixels()[i][j].getGreen();
                int blue = getPixels()[i][j].getBlue();

                 //calculates the brightness of each pixel using the same weighted average used in grayscale filter
                int brightness = (int) Math.round((0.299 * red) + (0.587 * green) + (0.114 * blue));

                //nested if statements I used to determine which ASCII character to use based on brightness, using the least possible number of operations. Darker pixels are represented by bigger characters like @, while lighter pixels are smaller characters like . or space. Each character is followed by a space to space out the ASCII art horizontally, and itsnot all stuck together
                if (brightness <= 127){
                    if (brightness <= 76){
                        if (brightness <= 25){
                            txt.append("@");
                        }
                        else if (brightness <= 51){
                            txt.append("%");
                        }
                        else{
                            txt.append("#");
                        }
                    }
                    else if (brightness <= 102){
                        txt.append("*");
                    }
                    else{
                        txt.append("+");
                    }
                }
                else if (brightness <= 204){
                    if (brightness <= 153){
                        txt.append("=");
                    }
                    else if (brightness <= 178){
                        txt.append(":");
                    }                        else{
                            txt.append("-");
                    }
                }
                else if (brightness <= 229){
                    txt.append(".");
                }
                else{
                    txt.append(" ");
                }
                //adds a space after each character to space out the ASCII art horizontally
                txt.append(" ");
            }
            //adds a new line after each row of pixels to accurately represent the image vertically
            txt.append("\n");
        }

        //returns the ASCII art as a string
        return txt.toString();
    }
}