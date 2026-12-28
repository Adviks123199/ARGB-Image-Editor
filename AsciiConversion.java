public class AsciiConversion {
    private Pixel[][] pixels;

    public AsciiConversion(Pixel[][] pixels){
        this.pixels = pixels;
    }

    public Pixel[][] getPixels(){
        return this.pixels;
    }

    public String applyFilter(){
        StringBuilder txt = new StringBuilder();
        int step = Math.max(1, getPixels()[0].length / 100);
       
        for (int i = 0; i < getPixels().length; i+=step){
            for (int j = 0; j < getPixels()[i].length; j+=step){
                int alpha = getPixels()[i][j].getAlpha();
                int red = getPixels()[i][j].getRed();
                int green = getPixels()[i][j].getGreen();
                int blue = getPixels()[i][j].getBlue();

                int brightness = (int) Math.round((0.299 * red) + (0.587 * green) + (0.114 * blue));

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
                txt.append(" ");
            }
            txt.append("\n");
        }
        return txt.toString();
    }
}