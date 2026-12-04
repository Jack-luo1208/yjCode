package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class rv0 {
    public static final tu0[] a;
    public static final Map b;

    static {
        tu0 tu0Var = new tu0("", tu0.i);
        nl nlVar = tu0.f;
        tu0 tu0Var2 = new tu0("GET", nlVar);
        tu0 tu0Var3 = new tu0("POST", nlVar);
        nl nlVar2 = tu0.g;
        tu0 tu0Var4 = new tu0("/", nlVar2);
        tu0 tu0Var5 = new tu0("/index.html", nlVar2);
        nl nlVar3 = tu0.h;
        tu0 tu0Var6 = new tu0("http", nlVar3);
        tu0 tu0Var7 = new tu0("https", nlVar3);
        nl nlVar4 = tu0.e;
        tu0[] tu0VarArr = {tu0Var, tu0Var2, tu0Var3, tu0Var4, tu0Var5, tu0Var6, tu0Var7, new tu0("200", nlVar4), new tu0("204", nlVar4), new tu0("206", nlVar4), new tu0("304", nlVar4), new tu0("400", nlVar4), new tu0("404", nlVar4), new tu0("500", nlVar4), new tu0("accept-charset", ""), new tu0("accept-encoding", "gzip, deflate"), new tu0("accept-language", ""), new tu0("accept-ranges", ""), new tu0("accept", ""), new tu0("access-control-allow-origin", ""), new tu0("age", ""), new tu0("allow", ""), new tu0("authorization", ""), new tu0("cache-control", ""), new tu0("content-disposition", ""), new tu0("content-encoding", ""), new tu0("content-language", ""), new tu0("content-length", ""), new tu0("content-location", ""), new tu0("content-range", ""), new tu0("content-type", ""), new tu0("cookie", ""), new tu0("date", ""), new tu0("etag", ""), new tu0("expect", ""), new tu0("expires", ""), new tu0("from", ""), new tu0("host", ""), new tu0("if-match", ""), new tu0("if-modified-since", ""), new tu0("if-none-match", ""), new tu0("if-range", ""), new tu0("if-unmodified-since", ""), new tu0("last-modified", ""), new tu0("link", ""), new tu0("location", ""), new tu0("max-forwards", ""), new tu0("proxy-authenticate", ""), new tu0("proxy-authorization", ""), new tu0("range", ""), new tu0("referer", ""), new tu0("refresh", ""), new tu0("retry-after", ""), new tu0("server", ""), new tu0("set-cookie", ""), new tu0("strict-transport-security", ""), new tu0("transfer-encoding", ""), new tu0("user-agent", ""), new tu0("vary", ""), new tu0("via", ""), new tu0("www-authenticate", "")};
        a = tu0VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(tu0VarArr[i].b)) {
                linkedHashMap.put(tu0VarArr[i].b, Integer.valueOf(i));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        b = unmodifiableMap;
    }

    public static void a(nl nlVar) {
        nlVar.getClass();
        int c = nlVar.c();
        for (int i = 0; i < c; i++) {
            byte f = nlVar.f(i);
            if (65 <= f && 90 >= f) {
                ya.t("PROTOCOL_ERROR response malformed: mixed case name: ".concat(nlVar.k()));
                return;
            }
        }
    }
}
