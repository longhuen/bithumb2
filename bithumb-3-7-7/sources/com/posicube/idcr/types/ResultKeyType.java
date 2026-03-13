package com.posicube.idcr.types;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class ResultKeyType {
    public static IDKey ID = new IDKey();
    public static DriverKey DRIVER = new DriverKey();
    public static ResidenceKey RESIDENCE = new ResidenceKey();
    public static ResidenceBackKey RESIDENCE_BACK = new ResidenceBackKey();
    public static PassportKey PASSPORT = new PassportKey();
    public static BarcodeKey BARCODE = new BarcodeKey();
    public static GiroKey GIRO = new GiroKey();
    public static CreditKey CREDIT = new CreditKey();
    public static VIDKey VID = new VIDKey();
    public static VietnamIDKey VIETNAM_ID = new VietnamIDKey();
    public static AccountKey ACCOUNT = new AccountKey();
    public static DriverBackKey DRIVER_BACK = new DriverBackKey();
    public static EsimKey ESIM = new EsimKey();
    public static WelfareKey WELFARE = new WelfareKey();

    public static class AccountKey extends ResultKey {
        public final Key ACCOUNT_NUMBER = new Key(0);
        public final Key BANK = new Key(1);

        public AccountKey() {
            updateKeyNames();
        }
    }

    public enum AlienType {
        UNKNOWN(-1),
        RESIDENCE(0),
        OVERSEAS(1),
        PERMANENT(2);

        private int code;

        AlienType(int i7) {
            this.code = i7;
        }

        public int value() {
            return this.code;
        }

        public static AlienType valueOf(int i7) {
            for (AlienType alienType : values()) {
                if (alienType.value() == i7) {
                    return alienType;
                }
            }
            throw new IllegalArgumentException();
        }
    }

    public static class BarcodeKey extends ResultKey {
        public final Key TYPE = new Key(0);
        public final Key TEXT = new Key(1);

        public BarcodeKey() {
            updateKeyNames();
        }
    }

    public static class CreditKey extends ResultKey {
        public final Key CARD_NUMBER = new Key(0, true);
        public final Key EXPIRY_YEAR = new Key(1, true);
        public final Key EXPIRY_MONTH = new Key(2, true);
        public final Key CARD_TYPE_CODE = new Key(3);
        public final Key EXPIRY_STR = new Key(4, true);

        public CreditKey() {
            updateKeyNames();
        }
    }

    public static class DriverBackKey extends ResultKey {
        public final Key LICENSE_NUM = new Key(0, true);
        public final Key NAME = new Key(1, true);
        public final Key DATE_OF_BIRTH = new Key(2, true);
        public final Key GENDER = new Key(3, true);
        public final Key ISSUE_DATE = new Key(4, true);
        public final Key EXPIRY_DATE = new Key(5, true);
        public final Key ISSUER = new Key(6);
        public final Key LICENSE_TYPE = new Key(7);
        public final Key ADDRESS = new Key(8);
        public final Key TITLE = new Key(9);

        public DriverBackKey() {
            updateKeyNames();
        }
    }

    public static class DriverKey extends ResultKey {
        public final Key ID_NUM = new Key(0, true);
        public final Key LICENSE_NUM = new Key(1, true);
        public final Key NAME = new Key(2, true);
        public final Key ISSUE_DATE = new Key(3, true);
        public final Key ISSUER = new Key(4);
        public final Key APTITUDE = new Key(5);
        public final Key SERIAL = new Key(6);
        public final Key LICENSE_TYPE = new Key(7);
        public final Key ADDRESS = new Key(8);
        public final Key TITLE = new Key(9);
        public final Key LICENSE_KOR = new Key(10);

        public DriverKey() {
            updateKeyNames();
        }
    }

    public static class EsimKey extends ResultKey {
        public final Key EID_BARCODE = new Key(0, true);
        public final Key EID_TEXT = new Key(1, true);
        public final Key IMEI1_BARCODE = new Key(2, true);
        public final Key IMEI1_TEXT = new Key(3, true);
        public final Key IMEI2_BARCODE = new Key(4, true);
        public final Key IMEI2_TEXT = new Key(5, true);
        public final Key MEID_BARCODE = new Key(6, true);
        public final Key MEID_TEXT = new Key(7, true);
        public final Key SERIAL_BARCODE = new Key(8, true);
        public final Key SERIAL_TEXT = new Key(9, true);
        public final Key MEID_DEC_BARCODE = new Key(10, true);
        public final Key MEID_DEC_TEXT = new Key(11, true);
        public final Key IMEI_SV_TEXT = new Key(12, true);
        public final Key PESN_TEXT = new Key(13, true);

        public EsimKey() {
            updateKeyNames();
        }
    }

    public static class GiroKey extends ResultKey {
        public final Key GIRO_TYPE = new Key(0);
        public final Key GIRO_NUM = new Key(1);
        public final Key CUSTOMER_NUM = new Key(2);
        public final Key AMOUNT = new Key(3);
        public final Key AMOUNT_CODE = new Key(4);
        public final Key CODE = new Key(5);
        public final Key DUE_DATE = new Key(6);
        public final Key AMOUNT2 = new Key(7);
        public final Key AMOUNT_CODE2 = new Key(8);
        public final Key MRZ1 = new Key(9);
        public final Key MRZ2 = new Key(10);
        public final Key PAYMENT_NUM = new Key(11);
        public final Key GIRO_TYPE2 = new Key(12);

        public GiroKey() {
            updateKeyNames();
        }
    }

    public enum GiroType {
        NORMAL(0),
        INS_HEALTH(1),
        INS_EMPLOYMENT(2),
        INS_ACCIDENT(3),
        INS_PENSION(4),
        INS_COMBINED(5),
        BILL_ELECTRICITY(11),
        BILL_KT(12),
        BILL_SEOUL(1011),
        ETC(9999);

        private int code;

        GiroType(int i7) {
            this.code = i7;
        }

        public int value() {
            return this.code;
        }

        public static GiroType valueOf(int i7) {
            for (GiroType giroType : values()) {
                if (giroType.value() == i7) {
                    return giroType;
                }
            }
            throw new IllegalArgumentException();
        }
    }

    public enum GiroType2 {
        OCR(0),
        QOCR(1),
        MICR(2),
        ETC(3);

        private int code;

        GiroType2(int i7) {
            this.code = i7;
        }

        public int value() {
            return this.code;
        }

        public static GiroType2 valueOf(int i7) {
            for (GiroType2 giroType2 : values()) {
                if (giroType2.value() == i7) {
                    return giroType2;
                }
            }
            throw new IllegalArgumentException();
        }
    }

    public static class IDKey extends ResultKey {
        public final Key ID_NUM = new Key(0, true);
        public final Key NAME = new Key(1, true);
        public final Key ISSUE_DATE = new Key(2, true);
        public final Key ISSUER = new Key(3);
        public final Key OVERSEAS = new Key(4);
        public final Key ADDRESS = new Key(5);
        public final Key TITLE = new Key(6);

        public IDKey() {
            updateKeyNames();
        }
    }

    public static class Key implements Comparable<Key> {
        String name;
        int order;
        boolean privacy;

        public Key(int i7) {
            this(i7, false);
        }

        public boolean isPrivacy() {
            return this.privacy;
        }

        public String name() {
            return this.name;
        }

        public void updateName(String str) {
            this.name = str;
        }

        public Key(int i7, boolean z7) {
            this.order = i7;
            this.name = "";
            this.privacy = z7;
        }

        @Override // java.lang.Comparable
        public int compareTo(Key key) {
            return this.order - key.order;
        }
    }

    public static class PassportKey extends ResultKey {
        public final Key TYPE = new Key(0);
        public final Key ISSUER = new Key(1);
        public final Key SURNAME = new Key(2);
        public final Key GIVEN_NAME = new Key(3);
        public final Key PASSPORT_NUM = new Key(4, true);
        public final Key NATIONALITY = new Key(5);
        public final Key DATE_OF_BIRTH = new Key(6);
        public final Key GENDER = new Key(7);
        public final Key EXPIRY_DATE = new Key(8);
        public final Key PERSONAL_NUM = new Key(9);
        public final Key ID_NUM = new Key(10, true);
        public final Key ISSUE_DATE = new Key(11, true);
        public final Key NAME_KOR = new Key(12);
        public final Key VERSION = new Key(13);
        public final Key MRZ1 = new Key(14);
        public final Key MRZ2 = new Key(15);
        public final Key UPPER_TYPE = new Key(16);
        public final Key UPPER_ISSUER = new Key(17);
        public final Key UPPER_SURNAME = new Key(18);
        public final Key UPPER_GIVEN_NAME = new Key(19);
        public final Key UPPER_PASSPORT_NUM = new Key(20, true);
        public final Key UPPER_NATIONALITY = new Key(21);
        public final Key UPPER_DATE_OF_BIRTH = new Key(22);
        public final Key UPPER_GENDER = new Key(23);
        public final Key UPPER_EXPIRY_DATE = new Key(24);

        public PassportKey() {
            updateKeyNames();
        }
    }

    public static class ResidenceBackKey extends ResultKey {
        public final Key SERIAL = new Key(0);
        public final Key PERMISSION1 = new Key(1);
        public final Key EXPIRY1 = new Key(2);
        public final Key CONFIRM1 = new Key(3);
        public final Key PERMISSION2 = new Key(4);
        public final Key EXPIRY2 = new Key(5);
        public final Key CONFIRM2 = new Key(6);
        public final Key PERMISSION3 = new Key(7);
        public final Key EXPIRY3 = new Key(8);
        public final Key CONFIRM3 = new Key(9);
        public final Key PERMISSION4 = new Key(10);
        public final Key EXPIRY4 = new Key(11);
        public final Key CONFIRM4 = new Key(12);
        public final Key PERMANENT = new Key(13);

        public ResidenceBackKey() {
            updateKeyNames();
        }
    }

    public static class ResidenceKey extends ResultKey {
        public final Key ID_NUM = new Key(0, true);
        public final Key NATIONALITY = new Key(1);
        public final Key NAME_ENG = new Key(2);
        public final Key NAME_KOR = new Key(3);
        public final Key VISA_TYPE = new Key(4);
        public final Key ISSUE_DATE = new Key(5, true);
        public final Key VERSION = new Key(6);
        public final Key TYPE_CODE = new Key(7);
        public final Key NATIONALITY_CODE = new Key(8);
        public final Key NATIONALITY_RAW = new Key(9);
        public final Key QR_CODE = new Key(10);
        public final Key ISSUER = new Key(11);
        public final Key TITLE = new Key(12);

        public ResidenceKey() {
            updateKeyNames();
        }
    }

    public static abstract class ResultKey {
        public String[] keys() {
            Field[] declaredFields = getClass().getDeclaredFields();
            ArrayList arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (field.getType() == Key.class) {
                    boolean zIsAccessible = field.isAccessible();
                    field.setAccessible(true);
                    try {
                        arrayList.add((Key) field.get(this));
                    } catch (IllegalAccessException | IllegalArgumentException unused) {
                    }
                    field.setAccessible(zIsAccessible);
                }
            }
            Collections.sort(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Key) it.next()).name());
            }
            return (String[]) arrayList2.toArray(new String[0]);
        }

        public String[] privacyKeys() {
            Field[] declaredFields = getClass().getDeclaredFields();
            ArrayList arrayList = new ArrayList();
            for (Field field : declaredFields) {
                boolean zIsAccessible = field.isAccessible();
                field.setAccessible(true);
                String name = field.getName();
                if (field.getType() == Key.class) {
                    try {
                        if (((Key) field.get(this)).isPrivacy()) {
                            arrayList.add(name);
                        }
                    } catch (IllegalAccessException | IllegalArgumentException unused) {
                    }
                }
                field.setAccessible(zIsAccessible);
            }
            return (String[]) arrayList.toArray(new String[0]);
        }

        public void updateKeyNames() {
            for (Field field : getClass().getDeclaredFields()) {
                boolean zIsAccessible = field.isAccessible();
                field.setAccessible(true);
                String name = field.getName();
                if (field.getType() == Key.class) {
                    try {
                        ((Key) field.get(this)).updateName(name);
                    } catch (IllegalAccessException | IllegalArgumentException unused) {
                    }
                }
                field.setAccessible(zIsAccessible);
            }
        }
    }

    public static class VIDKey extends ResultKey {
        public final Key ID_NUM = new Key(0, true);
        public final Key MERIT_NUM = new Key(1, true);
        public final Key NAME = new Key(2, true);
        public final Key MERIT_TYPE_CODE = new Key(3, true);
        public final Key SUB_TYPE_CODE = new Key(4, true);
        public final Key ISSUE_DATE = new Key(5, true);
        public final Key TITLE = new Key(6);

        public VIDKey() {
            updateKeyNames();
        }
    }

    public static class VietnamIDKey extends ResultKey {
        public final Key ID_NUM = new Key(0, true);
        public final Key NAME = new Key(1, true);
        public final Key DATE_OF_BIRTH = new Key(2, true);
        public final Key DATE_OF_EXPIRY = new Key(3, true);
        public final Key SEX = new Key(4);
        public final Key NATIONALITY = new Key(5);
        public final Key ORIGIN = new Key(6, true);
        public final Key RESIDENCE = new Key(7, true);
        public final Key TITLE = new Key(8);

        public VietnamIDKey() {
            updateKeyNames();
        }
    }

    public static class WelfareKey extends ResultKey {
        public final Key ID_NUM = new Key(0, true);
        public final Key DATE_OF_BIRTH = new Key(1);
        public final Key NAME = new Key(2, true);
        public final Key DISABILITY_LEVEL = new Key(3);
        public final Key ISSUE_DATE = new Key(4, true);
        public final Key EXPIRATION = new Key(5);
        public final Key ISSUER = new Key(6);

        public WelfareKey() {
            updateKeyNames();
        }
    }
}
