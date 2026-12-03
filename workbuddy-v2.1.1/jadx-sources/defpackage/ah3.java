package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ah3 {
    public zg3 a;

    public ah3(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new yg3(r1.k(i, interpolator, j));
        } else {
            this.a = new wg3(i, interpolator, j);
        }
    }
}
