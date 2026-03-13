package com.btckorea.bithumb._speciallaw.network.config;

import com.akexorcist.roundcornerprogressbar.a;
import com.raonsecure.touchen.onepass.sdk.op_tc;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import w1.C8270b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b;\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0014\u0010\"\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0014\u0010$\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u0014\u0010&\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0015R\u0014\u0010(\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0015R\u0014\u0010*\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0015R\u0014\u0010,\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0015R\u0014\u0010.\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0015R\u0014\u00100\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0014\u00102\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0014\u00104\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0014\u00106\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0014\u00108\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0014\u0010:\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0014\u0010<\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0007R\u0014\u0010>\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0014\u0010@\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0014\u0010B\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0014\u0010D\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0014\u0010F\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0014\u0010H\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0015R\u0014\u0010J\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0015R\u0014\u0010L\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0015¨\u0006N"}, d2 = {"Lcom/btckorea/bithumb/_speciallaw/network/config/RespFidoCode;", "", "<init>", "()V", "IS_SUPPORTED_DEVICE", "", "getIS_SUPPORTED_DEVICE", "()I", "REG", "getREG", "INITDEVICE", "getINITDEVICE", "INITAUTHNR", "getINITAUTHNR", "DREG", "getDREG", "AUTH", "getAUTH", "CMD_REG_CONFIRM", "", "getCMD_REG_CONFIRM", "()Ljava/lang/String;", "CMD_AUTHCHANGE_CONFIRM", "getCMD_AUTHCHANGE_CONFIRM", "CMD_DREG_CONFIRM", "getCMD_DREG_CONFIRM", "CMD_ISSUE_CONFIRM", "getCMD_ISSUE_CONFIRM", "CMD_P7SIGN_CONFIRM", "getCMD_P7SIGN_CONFIRM", "CMD_REVOKE_CONFIRM", "getCMD_REVOKE_CONFIRM", "CMD_INITISSUE_CONFIRM", "getCMD_INITISSUE_CONFIRM", "CMD_UPDATE_CONFIRM", "getCMD_UPDATE_CONFIRM", "CMD_TOKEN_SAVE_CONFIRM", "getCMD_TOKEN_SAVE_CONFIRM", "CMD_TOKEN_GET_CONFIRM", "getCMD_TOKEN_GET_CONFIRM", "CMD_TOKEN_DELETE_CONFIRM", "getCMD_TOKEN_DELETE_CONFIRM", "CMD_ALLOWED_AAID", "getCMD_ALLOWED_AAID", "CMD_CHANGE_PINNUMBER", "getCMD_CHANGE_PINNUMBER", "CMD_CHANGE_PATTERN", "getCMD_CHANGE_PATTERN", "INITISSUE", "getINITISSUE", "ISSUE", "getISSUE", "SIGN", "getSIGN", "REVOKE", "getREVOKE", "UPDATECERT", "getUPDATECERT", "MULTISIGN", "getMULTISIGN", "SAVETOKEN", "getSAVETOKEN", "GETTOKEN", "getGETTOKEN", "DELETETOKEN", "getDELETETOKEN", "QR", "getQR", "PUSH", "getPUSH", "REGPUSH", "getREGPUSH", "CONFIRM_TYPE_REG", "getCONFIRM_TYPE_REG", "CONFIRM_TYPE_RELEASE", "getCONFIRM_TYPE_RELEASE", "CONFIRM_TYPE_AUTH", "getCONFIRM_TYPE_AUTH", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RespFidoCode {

    @NotNull
    public static final RespFidoCode INSTANCE = new RespFidoCode();
    private static final int IS_SUPPORTED_DEVICE = 10001;
    private static final int REG = C8270b.f160828b;
    private static final int INITDEVICE = C8270b.f160828b;
    private static final int INITAUTHNR = C8270b.f160828b;
    private static final int DREG = 30001;
    private static final int AUTH = C8270b.f160831e;

    @NotNull
    private static final String CMD_REG_CONFIRM = "command_reg_confirm";

    @NotNull
    private static final String CMD_AUTHCHANGE_CONFIRM = "command_authchange_confirm";

    @NotNull
    private static final String CMD_DREG_CONFIRM = "command_dreg_confirm";

    @NotNull
    private static final String CMD_ISSUE_CONFIRM = "command_issue_confirm";

    @NotNull
    private static final String CMD_P7SIGN_CONFIRM = "command_p7sign_confirm";

    @NotNull
    private static final String CMD_REVOKE_CONFIRM = "command_revoke_confirm";

    @NotNull
    private static final String CMD_INITISSUE_CONFIRM = "command_initissue_confirm";

    @NotNull
    private static final String CMD_UPDATE_CONFIRM = "command_update_confirm";

    @NotNull
    private static final String CMD_TOKEN_SAVE_CONFIRM = "command_token_save_confirm";

    @NotNull
    private static final String CMD_TOKEN_GET_CONFIRM = "command_token_get_confirm";

    @NotNull
    private static final String CMD_TOKEN_DELETE_CONFIRM = "command_token_delete_confirm";

    @NotNull
    private static final String CMD_ALLOWED_AAID = "command_allowed_aaid";

    @NotNull
    private static final String CMD_CHANGE_PINNUMBER = "command_change_pinnumber";

    @NotNull
    private static final String CMD_CHANGE_PATTERN = "command_change_pattern";
    private static final int INITISSUE = 60001;
    private static final int ISSUE = C8270b.f160844r;
    private static final int SIGN = 70002;
    private static final int REVOKE = 70003;
    private static final int UPDATECERT = 70004;
    private static final int MULTISIGN = 70005;
    private static final int SAVETOKEN = 10001;
    private static final int GETTOKEN = op_tc.f123303u;
    private static final int DELETETOKEN = 30001;
    private static final int QR = C8270b.f160829c;
    private static final int PUSH = a.f36466e;
    private static final int REGPUSH = 60001;

    @NotNull
    private static final String CONFIRM_TYPE_REG = "1";

    @NotNull
    private static final String CONFIRM_TYPE_RELEASE = "2";

    @NotNull
    private static final String CONFIRM_TYPE_AUTH = "3";

    private RespFidoCode() {
    }

    public final int getAUTH() {
        return AUTH;
    }

    @NotNull
    public final String getCMD_ALLOWED_AAID() {
        return CMD_ALLOWED_AAID;
    }

    @NotNull
    public final String getCMD_AUTHCHANGE_CONFIRM() {
        return CMD_AUTHCHANGE_CONFIRM;
    }

    @NotNull
    public final String getCMD_CHANGE_PATTERN() {
        return CMD_CHANGE_PATTERN;
    }

    @NotNull
    public final String getCMD_CHANGE_PINNUMBER() {
        return CMD_CHANGE_PINNUMBER;
    }

    @NotNull
    public final String getCMD_DREG_CONFIRM() {
        return CMD_DREG_CONFIRM;
    }

    @NotNull
    public final String getCMD_INITISSUE_CONFIRM() {
        return CMD_INITISSUE_CONFIRM;
    }

    @NotNull
    public final String getCMD_ISSUE_CONFIRM() {
        return CMD_ISSUE_CONFIRM;
    }

    @NotNull
    public final String getCMD_P7SIGN_CONFIRM() {
        return CMD_P7SIGN_CONFIRM;
    }

    @NotNull
    public final String getCMD_REG_CONFIRM() {
        return CMD_REG_CONFIRM;
    }

    @NotNull
    public final String getCMD_REVOKE_CONFIRM() {
        return CMD_REVOKE_CONFIRM;
    }

    @NotNull
    public final String getCMD_TOKEN_DELETE_CONFIRM() {
        return CMD_TOKEN_DELETE_CONFIRM;
    }

    @NotNull
    public final String getCMD_TOKEN_GET_CONFIRM() {
        return CMD_TOKEN_GET_CONFIRM;
    }

    @NotNull
    public final String getCMD_TOKEN_SAVE_CONFIRM() {
        return CMD_TOKEN_SAVE_CONFIRM;
    }

    @NotNull
    public final String getCMD_UPDATE_CONFIRM() {
        return CMD_UPDATE_CONFIRM;
    }

    @NotNull
    public final String getCONFIRM_TYPE_AUTH() {
        return CONFIRM_TYPE_AUTH;
    }

    @NotNull
    public final String getCONFIRM_TYPE_REG() {
        return CONFIRM_TYPE_REG;
    }

    @NotNull
    public final String getCONFIRM_TYPE_RELEASE() {
        return CONFIRM_TYPE_RELEASE;
    }

    public final int getDELETETOKEN() {
        return DELETETOKEN;
    }

    public final int getDREG() {
        return DREG;
    }

    public final int getGETTOKEN() {
        return GETTOKEN;
    }

    public final int getINITAUTHNR() {
        return INITAUTHNR;
    }

    public final int getINITDEVICE() {
        return INITDEVICE;
    }

    public final int getINITISSUE() {
        return INITISSUE;
    }

    public final int getISSUE() {
        return ISSUE;
    }

    public final int getIS_SUPPORTED_DEVICE() {
        return IS_SUPPORTED_DEVICE;
    }

    public final int getMULTISIGN() {
        return MULTISIGN;
    }

    public final int getPUSH() {
        return PUSH;
    }

    public final int getQR() {
        return QR;
    }

    public final int getREG() {
        return REG;
    }

    public final int getREGPUSH() {
        return REGPUSH;
    }

    public final int getREVOKE() {
        return REVOKE;
    }

    public final int getSAVETOKEN() {
        return SAVETOKEN;
    }

    public final int getSIGN() {
        return SIGN;
    }

    public final int getUPDATECERT() {
        return UPDATECERT;
    }
}
