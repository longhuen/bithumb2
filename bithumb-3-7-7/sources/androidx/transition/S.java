package androidx.transition;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f29238b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f29237a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<J> f29239c = new ArrayList<>();

    @Deprecated
    public S() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof S)) {
            return false;
        }
        S s7 = (S) obj;
        return this.f29238b == s7.f29238b && this.f29237a.equals(s7.f29237a);
    }

    public int hashCode() {
        return (this.f29238b.hashCode() * 31) + this.f29237a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f29238b + com.scichart.core.utility.r.f125598a) + "    values:";
        for (String str2 : this.f29237a.keySet()) {
            str = str + "    " + str2 + ": " + this.f29237a.get(str2) + com.scichart.core.utility.r.f125598a;
        }
        return str;
    }

    public S(@NonNull View view) {
        this.f29238b = view;
    }
}
