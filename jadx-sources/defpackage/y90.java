package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class y90 extends ImageView {
    public static boolean n = false;
    public final uc h;
    public float i;
    public g8 j;
    public boolean k;
    public boolean l;
    public Object m;

    public y90(Context context) {
        super(context);
        this.h = new uc();
        this.i = 0.0f;
        this.k = false;
        this.l = false;
        this.m = null;
        a(context);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        n = z;
    }

    public final void a(Context context) {
        try {
            ir0.d0();
            g8 g8Var = this.j;
            if (g8Var == null) {
                g8Var = new g8(2);
            }
            this.j = g8Var;
            if (this.k) {
                return;
            }
            boolean z = true;
            this.k = true;
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!n || context.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.l = z;
        } finally {
            ir0.d0();
        }
    }

    public final void b() {
        Drawable drawable;
        if (!this.l || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public float getAspectRatio() {
        return this.i;
    }

    public u90 getController() {
        return (u90) this.j.b;
    }

    public Object getExtraData() {
        return this.m;
    }

    public x90 getHierarchy() {
        x90 x90Var = (x90) this.j.g;
        aq1.o("Hierarchy has not been set", x90Var);
        return x90Var;
    }

    public Drawable getTopLevelDrawable() {
        x90 x90Var = (x90) this.j.g;
        if (x90Var == null) {
            return null;
        }
        return ((nt0) x90Var).d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        g8 g8Var = this.j;
        ((w90) g8Var.c).a(v90.v);
        g8Var.e = true;
        g8Var.d();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        g8 g8Var = this.j;
        ((w90) g8Var.c).a(v90.w);
        g8Var.e = false;
        g8Var.d();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        b();
        g8 g8Var = this.j;
        ((w90) g8Var.c).a(v90.v);
        g8Var.e = true;
        g8Var.d();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        uc ucVar = this.h;
        ucVar.a = i;
        ucVar.b = i2;
        float f = this.i;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (f > 0.0f && layoutParams != null) {
            int i3 = layoutParams.height;
            if (i3 == 0 || i3 == -2) {
                ucVar.b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(ucVar.a) - paddingRight) / f) + paddingBottom), ucVar.b), 1073741824);
            } else {
                int i4 = layoutParams.width;
                if (i4 == 0 || i4 == -2) {
                    ucVar.a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(ucVar.b) - paddingBottom) * f) + paddingRight), ucVar.a), 1073741824);
                }
            }
        }
        super.onMeasure(ucVar.a, ucVar.b);
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        b();
        g8 g8Var = this.j;
        ((w90) g8Var.c).a(v90.w);
        g8Var.e = false;
        g8Var.d();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u90 u90Var;
        g8 g8Var = this.j;
        if (g8Var.h() && (u90Var = (u90) g8Var.b) != null) {
            y yVar = (y) u90Var;
            Class cls = y.s;
            wg0.a.getClass();
            if (js1.k(2)) {
                wg0.m(cls, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(yVar)), yVar.h, motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        b();
    }

    public void setAspectRatio(float f) {
        if (f == this.i) {
            return;
        }
        this.i = f;
        requestLayout();
    }

    public void setController(u90 u90Var) {
        this.j.m(u90Var);
        x90 x90Var = (x90) this.j.g;
        super.setImageDrawable(x90Var == null ? null : ((nt0) x90Var).d);
    }

    public void setExtraData(Object obj) {
        this.m = obj;
    }

    public void setHierarchy(x90 x90Var) {
        u90 u90Var;
        g8 g8Var = this.j;
        ((w90) g8Var.c).a(v90.h);
        boolean h = g8Var.h();
        x90 x90Var2 = (x90) g8Var.g;
        sj2 sj2Var = x90Var2 == null ? null : ((nt0) x90Var2).d;
        if (sj2Var != null) {
            sj2Var.l = null;
        }
        aq1.o("Hierarchy cannot be null", x90Var);
        g8Var.g = x90Var;
        sj2 sj2Var2 = ((nt0) x90Var).d;
        g8Var.j(sj2Var2 == null || sj2Var2.isVisible());
        x90 x90Var3 = (x90) g8Var.g;
        sj2 sj2Var3 = x90Var3 == null ? null : ((nt0) x90Var3).d;
        if (sj2Var3 != null) {
            sj2Var3.l = g8Var;
        }
        if (h && (u90Var = (u90) g8Var.b) != null) {
            ((lx1) u90Var).r(x90Var);
        }
        x90 x90Var4 = (x90) this.j.g;
        super.setImageDrawable(x90Var4 != null ? ((nt0) x90Var4).d : null);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        a(getContext());
        this.j.m(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        a(getContext());
        this.j.m(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i) {
        a(getContext());
        this.j.m(null);
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        a(getContext());
        this.j.m(null);
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.l = z;
    }

    @Override // android.view.View
    public final String toString() {
        rz Q = wu1.Q(this);
        g8 g8Var = this.j;
        Q.o("holder", g8Var != null ? g8Var.toString() : "<no holder set>");
        return Q.toString();
    }
}
