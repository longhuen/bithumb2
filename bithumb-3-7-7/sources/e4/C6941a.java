package e4;

import android.hardware.Camera;
import android.util.Log;
import com.xshield.dc;

/* JADX INFO: renamed from: e4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6941a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f130459a = "e4.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f130460b = -1;

    private C6941a() {
    }

    public static int a(int i7) {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w(f130459a, dc.m997(-719657939));
            return -1;
        }
        boolean z7 = i7 >= 0;
        if (!z7) {
            i7 = 0;
            while (i7 < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i7, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i7++;
            }
        }
        return i7 < numberOfCameras ? i7 : z7 ? -1 : 0;
    }

    public static Camera b(int i7) {
        int iA = a(i7);
        if (iA == -1) {
            return null;
        }
        return Camera.open(iA);
    }
}
