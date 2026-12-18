# NilaFresh

**NilaFresh** is an Android application for identifying the freshness level of tilapia fish through fish-eye image analysis.

The application allows users to capture an image using the device camera or select an image from the gallery, adjust the image before analysis, and obtain a freshness classification directly on the Android device.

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
| **Sangat Segar** | Fish-eye characteristics indicate a very fresh condition |
| **Segar** | Fish-eye characteristics indicate a fresh condition |
| **Tidak Segar** | Fish-eye characteristics indicate a less fresh condition |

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

The final model was fine-tuned by unfreezing **70 non-BatchNormalization layers**, while BatchNormalization layers were kept frozen.

### Model Configuration

| Parameter | Configuration |
|---|---|
| Architecture | EfficientNetB0 |
| Input Size | 224 × 224 pixels |
| Fine-Tuning | 70 non-BatchNormalization layers |
| Batch Normalization | Frozen |
| Learning Rate | 3e-5 |
| Number of Classes | 3 |
| Output | Softmax probabilities |

The three output classes are:

```text
0 → Sangat Segar
1 → Segar
2 → Tidak Segar
```

The trained TensorFlow Lite model is included in the Android project as:

```text
app/src/main/assets/efficientnetb0_ft70.tflite
```

### Model Training

The model development process consists of:

1. Dataset preparation and audit
2. Stratified dataset splitting
3. Image preprocessing
4. Data augmentation
5. Comparison of CNN architectures
6. EfficientNetB0 hyperparameter optimization
7. EfficientNetB0 fine-tuning
8. Model evaluation
9. TensorFlow Lite conversion

The training and experimentation files are provided in the `model/` directory.

### Model Performance

The final model was evaluated using **81 test images** that were not used during model training or model selection.

| Metric | Result |
|---|---:|
| Test Accuracy | **76.54%** |
| Macro Precision | **79.23%** |
| Macro Recall | **76.47%** |
| Macro F1-Score | **76.47%** |
| Test Loss | **0.7250** |

### Per-Class Performance

| Class | Precision | Recall | F1-Score | Support |
|---|---:|---:|---:|---:|
| Sangat Segar | 83.87% | 78.79% | 81.25% | 33 |
| Segar | 59.38% | 82.61% | 69.09% | 23 |
| Tidak Segar | 94.44% | 68.00% | 79.07% | 25 |

### On-Device Performance

The TensorFlow Lite model has a file size of **15.97 MB**.

Inference time was measured using **10 official runs after 3 warm-up runs**.

| Measurement | Result |
|---|---:|
| Average | **63.34 ms** |
| Minimum | **58.54 ms** |
| Maximum | **68.14 ms** |

## Dataset

The model was trained using **The Freshness of the Fish Eyes Dataset (FFE)** from Mendeley Data.

The research uses the *Oreochromis niloticus* subset of the dataset. The original dataset is available at:

**DOI:** `10.17632/xzyx7pbr3w.1`

The subset used in this research consists of **805 fish-eye images** divided into three freshness categories:

- Sangat Segar: 328 images
- Segar: 231 images
- Tidak Segar: 246 images

The dataset was divided using a **stratified 70:20:10 split with seed 42**:

- Training: 563 images
- Validation: 161 images
- Testing: 81 images

The dataset itself is not included in this repository.

## Data Preprocessing

All input images are resized to:

```text
224 × 224 × 3
```

Data augmentation was applied only to the training data using:

- Horizontal flip
- Rotation up to ±10°
- Zoom up to ±10%
- Translation up to ±10%

The validation and test datasets were not augmented.

## Model Development

The model development process involved several stages:

```text
Dataset Preparation
        ↓
Dataset Audit
        ↓
Stratified Dataset Split
        ↓
Image Preprocessing
        ↓
Data Augmentation
        ↓
Architecture Comparison
        ↓
EfficientNetB0 Optimization
        ↓
Fine-Tuning
        ↓
Final Model Evaluation
        ↓
TensorFlow Lite Conversion
        ↓
Android Integration
```

The final EfficientNetB0 model was selected based on validation performance and subsequently evaluated once on the reserved test set.

## Project Structure

```text
NilaFresh/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           ├── res/
│           └── assets/
│               └── efficientnetb0_ft70.tflite
├── model/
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

NilaFresh is designed specifically for classifying **tilapia fish-eye images** into the three available freshness categories.

Images outside the intended object of analysis are outside the scope of the classification system and do not have a dedicated **"not a fish eye"** class. Therefore, such images may still be mapped to one of the available freshness classes.

The classification result should therefore be considered as an **assistive indication**, rather than a replacement for professional fish freshness assessment.

## Copyright

© 2026 Dicky Saputra. All rights reserved.

This project and its source code are provided for educational and demonstration purposes. No permission is granted to reproduce, modify, distribute, or use the source code for other purposes without prior written permission from the author.
