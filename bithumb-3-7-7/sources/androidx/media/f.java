package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.W;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@W(21)
class f {

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f22964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f22965b;

        a(String str, Bundle bundle) {
            this.f22964a = str;
            this.f22965b = bundle;
        }
    }

    static class b extends MediaBrowserService {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f22966a;

        b(Context context, d dVar) {
            attachBaseContext(context);
            this.f22966a = dVar;
        }

        @Override // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String str, int i7, Bundle bundle) {
            MediaSessionCompat.b(bundle);
            a aVarD = this.f22966a.d(str, i7, bundle == null ? null : new Bundle(bundle));
            if (aVarD == null) {
                return null;
            }
            return new MediaBrowserService.BrowserRoot(aVarD.f22964a, aVarD.f22965b);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
            this.f22966a.i(str, new c<>(result));
        }
    }

    static class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        MediaBrowserService.Result f22967a;

        c(MediaBrowserService.Result result) {
            this.f22967a = result;
        }

        public void a() {
            this.f22967a.detach();
        }

        List<MediaBrowser.MediaItem> b(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void c(T t7) {
            if (t7 instanceof List) {
                this.f22967a.sendResult(b((List) t7));
                return;
            }
            if (!(t7 instanceof Parcel)) {
                this.f22967a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) t7;
            parcel.setDataPosition(0);
            this.f22967a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    public interface d {
        a d(String str, int i7, Bundle bundle);

        void i(String str, c<List<Parcel>> cVar);
    }

    private f() {
    }

    public static Object a(Context context, d dVar) {
        return new b(context, dVar);
    }

    public static void b(Object obj, String str) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str);
    }

    public static IBinder c(Object obj, Intent intent) {
        return ((MediaBrowserService) obj).onBind(intent);
    }

    public static void d(Object obj) {
        ((MediaBrowserService) obj).onCreate();
    }

    public static void e(Object obj, Object obj2) {
        ((MediaBrowserService) obj).setSessionToken((MediaSession.Token) obj2);
    }
}
