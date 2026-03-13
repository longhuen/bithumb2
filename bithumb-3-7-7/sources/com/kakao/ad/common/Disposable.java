package com.kakao.ad.common;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.kakao.ad.a.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\bJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/kakao/ad/common/Disposable;", "", "", "dispose", "()V", "", "isDisposed", "()Z", "Companion", "tracker-library_productionRelease"}, k = 1, mv = {1, 4, 0})
public interface Disposable {

    /* JADX INFO: renamed from: com.kakao.ad.a.e$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/ad/common/Disposable$Companion;", "", "()V", "DISPOSED", "Lcom/kakao/ad/common/Disposable;", "getDISPOSED", "()Lcom/kakao/ad/common/Disposable;", "tracker-library_productionRelease"}, k = 1, mv = {1, 1, 13})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f106469a = new a();

        /* JADX INFO: renamed from: com.kakao.ad.a.e$a$a, reason: collision with other inner class name */
        public static final class C0949a implements Disposable {
            C0949a() {
            }

            @Override // com.kakao.ad.common.Disposable
            public void a() {
            }

            @Override // com.kakao.ad.common.Disposable
            public boolean b() {
                return true;
            }
        }

        static {
            new C0949a();
        }

        private a() {
        }
    }

    static {
        a aVar = a.f106469a;
    }

    void a();

    boolean b();
}
