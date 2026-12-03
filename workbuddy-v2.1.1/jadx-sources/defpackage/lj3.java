package defpackage;

import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lj3 extends YogaNodeJNIBase {
    public final void finalize() {
        long j = this.i;
        if (j != 0) {
            this.i = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
