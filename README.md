# ![Excel Utility Banner](https://upload.wikimedia.org/wikipedia/en/thumb/2/26/Automation_Anywhere_Logo.svg/250px-Automation_Anywhere_Logo.svg.png)
# 🧩 PowerPoint Utility Pack

**PowerPoint Utility Pack** is a collection of Automation Anywhere Bot Commands built using **Java** and **Apache POI** to automate PowerPoint (.pptx) file operations — including creating slides, merging presentations, adding images, and editing slide content.

---

## 🚀 Features

### 🎞️ Slide Management

- **🆕 NewPresentation**  
  Create a new PowerPoint presentation with a blank slide.  
  **Returns:** Path of the created PowerPoint file.

- **📄 CreateBlankSlide**  
  Insert a new blank slide into an existing presentation, or create a new file if it doesn’t exist.  
  **Returns:** PowerPoint file path after adding the slide.

- **🧩 CreateSlideFromLayout**  
  Create a new PowerPoint slide using a predefined layout (e.g., Title, Content, Blank).  
  **Returns:** Updated PowerPoint file path.

- **📋 GetSlideNames**  
  Retrieve all slide names/titles along with the total slide count.  
  **Returns:** A list of slide names and the total count.

---

### 🖼️ Image Operations

- **🖼️ AddImageToSlide**  
  Add an image to a specific slide with optional positioning, scaling, or fill-slide options.  
  **Returns:** Updated PowerPoint file path.

---

### ✏️ Text Editing

- **📝 ReplaceTextInSlide**  
  Replace specific text across shapes or text boxes in a given slide.  
  **Returns:** Updated PowerPoint file path.

- **📊 ReplaceTextInTable**  
  Replace specific text inside table cells within a given slide.  
  **Returns:** Updated PowerPoint file path.

---

### 🧠 Presentation Management

- **🔗 MergePresentations**  
  Merge multiple PowerPoint presentations into a single `.pptx` file.  
  **Returns:** Merged PowerPoint file path.

---

## ⚙️ Technical Details

| Property | Value |
|-----------|--------|
| **Language** | Java |
| **Framework** | Automation Anywhere Bot SDK |
| **Library Used** | Apache POI (org.apache.poi.xslf.usermodel) |
| **Output Type** | `.pptx` |
| **Minimum Java Version** | 11 |

---

## 📦 Example Use Cases

- Automate PowerPoint generation in reports or dashboards
- Replace placeholder text with dynamic business data
- Merge multiple decks for presentations
- Batch insert logos or branding into slides
- Extract slide names for indexing or documentation

---

## 🧰 Commands Overview

| Command | Description |
|----------|--------------|
| `NewPresentation` | Creates a new PowerPoint presentation |
| `CreateBlankSlide` | Adds a new blank slide |
| `CreateSlideFromLayout` | Adds a slide from a predefined layout |
| `GetSlideNames` | Returns list of slide names |
| `AddImageToSlide` | Adds or fills an image in a slide |
| `ReplaceTextInSlide` | Replaces text in slide |
| `ReplaceTextInTable` | Replaces text in table cells |
| `MergePresentations` | Merges multiple PowerPoint files |

---

## 📁 Icon

Each command uses the Microsoft PowerPoint logo:  
`icons/Microsoft_Office_PowerPoint_Logo.png`

---

## 🧑‍💻 Author

**Jyothish S L**  


---

