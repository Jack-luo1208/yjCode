package defpackage;

import android.webkit.CookieManager;
import java.net.CookieHandler;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class no0 extends CookieHandler {
    public CookieManager a;

    public final CookieManager a() {
        if (this.a == null) {
            try {
                this.a = CookieManager.getInstance();
            } catch (IllegalArgumentException | Exception unused) {
                return null;
            }
        }
        return this.a;
    }

    @Override // java.net.CookieHandler
    public final Map get(URI uri, Map map) {
        uri.getClass();
        map.getClass();
        CookieManager a = a();
        String cookie = a != null ? a.getCookie(uri.toString()) : null;
        return (cookie == null || cookie.length() == 0) ? ad0.h : uj1.k0(new Pair("Cookie", zk2.w(cookie)));
    }

    @Override // java.net.CookieHandler
    public final void put(URI uri, Map map) {
        uri.getClass();
        map.getClass();
        String uri2 = uri.toString();
        uri2.getClass();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            if (gy2.x0(str, "Set-cookie") || gy2.x0(str, "Set-cookie2")) {
                list.getClass();
                for (String str2 : list) {
                    CookieManager a = a();
                    if (a != null) {
                        a.setCookie(uri2, str2, null);
                    }
                }
                CookieManager a2 = a();
                if (a2 != null) {
                    a2.flush();
                }
            }
        }
    }
}
