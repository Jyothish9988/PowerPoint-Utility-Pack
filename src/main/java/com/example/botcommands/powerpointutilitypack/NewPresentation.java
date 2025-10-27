package com.example.botcommands.powerpointutility;

import com.automationanywhere.botcommand.data.Value;
import com.automationanywhere.botcommand.data.impl.StringValue;
import com.automationanywhere.commandsdk.annotations.*;
import com.automationanywhere.commandsdk.model.AttributeType;
import com.automationanywhere.commandsdk.model.DataType;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import java.io.FileOutputStream;
import java.io.IOException;

@BotCommand
@CommandPkg(
        name = "NewPresentation",
        label = "New PowerPoint Presentation",
        node_label = "Create new PowerPoint at {{filePath}}",
        description = "Creates a new PowerPoint presentation (.pptx) with one blank slide.",
        icon = "icons/Microsoft_Office_PowerPoint_Logo.png",
        return_type = DataType.STRING,
        return_label = "File Path",
        return_description = "Returns the path of the created PowerPoint file"
)
public class NewPresentation {

    @Execute
    public Value<String> action(
            @Idx(index = "1", type = AttributeType.FILE)
            @Pkg(label = "Save File Path")
            String filePath
    ) throws IOException {

        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Please provide a valid file path.");
        }

        // Ensure .pptx extension
        if (!filePath.toLowerCase().endsWith(".pptx")) {
            filePath = filePath + ".pptx";
        }

        // Create new PowerPoint file
        XMLSlideShow ppt = new XMLSlideShow();
        ppt.createSlide();

        try (FileOutputStream out = new FileOutputStream(filePath)) {
            ppt.write(out);
        }

        return new StringValue(filePath);
    }
}
