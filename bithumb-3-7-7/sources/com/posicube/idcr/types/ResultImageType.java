package com.posicube.idcr.types;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public enum ResultImageType {
    CROP(0),
    CROP_MASK(1),
    FULL(2),
    FACE(5),
    FACE_400(6),
    FULL_MASK(7),
    EXTRA(255);

    private static final Map<CardType, ResultImageType[]> cardTypeMap;
    private int value;

    static {
        ResultImageType resultImageType = CROP;
        ResultImageType resultImageType2 = CROP_MASK;
        ResultImageType resultImageType3 = FACE;
        ResultImageType resultImageType4 = FULL_MASK;
        HashMap map = new HashMap();
        cardTypeMap = map;
        map.put(CardType.ID, new ResultImageType[]{resultImageType, resultImageType2, resultImageType3, resultImageType4});
        map.put(CardType.DRIVER, new ResultImageType[]{resultImageType, resultImageType2, resultImageType3, resultImageType4});
        map.put(CardType.RESIDENCE, new ResultImageType[]{resultImageType, resultImageType2, resultImageType3, resultImageType4});
        map.put(CardType.RESIDENCE_BACK, new ResultImageType[]{resultImageType});
        map.put(CardType.PASSPORT, new ResultImageType[]{resultImageType, resultImageType2, resultImageType3, resultImageType4});
        map.put(CardType.GIRO, new ResultImageType[0]);
        map.put(CardType.CAPTURE, new ResultImageType[]{resultImageType});
        map.put(CardType.BARCODE, new ResultImageType[0]);
        map.put(CardType.DOCUMENT, new ResultImageType[0]);
        map.put(CardType.CREDIT, new ResultImageType[]{resultImageType, resultImageType4});
        map.put(CardType.VID, new ResultImageType[]{resultImageType, resultImageType2, resultImageType3, resultImageType4});
        map.put(CardType.VIETNAM_ID, new ResultImageType[]{resultImageType, resultImageType2, resultImageType3, resultImageType4});
        map.put(CardType.ACCOUNT, new ResultImageType[0]);
        map.put(CardType.DRIVER_BACK, new ResultImageType[]{resultImageType});
        map.put(CardType.ESIM, new ResultImageType[0]);
        map.put(CardType.WELFARE_A, new ResultImageType[]{resultImageType, resultImageType2, resultImageType3, resultImageType4});
        map.put(CardType.WELFARE_B, new ResultImageType[]{resultImageType, resultImageType3});
        map.put(CardType.UNKNOWN, new ResultImageType[0]);
    }

    ResultImageType(int i7) {
        this.value = i7;
    }

    public static ResultImageType[] getAvailableTypes(CardType cardType) {
        Map<CardType, ResultImageType[]> map = cardTypeMap;
        if (map != null && map.containsKey(cardType)) {
            return map.get(cardType);
        }
        return null;
    }

    public int value() {
        return this.value;
    }

    public static ResultImageType valueOf(int i7) {
        for (ResultImageType resultImageType : values()) {
            if (resultImageType.value() == i7) {
                return resultImageType;
            }
        }
        throw new IllegalArgumentException();
    }
}
