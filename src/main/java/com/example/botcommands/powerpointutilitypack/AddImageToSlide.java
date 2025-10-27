package com.example.botcommands.powerpointutilitypack;

import com.automationanywhere.botcommand.data.Value;
import com.automationanywhere.botcommand.data.impl.StringValue;
import com.automationanywhere.commandsdk.annotations.*;
import com.automationanywhere.commandsdk.model.AttributeType;
import com.automationanywhere.commandsdk.model.DataType;
import org.apache.poi.sl.usermodel.PictureData;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xslf.usermodel.*;

import java.io.*;

@BotCommand
@CommandPkg(
        name = "AddImageToSlide",
        label = "Add Image to Slide",
        node_label = "Add image to slide {{slideIndex}} in {{filePath}}",
        description = "Adds an image to a PowerPoint slide. You can optionally position or scale it, or fill the slide with the image.",
        icon = "icons/Microsoft_Office_PowerPoint_Logo.png",
        return_type = DataType.STRING,
        return_label = "Updated PowerPoint File Path",
        return_description = "Returns the PowerPoint file path after adding the image"
)
public class AddImageToSlide {

    @Execute
    public Value<String> action(
            @Idx(index = "1", type = AttributeType.FILE)
            @Pkg(label = "PowerPoint File Path", description = "Full path to the PowerPoint (.pptx) file")
            String filePath,

            @Idx(index = "2", type = AttributeType.FILE)
            @Pkg(label = "Image File Path", description = "Full path of the image to insert")
            String imagePath,

            @Idx(index = "3", type = AttributeType.NUMBER)
            @Pkg(label = "Slide Index", description = "Slide number to insert image into (1-based). If empty, adds to the last slide")
            Double slideIndex,

            @Idx(index = "4", type = AttributeType.NUMBER)
            @Pkg(label = "X Position", description = "X coordinate (in points) where image starts (optional)")
            Double xPos,

            @Idx(index = "5", type = AttributeType.NUMBER)
            @Pkg(label = "Y Position", description = "Y coordinate (in points) where image starts (optional)")
            Double yPos,

            @Idx(index = "6", type = AttributeType.NUMBER)
            @Pkg(label = "Width", description = "Width of image (optional, ignored if 'Fill Slide' is true)")
            Double width,

            @Idx(index = "7", type = AttributeType.NUMBER)
            @Pkg(label = "Height", description = "Height of image (optional, ignored if 'Fill Slide' is true)")
            Double height,

            @Idx(index = "8", type = AttributeType.BOOLEAN)
            @Pkg(label = "Fill Slide", description = "If true, fills the entire slide with the image")
            Boolean fillSlide
    ) throws IOException {

        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("PowerPoint file not found: " + filePath);
        }

        XMLSlideShow ppt;
        try (FileInputStream fis = new FileInputStream(file)) {
            ppt = new XMLSlideShow(fis);
        }

        // Determine target slide
        int totalSlides = ppt.getSlides().size();
        if (totalSlides == 0) {
            ppt.createSlide();
            totalSlides = 1;
        }

        int targetIndex = (slideIndex == null || slideIndex.intValue() <= 0 || slideIndex.intValue() > totalSlides)
                ? totalSlides - 1
                : slideIndex.intValue() - 1;

        XSLFSlide slide = ppt.getSlides().get(targetIndex);

        // Load image
        byte[] pictureData = IOUtils.toByteArray(new FileInputStream(imagePath));
        PictureData.PictureType pictureType = detectPictureType(imagePath);

        XSLFPictureData pd = ppt.addPicture(pictureData, pictureType);
        XSLFPictureShape pic = slide.createPicture(pd);

        if (Boolean.TRUE.equals(fillSlide)) {
            // Fill entire slide
            double slideWidth = ppt.getPageSize().getWidth();
            double slideHeight = ppt.getPageSize().getHeight();
            pic.setAnchor(new java.awt.Rectangle(0, 0, (int) slideWidth, (int) slideHeight));
        } else {
            // Use provided coordinates and dimensions
            int x = (xPos == null) ? 50 : xPos.intValue();
            int y = (yPos == null) ? 50 : yPos.intValue();
            int w = (width == null) ? 400 : width.intValue();
            int h = (height == null) ? 300 : height.intValue();
            pic.setAnchor(new java.awt.Rectangle(x, y, w, h));
        }

        // Save updated PPT
        try (FileOutputStream out = new FileOutputStream(filePath)) {
            ppt.write(out);
        }

        ppt.close();
        return new StringValue(filePath);
    }

    // Helper method to detect image type
    private PictureData.PictureType detectPictureType(String filePath) {
        String lower = filePath.toLowerCase();
        if (lower.endsWith(".png")) return PictureData.PictureType.PNG;
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) return PictureData.PictureType.JPEG;
        if (lower.endsWith(".gif")) return PictureData.PictureType.GIF;
        if (lower.endsWith(".bmp")) return PictureData.PictureType.BMP;
        if (lower.endsWith(".wmf")) return PictureData.PictureType.WMF;
        if (lower.endsWith(".emf")) return PictureData.PictureType.EMF;
        return PictureData.PictureType.PNG; // default
    }
}
