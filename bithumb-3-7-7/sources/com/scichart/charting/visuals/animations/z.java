package com.scichart.charting.visuals.animations;

import com.scichart.core.model.FloatValues;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class z {
    public static void a(FloatValues floatValues, FloatValues floatValues2) {
        floatValues2.clear();
        floatValues2.add(floatValues.getItemsArray(), 0, floatValues.size());
    }

    public static void b(FloatValues floatValues, float f7) {
        Arrays.fill(floatValues.getItemsArray(), 0, floatValues.size(), f7);
    }

    public static void c(FloatValues floatValues, float f7) {
        float[] itemsArray = floatValues.getItemsArray();
        int size = floatValues.size();
        for (int i7 = 0; i7 < size; i7++) {
            itemsArray[i7] = itemsArray[i7] + f7;
        }
    }

    public static void d(FloatValues floatValues, FloatValues floatValues2, float f7) {
        float[] itemsArray = floatValues.getItemsArray();
        int size = floatValues2.size();
        for (int i7 = 0; i7 < size; i7++) {
            itemsArray[i7] = itemsArray[i7] + (floatValues2.get(i7) * f7);
        }
    }

    public static void e(FloatValues floatValues, float f7) {
        float[] itemsArray = floatValues.getItemsArray();
        int size = floatValues.size();
        for (int i7 = 0; i7 < size; i7++) {
            float f8 = itemsArray[i7];
            itemsArray[i7] = f8 + (f7 - f8);
        }
    }
}
