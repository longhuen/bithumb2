package com.bumptech.glide.load.engine.bitmap_recycle;

import com.xshield.dc;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
class o<K, V> extends TreeMap<K, V> {
    o() {
    }

    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(dc.m996(-61895094));
        for (Map.Entry<K, V> entry : entrySet()) {
            sb.append('{');
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
            sb.append(dc.m992(-874680877));
        }
        if (!isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(dc.m991(-622145762));
        return sb.toString();
    }
}
