package defpackage;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public interface rq1 {
    boolean a();

    void b(MotionEvent motionEvent);

    Boolean c(ut0 ut0Var);

    boolean d();

    boolean e(List list, uq1 uq1Var);

    boolean f(boolean z);

    boolean g(MotionEvent motionEvent);

    Boolean h(View view, MotionEvent motionEvent);

    boolean i();

    void j(MotionEvent motionEvent);

    void k(uq1 uq1Var, int i);

    void l(uq1 uq1Var);

    boolean m();

    default boolean n(View view) {
        view.getClass();
        return view.isPressed();
    }
}
