package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class po0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ qo0 i;

    public /* synthetic */ po0(qo0 qo0Var, int i) {
        this.h = i;
        this.i = qo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        qo0 qo0Var = this.i;
        switch (i) {
            case 0:
                ViewParent parent = qo0Var.k.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                qo0Var.a();
                View view = qo0Var.k;
                if (view.isEnabled() && !view.isLongClickable() && qo0Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    qo0Var.n = true;
                    break;
                }
                break;
        }
    }
}
