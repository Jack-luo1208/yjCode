package defpackage;

import android.graphics.Rect;
import android.view.View;
import com.facebook.react.bridge.ReactContext;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class pf {
    public int a;
    public final Object b;
    public final Object c;

    public pf(ReactContext reactContext, int i) {
        reactContext.getClass();
        this.b = reactContext;
        this.a = i;
        this.c = a21.x(reactContext);
    }

    public pf(ve2 ve2Var) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = ve2Var;
    }

    public pf(zb0 zb0Var) {
        this.a = 0;
        this.c = new u10();
        this.b = zb0Var;
    }

    public static pf e(ve2 ve2Var, int i) {
        if (i == 0) {
            return new cv1(ve2Var, 0);
        }
        int i2 = 1;
        if (i == 1) {
            return new cv1(ve2Var, i2);
        }
        ya.i("invalid orientation");
        return null;
    }

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h(View view);

    public abstract int i(View view);

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public abstract int p();

    public abstract int q(View view);

    public abstract int r(View view);

    public abstract void s(int i);
}
