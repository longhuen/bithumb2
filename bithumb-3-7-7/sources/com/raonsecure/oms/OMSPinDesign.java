package com.raonsecure.oms;

import android.content.Context;
import android.os.Bundle;
import com.raonsecure.common.logger.OnePassLogger;
import com.raonsecure.oms.asm.api.dialog.ui.pin.NewPinAuthCustomView;
import com.raonsecure.oms.asm.api.dialog.ui.pin.NewPinRegCustomView;
import com.raonsecure.oms.asm.o.oms_bn;
import com.raonsecure.oms.auth.o.oms_ub;

/* JADX INFO: loaded from: classes.dex */
public class OMSPinDesign {
    public static final int SHOW_ERR_MSG_LAYOUT = 1;
    public static final int SHOW_ERR_MSG_TOAST = 0;
    private static OMSPinDesign mInstance;
    private NewPinAuthCustomView mAuthCustomView;
    private int mAuthLayoutResId;
    private int mLayoutResId;
    private String mPinConsecutiveStr;
    private String mPinFailMsgCntStr;
    private String mPinFailMsgStr;
    private String mPinInputStr;
    private String mPinMaxLengthStr;
    private String mPinMinSizeStr;
    private String mPinNewInputStr;
    private String mPinNewReInputStr;
    private String mPinNotSameStr;
    private String mPinReInputStr;
    private String mPinReuseMsg;
    private String mPinSameStr;
    private NewPinRegCustomView mRegCustomView;
    private int mRegLayoutResId;
    private int[] mResIds;
    private final String CLASS_NAME = "OMSPinDesign";
    private int mKeyType = -1;
    private int mKeyShape = -1;
    private int mMaxInput = -1;
    private int mMinInput = -1;
    private boolean mIsPINCancelFinish = true;
    private boolean mIsPINConfFinish = true;
    private boolean mIsPwSeq = false;
    private int mPwSeqLength = 4;
    private boolean mIsPwSame = false;
    private int mPwSameLength = 4;
    private int mPinMaxLength = 6;
    private int mPinCheckResId = 0;
    private int mPinUncheckResId = 0;
    private int mVerifyCount = 1;
    private int mShowErrorMsg = 0;
    private boolean mIsPreventCapture = false;
    private Bundle mMTKParams = null;
    private int mPinFailResId = 0;
    private boolean mIsShakeAni = false;
    private boolean mEnableCustomView = false;
    private int standbyTimer = 0;
    private boolean mIsShowErrorIcon = false;
    private int mPinErrorIconResId = 0;
    private int mCheckHistoryCount = 0;
    private boolean mReArrangeKeypad = true;
    private AnimationType animationType = AnimationType.NONE;

    public enum AnimationType {
        NONE,
        UP_DOWN,
        DOWN_UP
    }

    public static OMSPinDesign getInstance() {
        synchronized (OMSPinDesign.class) {
            try {
                if (mInstance == null) {
                    mInstance = new OMSPinDesign();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mInstance;
    }

    private /* synthetic */ int getResourceID(String str, String str2, Context context) {
        return context.getResources().getIdentifier(str2, str, context.getPackageName());
    }

    public static void initInstance() {
        mInstance = null;
    }

    private /* synthetic */ void setStandbyTimer(int i7) {
        this.standbyTimer = i7;
    }

    public void enableCustomView(boolean z7) {
        String strL = oms_ub.L("\nL\u000e@\u0003G,W\u001cV\u0000O9K\nU");
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_bn.L("\u001f>\r8\u0018jVj"));
        sbInsert.append(z7);
        OnePassLogger.i("OMSPinDesign", strL, sbInsert.toString());
        this.mEnableCustomView = z7;
    }

    public AnimationType getAnimationType() {
        return this.animationType;
    }

    public NewPinAuthCustomView getAuthCustomView() {
        return this.mAuthCustomView;
    }

    public int getAuthLayoutResId(Context context) {
        int i7 = this.mAuthLayoutResId;
        if (i7 > 0) {
            return i7;
        }
        int i8 = this.mLayoutResId;
        return i8 > 0 ? i8 : getResourceID(oms_ub.L("\u0003C\u0016M\u001aV"), oms_bn.L(":\u0005$3)\u00199\u0018%\u0001\u0015\u000f>\u001e&\u001a#\t="), context);
    }

    public int[] getCloseResIds() {
        return this.mResIds;
    }

    public int getErrorIconResId() {
        return this.mPinErrorIconResId;
    }

    public Bundle getMTKParams() {
        return this.mMTKParams;
    }

    public int getPinCheckResId() {
        return this.mPinCheckResId;
    }

    public String getPinConsecutiveStr(Context context) {
        String str = this.mPinConsecutiveStr;
        if (str == null || str.isEmpty()) {
            this.mPinConsecutiveStr = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("\u0003'\u001f\u0015\u001c#\u0002\u0019\t;*+\u0005&"), context));
        }
        return this.mPinConsecutiveStr;
    }

