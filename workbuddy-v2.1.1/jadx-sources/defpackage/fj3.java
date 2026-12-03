package defpackage;

import com.facebook.yoga.YogaNative;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fj3 {
    public long a;

    public final void finalize() {
        long j = this.a;
        if (j != 0) {
            this.a = 0L;
            YogaNative.jni_YGConfigFreeJNI(j);
        }
    }
}
