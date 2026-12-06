# NilaFresh

**NilaFresh** is an Android application for identifying the freshness level of tilapia fish through eye image analysis.

The application allows users to capture an image using the device camera or select an image from the gallery, adjust the image before analysis, and obtain a freshness classification directly on the device.

## Features

- 📷 Capture images using the device camera
- 🖼️ Select images from the gallery
- 🔍 Zoom and adjust the selected image
- ✂️ Crop the image before classification
- 🤖 On-device image classification
- 📊 Display freshness classification and confidence score
- ⚡ Fast local inference without requiring an internet connection

## Screenshots

### Splash Screen

NilaFresh splash screen displayed when the application is launched.

<p align="center">
  <img width="220" alt="Splash Screen" src="https://github.com/user-attachments/assets/d855c606-87d4-4ee8-bd14-af50bf29d363" />
</p>

---

### Home Screen

The main screen provides information about the application and allows users to start the image analysis process.

<p align="center">
  <img width="220" alt="Home Screen" src="https://github.com/user-attachments/assets/afc9bbae-6254-49fe-8d3f-92cc4c723a2b" />
</p>

---

### Camera Capture

Users can capture a tilapia eye image directly using the device camera.

<p align="center">
  <img width="220" alt="Camera Capture" src="https://github.com/user-attachments/assets/f7787ee4-c47e-4178-b0f7-cd5c7db6c5c8" />
</p>

---

### Gallery Selection

Users can select an existing image from the device gallery as an alternative to capturing a new image.

<p align="center">
  <img width="220" alt="Gallery Selection" src="https://github.com/user-attachments/assets/6c448701-57cd-460b-9527-d8ac4abbd27e" />
</p>

---

### Image Adjustment

Users can adjust the image position, zoom level, and crop area before classification.

<p align="center">
  <img width="220" alt="Image Adjustment" src="https://github.com/user-attachments/assets/0f920692-aa68-4f90-8c41-0c5785974cc6" />
</p>

---

### Classification Result

The application displays the predicted freshness category, confidence score, and result description.

<p align="center">
  <img width="220" alt="Classification Result" src="https://github.com/user-attachments/assets/d4c8d80b-6445-416a-b0f0-1cf7a1284272" />
</p>


## Freshness Classification

NilaFresh provides three freshness categories:

| Class | Description |
|---|---|
| **Sangat Segar** | Fish eye characteristics indicate a very fresh condition |
| **Segar** | Fish eye characteristics indicate a fresh condition |
| **Tidak Segar** | Fish eye characteristics indicate a less fresh condition |

## Technology Stack

- **Kotlin**
- **Jetpack Compose**
- **CameraX**
- **TensorFlow Lite**
- **EfficientNetB0**
- **Navigation Compose**
- **Coil**

The application performs image classification directly on the Android device using a TensorFlow Lite model.

## Model

NilaFresh uses an **EfficientNetB0** image classification model optimized for on-device inference.

The model receives a fish-eye image with an input size of **224 × 224 pixels** and produces a prediction for three freshness classes:

```text
0 → Sangat Segar
1 → Segar
2 → Tidak Segar
```

The trained model is included in the Android project as a TensorFlow Lite model:

```text
app/src/main/assets/efficientnetb0_fish_freshness.tflite
```

### Model Training

The EfficientNetB0 model was developed and evaluated using a dedicated training notebook covering dataset preparation, preprocessing, data augmentation, model training, evaluation, and TensorFlow Lite conversion.

[Training Notebook](./model/training_efficientnetb0.ipynb)

The resulting TensorFlow Lite model is integrated into the Android application for on-device freshness classification.

### Model Performance

The EfficientNetB0 model achieved the following results on the test dataset:

| Metric | Result |
|---|---:|
| Test Accuracy | **81.25%** |
| Macro Precision | **83.85%** |
| Macro Recall | **79.71%** |
| Macro F1-Score | **80.37%** |

These results represent the performance of the model on the test dataset and are provided as a reference for the application component.

## Dataset

The model was trained using the **IKAN NILA Dataset** from Roboflow.

The dataset contains images of tilapia fish eyes divided into three freshness categories:

- Sangat Segar
- Segar
- Tidak Segar

The dataset itself is not included in this repository.

## Project Structure

```text
NilaFresh/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           ├── res/
│           └── assets/
│               └── efficientnetb0_fish_freshness.tflite
├── model/
│   └── training_efficientnetb0.ipynb
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Requirements

To build and run NilaFresh, you need:

- Android Studio
- Android SDK
- Android device or emulator
- Android 7.0 (API 24) or higher

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/dixxyy/NilaFresh.git
```

### 2. Open the project

Open the cloned project using **Android Studio**.

### 3. Sync the project

Allow Android Studio to synchronize the Gradle dependencies.

### 4. Run the application

Connect an Android device with USB debugging enabled or use an Android emulator, then run the application from Android Studio.

## How It Works

The basic application workflow is:

```text
Camera / Gallery
       ↓
Image Selection
       ↓
Crop & Adjustment
       ↓
Image Preprocessing
       ↓
TensorFlow Lite Model
       ↓
Freshness Classification
       ↓
Result & Confidence
```

All image classification is performed locally on the Android device.

## Limitations

NilaFresh is designed specifically for classifying **tilapia fish eye images** into the three available freshness categories.

Images outside the intended object of analysis are outside the scope of the classification system and do not have a dedicated "not a fish eye" class. Therefore, such images may still be mapped to one of the available classes.

The classification result should therefore be considered as an **assistive indication**, rather than a replacement for professional fish freshness assessment.

## Copyright

© 2026 Dicky Saputra. All rights reserved.

This project and its source code are provided for educational and demonstration purposes. No permission is granted to reproduce, modify, distribute, or use the source code for other purposes without prior written permission from the author.
