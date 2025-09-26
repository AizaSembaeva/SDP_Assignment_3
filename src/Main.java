public class Main {
    public static void main(String[] args) {
        ImageLoader pngJpegLoader = new PngJpegLoader();
        pngJpegLoader.load("picture.png");
        pngJpegLoader.load("photo.jpeg");

        String webpfile = "file.webp";
        pngJpegLoader.load(webpfile);

        ImageLoader webpLoader = new WebPAdapter(new WebPLoader());
        webpLoader.load(webpfile);
    }
}