package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o8 extends ir0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ o8(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // defpackage.ie3
    public final void a() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                z8 z8Var = ((m8) obj).i;
                z8Var.B.setAlpha(1.0f);
                z8Var.E.d(null);
                z8Var.E = null;
                break;
            case 1:
                z8 z8Var2 = (z8) obj;
                z8Var2.B.setAlpha(1.0f);
                z8Var2.E.d(null);
                z8Var2.E = null;
                break;
            default:
                z8 z8Var3 = (z8) ((m9) obj).j;
                z8Var3.B.setVisibility(8);
                PopupWindow popupWindow = z8Var3.C;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (z8Var3.B.getParent() instanceof View) {
                    View view = (View) z8Var3.B.getParent();
                    WeakHashMap weakHashMap = tc3.a;
                    view.requestApplyInsets();
                }
                z8Var3.B.e();
                z8Var3.E.d(null);
                z8Var3.E = null;
                ViewGroup viewGroup = z8Var3.H;
                WeakHashMap weakHashMap2 = tc3.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }

    @Override // defpackage.ir0, defpackage.ie3
    public void d() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                ((m8) obj).i.B.setVisibility(0);
                break;
            case 1:
                z8 z8Var = (z8) obj;
                z8Var.B.setVisibility(0);
                if (z8Var.B.getParent() instanceof View) {
                    View view = (View) z8Var.B.getParent();
                    WeakHashMap weakHashMap = tc3.a;
                    view.requestApplyInsets();
                    break;
                }
                break;
        }
    }
}
