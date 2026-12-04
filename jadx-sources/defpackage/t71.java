package defpackage;

import java.util.Collection;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t71 extends f81 {
    public static final /* synthetic */ v91[] o;
    public final Lazy c;
    public final zg2 d;
    public final zg2 e;
    public final zg2 f;
    public final zg2 g;
    public final Lazy h;
    public final zg2 i;
    public final zg2 j;
    public final zg2 k;
    public final zg2 l;
    public final zg2 m;
    public final zg2 n;

    static {
        v02 v02Var = new v02(t71.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0);
        bh2 bh2Var = ah2.a;
        o = new v91[]{bh2Var.f(v02Var), st2.c(t71.class, "annotations", "getAnnotations()Ljava/util/List;", 0, bh2Var), st2.c(t71.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0, bh2Var), st2.c(t71.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0, bh2Var), st2.c(t71.class, "constructors", "getConstructors()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0, bh2Var), st2.c(t71.class, "supertypes", "getSupertypes()Ljava/util/List;", 0, bh2Var), st2.c(t71.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0, bh2Var), st2.c(t71.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0, bh2Var), st2.c(t71.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0, bh2Var)};
    }

    public t71(w71 w71Var) {
        super(w71Var);
        r71 r71Var = new r71(this, 0);
        xe1 xe1Var = xe1.i;
        this.c = n20.N(xe1Var, r71Var);
        this.d = a21.L(null, new q71(w71Var, 5));
        a21.L(null, new q71(w71Var, 6));
        this.e = a21.L(null, new q71(w71Var, this));
        this.f = a21.L(null, new q71(w71Var, 8));
        this.g = a21.L(null, new q71(w71Var, 9));
        int i = 1;
        a21.L(null, new s71(this, w71Var, i));
        int i2 = 2;
        this.h = n20.N(xe1Var, new s71(this, w71Var, i2));
        int i3 = 3;
        a21.L(null, new s71(this, w71Var, i3));
        int i4 = 4;
        a21.L(null, new s71(this, w71Var, i4));
        a21.L(null, new s71(w71Var, this));
        this.i = a21.L(null, new q71(w71Var, i));
        this.j = a21.L(null, new q71(w71Var, i2));
        this.k = a21.L(null, new q71(w71Var, i3));
        this.l = a21.L(null, new q71(w71Var, i4));
        this.m = a21.L(null, new r71(this, i));
        this.n = a21.L(null, new r71(this, i2));
        a21.L(null, new r71(this, i3));
        a21.L(null, new r71(this, i4));
    }

    public final Collection a() {
        v91 v91Var = o[9];
        Object invoke = this.i.invoke();
        invoke.getClass();
        return (Collection) invoke;
    }

    public final rn1 b() {
        v91 v91Var = o[0];
        Object invoke = this.d.invoke();
        invoke.getClass();
        return (rn1) invoke;
    }
}
