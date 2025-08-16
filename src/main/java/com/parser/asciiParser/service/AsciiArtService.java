package com.parser.asciiParser.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

@Service            // крч логика самой проги
public class AsciiArtService {
    public String convertToAsciiArt(MultipartFile file, int width, String gradient,
                                    int cropX, int cropY, int cropWidth, int cropHeight) throws IOException {
        BufferedImage image = ImageIO.read(file.getInputStream());  // читаем изображение

        if (cropWidth > 0 && cropHeight > 0) {
            image = image.getSubimage(
                    Math.min(cropX, image.getWidth() - 1),
                    Math.min(cropY, image.getHeight() - 1),
                    Math.min(cropWidth, image.getWidth() - cropX),
                    Math.min(cropHeight, image.getHeight() - cropY)
            );
        }

        BufferedImage resizedImage = resizeImage(image, width); // масштабирование
        return imageToAsciiArt(resizedImage, gradient);
    }

    private BufferedImage resizeImage(BufferedImage originalImage, int targetWidth) {
        double aspectRatio = 0.5; /*todo*/ // 0.5
        int targetHeight = (int) (originalImage.getHeight() * ((double) targetWidth / originalImage.getWidth()) * aspectRatio);
        BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = resizedImage.createGraphics();
        graphics.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
        graphics.dispose();
        return resizedImage;
    }

    private String imageToAsciiArt(BufferedImage image, String gradient) {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Color color = new Color(image.getRGB(x, y));

                int brightness = (int) (0.2126 * color.getRed() + 0.7152 * color.getGreen() + 0.0722 * color.getBlue());
                int index = (brightness * (gradient.length() + 1)) / 255;
                char asciiChar = gradient.charAt(index);
                sb.append(asciiChar);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
