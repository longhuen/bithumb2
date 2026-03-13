package com.raon.gson;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public interface JsonSerializer<T> {
    JsonElement serialize(T t7, Type type, JsonSerializationContext jsonSerializationContext);
}
