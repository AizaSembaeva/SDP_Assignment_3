public class PngJpegLoader implements ImageLoader {
    @Override
    public void load(String filename) {
        if (filename.endsWith(".png")) {
            System.out.println("Loadinf PNG: " + filename);
        } else if (filename.endsWith(".jpeg") || filename.endsWith(".jpg")) {
            System.out.println("Loading JPEG: " + filename);
        } else {
            System.out.println("Unsupported format: " + filename);
        }
    }
}