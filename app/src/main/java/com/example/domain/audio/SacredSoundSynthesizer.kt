package com.example.domain.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Offline procedural PCM audio synthesizer for authentic temple ritual sounds:
 * - Temple Bell (Ghanta) with metallic harmonic overtones
 * - Sacred Conch (Shankh) with resonant breath swell
 * - Aarti Manjira cymbals
 * - Soft meditative Tanpura Sa-Pa drone for background accompaniment
 */
class SacredSoundSynthesizer {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var droneJob: Job? = null
    private var droneTrack: AudioTrack? = null

    private val sampleRate = 22050

    fun playTempleBell() {
        scope.launch {
            val durationSec = 2.4
            val numSamples = (sampleRate * durationSec).toInt()
            val samples = ShortArray(numSamples)
            // Classic Indian brass temple bell inharmonic partials
            val freqs = doubleArrayOf(528.0, 1062.0, 1595.0, 2145.0, 2890.0)
            val amps = doubleArrayOf(0.45, 0.28, 0.16, 0.08, 0.05)
            val decays = doubleArrayOf(1.6, 2.3, 3.1, 4.2, 5.5)

            for (i in 0 until numSamples) {
                val t = i.toDouble() / sampleRate
                val attack = if (t < 0.008) t / 0.008 else 1.0
                var value = 0.0
                for (k in freqs.indices) {
                    val shimmer = 1.0 + 0.04 * sin(2.0 * PI * 4.5 * t)
                    value += amps[k] * exp(-decays[k] * t) * sin(2.0 * PI * freqs[k] * t) * shimmer
                }
                samples[i] = (value * attack * Short.MAX_VALUE * 0.72).toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
            }
            playPcmOneShot(samples)
        }
    }

    fun playShankh() {
        scope.launch {
            val durationSec = 2.6
            val numSamples = (sampleRate * durationSec).toInt()
            val samples = ShortArray(numSamples)
            val baseFreq = 370.0 // Warm F#4 conch resonance

            for (i in 0 until numSamples) {
                val t = i.toDouble() / sampleRate
                val env = when {
                    t < 0.35 -> t / 0.35
                    t > durationSec - 0.55 -> ((durationSec - t) / 0.55).coerceAtLeast(0.0)
                    else -> 1.0
                }
                val vibrato = 1.0 + 0.008 * sin(2.0 * PI * 5.2 * t)
                val f = baseFreq * vibrato
                val value = 0.52 * sin(2.0 * PI * f * t) +
                    0.26 * sin(2.0 * PI * 2.0 * f * t) +
                    0.12 * sin(2.0 * PI * 3.0 * f * t) +
                    0.06 * sin(2.0 * PI * 4.0 * f * t)
                samples[i] = (value * env * Short.MAX_VALUE * 0.55).toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
            }
            playPcmOneShot(samples)
        }
    }

    fun playAartiChime() {
        scope.launch {
            val durationSec = 1.2
            val numSamples = (sampleRate * durationSec).toInt()
            val samples = ShortArray(numSamples)
            for (i in 0 until numSamples) {
                val t = i.toDouble() / sampleRate
                val strike1 = exp(-5.0 * t) * (sin(2 * PI * 1760 * t) + 0.6 * sin(2 * PI * 3520 * t))
                val t2 = (t - 0.35).coerceAtLeast(0.0)
                val strike2 = if (t >= 0.35) exp(-5.5 * t2) * (sin(2 * PI * 2093 * t2) + 0.5 * sin(2 * PI * 4186 * t2)) else 0.0
                val value = 0.32 * (strike1 + strike2)
                samples[i] = (value * Short.MAX_VALUE * 0.55).toInt()
                    .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
            }
            playPcmOneShot(samples)
        }
    }

    fun startTanpuraDrone() {
        if (droneJob?.isActive == true) return
        droneJob = scope.launch {
            runCatching {
                val chunkSec = 2.0
                val numSamples = (sampleRate * chunkSec).toInt()
                val chunk = ShortArray(numSamples)
                // Soft meditative C3 (Sa), G3 (Pa), C4 (Sa) drone
                for (i in 0 until numSamples) {
                    val t = i.toDouble() / sampleRate
                    val wave = 0.35 * sin(2 * PI * 130.81 * t) +
                        0.28 * sin(2 * PI * 196.00 * t) +
                        0.22 * sin(2 * PI * 261.63 * t) +
                        0.08 * sin(2 * PI * 392.00 * t)
                    val pulse = 0.78 + 0.22 * sin(2 * PI * 0.5 * t)
                    chunk[i] = (wave * pulse * Short.MAX_VALUE * 0.14).toInt()
                        .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
                }

                val minBuf = AudioTrack.getMinBufferSize(
                    sampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                ).coerceAtLeast(numSamples * 2)

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(minBuf)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()

                droneTrack = track
                track.play()
                while (isActive) {
                    track.write(chunk, 0, chunk.size)
                }
            }
        }
    }

    fun stopTanpuraDrone() {
        droneJob?.cancel()
        droneJob = null
        runCatching {
            droneTrack?.pause()
            droneTrack?.flush()
            droneTrack?.release()
        }
        droneTrack = null
    }

    private fun playPcmOneShot(samples: ShortArray) {
        runCatching {
            val byteSize = samples.size * 2
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(byteSize)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(samples, 0, samples.size)
            track.play()
            val sleepMs = (samples.size * 1000L / sampleRate) + 120L
            Thread.sleep(sleepMs)
            track.stop()
            track.release()
        }
    }

    fun release() {
        stopTanpuraDrone()
    }
}
