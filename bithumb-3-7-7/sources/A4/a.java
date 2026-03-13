package A4;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2683g;

    public static a a(String str) throws IOException, JsonMappingException, JsonParseException {
        return (a) new ObjectMapper().readValue(str, a.class);
    }

    public String b() {
        return this.f2677a;
    }

    public String c() {
        return this.f2682f;
    }

    public String d() {
        return this.f2679c;
    }

    public String e() {
        return this.f2681e;
    }

    public String f() {
        return this.f2683g;
    }

    public long g() {
        return this.f2680d;
    }

    public String h() {
        return this.f2678b;
    }

    public void i(String str) {
        this.f2677a = str;
    }

    public void j(String str) {
        this.f2682f = str;
    }

    public void k(String str) {
        this.f2679c = str;
    }

    public void l(String str) {
        this.f2681e = str;
    }

    public void m(String str) {
        this.f2683g = str;
    }

    public void n(long j7) {
        this.f2680d = j7;
    }

    public void o(String str) {
        this.f2678b = str;
    }

    public String p() throws IOException, JsonMappingException, JsonParseException {
        return new ObjectMapper().writeValueAsString(this);
    }
}
