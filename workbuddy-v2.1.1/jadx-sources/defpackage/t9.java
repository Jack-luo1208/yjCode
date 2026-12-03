package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t9 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ t9(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                ca caVar = (ca) obj;
                if (!caVar.getInternalPopup().c()) {
                    caVar.m.n(caVar.getTextDirection(), caVar.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = caVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            case 1:
                z9 z9Var = (z9) obj;
                ca caVar2 = z9Var.N;
                if (!caVar2.isAttachedToWindow() || !caVar2.getGlobalVisibleRect(z9Var.L)) {
                    z9Var.dismiss();
                    break;
                } else {
                    z9Var.s();
                    z9Var.a();
                    break;
                }
                break;
            case 2:
                no noVar = (no) obj;
                ArrayList arrayList = noVar.o;
                if (noVar.c() && arrayList.size() > 0 && !((mo) arrayList.get(0)).a.F) {
                    View view = noVar.v;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((mo) it.next()).a.a();
                        }
                        break;
                    } else {
                        noVar.dismiss();
                        break;
                    }
                }
                break;
            default:
                yw2 yw2Var = (yw2) obj;
                wm1 wm1Var = yw2Var.o;
                if (yw2Var.c() && !wm1Var.F) {
                    View view2 = yw2Var.t;
                    if (view2 != null && view2.isShown()) {
                        wm1Var.a();
                        break;
                    } else {
                        yw2Var.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
