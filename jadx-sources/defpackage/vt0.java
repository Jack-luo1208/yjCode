package defpackage;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class vt0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public vt0(ut0 ut0Var) {
        ut0Var.getClass();
        this.a = ut0Var.d;
        this.b = ut0Var.h;
        this.c = ut0Var.I;
        this.d = ut0Var.D;
    }

    public void a(WritableMap writableMap) {
        writableMap.getClass();
        writableMap.putInt("numberOfPointers", this.d);
        writableMap.putInt("pointerType", this.c);
    }
}
