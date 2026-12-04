package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o43 {
    public final int a;
    public final View b;

    public o43(View view, int i) {
        this.a = i;
        this.b = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o43) && ((o43) obj).a == this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }
}
