package androidx.databinding;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface y<T> extends List<T> {

    public static abstract class a<T extends y> {
        public abstract void a(T sender);

        public abstract void f(T sender, int positionStart, int itemCount);

        public abstract void g(T sender, int positionStart, int itemCount);

        public abstract void h(T sender, int fromPosition, int toPosition, int itemCount);

        public abstract void i(T sender, int positionStart, int itemCount);
    }

    void I1(a<? extends y<T>> callback);

    void Yb(a<? extends y<T>> callback);
}
