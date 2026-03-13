package org.spongycastle.pqc.crypto.rainbow.util;

import com.raon.fido.uaf.exception.ErrorCode;
import com.raonsecure.common.error.OPResultCode;
import com.raonsecure.oms.asm.command.StatusCode;
import org.spongycastle.crypto.tls.AlertDescription;

/* JADX INFO: loaded from: classes6.dex */
public class GF2Field {
    public static final int MASK = 255;
    static final short[] exps = {1, 2, 4, 8, 16, 32, 64, 128, 77, 154, 121, ErrorCode.UAF_ASM_STATUS_ERROR_LICENSE, 169, 31, 62, 124, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyNotFoundPrivateKey, 189, 55, AlertDescription.unsupported_extension, 220, StatusCode.UAF_ASM_Status_Custom_KeystoreNoSuchAlgorithm, 167, 3, 6, 12, 24, 48, 96, 192, 205, 215, 227, 139, 91, 182, 33, 66, 132, 69, 138, 89, 178, 41, 82, 164, 5, 10, 20, 40, 80, 160, 13, 26, 52, OPResultCode.UNKNOWN_SVC_ID, 208, 237, 151, 99, 198, 193, 207, 211, 235, 155, 123, StatusCode.UAF_ASM_Status_Custom_KeystoreInvalidKey, 161, 15, 30, 60, 120, ErrorCode.UAF_ASM_STATUS_CUSTOM_WRAPKEY, 173, 23, 46, 92, 184, 61, 122, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyGenFail, 165, 7, 14, 28, 56, AlertDescription.unrecognized_name, 224, 141, 87, 174, 17, 34, 68, 136, 93, 186, 57, AlertDescription.bad_certificate_hash_value, 228, 133, 71, 142, 81, 162, 9, 18, 36, 72, 144, 109, 218, StatusCode.UAF_ASM_Status_Custom_KeystoreUnrecoverableKey, 191, 51, OPResultCode.NO_TR_ID, 204, 213, 231, 131, 75, 150, 97, 194, 201, 223, 243, 171, 27, 54, OPResultCode.UNKNOWN_USER, 216, StatusCode.UAF_ASM_Status_Custom_WrapKey, 183, 35, 70, 140, 85, 170, 25, 50, 100, 200, 221, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyPermanentlyInvalidated, 163, 11, 22, 44, 88, 176, 45, 90, 180, 37, 74, 148, OPResultCode.NOT_REGISTERED, 202, 217, 255, 179, 43, 86, 172, 21, 42, 84, 168, 29, 58, 116, 232, 157, 119, StatusCode.UAF_ASM_Status_Custom_KeystoreSignatureException, 145, AlertDescription.certificate_unobtainable, 222, 241, 175, 19, 38, 76, 152, 125, StatusCode.UAF_ASM_Status_Custom_KeystoreException, 185, 63, 126, StatusCode.UAF_ASM_Status_Custom_LicensRerror, 181, 39, 78, 156, 117, 234, 153, 127, StatusCode.UAF_ASM_Status_Custom_TryOvered, 177, 47, 94, 188, 53, OPResultCode.NO_TIMEOUT_POLICY, 212, 229, 135, 67, 134, 65, 130, 73, 146, OPResultCode.NO_SVC_POLICY, 210, 233, 159, AlertDescription.unknown_psk_identity, 230, 129, 79, 158, AlertDescription.bad_certificate_status_response, 226, 137, 95, 190, 49, 98, 196, 197, 199, 195, 203, 219, StatusCode.UAF_ASM_Status_Custom_DbHError, 187, 59, 118, 236, 149, OPResultCode.UNKNOWN_SITE_ID, 206, 209, 239, 147, OPResultCode.NO_EXCT_POLICY, 214, 225, 143, 83, 166, 1};
    static final short[] logs = {0, 0, 1, 23, 2, 46, 24, 83, 3, OPResultCode.NO_TIMEOUT_POLICY, 47, 147, 25, 52, 84, 69, 4, 92, OPResultCode.NO_EXCT_POLICY, 182, 48, 166, 148, 75, 26, 140, 53, 129, 85, 170, 70, 13, 5, 36, 93, 135, OPResultCode.UNKNOWN_USER, 155, 183, 193, 49, 43, 167, 163, 149, 152, 76, 202, 27, 230, 141, AlertDescription.unknown_psk_identity, 54, 205, 130, 18, 86, 98, 171, ErrorCode.UAF_ASM_STATUS_CUSTOM_WRAPKEY, 71, 79, 14, 189, 6, 212, 37, 210, 94, 39, 136, OPResultCode.NO_TR_ID, 109, 214, 156, 121, 184, 8, 194, 223, 50, OPResultCode.UNKNOWN_SVC_ID, 44, StatusCode.UAF_ASM_Status_Custom_WrapKey, 168, 138, 164, 90, 150, 41, 153, 34, 77, 96, 203, 228, 28, 123, 231, 59, 142, 158, 116, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyGenFail, 55, 216, 206, StatusCode.UAF_ASM_Status_Custom_KeystoreUnrecoverableKey, 131, AlertDescription.certificate_unobtainable, 19, 178, 87, 225, 99, 220, 172, 196, 241, 175, 72, 10, 80, 66, 15, 186, 190, 199, 7, 222, 213, 120, 38, OPResultCode.NOT_REGISTERED, 211, 209, 95, 227, 40, 33, 137, 89, OPResultCode.UNKNOWN_SITE_ID, StatusCode.UAF_ASM_Status_Custom_LicensRerror, AlertDescription.unsupported_extension, 177, 215, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyNotFoundPrivateKey, 157, 243, 122, 58, 185, 198, 9, 65, 195, 174, 224, 219, 51, 68, OPResultCode.NO_SVC_POLICY, 146, 45, 82, StatusCode.UAF_ASM_Status_Custom_TryOvered, 22, 169, 12, 139, 128, 165, 74, 91, 181, 151, 201, 42, 162, 154, 192, 35, 134, 78, 188, 97, 239, 204, 17, 229, AlertDescription.bad_certificate_hash_value, 29, 61, 124, 235, 232, 233, 60, 234, 143, 125, 159, 236, 117, 30, StatusCode.UAF_ASM_Status_Custom_KeystoreNoSuchAlgorithm, 62, 56, StatusCode.UAF_ASM_Status_Custom_KeystoreInvalidKey, 217, 63, 207, 118, StatusCode.UAF_ASM_Status_Custom_KeystoreException, 31, 132, 160, AlertDescription.unrecognized_name, 237, 20, 144, 179, 126, 88, StatusCode.UAF_ASM_Status_Custom_DbHError, 226, 32, 100, 208, 221, 119, 173, 218, 197, 64, ErrorCode.UAF_ASM_STATUS_ERROR_LICENSE, 57, 176, StatusCode.UAF_ASM_Status_Custom_KeystoreKeyPermanentlyInvalidated, 73, 180, 11, 127, 81, 21, 67, 145, 16, AlertDescription.bad_certificate_status_response, 187, StatusCode.UAF_ASM_Status_Custom_KeystoreSignatureException, 191, 133, 200, 161};

    public static short addElem(short s7, short s8) {
        return (short) (s7 ^ s8);
    }

    public static short getExp(short s7) {
        return exps[s7];
    }

    public static short getLog(short s7) {
        return logs[s7];
    }

    public static short invElem(short s7) {
        if (s7 == 0) {
            return (short) 0;
        }
        return exps[255 - logs[s7]];
    }

    public static short multElem(short s7, short s8) {
        if (s7 == 0 || s8 == 0) {
            return (short) 0;
        }
        short[] sArr = exps;
        short[] sArr2 = logs;
        return sArr[(sArr2[s7] + sArr2[s8]) % 255];
    }
}
