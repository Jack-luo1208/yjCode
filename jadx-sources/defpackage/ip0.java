package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.a;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ip0 implements LayoutInflater.Factory2 {
    public final up0 h;

    public ip0(up0 up0Var) {
        this.h = up0Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        a g;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        up0 up0Var = this.h;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, up0Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x32.a);
            int i = 0;
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z = dp0.class.isAssignableFrom(op0.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (z) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    dp0 C = resourceId != -1 ? up0Var.C(resourceId) : null;
                    if (C == null && string != null) {
                        C = up0Var.D(string);
                    }
                    if (C == null && id != -1) {
                        C = up0Var.C(id);
                    }
                    if (C == null) {
                        op0 I = up0Var.I();
                        context.getClassLoader();
                        C = I.a(attributeValue);
                        C.u = true;
                        C.E = resourceId != 0 ? resourceId : id;
                        C.F = id;
                        C.G = string;
                        C.v = true;
                        C.A = up0Var;
                        fp0 fp0Var = up0Var.w;
                        C.B = fp0Var;
                        x7 x7Var = fp0Var.v;
                        C.M = true;
                        if ((fp0Var == null ? null : fp0Var.u) != null) {
                            C.M = true;
                        }
                        g = up0Var.a(C);
                        if (up0.L(2)) {
                            Log.v("FragmentManager", "Fragment " + C + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (C.v) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        C.v = true;
                        C.A = up0Var;
                        fp0 fp0Var2 = up0Var.w;
                        C.B = fp0Var2;
                        x7 x7Var2 = fp0Var2.v;
                        C.M = true;
                        if ((fp0Var2 == null ? null : fp0Var2.u) != null) {
                            C.M = true;
                        }
                        g = up0Var.g(C);
                        if (up0.L(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    dq0 dq0Var = eq0.a;
                    eq0.b(new fq0(C, viewGroup, 0));
                    eq0.a(C).getClass();
                    C.N = viewGroup;
                    g.k();
                    g.j();
                    View view2 = C.O;
                    if (view2 == null) {
                        w82.r(jv1.g("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (C.O.getTag() == null) {
                        C.O.setTag(string);
                    }
                    C.O.addOnAttachStateChangeListener(new hp0(this, i, g));
                    return C.O;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
