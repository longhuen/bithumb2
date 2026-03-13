package com.raon.fido.uaf.auth.common;

/* JADX INFO: loaded from: classes4.dex */
public class AuthConst {
    public static final byte API_Version = 1;
    public static final short Length_ONE = 1;
    public static final short Length_ZEOR = 0;
    public static final byte Max_Key_Handles = 16;
    public static final short Type_At_Least_One_User_Enrolled = 64;
    public static final short Type_BuiltInUI_for_Enroll_and_Verify = 8;
    public static final short Type_BuiltInUI_for_Setting_and_OpenSettings = 16;
    public static final short Type_Expect_TAG_APPID = 32;
    public static final short Type_KeyHandle_Store = 4;
    public static final short Type_Roaming = 2;
    public static final short Type_Second_Factor = 1;
    public static final byte[] Display_Content_Type_Text = "text/plain".getBytes();
    public static final byte[] Display_Content_Type_PNG = "image/png".getBytes();
    public static final byte[] Assertion_Scheme = "UAFV1TLV".getBytes();
}
