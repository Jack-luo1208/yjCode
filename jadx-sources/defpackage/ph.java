package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ph {
    public final px1 a;
    public final qh b;
    public final tw2 c;
    public final c5 d;
    public final boolean e;
    public final rh f;
    public final d10 g;
    public final Bitmap.Config h = Bitmap.Config.ARGB_8888;
    public final Paint i = new Paint(6);
    public Rect j;
    public int k;
    public int l;

    public ph(px1 px1Var, qh qhVar, tw2 tw2Var, c5 c5Var, boolean z, rh rhVar, d10 d10Var) {
        this.a = px1Var;
        this.b = qhVar;
        this.c = tw2Var;
        this.d = c5Var;
        this.e = z;
        this.f = rhVar;
        this.g = d10Var;
        new Path();
        new Matrix();
        d();
    }

    public final void a() {
        if (!this.e) {
            this.b.clear();
            return;
        }
        rh rhVar = this.f;
        if (rhVar != null) {
            rhVar.a();
        }
    }

    public final boolean b(int i, j10 j10Var, Canvas canvas, int i2) {
        if (j10Var == null || !j10.D(j10Var)) {
            return false;
        }
        Bitmap bitmap = (Bitmap) j10Var.u();
        Rect rect = this.j;
        Paint paint = this.i;
        if (rect == null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        } else {
            rect.width();
            rect.height();
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        }
        if (i2 == 3 || this.e) {
            return true;
        }
        this.b.d(i, j10Var);
        return true;
    }

    public final boolean c(Canvas canvas, int i, int i2) {
        j10 g;
        boolean b;
        boolean z;
        boolean p;
        j10 j10Var = null;
        try {
            boolean z2 = false;
            int i3 = 1;
            if (this.e) {
                rh rhVar = this.f;
                j10 d = rhVar != null ? rhVar.d(i, canvas.getWidth(), canvas.getHeight()) : null;
                if (d != null) {
                    try {
                        if (d.y()) {
                            Bitmap bitmap = (Bitmap) d.u();
                            Paint paint = this.i;
                            Rect rect = this.j;
                            if (rect == null) {
                                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                            } else {
                                rect.width();
                                rect.height();
                                canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
                            }
                            d.close();
                            return true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        j10Var = d;
                        j10.n(j10Var);
                        throw th;
                    }
                }
                if (rhVar != null) {
                    rhVar.e(canvas.getWidth(), canvas.getHeight());
                }
                j10.n(d);
                return false;
            }
            qh qhVar = this.b;
            if (i2 != 0) {
                c5 c5Var = this.d;
                if (i2 == 1) {
                    g = qhVar.f();
                    if (g != null && g.y()) {
                        z = c5Var.p(i, (Bitmap) g.u());
                        if (!z) {
                            g.close();
                        }
                        if (z && b(i, g, canvas, 1)) {
                            z2 = true;
                        }
                        b = z2;
                        i3 = 2;
                    }
                    z = false;
                    if (z) {
                        z2 = true;
                    }
                    b = z2;
                    i3 = 2;
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            g = qhVar.b();
                            b = b(i, g, canvas, 3);
                            i3 = -1;
                        }
                        return false;
                    }
                    try {
                        g = this.a.a(this.k, this.l, this.h);
                        if (g.y()) {
                            p = c5Var.p(i, (Bitmap) g.u());
                            if (!p) {
                                g.close();
                            }
                        } else {
                            p = false;
                        }
                        if (p && b(i, g, canvas, 2)) {
                            z2 = true;
                        }
                        b = z2;
                        i3 = 3;
                    } catch (RuntimeException e) {
                        wg0.q(ph.class, "Failed to create frame bitmap", e);
                    }
                }
            } else {
                g = qhVar.g(i);
                b = b(i, g, canvas, 0);
            }
            j10.n(g);
            return (b || i3 == -1) ? b : c(canvas, i, i3);
        } catch (Throwable th2) {
            th = th2;
            j10.n(j10Var);
            throw th;
        }
    }

    public final void d() {
        c5 c5Var = this.d;
        int k = ((d5) c5Var.c).c.k();
        this.k = k;
        if (k == -1) {
            Rect rect = this.j;
            this.k = rect != null ? rect.width() : -1;
        }
        int h = ((d5) c5Var.c).c.h();
        this.l = h;
        if (h == -1) {
            Rect rect2 = this.j;
            this.l = rect2 != null ? rect2.height() : -1;
        }
    }
}
