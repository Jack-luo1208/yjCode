package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b8 {
    public int a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public b8(View view) {
        this.a = -1;
        this.b = view;
        this.c = d9.a();
    }

    public b8(y3 y3Var, uz1 uz1Var, km kmVar) {
        List k;
        uz1Var.getClass();
        this.e = y3Var;
        this.f = uz1Var;
        zc0 zc0Var = zc0.h;
        this.b = zc0Var;
        this.c = zc0Var;
        this.d = new ArrayList();
        sw0 sw0Var = y3Var.a;
        sw0Var.getClass();
        URI g = sw0Var.g();
        if (g.getHost() == null) {
            k = ka3.k(Proxy.NO_PROXY);
        } else {
            List<Proxy> select = y3Var.j.select(g);
            k = (select == null || select.isEmpty()) ? ka3.k(Proxy.NO_PROXY) : ka3.w(select);
        }
        this.b = k;
        this.a = 0;
    }

    public void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((ru) this.d) != null) {
                if (((ru) this.f) == null) {
                    this.f = new ru();
                }
                ru ruVar = (ru) this.f;
                ruVar.c = null;
                ruVar.b = false;
                ruVar.d = null;
                ruVar.a = false;
                WeakHashMap weakHashMap = tc3.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    ruVar.b = true;
                    ruVar.c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    ruVar.a = true;
                    ruVar.d = backgroundTintMode;
                }
                if (ruVar.b || ruVar.a) {
                    d9.e(background, ruVar, view.getDrawableState());
                    return;
                }
            }
            ru ruVar2 = (ru) this.e;
            if (ruVar2 != null) {
                d9.e(background, ruVar2, view.getDrawableState());
                return;
            }
            ru ruVar3 = (ru) this.d;
            if (ruVar3 != null) {
                d9.e(background, ruVar3, view.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        ru ruVar = (ru) this.e;
        if (ruVar != null) {
            return (ColorStateList) ruVar.c;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        ru ruVar = (ru) this.e;
        if (ruVar != null) {
            return (PorterDuff.Mode) ruVar.d;
        }
        return null;
    }

    public boolean d() {
        return this.a < ((List) this.b).size() || !((ArrayList) this.d).isEmpty();
    }

    public void e(AttributeSet attributeSet, int i) {
        ColorStateList f;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = b42.A;
        rz O = rz.O(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) O.j;
        View view2 = (View) this.b;
        tc3.o(view2, view2.getContext(), iArr, attributeSet, (TypedArray) O.j, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                d9 d9Var = (d9) this.c;
                Context context2 = view.getContext();
                int i2 = this.a;
                synchronized (d9Var) {
                    f = d9Var.a.f(context2, i2);
                }
                if (f != null) {
                    h(f);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(O.C(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(s90.c(typedArray.getInt(2, -1), null));
            }
            O.R();
        } catch (Throwable th) {
            O.R();
            throw th;
        }
    }

    public void f() {
        this.a = -1;
        h(null);
        a();
    }

    public void g(int i) {
        ColorStateList colorStateList;
        this.a = i;
        d9 d9Var = (d9) this.c;
        if (d9Var != null) {
            Context context = ((View) this.b).getContext();
            synchronized (d9Var) {
                colorStateList = d9Var.a.f(context, i);
            }
        } else {
            colorStateList = null;
        }
        h(colorStateList);
        a();
    }

    public void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((ru) this.d) == null) {
                this.d = new ru();
            }
            ru ruVar = (ru) this.d;
            ruVar.c = colorStateList;
            ruVar.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void i(ColorStateList colorStateList) {
        if (((ru) this.e) == null) {
            this.e = new ru();
        }
        ru ruVar = (ru) this.e;
        ruVar.c = colorStateList;
        ruVar.b = true;
        a();
    }

    public void j(PorterDuff.Mode mode) {
        if (((ru) this.e) == null) {
            this.e = new ru();
        }
        ru ruVar = (ru) this.e;
        ruVar.d = mode;
        ruVar.a = true;
        a();
    }
}
