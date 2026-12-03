package defpackage;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class va {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final int[] d = {R.attr.accessibilityHeading};
    public static final int[] e = {R.attr.accessibilityPaneTitle};
    public static final int[] f = {R.attr.screenReaderFocusable};
    public static final String[] g = {"android.widget.", "android.view.", "android.webkit."};
    public static final cs2 h = new cs2(0);
    public final Object[] a = new Object[2];

    public a8 a(Context context, AttributeSet attributeSet) {
        return new a8(context, attributeSet);
    }

    public c8 b(Context context, AttributeSet attributeSet) {
        return new c8(context, attributeSet, ai.workbuddy.mobile.R.attr.buttonStyle);
    }

    public e8 c(Context context, AttributeSet attributeSet) {
        return new e8(context, attributeSet, ai.workbuddy.mobile.R.attr.checkboxStyle);
    }

    public n9 d(Context context, AttributeSet attributeSet) {
        return new n9(context, attributeSet);
    }

    public na e(Context context, AttributeSet attributeSet) {
        return new na(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String concat;
        cs2 cs2Var = h;
        Constructor constructor = (Constructor) cs2Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    concat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                concat = str;
            }
            constructor = Class.forName(concat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            cs2Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.a);
    }
}
