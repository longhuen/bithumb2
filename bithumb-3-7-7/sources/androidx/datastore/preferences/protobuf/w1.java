package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
final class w1 {

    static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC1936u f21121a;

        a(AbstractC1936u abstractC1936u) {
            this.f21121a = abstractC1936u;
        }

        @Override // androidx.datastore.preferences.protobuf.w1.c
        public byte a(int i7) {
            return this.f21121a.l(i7);
        }

        @Override // androidx.datastore.preferences.protobuf.w1.c
        public int size() {
            return this.f21121a.size();
        }
    }

    static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f21122a;

        b(byte[] bArr) {
            this.f21122a = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.w1.c
        public byte a(int i7) {
            return this.f21122a[i7];
        }

        @Override // androidx.datastore.preferences.protobuf.w1.c
        public int size() {
            return this.f21122a.length;
        }
    }

    private interface c {
        byte a(int i7);

        int size();
    }

    private w1() {
    }

    static String a(AbstractC1936u abstractC1936u) {
        return b(new a(abstractC1936u));
    }

    static String b(c cVar) {
        StringBuilder sb = new StringBuilder(cVar.size());
        for (int i7 = 0; i7 < cVar.size(); i7++) {
            byte bA = cVar.a(i7);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    static String c(byte[] bArr) {
        return b(new b(bArr));
    }

    static String d(String str) {
        return str.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    static String e(String str) {
        return a(AbstractC1936u.F(str));
    }
}
