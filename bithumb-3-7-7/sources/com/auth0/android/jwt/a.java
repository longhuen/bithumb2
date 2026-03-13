package com.auth0.android.jwt;

import androidx.annotation.P;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class a implements c {
    a() {
    }

    @Override // com.auth0.android.jwt.c
    @P
    public Date a() {
        return null;
    }

    @Override // com.auth0.android.jwt.c
    @P
    public Boolean asBoolean() {
        return null;
    }

    @Override // com.auth0.android.jwt.c
    @P
    public Double asDouble() {
        return null;
    }

    @Override // com.auth0.android.jwt.c
    @P
    public Long asLong() {
        return null;
    }

    @Override // com.auth0.android.jwt.c
    @P
    public String asString() {
        return null;
    }

    @Override // com.auth0.android.jwt.c
    public <T> T[] b(Class<T> cls) throws DecodeException {
        return (T[]) ((Object[]) Array.newInstance((Class<?>) cls, 0));
    }

    @Override // com.auth0.android.jwt.c
    public <T> List<T> c(Class<T> cls) throws DecodeException {
        return Collections.emptyList();
    }

    @Override // com.auth0.android.jwt.c
    @P
    public Integer d() {
        return null;
    }
}
