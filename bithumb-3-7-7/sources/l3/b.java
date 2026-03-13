package l3;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private b() {
    }

    public static <TInput, TResult, TException extends Throwable> TResult a(int i7, TInput tinput, InterfaceC7697a<TInput, TResult, TException> interfaceC7697a, c<TInput, TResult> cVar) throws Throwable {
        TResult tresultA;
        if (i7 < 1) {
            return interfaceC7697a.a(tinput);
        }
        do {
            tresultA = interfaceC7697a.a(tinput);
            tinput = cVar.a(tinput, tresultA);
            if (tinput == null) {
                break;
            }
            i7--;
        } while (i7 >= 1);
        return tresultA;
    }
}
