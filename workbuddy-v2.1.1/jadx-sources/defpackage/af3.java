package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import java.util.Collection;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class af3 {
    public final double a = ir0.d.virtualViewPrerenderRatio();
    public final Rect b = new Rect();
    public final Rect c = new Rect();
    public final Rect d = new Rect();
    public final FrameLayout e;

    public af3(FrameLayout frameLayout) {
        this.e = frameLayout;
    }

    public abstract Collection a();

    public void b(dd2 dd2Var) {
        a().add(dd2Var);
        d(dd2Var);
    }

    public void c(dd2 dd2Var) {
        a().remove(dd2Var);
    }

    public abstract void d(dd2 dd2Var);
}
