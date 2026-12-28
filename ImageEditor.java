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

    private boolean imageLoad(String filePath){
        File file = new File(filePath);
        if (file.isFile() && file.canRead()){
            try {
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

    public boolean applyGrayscale(String fileName){
        ImageFilter gray = new GrayscaleFilter(pixels);
        return exportPixel(gray.applyFilter(), fileName);
    }

    public boolean applyInvert(String fileName){
        ImageFilter invert = new InvertFilter(pixels);
        return exportPixel(invert.applyFilter(), fileName);
    }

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

    private boolean exportPixel(Pixel[][] finalPixels, String fileName){
        BufferedImage newImage = new BufferedImage(getWidth(), getHeight(), 2);
        for (int i = 0; i < getHeight(); i++){
            for (int j = 0; j < getWidth(); j++){
                int alpha = finalPixels[i][j].getAlpha();
                int red = finalPixels[i][j].getRed();
                int green = finalPixels[i][j].getGreen();
                int blue = finalPixels[i][j].getBlue();
                int rgb = (alpha & 0xFF) << 24  | (red & 0xFF) << 16 | (green & 0xFF) << 8 | (blue & 0xFF);
                
                newImage.setRGB(j, i, rgb);
            }
        }
        File destination = new File(fileName);
        try {
            return ImageIO.write(newImage, "png", destination);
        } 
        catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void extractPixel(){
        for (int i = 0; i < getHeight(); i++){
            for (int j = 0; j < getWidth(); j++){
                int argb = image.getRGB(j, i);

                int alpha = (argb >>> 24) & 0xFF;
                int red = (argb >>> 16) & 0xFF;
                int green = (argb >>> 8) & 0xFF;
                int blue = (argb) & 0xFF;

                pixels[i][j] = new Pixel(alpha, red, green, blue);
            }
        }
    }

    

}
