package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sb extends ir0 {
    public static volatile sb g;
    public final d30 f = new d30();

    public static sb M0() {
        if (g != null) {
            return g;
        }
        synchronized (sb.class) {
            try {
                if (g == null) {
                    g = new sb();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return g;
    }
}
