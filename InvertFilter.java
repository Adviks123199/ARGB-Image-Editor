public class InvertFilter extends ImageFilter{
    public InvertFilter(Pixel[][] pixels){
        super(pixels);
    }

    @Override
    public Pixel[][] applyFilter(){
        Pixel[][] invertPixels = new Pixel[getPixels().length][getPixels()[0].length];
        for (int i = 0; i < getPixels().length; i++){
            for (int j = 0; j < getPixels()[i].length; j++){
                int alpha = getPixels()[i][j].getAlpha();
                int red = 255 - getPixels()[i][j].getRed();
                int green = 255 - getPixels()[i][j].getGreen();
                int blue = 255 - getPixels()[i][j].getBlue();

                invertPixels[i][j] = new Pixel(alpha, red, green, blue);
            }
        }
        return invertPixels;
    }
}