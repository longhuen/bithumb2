package com.scichart.core.licensing;

/* JADX INFO: loaded from: classes5.dex */
public enum d {
    LicenseTypeFull,
    LicenseTypeNoLicense,
    LicenseTypeTrial,
    LicenseTypeTrialExpired,
    LicenseTypeSubscriptionExpired,
    LicenseTypeInvalidDeveloperLicense,
    LicenseTypeInvalidLicense;

    static d b(int i7) {
        return i7 != 0 ? i7 != 2 ? i7 != 15 ? i7 != 32 ? i7 != 64 ? i7 != 128 ? i7 != 255 ? LicenseTypeNoLicense : LicenseTypeInvalidLicense : LicenseTypeSubscriptionExpired : LicenseTypeTrialExpired : LicenseTypeFull : LicenseTypeInvalidDeveloperLicense : LicenseTypeTrial : LicenseTypeNoLicense;
    }
}
