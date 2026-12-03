package defpackage;

import android.graphics.Insets;
import android.view.WindowInsetsAnimation;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sg3 {
    public final m01 a;
    public final m01 b;

    public sg3(WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        lowerBound = bounds.getLowerBound();
        this.a = m01.c(lowerBound);
        upperBound = bounds.getUpperBound();
        this.b = m01.c(upperBound);
    }

    public sg3(m01 m01Var, m01 m01Var2) {
        this.a = m01Var;
        this.b = m01Var2;
    }

    public final String toString() {
        return "Bounds{lower=" + this.a + " upper=" + this.b + "}";
    }
}
