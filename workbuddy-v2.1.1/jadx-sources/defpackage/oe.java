package defpackage;

import android.window.BackEvent;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oe {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public oe(BackEvent backEvent) {
        backEvent.getClass();
        l7 l7Var = l7.a;
        float d = l7Var.d(backEvent);
        float e = l7Var.e(backEvent);
        float b = l7Var.b(backEvent);
        int c = l7Var.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
