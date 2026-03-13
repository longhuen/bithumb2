package y4;

import com.posicube.face.core.DetectedFace;
import com.posicube.face.core.FaceDetectorEngine;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f160979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f160980b;

    public b(String str) {
        this.f160980b = str;
        FaceDetectorEngine.e();
        this.f160979a = FaceDetectorEngine.c(this.f160980b);
    }

    public void a() {
        FaceDetectorEngine.f(this.f160979a);
    }

    public DetectedFace b(String str, String str2, int i7, int i8, int i9) {
        DetectedFace detectedFace = new DetectedFace();
        if (!FaceDetectorEngine.d()) {
            return detectedFace;
        }
        long j7 = this.f160979a;
        return j7 == 0 ? detectedFace : FaceDetectorEngine.a(j7, str, str2, i7, i8, i9);
    }

    public DetectedFace c(byte[] bArr, ArrayList<Byte> arrayList, int i7, int i8, int i9) {
        DetectedFace detectedFace = new DetectedFace();
        if (!FaceDetectorEngine.d()) {
            return detectedFace;
        }
        long j7 = this.f160979a;
        return j7 == 0 ? detectedFace : FaceDetectorEngine.b(j7, bArr, arrayList, i7, i8, i9);
    }
}
