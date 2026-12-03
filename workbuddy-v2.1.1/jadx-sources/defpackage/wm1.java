package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wm1 extends rg1 implements km1 {
    public static final Method K;
    public tw2 J;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                K = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // defpackage.rg1
    public final oa0 b(Context context, boolean z) {
        vm1 vm1Var = new vm1(context, z);
        vm1Var.setHoverListener(this);
        return vm1Var;
    }

    @Override // defpackage.km1
    public final void i(hm1 hm1Var, MenuItem menuItem) {
        tw2 tw2Var = this.J;
        if (tw2Var != null) {
            tw2Var.i(hm1Var, menuItem);
        }
    }

    @Override // defpackage.km1
    public final void j(hm1 hm1Var, lm1 lm1Var) {
        tw2 tw2Var = this.J;
        if (tw2Var != null) {
            tw2Var.j(hm1Var, lm1Var);
        }
    }
}
