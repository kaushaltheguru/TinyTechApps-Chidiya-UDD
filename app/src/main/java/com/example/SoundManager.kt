package com.example

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Handles all offline sound effects and tactile haptic vibrations for Chidiya Udd.
 *
 * Uses Android's built-in [ToneGenerator] for zero-asset audio cues and [Vibrator] /
 * [VibratorManager] for responsive physical feedback on player taps and round outcomes.
 */
class SoundManager(context: Context) {

    private val applicationContext: Context = context.applicationContext

    // Dedicated scope for short multi-tone sequences (e.g., celebratory victory fanfare)
    private val audioScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    // ToneGenerator can occasionally fail on headless/muted devices, so initialize defensively
    private var toneGenerator: ToneGenerator? = createToneGeneratorSafely()

    private val vibrator: Vibrator? = resolveVibrator(applicationContext)

    private fun createToneGeneratorSafely(): ToneGenerator? {
        return try {
            ToneGenerator(AudioManager.STREAM_MUSIC, 85)
        } catch (exception: RuntimeException) {
            null
        }
    }

    @Suppress("DEPRECATION")
    private fun resolveVibrator(context: Context): Vibrator? {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager =
                    context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vibratorManager?.defaultVibrator
            } else {
                context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
        } catch (exception: Exception) {
            null
        }
    }

    /**
     * Crisp short beep + light vibration when a player taps their zone.
     */
    fun playTapFeedback(enabled: Boolean) {
        if (!enabled) return
        playToneSafely(ToneGenerator.TONE_PROP_BEEP, 60)
        vibrateSafely(durationMs = 25L, amplitude = 110)
    }

    /**
     * Bright affirmative ding + crisp celebratory pulse for a fast, correct flying tap.
     */
    fun playCorrectDing(enabled: Boolean) {
        if (!enabled) return
        audioScope.launch {
            playToneSafely(ToneGenerator.TONE_PROP_ACK, 120)
            delay(130L)
            playToneSafely(ToneGenerator.TONE_PROP_BEEP2, 140)
        }
        vibrateSafely(durationMs = 55L, amplitude = 180)
    }

    /**
     * Distinct low buzzer + longer warning buzz when a player mistakenly taps a non-flying item.
     */
    fun playWrongBuzzer(enabled: Boolean) {
        if (!enabled) return
        playToneSafely(ToneGenerator.TONE_PROP_NACK, 280)
        vibratePatternSafely(timings = longArrayOf(0L, 90L, 50L, 120L))
    }

    /**
     * Soft neutral chime when both players successfully hold on a non-flying item or round times out.
     */
    fun playGoodHoldChime(enabled: Boolean) {
        if (!enabled) return
        playToneSafely(ToneGenerator.TONE_PROP_PROMPT, 120)
        vibrateSafely(durationMs = 30L, amplitude = 80)
    }

    /**
     * Upbeat multi-note ascending fanfare + festive double-pulse vibration on match victory.
     */
    fun playVictoryFanfare(enabled: Boolean) {
        if (!enabled) return
        audioScope.launch {
            playToneSafely(ToneGenerator.TONE_DTMF_1, 120)
            delay(135L)
            playToneSafely(ToneGenerator.TONE_DTMF_5, 120)
            delay(135L)
            playToneSafely(ToneGenerator.TONE_DTMF_9, 140)
            delay(155L)
            playToneSafely(ToneGenerator.TONE_PROP_BEEP2, 260)
        }
        vibratePatternSafely(timings = longArrayOf(0L, 70L, 60L, 70L, 60L, 160L))
    }

    private fun playToneSafely(toneType: Int, durationMs: Int) {
        try {
            if (toneGenerator == null) {
                toneGenerator = createToneGeneratorSafely()
            }
            toneGenerator?.startTone(toneType, durationMs)
        } catch (exception: RuntimeException) {
            // Silently ignore on devices where audio hardware is unavailable
        }
    }

    @Suppress("DEPRECATION")
    private fun vibrateSafely(durationMs: Long, amplitude: Int) {
        val activeVibrator = vibrator ?: return
        if (!activeVibrator.hasVibrator()) return
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                activeVibrator.vibrate(
                    VibrationEffect.createOneShot(durationMs, amplitude.coerceIn(1, 255))
                )
            } else {
                activeVibrator.vibrate(durationMs)
            }
        } catch (exception: Exception) {
            // Ignore vibration failures on unsupported devices
        }
    }

    @Suppress("DEPRECATION")
    private fun vibratePatternSafely(timings: LongArray) {
        val activeVibrator = vibrator ?: return
        if (!activeVibrator.hasVibrator()) return
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                activeVibrator.vibrate(VibrationEffect.createWaveform(timings, -1))
            } else {
                activeVibrator.vibrate(timings, -1)
            }
        } catch (exception: Exception) {
            // Ignore vibration failures on unsupported devices
        }
    }

    /**
     * Releases underlying ToneGenerator resources and cancels pending audio coroutines.
     */
    fun release() {
        audioScope.cancel()
        try {
            toneGenerator?.release()
        } catch (exception: Exception) {
            // No-op during teardown
        } finally {
            toneGenerator = null
        }
    }
}
