package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ei3 implements di3 {
    public final v30 b;

    public ei3() {
        this.b = Build.VERSION.SDK_INT >= 34 ? w30.h : ks1.k;
        new ArrayList(new vb(new Integer[]{1, 2, 4, 8, 16, 32, 64, 128}, true));
    }
}
