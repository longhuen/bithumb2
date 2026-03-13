package com.raonsecure.oms;

import android.content.Context;
import android.os.Bundle;
import com.raonsecure.oms.callback.IOPGetPinListener;
import com.raonsecure.oms.validator.IOnePassPinValidator;

/* JADX INFO: loaded from: classes.dex */
public class OMSPinManager {
    private static IOPGetPinListener mGetPinListener;
    private static IOnePassPinValidator mValidator;

    @Deprecated
    public static int[] GetCloseResIds() {
        return OMSPinDesign.getInstance().getCloseResIds();
    }

    public static IOPGetPinListener GetIOPGetPinListener() {
        return mGetPinListener;
    }

    @Deprecated
    public static Bundle GetMTKParams() {
        return OMSPinDesign.getInstance().getMTKParams();
    }

    @Deprecated
    public static int GetPinCheckResId() {
        return OMSPinDesign.getInstance().getPinCheckResId();
    }

    @Deprecated
    public static String GetPinConsecutiveStr(Context context) {
        return OMSPinDesign.getInstance().getPinConsecutiveStr(context);
    }

    @Deprecated
    public static String GetPinFailMsg(Context context) {
        return OMSPinDesign.getInstance().getPinFailMsg(context);
    }

    @Deprecated
    public static String GetPinFailMsgCntStr(int i7, int i8, Context context) {
        return OMSPinDesign.getInstance().getPinFailMsgCntStr(i7, i8, context);
    }

    @Deprecated
    public static int GetPinFailResId() {
        return OMSPinDesign.getInstance().getPinFailResId();
    }

    @Deprecated
    public static String GetPinInputStr(Context context) {
        return OMSPinDesign.getInstance().getPinInputStr(context);
    }

    @Deprecated
    public static int GetPinLayoutResId() {
        return OMSPinDesign.getInstance().getPinLayoutResId();
    }

    @Deprecated
    public static int GetPinMaxLength() {
        return OMSPinDesign.getInstance().getPinMaxLength();
    }

    @Deprecated
    public static String GetPinMaxLengthStr() {
        return OMSPinDesign.getInstance().getPinMaxLengthStr();
    }

    @Deprecated
    public static String GetPinMinSizeStr(Context context) {
        return OMSPinDesign.getInstance().getPinMinSizeStr(context);
    }

    @Deprecated
    public static String GetPinNewInputStr(Context context) {
        return OMSPinDesign.getInstance().getPinNewInputStr(context);
    }

    @Deprecated
    public static String GetPinNewReInputStr(Context context) {
        return OMSPinDesign.getInstance().getPinNewReInputStr(context);
    }

    @Deprecated
    public static String GetPinNotSameStr(Context context) {
        return OMSPinDesign.getInstance().getPinNotSameStr(context);
    }

    @Deprecated
    public static String GetPinReInputStr(Context context) {
        return OMSPinDesign.getInstance().getPinReInputStr(context);
    }

    @Deprecated
    public static String GetPinSameStr(Context context) {
        return OMSPinDesign.getInstance().getPinSameStr(context);
    }

    @Deprecated
    public static int GetPinUncheckResId() {
        return OMSPinDesign.getInstance().getPinUncheckResId();
    }

    @Deprecated
    public static int GetShowErrorMsgType() {
        return OMSPinDesign.getInstance().getShowErrorMsgType();
    }

    public static IOnePassPinValidator GetValidator() {
        return mValidator;
    }

    @Deprecated
    public static int GetVerifyCount() {
        return OMSPinDesign.getInstance().getVerifyCount();
    }

    @Deprecated
    public static boolean IsPinFailShakeAnimation() {
        return OMSPinDesign.getInstance().isPinFailShakeAnimation();
    }

    @Deprecated
    public static boolean IsPreventCapture() {
        return OMSPinDesign.getInstance().isPreventCapture();
    }

    @Deprecated
    public static void SetCloseResIds(int[] iArr) {
        OMSPinDesign.getInstance().setCloseResIds(iArr);
    }

    public static void SetIOPGetPinListener(IOPGetPinListener iOPGetPinListener) {
        mGetPinListener = iOPGetPinListener;
    }

    @Deprecated
    public static void SetMTKParams(Bundle bundle) {
        OMSPinDesign.getInstance().setMTKParams(bundle);
    }

