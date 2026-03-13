package Q4;

import android.app.Activity;
import androidx.recyclerview.widget.o;
import com.ahnlab.v3mobileplus.interfaces.i;
import org.spongycastle.crypto.tls.CipherSuite;
import org.spongycastle.math.Primes;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Activity {

    /* JADX INFO: renamed from: A4, reason: collision with root package name */
    public static final int f7038A4 = 0;

    /* JADX INFO: renamed from: A5, reason: collision with root package name */
    public static final String f7039A5 = "mTK_disableSymbolMessage";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final String f7040B = "mTK_dummyData";

    /* JADX INFO: renamed from: B5, reason: collision with root package name */
    public static final String f7041B5 = "mTK_sequencialkey";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int f7042C = 4;

    /* JADX INFO: renamed from: C4, reason: collision with root package name */
    public static final String f7043C4 = "mTK_InfoMessage";

    /* JADX INFO: renamed from: C5, reason: collision with root package name */
    public static final int f7044C5 = 2;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String f7045D = "mTK_setHint";

    /* JADX INFO: renamed from: D4, reason: collision with root package name */
    public static final String f7046D4 = "mTK_SetKeypadMargin";

    /* JADX INFO: renamed from: D5, reason: collision with root package name */
    public static final String f7047D5 = "mTK_showComplete";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final String f7048E = "mTK_rsa_public_key";

    /* JADX INFO: renamed from: E4, reason: collision with root package name */
    public static final String f7049E4 = "mTK_secureData";

    /* JADX INFO: renamed from: E5, reason: collision with root package name */
    public static final int f7050E5 = 1;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int f7051F = 3;

    /* JADX INFO: renamed from: F4, reason: collision with root package name */
    public static final int f7052F4 = 7;

    /* JADX INFO: renamed from: F5, reason: collision with root package name */
    public static final int f7053F5 = 2;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final String f7054G = "mTK_rsa_data_format";

    /* JADX INFO: renamed from: G4, reason: collision with root package name */
    public static final String f7055G4 = "mTK_label";

    /* JADX INFO: renamed from: G5, reason: collision with root package name */
    public static final int f7056G5 = 0;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public static final String f7058H1 = "mTK_popover_inputLabel_hide";

    /* JADX INFO: renamed from: H4, reason: collision with root package name */
    public static final String f7059H4 = "mTK_support_orientation";

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final int f7060I = 9;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final String f7062J = "mTK_use_custom_dummy";

    /* JADX INFO: renamed from: J4, reason: collision with root package name */
    public static final int f7063J4 = 2;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final String f7064K = "mTK_Language";

    /* JADX INFO: renamed from: K4, reason: collision with root package name */
    public static final String f7065K4 = "mTK_cipherDataExPadding";

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final String f7066L = "mTK_title_label";

    /* JADX INFO: renamed from: L4, reason: collision with root package name */
    public static final String f7067L4 = "mTK_disable_drag_effect";

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final String f7068M = "mTK_querty_swap_symbol_rearrage";

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public static final int f7069M1 = 1;

    /* JADX INFO: renamed from: M3, reason: collision with root package name */
    public static final String f7070M3 = "mTK_dataLength";

    /* JADX INFO: renamed from: M4, reason: collision with root package name */
    public static final String f7071M4 = "mTK_qwerty_button_margin";

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final String f7072N = "mTK_errorMessage";

    /* JADX INFO: renamed from: N4, reason: collision with root package name */
    public static final String f7073N4 = "mTK_use_custom_min_alert";

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final String f7074O = "mTK_uniqueIdEx";

    /* JADX INFO: renamed from: O4, reason: collision with root package name */
    public static final String f7075O4 = "mTK_SetEditCharReduceRate";

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final int f7076P = 5;

    /* JADX INFO: renamed from: P4, reason: collision with root package name */
    public static final int f7077P4 = 0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final String f7078Q = "mTK_Custom_NaviImage_Prefix";

    /* JADX INFO: renamed from: Q4, reason: collision with root package name */
    public static final String f7079Q4 = "mTK_DisableButtonEffect";

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final String f7080R = "mTK_inputType";

    /* JADX INFO: renamed from: R4, reason: collision with root package name */
    public static final String f7081R4 = "mTK_rsa_data_format";

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final String f7082S = "mTK_use_custom_max_alert";

    /* JADX INFO: renamed from: S4, reason: collision with root package name */
    public static final String f7083S4 = "mTK_disableSpace";

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final String f7084T = "mTK_ParamsArray";

    /* JADX INFO: renamed from: T4, reason: collision with root package name */
    public static final String f7085T4 = "mTK_secureKey";

    /* JADX INFO: renamed from: U4, reason: collision with root package name */
    public static final String f7086U4 = "mTK_cryptType";

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public static final String f7087V1 = "mTK_toastMinAlert";

    /* JADX INFO: renamed from: V2, reason: collision with root package name */
    public static final int f7088V2 = 0;

    /* JADX INFO: renamed from: V4, reason: collision with root package name */
    public static final String f7089V4 = "mTK_Use_ClearButton";

    /* JADX INFO: renamed from: W4, reason: collision with root package name */
    public static final int f7090W4 = 0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final int f7091X = 4;

    /* JADX INFO: renamed from: X4, reason: collision with root package name */
    public static final String f7092X4 = "mTK_ResultsArray";

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final int f7093Y = 6;

    /* JADX INFO: renamed from: Y4, reason: collision with root package name */
    public static final String f7094Y4 = "mTK_SameKeyEncrypt";

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final String f7095Z = "mTK_keypadType";

    /* JADX INFO: renamed from: Z4, reason: collision with root package name */
    public static final String f7096Z4 = "mTK_toastMaxAlert";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7097a = 7;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    public static final String f7098a5 = "mTK_UseShiftOption";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7099b = "mTK_use_dummy_string";

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final int f7100b1 = 3;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final String f7101b2 = "mTK_use_custom_cursor";

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    public static final String f7102b5 = "mTK_LeftRightMargin";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f7103c = "mTK_NumpadUseCancelBtn";

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    public static final String f7104c5 = "mTK_ButtonEventListenerType";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f7105d = "mTK_uniqueId";

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final int f7106d1 = 0;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final String f7107d2 = "mTK_number_swap_backspace_complete";

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public static final int f7108d3 = 1;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    public static final String f7109d5 = "mTK_Hide_Timer_Delay";

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    public static final String f7111e5 = "mTK_setHintTextSize";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f7112f = "mTK_PlayResButtonSound";

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    public static final String f7113f5 = "mTK_SetKeypadTopMargin";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f7114g = "mTK_Dialog_Keypad_Width";

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final String f7115g1 = "mTK_Use_Navibar";

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public static final String f7116g2 = "mTK_Pbkdf_randkey";

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    public static final String f7117g5 = "mTK_Pbkdf_initalVector";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7118h = "mTK_maxLengthMessage";

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    public static final String f7119h5 = "mTK_Notice_Message";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7120i = "mTK_UseTalkBack";

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    public static final String f7121i5 = "mTK_securedata";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f7122j = 2;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    public static final String f7123j5 = "mTK_maxLength";

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    public static final String f7125k5 = "mTK_number_height";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f7126l = "mTK_cryptAlgorithm";

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    public static final String f7127l5 = "mTK_cipherDataEx";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f7128m = "mTK_use_auto_focusing";

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    public static final int f7129m5 = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f7130n = "mTK_cipherData";

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    public static final int f7131n5 = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f7132o = "mTK_SupportSpeakPassword";

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    public static final int f7133o5 = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f7134p = 1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final String f7135p1 = "mTK_disableSymbol";

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final String f7136p2 = "mTK_minLength";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f7138q = "mTK_Pbkdf_salt";

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    public static final String f7139q5 = "mTK_qwerty_height";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f7140r = "mTK_alertdialog_title";

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    public static final String f7141r5 = "mTK_use_random_numpad_complete_button";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f7142s = 0;

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    public static final String f7143s5 = "mTK_SetKeypadHighestTopMargin";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f7144t = 0;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    public static final int f7145t5 = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f7146u = 5;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    public static final int f7147u5 = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f7148v = 3;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    public static final String f7149v5 = "mTK_error";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f7150w = "mTK_number_button_margin";

    /* JADX INFO: renamed from: w5, reason: collision with root package name */
    public static final String f7151w5 = "mTK_Use_ATM_Mode";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f7152x = 6;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final String f7153x1 = "mTK_showCursor";

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f7154x2 = 1;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    public static final String f7155x5 = "mTK_Prevent_Capture";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f7156y = "mTK_minLengthMessage";

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final int f7157y1 = 1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final int f7158y2 = 0;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    public static final String f7159y5 = "mTK_Use_Keypad_Animation";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f7160z = 1;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    public static final int f7161z5 = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int[] f7110e = {137, 25, 153, 41, CipherSuite.TLS_PSK_WITH_AES_256_GCM_SHA384, 57, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 73, 201, 9};

    /* JADX INFO: renamed from: I4, reason: collision with root package name */
    public static int[] f7061I4 = {137, 25, 153, 41, CipherSuite.TLS_PSK_WITH_AES_256_GCM_SHA384, 57, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 73, 201, 9, 139, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_128_CBC_SHA256, 163, 27, 43, i.f33442j0, CipherSuite.TLS_DHE_PSK_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA256, 243, 11, 131, 155, 35, 51, CipherSuite.TLS_DHE_PSK_WITH_AES_256_CBC_SHA384, 67, 83, Primes.SMALL_FACTOR_LIMIT, 99, 91, 75, 147, 59, 19, 115, 227, 1};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static int[] f7057H = {137, 25, 153, 41, CipherSuite.TLS_PSK_WITH_AES_256_GCM_SHA384, 57, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 73, 201, 9, 138, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256, 162, 26, 42, 202, CipherSuite.TLS_DHE_PSK_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_DH_RSA_WITH_CAMELLIA_256_CBC_SHA256, 242, 10, 130, 154, 34, 50, CipherSuite.TLS_DHE_PSK_WITH_AES_128_CBC_SHA256, 66, 82, 210, 98, 90, 74, 146, 58, 18, 114, 226, 1};

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    public static int[] f7137p5 = {137, 25, 153, 41, CipherSuite.TLS_PSK_WITH_AES_256_GCM_SHA384, 57, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 73, 201, 9, 131, 19, 147, 35, 163, 51, CipherSuite.TLS_DHE_PSK_WITH_AES_256_CBC_SHA384, 67, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA256, 83, Primes.SMALL_FACTOR_LIMIT, 99, 227, 115, 243, 11, 139, 27, 155, 43, CipherSuite.TLS_DHE_PSK_WITH_AES_256_GCM_SHA384, 59, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_128_CBC_SHA256, 75, i.f33442j0, 91, 1};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static int[] f7037A = {137, 25, 153, 41, CipherSuite.TLS_PSK_WITH_AES_256_GCM_SHA384, 57, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA384, 73, 201, 9, 130, 18, 146, 34, 162, 50, CipherSuite.TLS_DHE_PSK_WITH_AES_128_CBC_SHA256, 66, CipherSuite.TLS_DH_RSA_WITH_CAMELLIA_256_CBC_SHA256, 82, 210, 98, 226, 114, 242, 10, 138, 26, 154, 42, CipherSuite.TLS_DHE_PSK_WITH_AES_128_GCM_SHA256, 58, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256, 74, 202, 90, 1};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f7124k = {129, 2, 145, 33, 161, 122, 49, 81, 65, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256, 3, 225, 233, 106, 218, 234, 217, CipherSuite.TLS_PSK_WITH_NULL_SHA384, 97, 113, 241, 123, o.f.f26872c, 209, 107, 219, 235, 89, 17, 105, 121, 249};
}