    public String getPinFailMsg(Context context) {
        String str = this.mPinFailMsgStr;
        if (str == null || str.isEmpty()) {
            this.mPinFailMsgStr = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("\u0003'\u001f\u0015\u001c#\u0002\u0015\u001c#\u0002\u000f\u001e8\u00038\"%/%\u0019?\u0002>"), context));
        }
        return this.mPinFailMsgStr;
    }

    public String getPinFailMsgCntStr(int i7, int i8, Context context) {
        String str = this.mPinFailMsgCntStr;
        if (str == null || str.isEmpty()) {
            this.mPinFailMsgCntStr = context.getString(getResourceID(oms_bn.L("\u001f>\u001e#\u0002-"), oms_ub.L("\u0000O\u001c}\u001fK\u0001}\u001fK\u0001g\u001dP\u0000P"), context));
        }
        StringBuilder sbInsert = new StringBuilder().insert(0, this.mPinFailMsgCntStr);
        sbInsert.append(oms_bn.L("bI{H.Co^n\bc"));
        return String.format(sbInsert.toString(), Integer.valueOf(i7), Integer.valueOf(i8));
    }

    public int getPinFailResId() {
        int i7 = this.mPinFailResId;
        return i7 == 0 ? getPinCheckResId() : i7;
    }

    public String getPinInputStr(Context context) {
        String str = this.mPinInputStr;
        if (str == null || str.isEmpty()) {
            this.mPinInputStr = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("\u0003'\u001f\u0015\u001c#\u0002\u0003\u0002:\u0019>"), context));
        }
        return this.mPinInputStr;
    }

    public int getPinLayoutResId() {
        return this.mLayoutResId;
    }

    public int getPinMaxLength() {
        return this.mPinMaxLength;
    }

    public String getPinMaxLengthStr() {
        return this.mPinMaxLengthStr;
    }

    public String getPinMinSizeStr(Context context) {
        String str = this.mPinMinSizeStr;
        if (str == null || str.isEmpty()) {
            this.mPinMinSizeStr = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("\u0003'\u001f\u0015\u001c#\u0002\u0007\u0005$?#\u0016/"), context));
        }
        return this.mPinMinSizeStr;
    }

    public String getPinNewInputStr(Context context) {
        String str = this.mPinNewInputStr;
        if (str == null || str.isEmpty()) {
            this.mPinNewInputStr = context.getString(getResourceID(oms_bn.L("\u001f>\u001e#\u0002-"), oms_ub.L("M\u0002Q0L\nU?K\u0001k\u0001R\u001aV"), context));
        }
        return this.mPinNewInputStr;
    }

    public String getPinNewReInputStr(Context context) {
        String str = this.mPinNewReInputStr;
        if (str == null || str.isEmpty()) {
            this.mPinNewReInputStr = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("%\u000193$\t=<#\u0002\u0018\t\u0003\u0002:\u0019>"), context));
        }
        return this.mPinNewReInputStr;
    }

    public String getPinNotSameStr(Context context) {
        String str = this.mPinNotSameStr;
        if (str == null || str.isEmpty()) {
            this.mPinNotSameStr = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("\u0003'\u001f\u0015\u001c#\u0002\u0004\u0003>?+\u0001/"), context));
        }
        return this.mPinNotSameStr;
    }

    public String getPinReInputStr(Context context) {
        String str = this.mPinReInputStr;
        if (str == null || str.isEmpty()) {
            this.mPinReInputStr = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("\u0003'\u001f\u0015\u001c#\u0002\u0018\t\u0003\u0002:\u0019>"), context));
        }
        return this.mPinReInputStr;
    }

    public int getPinReuseCount() {
        return this.mCheckHistoryCount;
    }

    public String getPinReuseMsg(Context context) {
        String str = this.mPinReuseMsg;
        if (str == null || str.isEmpty()) {
            this.mPinReuseMsg = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("%\u000193:\u0005$38\t?\u001f/"), context));
        }
        return this.mPinReuseMsg;
    }

    public String getPinSameStr(Context context) {
        String str = this.mPinSameStr;
        if (str == null || str.isEmpty()) {
            this.mPinSameStr = context.getString(getResourceID(oms_ub.L("\u001cV\u001dK\u0001E"), oms_bn.L("%\u000193:\u0005$?+\u0001/*+\u0005&"), context));
        }
        return this.mPinSameStr;
    }

    public int getPinUncheckResId() {
        return this.mPinUncheckResId;
    }

    public int getPwSameLength() {
        return this.mPwSameLength;
    }

    public int getPwSeqLength() {
        return this.mPwSeqLength;
    }

    public NewPinRegCustomView getRegCustomView() {
        return this.mRegCustomView;
    }

    public int getRegLayoutResId(Context context) {
        int i7 = this.mRegLayoutResId;
        if (i7 > 0) {
            return i7;
        }
        int i8 = this.mLayoutResId;
        return i8 > 0 ? i8 : getResourceID(oms_ub.L("\u0003C\u0016M\u001aV"), oms_bn.L(":\u0005$3)\u00199\u0018%\u0001\u0015\u000f>\u001e&\u001a#\t="), context);
    }

    public int getShowErrorMsgType() {
        return this.mShowErrorMsg;
    }

    public int getStandbyTimer() {
        return this.standbyTimer;
    }

    public int getVerifyCount() {
        return this.mVerifyCount;
    }

    public boolean isCancelFinish() {
        return this.mIsPINCancelFinish;
    }

    public boolean isEnableCustomView() {
        String strL = oms_ub.L("\u0006Q*L\u000e@\u0003G,W\u001cV\u0000O9K\nU");
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_bn.L("\u001f>\r8\u0018jVj"));
        sbInsert.append(this.mEnableCustomView);
        OnePassLogger.i("OMSPinDesign", strL, sbInsert.toString());
        return this.mEnableCustomView;
    }

    public boolean isPinConfFinish() {
        return this.mIsPINConfFinish;
    }

    public boolean isPinFailShakeAnimation() {
        return this.mIsShakeAni;
    }

    public boolean isPreventCapture() {
        return this.mIsPreventCapture;
    }

    public boolean isReArrangeKeypad() {
        return this.mReArrangeKeypad;
    }

    public boolean isShowErrorIcon() {
        return this.mIsShowErrorIcon;
    }

    public boolean isUseConsecutivePin() {
        return this.mIsPwSeq;
    }

    public boolean isUseSamePin() {
        return this.mIsPwSame;
    }

    public void setAnimationType(AnimationType animationType) {
        OnePassLogger.d("OMSPinDesign", oms_ub.L("<G\u001bc\u0001K\u0002C\u001bK\u0000L;[\u001fG"), oms_bn.L("9\u0018+\u001e>"));
        String strL = oms_ub.L("<G\u001bc\u0001K\u0002C\u001bK\u0000L;[\u001fG");
        StringBuilder sbInsert = new StringBuilder().insert(0, oms_bn.L("\r$\u0005'L#\u001fj"));
        sbInsert.append(animationType);
        OnePassLogger.i("OMSPinDesign", strL, sbInsert.toString());
        this.animationType = animationType;
        OnePassLogger.d("OMSPinDesign", oms_ub.L("<G\u001bc\u0001K\u0002C\u001bK\u0000L;[\u001fG"), oms_bn.L("/\u0002."));
    }

    public void setAuthCustomView(NewPinAuthCustomView newPinAuthCustomView) {
        OnePassLogger.i("OMSPinDesign", oms_ub.L("Q\nV.W\u001bJ,W\u001cV\u0000O9K\nU"), oms_bn.L("9\u0018+\u001e>"));
        this.mAuthCustomView = newPinAuthCustomView;
    }

    public void setAuthLayoutResId(int i7) {
        this.mAuthLayoutResId = i7;
    }

    public void setCancelFinish(boolean z7) {
        this.mIsPINCancelFinish = z7;
    }

    public void setCloseResIds(int[] iArr) {
        this.mResIds = iArr;
    }

    public void setErrorIconResId(int i7) {
        this.mPinErrorIconResId = i7;
    }

    public void setMTKParams(Bundle bundle) {
        this.mMTKParams = bundle;
    }

    public void setPinCheckResId(int i7) {
        this.mPinCheckResId = i7;
    }

    public void setPinConsecutiveStr(String str) {
        this.mPinConsecutiveStr = str;
    }

    public void setPinErrorMsg(String str) {
        this.mPinFailMsgStr = str;
    }

    public void setPinFailMsgCntStr(String str) {
        this.mPinFailMsgCntStr = str;
    }

    public void setPinFailResId(int i7) {
        this.mPinFailResId = i7;
    }

    public void setPinFinish(boolean z7) {
        this.mIsPINConfFinish = z7;
    }

    public void setPinInputStr(String str) {
        this.mPinInputStr = str;
    }

    public void setPinLayoutResId(int i7) {
        this.mLayoutResId = i7;
    }

    public void setPinMaxLength(int i7) {
        this.mPinMaxLength = i7;
    }

    public void setPinMaxLengthStr(String str) {
        this.mPinMaxLengthStr = str;
    }

    public void setPinMinSizeStr(String str) {
        this.mPinMinSizeStr = str;
    }

    public void setPinNewInputStr(String str) {
        this.mPinNewInputStr = str;
    }

    public void setPinNewReInputStr(String str) {
        this.mPinNewReInputStr = str;
    }

    public void setPinNotSameStr(String str) {
        this.mPinNotSameStr = str;
    }

    public void setPinReInputStr(String str) {
        this.mPinReInputStr = str;
    }

    public void setPinReuseCount(int i7) {
        this.mCheckHistoryCount = i7;
    }

    public void setPinReuseMsg(String str) {
        this.mPinReuseMsg = str;
    }

    public void setPinSameStr(String str) {
        this.mPinSameStr = str;
    }

    public void setPinType(int i7, int i8, int i9, int i10) {
        this.mKeyType = i7;
        this.mKeyShape = i8;
        this.mMaxInput = i9;
        this.mMinInput = i10;
    }

    public void setPinUncheckResId(int i7) {
        this.mPinUncheckResId = i7;
    }

    public void setPreventCapture(boolean z7) {
        this.mIsPreventCapture = z7;
    }

    public void setReArrangeKeypad(boolean z7) {
        this.mReArrangeKeypad = z7;
    }

    public void setRegCustomView(NewPinRegCustomView newPinRegCustomView) {
        OnePassLogger.i("OMSPinDesign", oms_ub.L("\u001cG\u001bp\nE,W\u001cV\u0000O9K\nU"), oms_bn.L("9\u0018+\u001e>"));
        this.mRegCustomView = newPinRegCustomView;
    }

    public void setRegLayoutResId(int i7) {
        this.mRegLayoutResId = i7;
    }

    public void setShowErrorIcon(boolean z7) {
        this.mIsShowErrorIcon = z7;
    }

    public void setShowErrorMsgType(int i7) {
        this.mShowErrorMsg = i7;
    }

    public void setUseConsecutivePin(boolean z7) {
        this.mIsPwSeq = z7;
    }

    public void setUseSamePin(boolean z7) {
        this.mIsPwSame = z7;
    }

    public void setVerifyCount(int i7) {
        this.mVerifyCount = i7;
    }

    public void usePinFailShakeAnimation(boolean z7) {
        this.mIsShakeAni = z7;
    }

    public void setUseConsecutivePin(boolean z7, int i7) {
        this.mIsPwSeq = z7;
        this.mPwSeqLength = i7;
    }

    public void setUseSamePin(boolean z7, int i7) {
        this.mIsPwSame = z7;
        this.mPwSameLength = i7;
    }
}
