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
        name = "CreateBlankSlide",
        label = "Create Blank Slide",
        node_label = "Create blank slide in {{filePath}}",
        description = "Creates a new PowerPoint file if it doesn't exist, or inserts a blank slide at a given position.",
        icon = "icons/Microsoft_Office_PowerPoint_Logo.png",
        return_type = DataType.STRING,
        return_label = "PowerPoint File Path",
        return_description = "Returns the path of the PowerPoint file after adding the slide"
)
public class CreateBlankSlide {

    @Execute
    public Value<String> action(
            @Idx(index = "1", type = AttributeType.FILE)
            @Pkg(label = "PowerPoint File Path")
            String filePath,

            @Idx(index = "2", type = AttributeType.NUMBER)
            @Pkg(label = "Insert After Slide Number (optional)", description = "If empty, slide will be appended at the end")
            Double slideIndex // ✅ This is optional (can be null)
    ) throws IOException {

        File file = new File(filePath);
        XMLSlideShow ppt;

        // Load or create PowerPoint file
        if (file.exists()) {
            try (FileInputStream fis = new FileInputStream(file)) {
                ppt = new XMLSlideShow(fis);
            }
        } else {
            ppt = new XMLSlideShow();
        }

        // Create blank slide layout
        XSLFSlideMaster master = ppt.getSlideMasters().get(0);
        XSLFSlideLayout blankLayout = master.getLayout(SlideLayout.BLANK);
        XSLFSlide newSlide = ppt.createSlide(blankLayout);

        // Insert slide at given position if provided
        if (slideIndex != null && slideIndex > 0 && slideIndex < ppt.getSlides().size()) {
            int insertPos = slideIndex.intValue();
            ppt.getSlides().remove(newSlide);
            ppt.getSlides().add(insertPos, newSlide);
        }

        // Save file
        try (FileOutputStream out = new FileOutputStream(filePath)) {
            ppt.write(out);
        }

        ppt.close();
        return new StringValue(filePath);
    }
}
