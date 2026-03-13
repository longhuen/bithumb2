package com.btckorea.bithumb.native_.data.entities.ticker;

import androidx.core.app.F;
import com.xshield.dc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/btckorea/bithumb/native_/data/entities/ticker/ServiceType;", "", F.f17332Q0, "Lcom/btckorea/bithumb/native_/data/entities/ticker/ServiceCode;", "content", "<init>", "(Lcom/btckorea/bithumb/native_/data/entities/ticker/ServiceCode;Ljava/lang/Object;)V", "getService", "()Lcom/btckorea/bithumb/native_/data/entities/ticker/ServiceCode;", "setService", "(Lcom/btckorea/bithumb/native_/data/entities/ticker/ServiceCode;)V", "getContent", "()Ljava/lang/Object;", "setContent", "(Ljava/lang/Object;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServiceType {

    @Nullable
    private Object content;

    @NotNull
    private ServiceCode service;

    public ServiceType(@NotNull ServiceCode serviceCode, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(serviceCode, dc.m986(1246165800));
        this.service = serviceCode;
        this.content = obj;
    }

    public static /* synthetic */ ServiceType copy$default(ServiceType serviceType, ServiceCode serviceCode, Object obj, int i7, Object obj2) {
        if ((i7 & 1) != 0) {
            serviceCode = serviceType.service;
        }
        if ((i7 & 2) != 0) {
            obj = serviceType.content;
        }
        return serviceType.copy(serviceCode, obj);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ServiceCode getService() {
        return this.service;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getContent() {
        return this.content;
    }

    @NotNull
    public final ServiceType copy(@NotNull ServiceCode service, @Nullable Object content) {
        Intrinsics.checkNotNullParameter(service, "service");
        return new ServiceType(service, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceType)) {
            return false;
        }
        ServiceType serviceType = (ServiceType) other;
        return this.service == serviceType.service && Intrinsics.g(this.content, serviceType.content);
    }

    @Nullable
    public final Object getContent() {
        return this.content;
    }

    @NotNull
    public final ServiceCode getService() {
        return this.service;
    }

    public int hashCode() {
        int iHashCode = this.service.hashCode() * 31;
        Object obj = this.content;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final void setContent(@Nullable Object obj) {
        this.content = obj;
    }

    public final void setService(@NotNull ServiceCode serviceCode) {
        Intrinsics.checkNotNullParameter(serviceCode, dc.m991(-622296826));
        this.service = serviceCode;
    }

    @NotNull
    public String toString() {
        return dc.m990(1112540865) + this.service + dc.m991(-622659506) + this.content + ")";
    }
}
