package defpackage;

import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class s31 {
    public static final xo0 a;
    public static final xo0[] b;
    public static final jp0 c;
    public static final t31 d;

    static {
        xo0 xo0Var = new xo0("org.jspecify.nullness");
        xo0 xo0Var2 = new xo0("org.jspecify.annotations");
        a = xo0Var2;
        xo0 xo0Var3 = new xo0("io.reactivex.rxjava3.annotations");
        xo0 xo0Var4 = new xo0("org.checkerframework.checker.nullness.compatqual");
        String str = xo0Var3.a.a;
        b = new xo0[]{new xo0(str + ".Nullable"), new xo0(str + ".NonNull")};
        xo0 xo0Var5 = new xo0("org.jetbrains.annotations");
        t31 t31Var = t31.d;
        Pair pair = new Pair(xo0Var5, t31Var);
        Pair pair2 = new Pair(new xo0("androidx.annotation"), t31Var);
        Pair pair3 = new Pair(new xo0("android.support.annotation"), t31Var);
        Pair pair4 = new Pair(new xo0("android.annotation"), t31Var);
        Pair pair5 = new Pair(new xo0("com.android.annotations"), t31Var);
        Pair pair6 = new Pair(new xo0("org.eclipse.jdt.annotation"), t31Var);
        Pair pair7 = new Pair(new xo0("org.checkerframework.checker.nullness.qual"), t31Var);
        Pair pair8 = new Pair(xo0Var4, t31Var);
        Pair pair9 = new Pair(new xo0("javax.annotation"), t31Var);
        Pair pair10 = new Pair(new xo0("edu.umd.cs.findbugs.annotations"), t31Var);
        Pair pair11 = new Pair(new xo0("io.reactivex.annotations"), t31Var);
        xo0 xo0Var6 = new xo0("androidx.annotation.RecentlyNullable");
        wh2 wh2Var = wh2.WARN;
        Pair pair12 = new Pair(xo0Var6, new t31(wh2Var, 4));
        Pair pair13 = new Pair(new xo0("androidx.annotation.RecentlyNonNull"), new t31(wh2Var, 4));
        Pair pair14 = new Pair(new xo0("lombok"), t31Var);
        ld1 ld1Var = new ld1(2, 1, 0);
        wh2 wh2Var2 = wh2.STRICT;
        c = new jp0(tj1.n0(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(xo0Var, new t31(wh2Var, ld1Var, wh2Var2)), new Pair(xo0Var2, new t31(wh2Var, new ld1(2, 1, 0), wh2Var2)), new Pair(xo0Var3, new t31(wh2Var, new ld1(1, 8, 0), wh2Var2)), new Pair(new xo0("jakarta.annotation"), new t31(wh2Var, new ld1(2, 4, 0), wh2Var2))));
        d = new t31(wh2Var, 4);
    }
}
