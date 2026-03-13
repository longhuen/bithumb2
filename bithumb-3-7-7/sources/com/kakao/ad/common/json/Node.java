package com.kakao.ad.common.json;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Node {
    protected HashMap<String, a> fields;

    Node() {
        a(this);
    }

    void a(Node node) {
        try {
            this.fields = new HashMap<>();
            for (Field field : node.getClass().getFields()) {
                String name = field.getName();
                if (name != null && a(name)) {
                    Class<?> type = field.getType();
                    if (Iterable.class.isAssignableFrom(type)) {
                        this.fields.put(field.getName(), new a(name, (Class) ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0], type));
                    } else {
                        this.fields.put(field.getName(), new a(name, type));
                    }
                }
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f106551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f106552b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f106553c;

        a(String str, Class cls, Class cls2) {
            this.f106551a = str;
            this.f106553c = Node.class.isAssignableFrom(cls);
        }

        a(String str, Class cls) {
            this.f106551a = str;
            this.f106553c = Node.class.isAssignableFrom(cls);
        }
    }

    public JSONObject a() throws IllegalAccessException, JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Field field : getClass().getFields()) {
            String name = field.getName();
            if (this.fields.containsKey(name) && a(name)) {
                field.setAccessible(true);
                a aVar = this.fields.get(name);
                Object obj = field.get(this);
                if (obj != null) {
                    if (aVar.f106552b) {
                        Iterable iterable = (Iterable) obj;
                        JSONArray jSONArray = new JSONArray();
                        if (aVar.f106553c) {
                            Iterator it = iterable.iterator();
                            while (it.hasNext()) {
                                jSONArray.put(((Node) it.next()).a());
                            }
                        } else {
                            Iterator it2 = iterable.iterator();
                            while (it2.hasNext()) {
                                jSONArray.put(it2.next());
                            }
                        }
                        jSONObject.put(aVar.f106551a, jSONArray);
                    } else if (aVar.f106553c) {
                        jSONObject.put(aVar.f106551a, ((Node) obj).a());
                    } else {
                        jSONObject.put(aVar.f106551a, obj.toString());
                    }
                }
            }
        }
        return jSONObject;
    }

    private boolean a(String str) {
        return (str.startsWith("_") || "fields".equals(str) || "$change".equals(str) || "serialVersionUID".equals(str)) ? false : true;
    }
}
