package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d9 {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static d9 c;
    public qi2 a;

    public static synchronized d9 a() {
        d9 d9Var;
        synchronized (d9.class) {
            try {
                if (c == null) {
                    d();
                }
                d9Var = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return d9Var;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter e;
        synchronized (d9.class) {
            e = qi2.e(i, mode);
        }
        return e;
    }

    public static synchronized void d() {
        synchronized (d9.class) {
            if (c == null) {
                d9 d9Var = new d9();
                c = d9Var;
                d9Var.a = qi2.b();
                qi2 qi2Var = c.a;
                c9 c9Var = new c9();
                synchronized (qi2Var) {
                    qi2Var.e = c9Var;
                }
            }
        }
    }

    public static void e(Drawable drawable, ru ruVar, int[] iArr) {
        PorterDuff.Mode mode = qi2.f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = ruVar.b;
        if (!z && !ruVar.a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        ColorStateList colorStateList = z ? (ColorStateList) ruVar.c : null;
        PorterDuff.Mode mode2 = ruVar.a ? (PorterDuff.Mode) ruVar.d : qi2.f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilter = qi2.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.c(context, i);
    }
}
