package com.google.android.play.core.assetpacks;

import android.os.ParcelFileDescriptor;
import com.google.android.play.core.internal.InterfaceC6438p0;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.google.android.play.core.assetpacks.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6321f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC6438p0 f100710a;

    C6321f0(InterfaceC6438p0 interfaceC6438p0) {
        this.f100710a = interfaceC6438p0;
    }

    final InputStream a(int i7, String str, String str2, int i8) {
        try {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) com.google.android.play.core.tasks.f.a(((a2) this.f100710a.zza()).c(i7, str, str2, i8));
            if (parcelFileDescriptor == null || parcelFileDescriptor.getFileDescriptor() == null) {
                throw new C6371w0(String.format("Corrupted ParcelFileDescriptor, session %s packName %s sliceId %s, chunkNumber %s", Integer.valueOf(i7), str, str2, Integer.valueOf(i8)), i7);
            }
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        } catch (InterruptedException e7) {
            throw new C6371w0("Extractor was interrupted while waiting for chunk file.", e7, i7);
        } catch (ExecutionException e8) {
            throw new C6371w0(String.format("Error opening chunk file, session %s packName %s sliceId %s, chunkNumber %s", Integer.valueOf(i7), str, str2, Integer.valueOf(i8)), e8, i7);
        }
    }
}
