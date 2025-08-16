package com.parser.asciiParser.controller;

import com.parser.asciiParser.service.AsciiArtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

@RestController                               // возвращаем данные, а не HTML
@RequestMapping("/api/ascii-version-beta") // URL для программы
public class AsciiArtController {

    private final AsciiArtService asciiArtService;

    public AsciiArtController(AsciiArtService asciiArtService) {
        this.asciiArtService = asciiArtService;
    }

    @PostMapping("/convert")
    public ResponseEntity<String> convertToAscii(
            @RequestParam("image") MultipartFile file,
            @RequestParam(value = "width", defaultValue = "100") int width,
            @RequestParam(value = "gradient", defaultValue = "@%#*+=-:. ") String gradient,
            @RequestParam(value = "cropX", defaultValue = "0") int cropX,
            @RequestParam(value = "cropY", defaultValue = "0") int cropY,
            @RequestParam(value = "cropWidth", defaultValue = "0") int cropWidth,
            @RequestParam(value = "cropHeight", defaultValue = "0") int cropHeight) {
        try {
            String asciiArt = asciiArtService.convertToAsciiArt(file, width, gradient, cropX,cropY,cropWidth, cropHeight);
            return ResponseEntity.ok(asciiArt);
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Error while converting ascii art.");
        }
    }
}
