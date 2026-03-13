package A4;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2686c;

    public static b a(String str) throws IOException, JsonMappingException, JsonParseException {
        return (b) new ObjectMapper().readValue(str, b.class);
    }

    public String b() {
        return this.f2684a;
    }

    public String c() {
        return this.f2686c;
    }

    public String d() {
        return this.f2685b;
    }

    public void e(String str) {
        this.f2684a = str;
    }

    public void f(String str) {
        this.f2686c = str;
    }

    public void g(String str) {
        this.f2685b = str;
    }

    public String h() throws IOException, JsonMappingException, JsonParseException {
        return new ObjectMapper().writeValueAsString(this);
    }
}
