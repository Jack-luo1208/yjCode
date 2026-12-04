package defpackage;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fc2 implements gw, ko2, sp2 {
    public final q72 a;
    public final EventDispatcher b;
    public final int c;
    public int d;
    public int e;

    public fc2(q72 q72Var, int i) {
        switch (i) {
            case 1:
                this.a = q72Var;
                ReactContext B = a21.B(q72Var);
                this.b = a21.x(B);
                this.c = a21.C(B);
                break;
            case 2:
                this.a = q72Var;
                ReactContext B2 = a21.B(q72Var);
                this.b = a21.x(B2);
                this.c = a21.C(B2);
                break;
            default:
                this.a = q72Var;
                ReactContext B3 = a21.B(q72Var);
                this.b = a21.x(B3);
                this.c = a21.C(B3);
                break;
        }
    }

    public void a(int i, int i2) {
        double d = i;
        double d2 = i2;
        int min = (int) Math.min(d, d2);
        int max = (int) Math.max(d, d2);
        if (this.d == min && this.e == max) {
            return;
        }
        EventDispatcher eventDispatcher = this.b;
        if (eventDispatcher != null) {
            eventDispatcher.a(new kc2(this.c, this.a.getId(), min, max));
        }
        this.d = min;
        this.e = max;
    }
}
