package com.auth0.android.jwt;

import androidx.annotation.P;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    @P
    Date a();

    @P
    Boolean asBoolean();

    @P
    Double asDouble();

    @P
    Long asLong();

    @P
    String asString();

    <T> T[] b(Class<T> cls) throws DecodeException;

    <T> List<T> c(Class<T> cls) throws DecodeException;

    @P
    Integer d();
}
