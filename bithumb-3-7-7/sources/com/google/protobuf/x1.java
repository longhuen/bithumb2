package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class x1 {

    static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC6634u f103291a;

        a(AbstractC6634u abstractC6634u) {
            this.f103291a = abstractC6634u;
        }

        @Override // com.google.protobuf.x1.c
        public byte a(int i7) {
            return this.f103291a.l(i7);
        }

        @Override // com.google.protobuf.x1.c
        public int size() {
            return this.f103291a.size();
        }
    }

    static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f103292a;

        b(byte[] bArr) {
            this.f103292a = bArr;
        }

        @Override // com.google.protobuf.x1.c
        public byte a(int i7) {
            return this.f103292a[i7];
        }

        @Override // com.google.protobuf.x1.c
        public int size() {
            return this.f103292a.length;
        }
    }

    private interface c {
        byte a(int i7);

        int size();
    }

    private x1() {
    }

    static String a(AbstractC6634u abstractC6634u) {
        return b(new a(abstractC6634u));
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
        return a(AbstractC6634u.F(str));
    }
}
