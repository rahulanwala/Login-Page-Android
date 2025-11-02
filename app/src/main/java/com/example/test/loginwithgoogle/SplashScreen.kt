package com.example.test.loginwithgoogle

import android.animation.ObjectAnimator
import android.view.View
import android.view.animation.OvershootInterpolator
import androidx.core.animation.doOnEnd
import androidx.core.splashscreen.SplashScreen

fun setupAnimatedSplashScreen(
    splashScreen: SplashScreen,
    viewModel: MainViewModel
) {
    splashScreen.apply {
        setKeepOnScreenCondition {
            !viewModel.isReady.value
        }
        setOnExitAnimationListener { screen ->
            val zoomX = ObjectAnimator.ofFloat(
                screen.iconView,
                View.SCALE_X,
                0.4f,
                0.0f
            )
            zoomX.interpolator = OvershootInterpolator()
            zoomX.duration = 500L
            zoomX.doOnEnd { screen.remove() }

            val zoomY = ObjectAnimator.ofFloat(
                screen.iconView,
                View.SCALE_Y,
                0.4f,
                0.0f
            )
            zoomY.interpolator = OvershootInterpolator()
            zoomY.duration = 500L
            zoomY.doOnEnd { screen.remove() }

            zoomX.start()
            zoomY.start()
        }
    }
}