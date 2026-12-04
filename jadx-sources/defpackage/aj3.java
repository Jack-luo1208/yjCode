package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class aj3 implements ey0 {
    public final Resources a;
    public final ConcurrentHashMap b;

    public aj3(Resources resources) {
        resources.getClass();
        this.a = resources;
        this.b = new ConcurrentHashMap();
    }

    @Override // defpackage.ey0
    public final hs a(ed0 ed0Var, int i, hz0 hz0Var, dy0 dy0Var) {
        ed0Var.getClass();
        dy0Var.getClass();
        try {
            String str = ed0Var.r;
            if (str == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            int b = b(str);
            Resources resources = this.a;
            ThreadLocal threadLocal = ui2.a;
            Drawable drawable = resources.getDrawable(b, null);
            if (drawable == null) {
                return null;
            }
            l10 l10Var = new l10();
            l10Var.k = drawable;
            return l10Var;
        } catch (Throwable th) {
            wg0.h("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }

    public final int b(String str) {
        Integer u0;
        ConcurrentHashMap concurrentHashMap = this.b;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            Uri parse = Uri.parse(str);
            parse.getClass();
            if (!"res".equals(ha3.b(parse)) && !"android.resource".equals(ha3.b(parse))) {
                ya.w("Unsupported uri ", parse);
                return 0;
            }
            List<String> pathSegments = parse.getPathSegments();
            pathSegments.getClass();
            String str2 = (String) us.r0(pathSegments);
            if (str2 == null || (u0 = fy2.u0(str2)) == null) {
                wc3.b("Unable to read resource ID from ", parse.getPath());
                return 0;
            }
            concurrentHashMap.put(str, u0);
            obj = u0;
        }
        return ((Number) obj).intValue();
    }
}
