import java.util.Arrays;

interface Color {
    String getHex();
    int[] getRGB();
}
class RGBColor {
    private int r, g, b;

    public RGBColor(int r, int g, int b) {
        this.r = r; this.g = g; this.b = b;
    }
    public int getR() { return r; }
    public int getG() { return g; }
    public int getB() { return b; }
}

class HexColor {
    private String hex; // e.g. "#FF0000"

    public HexColor(String hex) {
        this.hex = hex;
    }
    public String getHexValue() { return hex; }
}

class RGBColorAdapter implements Color {
    private RGBColor rgb;

    public RGBColorAdapter(RGBColor rgb) {
        this.rgb = rgb;
    }

    @Override
    public String getHex() {
        return String.format("#%02X%02X%02X", rgb.getR(), rgb.getG(), rgb.getB());
    }

    @Override
    public int[] getRGB() {
        return new int[]{rgb.getR(), rgb.getG(), rgb.getB()};
    }
}

class HexColorAdapter implements Color {
    private HexColor hex;

    public HexColorAdapter(HexColor hex) {
        this.hex = hex;
    }

    @Override
    public String getHex() {
        return hex.getHexValue();
    }

    @Override
    public int[] getRGB() {
        String value = hex.getHexValue().substring(1); // remove '#'
        int r = Integer.parseInt(value.substring(0,2), 16);
        int g = Integer.parseInt(value.substring(2,4), 16);
        int b = Integer.parseInt(value.substring(4,6), 16);
        return new int[]{r,g,b};
    }
}

public class AdapterPattern {
    public static void main(String[] args) {
        // Adaptee objects
        RGBColor redRGB = new RGBColor(200, 0, 0);
        HexColor greenHex = new HexColor("#00FF00");

        // Wrap them in adapters
        Color color1 = new RGBColorAdapter(redRGB);
        Color color2 = new HexColorAdapter(greenHex);

        System.out.println();

        System.out.println("Adapter 1 (RGB -> Color)");
        System.out.println("HEX: " + color1.getHex());
        System.out.println("RGB: " + Arrays.toString(color1.getRGB()));

        System.out.println();

        System.out.println("Adapter 2 (HEX -> Color)");
        System.out.println("HEX: " + color2.getHex());
        System.out.println("RGB: " + Arrays.toString(color2.getRGB()));

        System.out.println();

        HexColor blueHex = new HexColor("#0000FF");
        Color color3 = new HexColorAdapter(blueHex);
        System.out.println("Adapter 3 (HEX -> Color)");
        System.out.println("HEX: " + color3.getHex());
        System.out.println("RGB: " + Arrays.toString(color3.getRGB()));
    }
}