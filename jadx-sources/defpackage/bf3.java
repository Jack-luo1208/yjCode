package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import java.util.Collection;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bf3 extends af3 {
    public final LinkedHashSet f;

    public bf3(FrameLayout frameLayout) {
        super(frameLayout);
        this.f = new LinkedHashSet();
    }

    @Override // defpackage.af3
    public final Collection a() {
        return this.f;
    }

    @Override // defpackage.af3
    public final void d(dd2 dd2Var) {
        ef3 ef3Var;
        Rect rect;
        FrameLayout frameLayout = this.e;
        Rect rect2 = this.c;
        frameLayout.getDrawingRect(rect2);
        if (rect2.isEmpty()) {
            return;
        }
        Rect rect3 = this.d;
        rect3.set(rect2);
        double d = -rect3.width();
        double d2 = this.a;
        rect3.inset((int) (d * d2), (int) ((-rect3.height()) * d2));
        for (dd2 dd2Var2 : dd2Var != null ? zk2.w(dd2Var) : us.J0(this.f)) {
            Rect containerRelativeRect = dd2Var2.getContainerRelativeRect();
            if (bq1.L(containerRelativeRect, rect2)) {
                ef3Var = ef3.Visible;
                rect = rect2;
            } else if (bq1.L(containerRelativeRect, rect3)) {
                ef3Var = ef3.Prerender;
                rect = rect3;
            } else {
                ef3Var = ef3.Hidden;
                rect = this.b;
            }
            dd2Var2.q(ef3Var, rect);
        }
    }
}
