package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class yj1 {
    public final PathInterpolator a = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
    public final View b;
    public final int c;
    public final int d;
    public final int e;
    public oe f;

    public yj1(View view) {
        this.b = view;
        Context context = view.getContext();
        this.c = ij.V(context, R.attr.motionDurationMedium2, 300);
        this.d = ij.V(context, R.attr.motionDurationShort3, 150);
        this.e = ij.V(context, R.attr.motionDurationShort2, 100);
    }
}
