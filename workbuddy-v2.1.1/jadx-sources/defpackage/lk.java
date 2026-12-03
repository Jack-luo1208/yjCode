package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lk {
    public final px1 a;
    public final c5 b;
    public final il0 c;
    public final tw2 d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public volatile j10 h;
    public final ConcurrentHashMap i;
    public volatile int j;
    public volatile boolean k;
    public final il0 l;
    public int m;
    public volatile Map n;
    public volatile Set o;

    public lk(px1 px1Var, c5 c5Var, il0 il0Var, tw2 tw2Var, int i, boolean z, boolean z2) {
        this.a = px1Var;
        this.b = c5Var;
        this.c = il0Var;
        this.d = tw2Var;
        this.e = z;
        int e = (e(tw2Var) * i) / WorkletsWebSocket.CLOSE_NORMAL;
        e = e < 1 ? 1 : e;
        this.f = e;
        this.g = z2 && tw2Var.z() == 1;
        this.i = new ConcurrentHashMap();
        this.l = new il0(tw2Var.z());
        this.m = -1;
        this.n = ad0.h;
        this.o = dd0.h;
        b(e(tw2Var));
        this.j = (int) (e * 0.5f);
    }

    public static int e(tw2 tw2Var) {
        long z = 1000 / (((d5) tw2Var.i).f / tw2Var.z());
        if (z < 1) {
            z = 1;
        }
        return (int) z;
    }

    public final void a() {
        j10.n(this.h);
        this.h = null;
        Collection values = this.i.values();
        values.getClass();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            ((kk) it.next()).a.close();
        }
        this.i.clear();
        this.m = -1;
    }

    public final void b(int i) {
        tw2 tw2Var = this.d;
        int i2 = ((d5) tw2Var.i).f;
        int A = tw2Var.A();
        if (A < 1) {
            A = 1;
        }
        int i3 = i2 * A;
        il0 il0Var = this.c;
        int z = this.d.z();
        int e = e(this.d);
        if (i > e) {
            i = e;
        }
        int i4 = i >= 1 ? i : 1;
        int i5 = il0Var.h;
        if (i4 > i5) {
            i4 = i5;
        }
        float f = (i3 / 1000.0f) * i4;
        if (f < 0.0f) {
            f = 0.0f;
        }
        float f2 = z;
        if (f > f2) {
            f = f2;
        }
        float f3 = f2 / f;
        int i6 = 0;
        z01 d0 = a21.d0(0, z);
        int j0 = uj1.j0(ws.T(d0));
        if (j0 < 16) {
            j0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0);
        Iterator it = d0.iterator();
        while (true) {
            y01 y01Var = (y01) it;
            if (!y01Var.j) {
                this.n = linkedHashMap;
                this.o = us.K0(this.n.values());
                return;
            } else {
                Object next = y01Var.next();
                int intValue = ((Number) next).intValue();
                if (((int) (intValue % f3)) == 0) {
                    i6 = intValue;
                }
                linkedHashMap.put(next, Integer.valueOf(i6));
            }
        }
    }

    public final r5 c(int i) {
        r5 r5Var;
        il0 il0Var = this.l;
        Iterator it = new z01(0, il0Var.h, 1).iterator();
        do {
            y01 y01Var = (y01) it;
            r5Var = null;
            if (!y01Var.j) {
                break;
            }
            int g = il0Var.g(i - y01Var.nextInt());
            kk kkVar = (kk) this.i.get(Integer.valueOf(g));
            if (kkVar != null) {
                if (kkVar.b || !kkVar.a.y()) {
                    kkVar = null;
                }
                if (kkVar != null) {
                    r5Var = new r5(g, kkVar.a);
                }
            }
        } while (r5Var == null);
        return r5Var;
    }

    public final jp0 d(int i) {
        r5 c = c(i);
        int i2 = 1;
        if (c == null) {
            return new jp0((Object) null, i2, yq0.j);
        }
        j10 clone = c.i.clone();
        this.m = c.h;
        return new jp0(clone, i2, yq0.i);
    }

    public final void f(int i, int i2) {
        if ((this.e && (i == 0 || i2 == 0)) || this.k) {
            return;
        }
        this.k = true;
        b6.a.execute(new jk(this, i, i2, 0));
    }

    public final void g(int i, j10 j10Var) {
        j10 j;
        r5 c = c(i);
        c5 c5Var = this.b;
        if (c != null && (j = c.i.j()) != null) {
            try {
                int i2 = c.h;
                if (i2 < i) {
                    Bitmap bitmap = (Bitmap) j.u();
                    if (j10Var.y() && !j10Var.u().equals(bitmap)) {
                        Canvas canvas = new Canvas((Bitmap) j10Var.u());
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    }
                    Iterator it = new z01(i2 + 1, i, 1).iterator();
                    while (((y01) it).j) {
                        c5Var.p(((y01) it).nextInt(), (Bitmap) j10Var.u());
                    }
                    j.close();
                    return;
                }
                j.close();
            } finally {
            }
        }
        if (j10Var.y()) {
            new Canvas((Bitmap) j10Var.u()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
        Iterator it2 = new z01(0, i, 1).iterator();
        while (true) {
            y01 y01Var = (y01) it2;
            if (!y01Var.j) {
                return;
            } else {
                c5Var.p(y01Var.nextInt(), (Bitmap) j10Var.u());
            }
        }
    }
}
