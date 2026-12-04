package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b5 extends Drawable implements Animatable {
    public static final is1 y = new is1(13);
    public final q5 h;
    public final ip i;
    public volatile boolean j;
    public long k;
    public long l;
    public long m;
    public int n;
    public long o;
    public long p;
    public int q;
    public int s;
    public int t;
    public m90 w;
    public final long r = 8;
    public final int u = 150;
    public volatile is1 v = y;
    public final a5 x = new a5(0, this);

    public b5(q5 q5Var) {
        this.h = q5Var;
        this.i = new ip(q5Var);
    }

    public final void a() {
        q5 q5Var = this.h;
        if (q5Var != null) {
            q5Var.a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x015b, code lost:
    
        if ((r1 / r7) >= r6.d()) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018b  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b5.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        q5 q5Var = this.h;
        return q5Var != null ? q5Var.a.l : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        q5 q5Var = this.h;
        return q5Var != null ? q5Var.a.k : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        q5 q5Var = this.h;
        if (q5Var != null) {
            ph phVar = q5Var.a;
            phVar.j = rect;
            c5 c5Var = phVar.d;
            d5 d5Var = (d5) c5Var.c;
            if (!d5.a(d5Var.c, rect).equals(d5Var.d)) {
                d5Var = new d5(d5Var.a, d5Var.b, rect, d5Var.h);
            }
            if (d5Var != ((d5) c5Var.c)) {
                c5Var.c = d5Var;
                c5Var.d = new gr0(d5Var, c5Var.a, (tw2) c5Var.e);
            }
            phVar.d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        if (this.j) {
            return false;
        }
        long j = i;
        if (this.l == j) {
            return false;
        }
        this.l = j;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.w == null) {
            this.w = new m90();
        }
        m90 m90Var = this.w;
        m90Var.getClass();
        m90Var.a = i;
        q5 q5Var = this.h;
        if (q5Var != null) {
            q5Var.a.i.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.w == null) {
            this.w = new m90();
        }
        m90 m90Var = this.w;
        m90Var.getClass();
        m90Var.c = colorFilter;
        m90Var.b = colorFilter != null;
        q5 q5Var = this.h;
        if (q5Var != null) {
            q5Var.a.i.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        q5 q5Var;
        if (this.j || (q5Var = this.h) == null || q5Var.b() <= 1) {
            return;
        }
        this.j = true;
        this.t = 0;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = uptimeMillis - this.o;
        this.k = j;
        this.m = j;
        this.l = uptimeMillis - this.p;
        this.n = this.q;
        invalidateSelf();
        this.v.getClass();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.j) {
            long uptimeMillis = SystemClock.uptimeMillis();
            this.o = uptimeMillis - this.k;
            this.p = uptimeMillis - this.l;
            this.q = this.n;
            this.j = false;
            this.k = 0L;
            this.m = 0L;
            this.l = -1L;
            this.n = -1;
            q5 q5Var = this.h;
            if (q5Var != null) {
                q5Var.a();
            }
            unscheduleSelf(this.x);
            this.v.getClass();
        }
    }
}
