package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a52 extends ut0 {
    public final boolean R = true;
    public final /* synthetic */ b52 S;

    public a52(b52 b52Var, int i) {
        this.S = b52Var;
        this.d = i;
        this.v = false;
    }

    public final void M(MotionEvent motionEvent) {
        wt0 wt0Var;
        ArrayList arrayList;
        if (this.h == 0) {
            b52 b52Var = this.S;
            if (b52Var.f && (wt0Var = this.F) != null && ((arrayList = wt0Var.f) == null || !arrayList.isEmpty())) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((ut0) it.next()).h == 4) {
                        break;
                    }
                }
            }
            d();
            b52Var.f = false;
        }
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 10) {
            k();
        }
    }

    @Override // defpackage.ut0
    public final boolean r() {
        return this.R;
    }

    @Override // defpackage.ut0
    public final void v() {
        wt0 wt0Var;
        b52 b52Var = this.S;
        if (!b52Var.f && (wt0Var = this.F) != null) {
            wt0Var.o = true;
        }
        b52Var.f = true;
    }

    @Override // defpackage.ut0
    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        M(motionEvent);
    }

    @Override // defpackage.ut0
    public final void y(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        M(motionEvent);
    }
}
