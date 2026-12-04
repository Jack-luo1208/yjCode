package defpackage;

import java.security.AccessControlException;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class id2 implements ad1 {
    public static final boolean p;
    public static final HashMap q;
    public int[] h;
    public String i;
    public int j;
    public String[] k;
    public String[] l;
    public String[] m;
    public wc1 n;
    public String[] o;

    static {
        try {
            p = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            p = false;
        }
        HashMap hashMap = new HashMap();
        q = hashMap;
        hashMap.put(f00.o0(new xo0("kotlin.jvm.internal.KotlinClass")), wc1.CLASS);
        hashMap.put(f00.o0(new xo0("kotlin.jvm.internal.KotlinFileFacade")), wc1.FILE_FACADE);
        hashMap.put(f00.o0(new xo0("kotlin.jvm.internal.KotlinMultifileClass")), wc1.MULTIFILE_CLASS);
        hashMap.put(f00.o0(new xo0("kotlin.jvm.internal.KotlinMultifileClassPart")), wc1.MULTIFILE_CLASS_PART);
        hashMap.put(f00.o0(new xo0("kotlin.jvm.internal.KotlinSyntheticClass")), wc1.SYNTHETIC_CLASS);
    }

    @Override // defpackage.ad1
    public final yc1 a(lq lqVar, sf2 sf2Var) {
        wc1 wc1Var;
        xo0 a = lqVar.a();
        if (a.equals(i51.a)) {
            return new gd2(this, 0);
        }
        if (a.equals(i51.o)) {
            return new gd2(this, 1);
        }
        if (p || this.n != null || (wc1Var = (wc1) q.get(lqVar)) == null) {
            return null;
        }
        this.n = wc1Var;
        return new gd2(this, 2);
    }
}
