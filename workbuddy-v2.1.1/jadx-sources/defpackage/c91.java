package defpackage;

import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c91 extends f81 {
    public static final /* synthetic */ v91[] g;
    public final zg2 c;
    public final zg2 d;
    public final Lazy e;
    public final Lazy f;

    static {
        v02 v02Var = new v02(c91.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0);
        bh2 bh2Var = ah2.a;
        g = new v91[]{bh2Var.f(v02Var), st2.c(c91.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0, bh2Var), st2.c(c91.class, "members", "getMembers()Ljava/util/Collection;", 0, bh2Var)};
    }

    public c91(d91 d91Var) {
        super(d91Var);
        int i = 1;
        this.c = a21.L(null, new z81(d91Var, i));
        this.d = a21.L(null, new a91(this, 0));
        b91 b91Var = new b91(this, d91Var);
        xe1 xe1Var = xe1.i;
        this.e = n20.N(xe1Var, b91Var);
        this.f = n20.N(xe1Var, new a91(this, i));
        a21.L(null, new b91(d91Var, this));
    }
}
