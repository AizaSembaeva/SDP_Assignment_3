public class WebPAdapter implements ImageLoader {
    private final WebPLoader webpLoader;

    public WebPAdapter(WebPLoader webpLoader) {
        this.webpLoader = webpLoader;
    }

    @Override
    public void load(String filename) {
        if (filename.endsWith(".webp")) {
            webpLoader.loadWebP(filename);
        } else {
            System.out.println("WebPAdapter: unsupported format: " + filename);
        }
    }
}
