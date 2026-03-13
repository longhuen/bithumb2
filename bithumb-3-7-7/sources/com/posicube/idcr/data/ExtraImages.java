package com.posicube.idcr.data;

import com.raonsecure.oms.auth.o.oms_ub;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class ExtraImages {
    public static final String CROP_MARGIN_IMAGE = "crop_margin_image";
    public static final String FACE_MARGIN_IMAGE = "face_margin_image";
    public static final String FULL_FRAME_MASK_IMAGE = "full_frame_mask_image";
    public static final String MASKED_CROP_MARGIN_IMAGE = "masked_crop_margin_image";

    public static ExtraOptions getCropMarginImageOption(int i7, int i8, float f7, boolean z7) {
        ExtraOptions extraOptions = new ExtraOptions(z7 ? dc.m985(-85982796) : dc.m990(1112002673));
        extraOptions.addOption(dc.m991(-621524986), Integer.toString(i7));
        extraOptions.addOption(oms_ub.f122559o, Integer.toString(i8));
        extraOptions.addOption("ratio", Float.toString(f7));
        extraOptions.addOption("mask", Boolean.toString(z7));
        return extraOptions;
    }

    public static ExtraOptions getFaceMarginImageOption(float f7) {
        ExtraOptions extraOptions = new ExtraOptions(dc.m992(-876354229));
        extraOptions.addOption(dc.m990(1113032057), Float.toString(f7));
        return extraOptions;
    }

    public static ExtraOptions getFullFrameMaskImageOption() {
        return new ExtraOptions(dc.m996(-61798870));
    }
}
