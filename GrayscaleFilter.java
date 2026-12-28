public class GrayscaleFilter extends ImageFilter{
    public GrayscaleFilter(Pixel[][] pixels){
        super(pixels);
    }

    @Override
    public Pixel[][] applyFilter(){
        Pixel[][] grayPixels = new Pixel[getPixels().length][getPixels()[0].length];
        for (int i = 0; i < getPixels().length; i++){
            for (int j = 0; j < getPixels()[i].length; j++){
                int alpha = getPixels()[i][j].getAlpha();
                int red = getPixels()[i][j].getRed();
                int green = getPixels()[i][j].getGreen();
                int blue = getPixels()[i][j].getBlue();

                int gray = (int) Math.round((0.299 * red) + (0.587 * green) + (0.114 * blue));

                grayPixels[i][j] = new Pixel(alpha, gray, gray, gray);
            }
        }
        return grayPixels; 
    }
}
