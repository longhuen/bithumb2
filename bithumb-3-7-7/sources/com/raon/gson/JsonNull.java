package com.raon.gson;

/* JADX INFO: loaded from: classes4.dex */
public final class JsonNull extends JsonElement {
    public static final JsonNull INSTANCE = new JsonNull();

    @Deprecated
    public JsonNull() {
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof JsonNull);
    }

    public int hashCode() {
        return JsonNull.class.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.raon.gson.JsonElement
    public JsonNull deepCopy() {
        return INSTANCE;
    }
}
