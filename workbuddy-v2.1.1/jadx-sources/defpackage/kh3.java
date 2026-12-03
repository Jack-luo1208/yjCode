package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class kh3 extends sh3 {
    public static boolean m = false;
    public static Method n;
    public static Class o;
    public static Field p;
    public static Field q;
    public final WindowInsets c;
    public m01[] d;
    public m01 e;
    public wh3 f;
    public m01 g;
    public int h;
    public int i;
    public int j;
    public Rect[][] k;
    public Rect[][] l;

    public kh3(wh3 wh3Var, WindowInsets windowInsets) {
        super(wh3Var);
        this.e = null;
        this.k = new Rect[10][];
        this.l = new Rect[10][];
        this.c = windowInsets;
    }

    private n80 A(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.r()) {
            return n80.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        fk2 F = tx2.F(display, 0);
        fk2 F2 = tx2.F(display, 1);
        fk2 F3 = tx2.F(display, 2);
        fk2 F4 = tx2.F(display, 3);
        return n80.a(point.x, point.y, false, F != null ? F.b : 0, F2 != null ? F2.b : 0, F3 != null ? F3.b : 0, F4 != null ? F4.b : 0);
    }

    private static List<Rect> B(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[tx2.I(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] C(m01 m01Var) {
        ArrayList arrayList = new ArrayList();
        int i = m01Var.a;
        int i2 = m01Var.d;
        int i3 = m01Var.c;
        int i4 = m01Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, m01Var.a, this.i));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.j, i4));
        }
        if (i3 != 0) {
            int i5 = this.j;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.i));
        }
        if (i2 != 0) {
            int i6 = this.i;
            arrayList.add(new Rect(0, i6 - i2, this.j, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private m01 D(int i, boolean z) {
        m01 m01Var = m01.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                m01Var = m01.a(m01Var, E(i2, z));
            }
        }
        return m01Var;
    }

    private m01 G() {
        wh3 wh3Var = this.f;
        return wh3Var != null ? wh3Var.a.j() : m01.e;
    }

    private m01 H(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            w82.t("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!m) {
            J();
        }
        Method method = n;
        if (method != null && o != null && p != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) p.get(q.get(invoke));
                if (rect != null) {
                    return m01.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void J() {
        try {
            n = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            o = cls;
            p = cls.getDeclaredField("mVisibleInsets");
            q = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            p.setAccessible(true);
            q.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        m = true;
    }

    public static boolean L(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    public m01 E(int i, boolean z) {
        m01 j;
        int i2;
        m01 m01Var = m01.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    m01[] m01VarArr = this.d;
                    j = m01VarArr != null ? m01VarArr[tx2.I(8)] : null;
                    if (j != null) {
                        return j;
                    }
                    m01 l = l();
                    m01 G = G();
                    int i3 = l.d;
                    if (i3 > G.d) {
                        return m01.b(0, 0, 0, i3);
                    }
                    m01 m01Var2 = this.g;
                    if (m01Var2 != null && !m01Var2.equals(m01Var) && (i2 = this.g.d) > G.d) {
                        return m01.b(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return k();
                    }
                    if (i == 32) {
                        return i();
                    }
                    if (i == 64) {
                        return m();
                    }
                    if (i == 128) {
                        wh3 wh3Var = this.f;
                        l80 g = wh3Var != null ? wh3Var.a.g() : g();
                        if (g != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            return m01.b(i4 >= 28 ? kw.g(g.a) : 0, i4 >= 28 ? kw.i(g.a) : 0, i4 >= 28 ? kw.h(g.a) : 0, i4 >= 28 ? kw.f(g.a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    m01 G2 = G();
                    m01 j2 = j();
                    return m01.b(Math.max(G2.a, j2.a), 0, Math.max(G2.c, j2.c), Math.max(G2.d, j2.d));
                }
                if ((this.h & 2) == 0) {
                    m01 l2 = l();
                    wh3 wh3Var2 = this.f;
                    j = wh3Var2 != null ? wh3Var2.a.j() : null;
                    int i5 = l2.d;
                    if (j != null) {
                        i5 = Math.min(i5, j.d);
                    }
                    return m01.b(l2.a, 0, l2.c, i5);
                }
            }
        } else {
            if (z) {
                return m01.b(0, Math.max(G().b, l().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return m01.b(0, l().b, 0, 0);
            }
        }
        return m01Var;
    }

    public m01 F(int i) {
        return D(i, true);
    }

    public boolean I(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !E(i, false).equals(m01.e);
    }

    public void K(m01 m01Var) {
        this.g = m01Var;
    }

    @Override // defpackage.sh3
    public void d(View view) {
        this.j = view.getWidth();
        this.i = view.getHeight();
        m01 H = H(view);
        if (H == null) {
            H = m01.e;
        }
        K(H);
    }

    @Override // defpackage.sh3
    public List<Rect> e(int i) {
        return B(this.k, i);
    }

    @Override // defpackage.sh3
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        kh3 kh3Var = (kh3) obj;
        return Objects.equals(this.g, kh3Var.g) && L(this.h, kh3Var.h);
    }

    @Override // defpackage.sh3
    public List<Rect> f(int i) {
        return B(this.l, i);
    }

    @Override // defpackage.sh3
    public m01 h(int i) {
        return D(i, false);
    }

    @Override // defpackage.sh3
    public final m01 l() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = m01.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.sh3
    public void n(View view) {
        A(view);
    }

    @Override // defpackage.sh3
    public void o() {
        for (int i = 1; i <= 512; i <<= 1) {
            int I = tx2.I(i);
            this.k[I] = C(h(i));
            if (i != 8) {
                this.l[I] = C(F(i));
            }
        }
    }

    @Override // defpackage.sh3
    public wh3 p(int i, int i2, int i3, int i4) {
        wh3 g = wh3.g(null, this.c);
        int i5 = Build.VERSION.SDK_INT;
        jh3 ih3Var = i5 >= 36 ? new ih3(g) : i5 >= 35 ? new hh3(g) : i5 >= 34 ? new gh3(g) : i5 >= 31 ? new fh3(g) : i5 >= 30 ? new eh3(g) : i5 >= 29 ? new dh3(g) : new bh3(g);
        ih3Var.h(wh3.e(l(), i, i2, i3, i4));
        ih3Var.f(wh3.e(j(), i, i2, i3, i4));
        return ih3Var.b();
    }

    @Override // defpackage.sh3
    public boolean r() {
        return this.c.isRound();
    }

    @Override // defpackage.sh3
    public boolean s(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !I(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.sh3
    public void t(n80 n80Var) {
    }

    @Override // defpackage.sh3
    public void u(m01[] m01VarArr) {
        this.d = m01VarArr;
    }

    @Override // defpackage.sh3
    public void v(wh3 wh3Var) {
        this.f = wh3Var;
    }

    @Override // defpackage.sh3
    public void x(int i) {
        this.h = i;
    }

    @Override // defpackage.sh3
    public void y(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.k = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.sh3
    public void z(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }
}
