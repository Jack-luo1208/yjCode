package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class b0 {
    public static final z g = new z();
    public static final NullPointerException h = new NullPointerException("No image request was specified!");
    public static final AtomicLong i = new AtomicLong();
    public Object a;
    public xy0 b;
    public xy0 c;
    public tw d;
    public boolean e;
    public u90 f;

    public final void a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = false;
        this.f = null;
    }

    public final sy2 b(lx1 lx1Var, String str) {
        b0 b0Var;
        lx1 lx1Var2;
        String str2;
        sy2 sy2Var;
        xy0 xy0Var = this.b;
        if (xy0Var != null) {
            b0Var = this;
            lx1Var2 = lx1Var;
            str2 = str;
            sy2Var = new a0(b0Var, lx1Var2, str2, xy0Var, this.a, 1);
        } else {
            b0Var = this;
            lx1Var2 = lx1Var;
            str2 = str;
            sy2Var = null;
        }
        if (sy2Var != null && b0Var.c != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(sy2Var);
            arrayList.add(new a0(b0Var, lx1Var2, str2, b0Var.c, b0Var.a, 1));
            sy2Var = new sz0(arrayList);
        }
        return sy2Var == null ? new tz(0) : sy2Var;
    }
}
