package com.raon.fido.uaf.application;

import com.raon.fido.uaf.protocol.Version;
import com.raon.gson.JsonSyntaxException;
import kotlin.text.S;

/* JADX INFO: loaded from: classes4.dex */
public class DiscoveryData {
    private Authenticator[] availableAuthenticators;
    private String clientVendor;
    private Version clientVersion;
    private Version[] supportedUAFVersions;

    public static String c(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 22);
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ S.f144676e);
        }
        return new String(cArr);
    }

    public void fromJSON(String str) throws JsonSyntaxException {
        DiscoveryData discoveryData = (DiscoveryData) GJson.gson.fromJson(str, (Class) getClass());
        this.supportedUAFVersions = discoveryData.getSupportedUAFVersions();
        this.clientVendor = discoveryData.getClientVendor();
        this.clientVersion = discoveryData.getClientVersion();
        this.availableAuthenticators = discoveryData.getAvailableAuthenticators();
    }

    public Authenticator[] getAvailableAuthenticators() {
        return this.availableAuthenticators;
    }

    public String getClientVendor() {
        return this.clientVendor;
    }

    public Version getClientVersion() {
        return this.clientVersion;
    }

    public Version[] getSupportedUAFVersions() {
        return this.supportedUAFVersions;
    }

    public void setAvailableAuthenticators(Authenticator[] authenticatorArr) {
        this.availableAuthenticators = authenticatorArr;
    }

    public void setClientVendor(String str) {
        this.clientVendor = str;
    }

    public void setClientVersion(Version version) {
        this.clientVersion = version;
    }

    public void setSupportedUAFVersions(Version[] versionArr) {
        this.supportedUAFVersions = versionArr;
    }

    public String toJSON() {
        return GJson.gson.toJson(this);
    }
}