    @Deprecated
    public static void SetPinCheckResId(int i7) {
        OMSPinDesign.getInstance().setPinCheckResId(i7);
    }

    @Deprecated
    public static void SetPinConsecutiveStr(String str) {
        OMSPinDesign.getInstance().setPinConsecutiveStr(str);
    }

    @Deprecated
    public static void SetPinErrorMsg(String str) {
        OMSPinDesign.getInstance().setPinErrorMsg(str);
    }

    @Deprecated
    public static void SetPinFailMsgCntStr(String str) {
        OMSPinDesign.getInstance().setPinFailMsgCntStr(str);
    }

    @Deprecated
    public static void SetPinFailResId(int i7) {
        OMSPinDesign.getInstance().setPinFailResId(i7);
    }

    @Deprecated
    public static void SetPinInputStr(String str) {
        OMSPinDesign.getInstance().setPinInputStr(str);
    }

    @Deprecated
    public static void SetPinLayoutResId(int i7) {
        OMSPinDesign.getInstance().setPinLayoutResId(i7);
    }

    @Deprecated
    public static void SetPinMaxLength(int i7) {
        OMSPinDesign.getInstance().setPinMaxLength(i7);
    }

    @Deprecated
    public static void SetPinMaxLengthStr(String str) {
        OMSPinDesign.getInstance().setPinMaxLengthStr(str);
    }

    @Deprecated
    public static void SetPinMinSizeStr(String str) {
        OMSPinDesign.getInstance().setPinMinSizeStr(str);
    }

    @Deprecated
    public static void SetPinNewInputStr(String str) {
        OMSPinDesign.getInstance().setPinNewInputStr(str);
    }

    @Deprecated
    public static void SetPinNewReInputStr(String str) {
        OMSPinDesign.getInstance().setPinNewReInputStr(str);
    }

    @Deprecated
    public static void SetPinNotSameStr(String str) {
        OMSPinDesign.getInstance().setPinNotSameStr(str);
    }

    @Deprecated
    public static void SetPinReInputStr(String str) {
        OMSPinDesign.getInstance().setPinReInputStr(str);
    }

    @Deprecated
    public static void SetPinSameStr(String str) {
        OMSPinDesign.getInstance().setPinSameStr(str);
    }

    @Deprecated
    public static void SetPinUncheckResId(int i7) {
        OMSPinDesign.getInstance().setPinUncheckResId(i7);
    }

    @Deprecated
    public static void SetPreventCapture(boolean z7) {
        OMSPinDesign.getInstance().setPreventCapture(z7);
    }

    @Deprecated
    public static void SetShowErrorMsgType(int i7) {
        OMSPinDesign.getInstance().setShowErrorMsgType(i7);
    }

    public static void SetValidator(IOnePassPinValidator iOnePassPinValidator) {
        mValidator = iOnePassPinValidator;
    }

    @Deprecated
    public static void SetVerifyCount(int i7) {
        OMSPinDesign.getInstance().setVerifyCount(i7);
    }

    @Deprecated
    public static void UsePinFailShakeAnimation(boolean z7) {
        OMSPinDesign.getInstance().usePinFailShakeAnimation(z7);
    }

    @Deprecated
    public static int getPwSameLength() {
        return OMSPinDesign.getInstance().getPwSameLength();
    }

    @Deprecated
    public static int getPwSeqLength() {
        return OMSPinDesign.getInstance().getPwSeqLength();
    }

    @Deprecated
    public static void setPinType(int i7, int i8, int i9, int i10) {
        OMSPinDesign.getInstance().setPinType(i7, i8, i9, i10);
    }

    @Deprecated
    public static void setUseConsecutivePin(boolean z7) {
        OMSPinDesign.getInstance().setUseConsecutivePin(z7);
    }

    @Deprecated
    public static void setUseSamePin(boolean z7) {
        OMSPinDesign.getInstance().setUseSamePin(z7);
    }

    @Deprecated
    public static void setUseConsecutivePin(boolean z7, int i7) {
        OMSPinDesign.getInstance().setUseConsecutivePin(z7, i7);
    }

    @Deprecated
    public static void setUseSamePin(boolean z7, int i7) {
        OMSPinDesign.getInstance().setUseSamePin(z7, i7);
    }
}
