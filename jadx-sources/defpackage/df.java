package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class df extends Drawable implements b23 {
    public final WeakReference h;
    public final zk1 i;
    public final c23 j;
    public final Rect k;
    public final ff l;
    public float m;
    public float n;
    public final int o;
    public float p;
    public float q;
    public float r;
    public WeakReference s;
    public WeakReference t;

    public df(Context context, ef efVar) {
        t13 t13Var;
        WeakReference weakReference = new WeakReference(context);
        this.h = weakReference;
        pa3.f(context, pa3.d, "Theme.MaterialComponents");
        this.k = new Rect();
        c23 c23Var = new c23(this);
        this.j = c23Var;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = c23Var.a;
        textPaint.setTextAlign(align);
        ff ffVar = new ff(context, efVar);
        this.l = ffVar;
        boolean f = f();
        ef efVar2 = ffVar.b;
        zk1 zk1Var = new zk1(vq2.a(context, f ? efVar2.n.intValue() : efVar2.l.intValue(), f() ? efVar2.o.intValue() : efVar2.m.intValue()).a());
        this.i = zk1Var;
        i();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && c23Var.g != (t13Var = new t13(context2, efVar2.k.intValue()))) {
            c23Var.b(t13Var, context2);
            j();
            l();
            invalidateSelf();
        }
        int i = efVar2.s;
        if (i != -2) {
            this.o = ((int) Math.pow(10.0d, i - 1.0d)) - 1;
        } else {
            this.o = efVar2.t;
        }
        c23Var.e = true;
        l();
        invalidateSelf();
        h();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(efVar2.i.intValue());
        if (zk1Var.i.d != valueOf) {
            zk1Var.o(valueOf);
            invalidateSelf();
        }
        j();
        WeakReference weakReference2 = this.s;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.s.get();
            WeakReference weakReference3 = this.t;
            k(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        l();
        setVisible(efVar2.A.booleanValue(), false);
    }

    @Override // defpackage.b23
    public final void a() {
        invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.ViewParent] */
    public final void b(View view, View view2) {
        float f;
        float f2;
        View view3;
        boolean z;
        FrameLayout d = d();
        if (d == null) {
            float y = view.getY();
            f2 = view.getX();
            view3 = view.getParent();
            f = y;
        } else {
            f = 0.0f;
            f2 = 0.0f;
            view3 = d;
        }
        while (true) {
            z = view3 instanceof View;
            if (!z || view3 == view2) {
                break;
            }
            ViewParent parent = view3.getParent();
            if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getClipChildren()) {
                break;
            }
            View view4 = view3;
            f += view4.getY();
            f2 += view4.getX();
            view3 = view3.getParent();
        }
        if (z) {
            float f3 = (this.n - this.r) + f;
            float f4 = (this.m - this.q) + f2;
            View view5 = view3;
            float height = ((this.n + this.r) - view5.getHeight()) + f;
            float width = ((this.m + this.q) - view5.getWidth()) + f2;
            if (f3 < 0.0f) {
                this.n = Math.abs(f3) + this.n;
            }
            if (f4 < 0.0f) {
                this.m = Math.abs(f4) + this.m;
            }
            if (height > 0.0f) {
                this.n -= Math.abs(height);
            }
            if (width > 0.0f) {
                this.m -= Math.abs(width);
            }
        }
    }

    public final String c() {
        ff ffVar = this.l;
        boolean a = ffVar.a();
        ef efVar = ffVar.b;
        WeakReference weakReference = this.h;
        if (!a) {
            if (!g()) {
                return null;
            }
            int i = this.o;
            if (i == -2 || e() <= i) {
                return NumberFormat.getInstance(efVar.u).format(e());
            }
            Context context = (Context) weakReference.get();
            return context == null ? "" : String.format(efVar.u, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(i), "+");
        }
        ef efVar2 = ffVar.b;
        String str = efVar2.q;
        int i2 = efVar2.s;
        if (i2 == -2 || str == null || str.length() <= i2) {
            return str;
        }
        Context context2 = (Context) weakReference.get();
        if (context2 == null) {
            return "";
        }
        return String.format(context2.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i2 - 1), "…");
    }

    public final FrameLayout d() {
        WeakReference weakReference = this.t;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String c;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.i.draw(canvas);
        if (!f() || (c = c()) == null) {
            return;
        }
        Rect rect = new Rect();
        c23 c23Var = this.j;
        c23Var.a.getTextBounds(c, 0, c.length(), rect);
        float exactCenterY = this.n - rect.exactCenterY();
        canvas.drawText(c, this.m, rect.bottom <= 0 ? (int) exactCenterY : Math.round(exactCenterY), c23Var.a);
    }

    public final int e() {
        int i = this.l.b.r;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    public final boolean f() {
        return this.l.a() || g();
    }

    public final boolean g() {
        ff ffVar = this.l;
        return (ffVar.a() || ffVar.b.r == -1) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.l.b.p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h() {
        this.j.e = true;
        i();
        l();
        invalidateSelf();
    }

    public final void i() {
        Context context = (Context) this.h.get();
        if (context == null) {
            return;
        }
        boolean f = f();
        ff ffVar = this.l;
        this.i.setShapeAppearanceModel(vq2.a(context, f ? ffVar.b.n.intValue() : ffVar.b.l.intValue(), f() ? ffVar.b.o.intValue() : ffVar.b.m.intValue()).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    public final void j() {
        this.j.a.setColor(this.l.b.j.intValue());
        invalidateSelf();
    }

    public final void k(View view, FrameLayout frameLayout) {
        this.s = new WeakReference(view);
        this.t = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        l();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df.l():void");
    }

    @Override // android.graphics.drawable.Drawable, defpackage.b23
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        ff ffVar = this.l;
        ffVar.a.p = i;
        ffVar.b.p = i;
        this.j.a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
