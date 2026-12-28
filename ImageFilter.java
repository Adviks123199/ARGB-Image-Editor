public abstract class ImageFilter {
    private Pixel[][] pixels;

    public ImageFilter(Pixel[][] pixels){
        this.pixels = pixels;
    }

    public Pixel[][] getPixels(){
        return this.pixels;
    }

    public abstract Pixel[][] applyFilter();
}
