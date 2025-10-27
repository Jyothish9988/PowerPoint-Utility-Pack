package com.example.botcommands.powerpointutilitypack;

import com.automationanywhere.botcommand.data.Value;
import com.automationanywhere.botcommand.data.impl.StringValue;
import com.automationanywhere.commandsdk.annotations.*;
import com.automationanywhere.commandsdk.model.AttributeType;
import com.automationanywhere.commandsdk.model.DataType;
import org.apache.poi.xslf.usermodel.*;

import java.io.*;

@BotCommand
@CommandPkg(
        name = "ReplaceTextInSlide",
        label = "Replace Text in Slide",
        node_label = "Replace text in slide {{slideIndex}} of {{filePath}}",
        description = "Replaces specific text in a PowerPoint slide (.pptx).",
        icon = "icons/Microsoft_Office_PowerPoint_Logo.png",
        return_type = DataType.STRING,
        return_label = "PowerPoint File Path",
        return_description = "Returns the path of the PowerPoint file after replacing text."
)
public class ReplaceTextInSlide {

    @Execute
    public Value<String> action(
            @Idx(index = "1", type = AttributeType.FILE)
            @Pkg(label = "PowerPoint File Path", description = "Path of the PowerPoint (.pptx) file")
            String filePath,

            @Idx(index = "2", type = AttributeType.NUMBER)
            @Pkg(label = "Slide Index", description = "Slide number (starting from 1)")
            Double slideIndex,

            @Idx(index = "3", type = AttributeType.TEXT)
            @Pkg(label = "Text to Find", description = "Text you want to replace")
            String findText,

            @Idx(index = "4", type = AttributeType.TEXT)
            @Pkg(label = "Replacement Text", description = "Text to replace with")
            String replaceText
    ) throws IOException {

        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("PowerPoint file not found: " + filePath);
        }

        try (FileInputStream fis = new FileInputStream(file);
             XMLSlideShow ppt = new XMLSlideShow(fis)) {

            int slideNum = slideIndex.intValue() - 1;
            if (slideNum < 0 || slideNum >= ppt.getSlides().size()) {
                throw new IllegalArgumentException("Invalid slide index. Total slides: " + ppt.getSlides().size());
            }

            XSLFSlide slide = ppt.getSlides().get(slideNum);

            // Traverse all shapes in the slide
            for (XSLFShape shape : slide.getShapes()) {
                if (shape instanceof XSLFTextShape) {
                    XSLFTextShape textShape = (XSLFTextShape) shape;
                    for (XSLFTextParagraph paragraph : textShape.getTextParagraphs()) {
                        for (XSLFTextRun run : paragraph.getTextRuns()) {
                            String text = run.getRawText();
                            if (text != null && text.contains(findText)) {
                                run.setText(text.replace(findText, replaceText));
                            }
                        }
                    }
                }
            }

            // Save changes
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                ppt.write(fos);
            }

            return new StringValue(filePath);
        }
    }
}
