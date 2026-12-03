package defpackage;

import java.util.ArrayDeque;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class i63 {
    public final boolean a;
    public final boolean b;
    public final br c;
    public final jd1 d;
    public final kd1 e;
    public int f;
    public ArrayDeque g;
    public ft2 h;

    public i63(boolean z, boolean z2, br brVar, jd1 jd1Var, kd1 kd1Var) {
        brVar.getClass();
        jd1Var.getClass();
        kd1Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = brVar;
        this.d = jd1Var;
        this.e = kd1Var;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.g;
        arrayDeque.getClass();
        arrayDeque.clear();
        ft2 ft2Var = this.h;
        ft2Var.getClass();
        ft2Var.clear();
    }

    public final void b() {
        if (this.g == null) {
            this.g = new ArrayDeque(4);
        }
        if (this.h == null) {
            int i = ft2.j;
            this.h = jo0.f();
        }
    }

    public final ea3 c(id1 id1Var) {
        id1Var.getClass();
        return this.d.a(id1Var);
    }

    public final ed1 d(id1 id1Var) {
        id1Var.getClass();
        this.e.getClass();
        return (ed1) id1Var;
    }
}
