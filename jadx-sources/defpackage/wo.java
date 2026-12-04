package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wo extends l53 {
    public static final String[] M = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final so N = new so(PointF.class, "topLeft", 0);
    public static final so O = new so(PointF.class, "bottomRight", 1);
    public static final so P = new so(PointF.class, "bottomRight", 2);
    public static final so Q = new so(PointF.class, "topLeft", 3);
    public static final so R = new so(PointF.class, "position", 4);

    public static void P(t53 t53Var) {
        View view = t53Var.b;
        HashMap hashMap = t53Var.a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", view.getParent());
    }

    @Override // defpackage.l53
    public final void e(t53 t53Var) {
        P(t53Var);
    }

    @Override // defpackage.l53
    public final void h(t53 t53Var) {
        P(t53Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l53
    public final Animator l(ViewGroup viewGroup, t53 t53Var, t53 t53Var2) {
        int i;
        wo woVar;
        ObjectAnimator ofObject;
        if (t53Var == null) {
            return null;
        }
        HashMap hashMap = t53Var.a;
        if (t53Var2 == null) {
            return null;
        }
        HashMap hashMap2 = t53Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = t53Var2.b;
        Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
        Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        se3.a(view, i2, i4, i6, i8);
        if (i14 != 2) {
            woVar = this;
            if (i2 == i3 && i4 == i5) {
                woVar.E.getClass();
                ofObject = ObjectAnimator.ofObject(view, P, (TypeConverter) null, f53.a(i6, i8, i7, i9));
            } else {
                woVar.E.getClass();
                ofObject = ObjectAnimator.ofObject(view, Q, (TypeConverter) null, f53.a(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            woVar = this;
            woVar.E.getClass();
            ofObject = ObjectAnimator.ofObject(view, R, (TypeConverter) null, f53.a(i2, i4, i3, i5));
        } else {
            woVar = this;
            vo voVar = new vo(view);
            woVar.E.getClass();
            ObjectAnimator ofObject2 = ObjectAnimator.ofObject(voVar, N, (TypeConverter) null, f53.a(i2, i4, i3, i5));
            woVar.E.getClass();
            ObjectAnimator ofObject3 = ObjectAnimator.ofObject(voVar, O, (TypeConverter) null, f53.a(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofObject2, ofObject3);
            animatorSet.addListener(new to(voVar));
            ofObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            fr0.H(viewGroup4, true);
            woVar.q().a(new uo(viewGroup4));
        }
        return ofObject;
    }

    @Override // defpackage.l53
    public final String[] s() {
        return M;
    }
}
