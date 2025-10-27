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
        name = "CreateSlideFromLayout",
        label = "Create Slide From Layout",
        node_label = "Create {{layoutType}} slide in {{filePath}}",
        description = "Creates a new PowerPoint slide from a predefined layout (Title, Content, Blank, etc.)",
        icon = "icons/Microsoft_Office_PowerPoint_Logo.png",
        return_type = DataType.STRING,
        return_label = "PowerPoint File Path",
        return_description = "Returns the path of the PowerPoint file after creating the slide"
)
public class CreateSlideFromLayout {

    @Execute
    public Value<String> action(
            @Idx(index = "1", type = AttributeType.FILE)
            @Pkg(label = "PowerPoint File Path", description = "Full path to the PowerPoint (.pptx) file to create or update")
            String filePath,

            @Idx(index = "2", type = AttributeType.TEXT)
            @Pkg(label = "Layout Type", description = "Enter layout type such as TITLE, TITLE_AND_CONTENT, BLANK, SECTION_HEADER, TWO_CONTENT, etc.")
            String layoutType,

            @Idx(index = "3", type = AttributeType.TEXT)
            @Pkg(label = "Title Text", description = "Text for the title placeholder (if applicable)")
            String titleText,

            @Idx(index = "4", type = AttributeType.TEXT)
            @Pkg(label = "Content Text", description = "Text for the content/body placeholder (if applicable)")
            String contentText
    ) throws IOException {

        File file = new File(filePath);
        XMLSlideShow ppt;

        // Create or load PowerPoint file
        if (file.exists()) {
            try (FileInputStream fis = new FileInputStream(file)) {
                ppt = new XMLSlideShow(fis);
            }
        } else {
            ppt = new XMLSlideShow();
        }

        // Get first slide master and layout
        XSLFSlideMaster master = ppt.getSlideMasters().get(0);
        SlideLayout chosenLayout;

        try {
            chosenLayout = SlideLayout.valueOf(layoutType.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid layout type: " + layoutType
                    + ". Example valid layouts: TITLE, TITLE_AND_CONTENT, BLANK, SECTION_HEADER");
        }

        XSLFSlideLayout layout = master.getLayout(chosenLayout);
        XSLFSlide slide = ppt.createSlide(layout);

        // Fill title if exists
        if (titleText != null && !titleText.trim().isEmpty()) {
            XSLFTextShape title = slide.getPlaceholder(0);
            if (title != null) title.setText(titleText);
        }

        // Fill content/body if exists
        if (contentText != null && !contentText.trim().isEmpty()) {
            XSLFTextShape body = slide.getPlaceholder(1);
            if (body != null) {
                body.clearText();
                for (String line : contentText.split("\\r?\\n")) {
                    body.addNewTextParagraph().addNewTextRun().setText(line);
                }
            }
        }

        // Save
        try (FileOutputStream out = new FileOutputStream(filePath)) {
            ppt.write(out);
        }

        ppt.close();

        return new StringValue(filePath);
    }
}
