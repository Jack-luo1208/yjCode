package defpackage;

import android.view.Choreographer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class wz1 {
    public static void a(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new y5(runnable, 1));
    }
}
