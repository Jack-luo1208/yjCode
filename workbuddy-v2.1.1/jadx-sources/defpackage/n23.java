package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n23 extends l53 {
    @Override // defpackage.l53
    public final void e(t53 t53Var) {
        View view = t53Var.b;
        if (view instanceof TextView) {
            t53Var.a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // defpackage.l53
    public final void h(t53 t53Var) {
        View view = t53Var.b;
        if (view instanceof TextView) {
            t53Var.a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // defpackage.l53
    public final Animator l(ViewGroup viewGroup, t53 t53Var, t53 t53Var2) {
        if (t53Var == null || t53Var2 == null || !(t53Var.b instanceof TextView)) {
            return null;
        }
        View view = t53Var2.b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap hashMap = t53Var.a;
        HashMap hashMap2 = t53Var2.a;
        float floatValue = hashMap.get("android:textscale:scale") != null ? ((Float) hashMap.get("android:textscale:scale")).floatValue() : 1.0f;
        float floatValue2 = hashMap2.get("android:textscale:scale") != null ? ((Float) hashMap2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (floatValue == floatValue2) {
            return null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(floatValue, floatValue2);
        ofFloat.addUpdateListener(new wi(4, textView));
        return ofFloat;
    }
}
