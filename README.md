# NilaFresh

**NilaFresh** is an Android application for classifying the freshness level of tilapia fish based on fish-eye images.

The application allows users to capture an image using the device camera or select an image from the gallery, adjust the image before classification, and obtain the classification result directly on the Android device.

## Features

- 📷 Capture fish-eye images using the device camera
- 🖼️ Select images from the device gallery
- 🔍 Adjust image position and zoom
- ✂️ Crop the image before classification
- 🤖 On-device image classification
- 📊 Display freshness classification and confidence score
- ⚡ Local inference without requiring an internet connection

## Screenshots

### Splash Screen

NilaFresh splash screen displayed when the application is launched.

<p align="center">
  <img width="220" alt="Splash Screen" src="https://github.com/user-attachments/assets/d855c606-87d4-4ee8-bd14-af50bf29d363" />
</p>

---

### Home Screen

The main screen provides information about the application and allows users to start the image classification process.

<p align="center">
  <img width="220" alt="Home Screen" src="https://github.com/user-attachments/assets/afc9bbae-6254-49fe-8d3f-92cc4c723a2b" />
</p>

---

### Camera Screen

Users can capture a tilapia fish-eye image using the device camera or select an existing image from the gallery.

<p align="center">
  <img width="220" alt="Camera Screen" src="https://github.com/user-attachments/assets/f7787ee4-c47e-4178-b0f7-cd5c7db6c5c8" />
</p>

---

### Image Adjustment

Users can adjust the image position and zoom level to place the fish eye within the designated area before classification.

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

NilaFresh uses a fine-tuned **EfficientNetB0** image classification model for on-device inference.

Several CNN architectures were evaluated during the model development process. EfficientNetB0 was selected based on validation performance and subsequently optimized and fine-tuned for the final model.

The final configuration fine-tunes **70 non-BatchNormalization layers**, while BatchNormalization layers remain frozen.

### Model Configuration

| Parameter | Configuration |
|---|---|
| Architecture | EfficientNetB0 |
| Input Size | 224 × 224 × 3 |
| Fine-Tuning | 70 non-BatchNormalization layers |
| Batch Normalization | Frozen |
| Learning Rate | 3e-5 |
| Dropout | 0.1 |
| Number of Classes | 3 |
| Output | Softmax probabilities |

The three output classes are:

```text
0 → Sangat Segar
1 → Segar
2 → Tidak Segar
```

The final TensorFlow Lite model is included in the Android project as:

```text
app/src/main/assets/efficientnetb0_ft70.tflite
```

## Model Development

The model development process consists of the following stages:

1. Dataset preparation and audit
2. Stratified dataset splitting
3. Image preprocessing
4. Data augmentation
5. CNN architecture comparison
6. Model optimization
7. Fine-tuning
8. Final model evaluation
9. TensorFlow Lite conversion
10. Android integration

Several CNN architectures were compared during the experiment. EfficientNetB0 was selected based on validation performance and then optimized through hyperparameter experiments and fine-tuning to obtain the final model.

The final model was evaluated using a reserved test set that was not used during training or model selection.

## Model Performance

The final model was evaluated using **81 test images**.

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

## On-Device Performance

The final TensorFlow Lite model has a file size of **15.97 MB**.

Inference performance was measured on the Android device using **10 official runs after 3 warm-up runs**.

| Measurement | Result |
|---|---:|
| Average | **63.34 ms** |
| Minimum | **58.54 ms** |
| Maximum | **68.14 ms** |

The inference process is performed locally on the Android device and does not require an internet connection.

## Dataset

The model was trained using **The Freshness of the Fish Eyes Dataset (FFE)** from Mendeley Data.

This research uses the *Oreochromis niloticus* subset of the dataset.

**DOI:** `10.17632/xzyx7pbr3w.1`

The subset used in this research consists of **805 fish-eye images** divided into three freshness categories:

| Class | Number of Images |
|---|---:|
| Sangat Segar | 328 |
| Segar | 231 |
| Tidak Segar | 246 |
| **Total** | **805** |

The dataset was divided using a **stratified 70:20:10 split with seed 42**:

| Dataset | Number of Images |
|---|---:|
| Training | 563 |
| Validation | 161 |
| Testing | 81 |
| **Total** | **805** |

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

Validation and test datasets were not augmented.

## Model Development Workflow

The overall model development and implementation workflow is:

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
CNN Architecture Comparison
        ↓
EfficientNetB0 Selection
        ↓
Model Optimization
        ↓
Fine-Tuning
        ↓
Final Model Evaluation
        ↓
TensorFlow Lite Conversion
        ↓
Android Integration
```

EfficientNetB0 was selected based on validation performance from the architecture comparison. The selected architecture was subsequently optimized and fine-tuned before being evaluated once on the reserved test set.

## Application Workflow

The basic application workflow is:

```text
Splash
   ↓
Home
   ↓
Camera / Gallery
   ↓
Image Adjustment
   ↓
Image Preprocessing
   ↓
TensorFlow Lite Model
   ↓
Freshness Classification
   ↓
Result
```

The image classification process is performed locally on the Android device.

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

## Limitations

NilaFresh is designed specifically for classifying **tilapia fish-eye images** into three freshness categories: Sangat Segar, Segar, and Tidak Segar.

The application does not include a dedicated class for images that are not fish-eye images. Therefore, images outside the intended object of analysis may still be classified into one of the available freshness categories.

The classification result should be considered an **assistive indication** based on visual characteristics and should not be considered a replacement for professional fish freshness assessment or laboratory testing.

## Copyright

© 2026 Dicky Saputra. All rights reserved.

This project and its source code are provided for educational and demonstration purposes. No permission is granted to reproduce, modify, distribute, or use the source code for other purposes without prior written permission from the author.
