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
        name = "ReplaceTextInTable",
        label = "Replace Text in Table",
        node_label = "Replace text in tables on slide {{slideIndex}} of {{filePath}}",
        description = "Replaces specific text in all tables within a PowerPoint slide (.pptx)",
        icon = "icons/Microsoft_Office_PowerPoint_Logo.png",
        return_type = DataType.STRING,
        return_label = "Updated PowerPoint Path",
        return_description = "Returns the path of the PowerPoint file after text replacement"
)
public class ReplaceTextInTable {

    @Execute
    public Value<String> action(
            @Idx(index = "1", type = AttributeType.FILE)
            @Pkg(label = "PowerPoint File Path", description = "Path to the PowerPoint (.pptx) file")
            String filePath,

            @Idx(index = "2", type = AttributeType.NUMBER)
            @Pkg(label = "Slide Index", description = "Slide number (starting from 1)")
            Double slideIndex,

            @Idx(index = "3", type = AttributeType.TEXT)
            @Pkg(label = "Text to Find", description = "The text to search for in table cells")
            String findText,

            @Idx(index = "4", type = AttributeType.TEXT)
            @Pkg(label = "Replacement Text", description = "The text that will replace the found text")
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

            // Iterate through all shapes to find tables
            for (XSLFShape shape : slide.getShapes()) {
                if (shape instanceof XSLFTable) {
                    XSLFTable table = (XSLFTable) shape;

                    // Iterate through table rows and cells
                    for (XSLFTableRow row : table.getRows()) {
                        for (XSLFTableCell cell : row.getCells()) {
                            for (XSLFTextParagraph paragraph : cell.getTextParagraphs()) {
                                for (XSLFTextRun run : paragraph.getTextRuns()) {
                                    String text = run.getRawText();
                                    if (text != null && text.contains(findText)) {
                                        run.setText(text.replace(findText, replaceText));
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Save updated presentation
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                ppt.write(fos);
            }

            return new StringValue(filePath);
        }
    }
}
