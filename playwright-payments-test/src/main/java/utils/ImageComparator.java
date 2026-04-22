package utils;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class ImageComparator {

    public static boolean compare(String img1, String img2) {
        try {
            BufferedImage i1 = ImageIO.read(new File(img1));
            BufferedImage i2 = ImageIO.read(new File(img2));

            return i1.equals(i2);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}