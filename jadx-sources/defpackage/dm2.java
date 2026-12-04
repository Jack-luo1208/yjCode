package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dm2 {
    public final oc0 a;
    public float b;
    public float c;
    public final boolean d;
    public final boolean e;
    public float f;
    public float g;
    public float h;
    public long i;
    public long j;
    public boolean k;
    public final int l;
    public float m;
    public float n;
    public int o = 0;
    public final GestureDetector p;
    public boolean q;

    public dm2(Context context, oc0 oc0Var) {
        this.a = oc0Var;
        this.l = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i > 18) {
            this.d = true;
            if (this.p == null) {
                this.p = new GestureDetector(context, new fj(1, this), null);
            }
        }
        if (i > 22) {
            this.e = true;
        }
    }

    public final boolean a() {
        return this.o != 0;
    }
}
