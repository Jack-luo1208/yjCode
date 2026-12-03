package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vy2 {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ wy2 E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public mm1 z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public vy2(wy2 wy2Var, Menu menu) {
        this.E = wy2Var;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        wy2 wy2Var = this.E;
        Context context = wy2Var.c;
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.y != null) {
            if (context.isRestricted()) {
                w82.r("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            if (wy2Var.d == null) {
                wy2Var.d = wy2.a(context);
            }
            Object obj = wy2Var.d;
            String str = this.y;
            uy2 uy2Var = new uy2();
            uy2Var.b = obj;
            Class<?> cls = obj.getClass();
            try {
                uy2Var.c = cls.getMethod(str, uy2.d);
                menuItem.setOnMenuItemClickListener(uy2Var);
            } catch (Exception e) {
                StringBuilder q = st2.q("Couldn't resolve menu item onClick handler ", str, " in class ");
                q.append(cls.getName());
                InflateException inflateException = new InflateException(q.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof lm1) {
                lm1 lm1Var = (lm1) menuItem;
                lm1Var.x = (lm1Var.x & (-5)) | 4;
            } else if (menuItem instanceof pm1) {
                pm1 pm1Var = (pm1) menuItem;
                xy2 xy2Var = pm1Var.c;
                try {
                    if (pm1Var.d == null) {
                        pm1Var.d = xy2Var.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    pm1Var.d.invoke(xy2Var, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, wy2.e, wy2Var.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        mm1 mm1Var = this.z;
        if (mm1Var != null) {
            if (menuItem instanceof xy2) {
                ((xy2) menuItem).a(mm1Var);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof xy2;
        if (z2) {
            ((xy2) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            jm1.e(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((xy2) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            jm1.i(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((xy2) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            jm1.d(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((xy2) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            jm1.h(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((xy2) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                jm1.g(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((xy2) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                jm1.f(menuItem, colorStateList);
            }
        }
    }
}
