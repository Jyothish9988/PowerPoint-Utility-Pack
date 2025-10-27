package com.example.botcommands.powerpointutilitypack;

import com.automationanywhere.botcommand.data.Value;
import com.automationanywhere.botcommand.data.impl.ListValue;
import com.automationanywhere.botcommand.data.impl.StringValue;
import com.automationanywhere.commandsdk.annotations.*;
import com.automationanywhere.commandsdk.model.AttributeType;
import com.automationanywhere.commandsdk.model.DataType;
import org.apache.poi.xslf.usermodel.*;

import java.io.*;
import java.util.*;

@BotCommand
@CommandPkg(
        name = "GetSlideNames",
        label = "Get Slide Names",
        node_label = "Get slide names and count from {{filePath}}",
        description = "Returns a list of all slide names/titles in the PowerPoint file, along with the total count.",
        icon = "icons/Microsoft_Office_PowerPoint_Logo.png",
        return_type = DataType.LIST,
        return_label = "Slide Names",
        return_description = "List of slide names (titles) in the PowerPoint file"
)
public class GetSlideNames {

    @Execute
    public Value<List<Value>> action(
            @Idx(index = "1", type = AttributeType.FILE)
            @Pkg(label = "PowerPoint File Path", description = "Full path to the PowerPoint (.pptx) file to read")
            String filePath
    ) throws IOException {

        File file = new File(filePath);
        if (!file.exists() || !file.isFile()) {
            throw new IllegalArgumentException("PowerPoint file not found: " + filePath);
        }

        List<Value> slideList = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(file);
             XMLSlideShow ppt = new XMLSlideShow(fis)) {

            List<XSLFSlide> slides = ppt.getSlides();
            int count = slides.size();

            for (int i = 0; i < count; i++) {
                XSLFSlide slide = slides.get(i);
                String title = getSlideTitle(slide);
                if (title == null || title.trim().isEmpty()) {
                    title = "Slide " + (i + 1);
                }
                slideList.add(new StringValue(title));
            }

            // Add summary slide count as last item (optional)
            slideList.add(new StringValue("Total Slides: " + count));
        }

        ListValue output = new ListValue();
        output.set(slideList);
        return output;
    }

    private String getSlideTitle(XSLFSlide slide) {
        // Try getting the title placeholder
        for (XSLFShape shape : slide.getShapes()) {
            if (shape instanceof XSLFTextShape) {
                XSLFTextShape textShape = (XSLFTextShape) shape;
                if (textShape.getTextType() == org.apache.poi.sl.usermodel.Placeholder.TITLE ||
                        textShape.getTextType() == org.apache.poi.sl.usermodel.Placeholder.CENTERED_TITLE) {
                    return textShape.getText();
                }
            }
        }

        // Fallback: return first text found on slide
        for (XSLFShape shape : slide.getShapes()) {
            if (shape instanceof XSLFTextShape) {
                String text = ((XSLFTextShape) shape).getText();
                if (text != null && !text.trim().isEmpty()) return text;
            }
        }

        return null;
    }
}
