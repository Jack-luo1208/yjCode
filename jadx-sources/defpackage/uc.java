package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uc {
    public int a;
    public int b;

    public uc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public void a(int i) {
        int i2;
        int i3 = this.b;
        if (i3 < i || (i2 = this.a) <= 0) {
            wg0.w("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i), Integer.valueOf(this.b), Integer.valueOf(this.a));
        } else {
            this.a = i2 - 1;
            this.b = i3 - i;
        }
    }

    public void b(jf2 jf2Var) {
        View view = jf2Var.a;
        this.a = view.getLeft();
        this.b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
