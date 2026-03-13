package com.google.zxing.client.android;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Vibrator;
import android.util.Log;
import com.google.zxing.client.android.h;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f103514d = "b";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f103515e = 0.1f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f103516f = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f103517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f103518b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f103519c = false;

    class a implements MediaPlayer.OnCompletionListener {
        a() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
    }

    /* JADX INFO: renamed from: com.google.zxing.client.android.b$b, reason: collision with other inner class name */
    class C0931b implements MediaPlayer.OnErrorListener {
        C0931b() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i7, int i8) {
            Log.w(b.f103514d, "Failed to beep " + i7 + ", " + i8);
            mediaPlayer.stop();
            mediaPlayer.release();
            return true;
        }
    }

    public b(Activity activity) {
        activity.setVolumeControlStream(3);
        this.f103517a = activity.getApplicationContext();
    }

    public boolean b() {
        return this.f103518b;
    }

    public boolean c() {
        return this.f103519c;
    }

    public MediaPlayer d() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioStreamType(3);
        mediaPlayer.setOnCompletionListener(new a());
        mediaPlayer.setOnErrorListener(new C0931b());
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f103517a.getResources().openRawResourceFd(h.e.f103612a);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                mediaPlayer.start();
                return mediaPlayer;
            } catch (Throwable th) {
                assetFileDescriptorOpenRawResourceFd.close();
                throw th;
            }
        } catch (IOException e7) {
            Log.w(f103514d, e7);
            mediaPlayer.release();
            return null;
        }
    }

    public synchronized void e() {
        try {
            if (this.f103518b) {
                d();
            }
            if (this.f103519c) {
                ((Vibrator) this.f103517a.getSystemService("vibrator")).vibrate(200L);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void f(boolean z7) {
        this.f103518b = z7;
    }

    public void g(boolean z7) {
        this.f103519c = z7;
    }
}
