package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w33 extends ViewGroup.MarginLayoutParams {
    public int a;
    public int b;

    public w33(int i) {
        this(i, (Object) null);
        this.b = 0;
        this.a = 8388627;
    }

    public w33(int i, int i2) {
        this(-2, (Object) null);
        this.b = 0;
        this.a = i;
    }

    public w33(int i, Object obj) {
        super(-2, i);
        this.a = 8388627;
    }

    public w33(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }

    public w33(w33 w33Var) {
        super((ViewGroup.MarginLayoutParams) w33Var);
        this.a = 0;
        this.a = w33Var.a;
    }
}
