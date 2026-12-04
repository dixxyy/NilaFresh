package com.example.nilafresh.ui.navigation

import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import com.example.nilafresh.ui.screen.camera.CameraScreen
import com.example.nilafresh.ui.screen.crop.CropScreen
import com.example.nilafresh.ui.screen.home.HomeScreen
import com.example.nilafresh.ui.screen.processing.ProcessingScreen
import com.example.nilafresh.ui.screen.splash.SplashScreen
import com.example.nilafresh.ui.screen.result.ResultScreen
import com.example.nilafresh.FishFreshnessClassifier

@Composable
fun NilaFreshNavGraph(
    navController: NavHostController
) {
    var selectedImageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    var croppedBitmap by remember {
        mutableStateOf<Bitmap?>(null)
    }

    var prediction by remember {
        mutableStateOf<FishFreshnessClassifier.Prediction?>(null)
    }

    NavHost(
        navController = navController,
        startDestination = NilaFreshRoute.Splash.route,
        enterTransition = {
            fadeIn(
                animationSpec = tween(250)
            )
        },
        exitTransition = {
            fadeOut(
                animationSpec = tween(200)
            )
        }
    ) {

        composable(NilaFreshRoute.Splash.route) {

            SplashScreen(
                onSplashFinished = {

                    navController.navigate(
                        NilaFreshRoute.Home.route
                    ) {
                        popUpTo(
                            NilaFreshRoute.Splash.route
                        ) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(NilaFreshRoute.Home.route) {

            HomeScreen(
                onStart = {
                    navController.navigate(
                        NilaFreshRoute.Camera.route
                    )
                }
            )
        }

        composable(NilaFreshRoute.Camera.route) {

            CameraScreen(
                onPhotoCaptured = { uri ->

                    selectedImageUri = uri

                    navController.navigate(
                        NilaFreshRoute.Crop.route
                    )
                },

                onGallerySelected = { uri ->

                    selectedImageUri = uri

                    navController.navigate(
                        NilaFreshRoute.Crop.route
                    )
                },

                onClose = {
                    navController.popBackStack()
                }
            )
        }

        composable(NilaFreshRoute.Crop.route) {

            CropScreen(
                imageUri = selectedImageUri,

                onCropConfirmed = { bitmap ->

                    croppedBitmap = bitmap

                    navController.navigate(
                        NilaFreshRoute.Processing.route
                    )
                },

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(NilaFreshRoute.Processing.route) {

            ProcessingScreen(
                imageBitmap = croppedBitmap,

                onPredictionReady = { result ->

                    prediction = result

                    navController.navigate(
                        NilaFreshRoute.Result.route
                    ) {
                        popUpTo(
                            NilaFreshRoute.Processing.route
                        ) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(NilaFreshRoute.Result.route) {
            val result = prediction

            if (result != null) {
                ResultScreen(
                    imageBitmap = croppedBitmap,
                    prediction = result,
                    onTryAgain = {
                        croppedBitmap = null
                        prediction = null
                        selectedImageUri = null

                        navController.navigate(
                            NilaFreshRoute.Home.route
                        ) {
                            popUpTo(NilaFreshRoute.Home.route) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }
    }
}