package defpackage;

import androidx.core.util.Pools$SimplePool;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dd3 {
    public static final Pools$SimplePool d = new Pools$SimplePool(20);
    public int a;
    public uc b;
    public uc c;

    public static dd3 a() {
        dd3 dd3Var = (dd3) d.b();
        return dd3Var == null ? new dd3() : dd3Var;
    }
}
