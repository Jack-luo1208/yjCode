package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Trace;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.views.text.PreparedLayout;
import com.swmansion.worklets.networking.WorkletsWebSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pc2 extends na implements z62 {
    public static final ViewGroup.LayoutParams A = new ViewGroup.LayoutParams(0, 0);
    public int o;
    public TextUtils.TruncateAt p;
    public boolean q;
    public float r;
    public float s;
    public float t;
    public int u;
    public boolean v;
    public boolean w;
    public hv1 x;
    public Spannable y;
    public PreparedLayout z;

    private int getAvailableVerticalSpace() {
        return (getHeight() - getExtendedPaddingTop()) - getExtendedPaddingBottom();
    }

    @Override // defpackage.z62
    public final int b(float f, float f2) {
        int i;
        int i2;
        CharSequence text = getText();
        int id = getId();
        int i3 = (int) f;
        int i4 = (int) f2;
        Layout layout = getLayout();
        if (layout != null) {
            int lineForVertical = layout.getLineForVertical(i4);
            int lineLeft = (int) layout.getLineLeft(lineForVertical);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if ((text instanceof Spanned) && i3 >= lineLeft && i3 <= lineRight) {
                Spanned spanned = (Spanned) text;
                try {
                    int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i3);
                    int i5 = 0;
                    if (this.z != null) {
                        x72[] x72VarArr = (x72[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, x72.class);
                        if (x72VarArr != null) {
                            int length = text.length();
                            while (i5 < x72VarArr.length) {
                                int spanStart = spanned.getSpanStart(x72VarArr[i5]);
                                int spanEnd = spanned.getSpanEnd(x72VarArr[i5]);
                                if (spanEnd >= offsetForHorizontal && (i2 = spanEnd - spanStart) <= length) {
                                    id = this.z.d[x72VarArr[i5].h];
                                    length = i2;
                                }
                                i5++;
                            }
                            return id;
                        }
                    } else {
                        dc2[] dc2VarArr = (dc2[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, dc2.class);
                        if (dc2VarArr != null) {
                            int length2 = text.length();
                            while (i5 < dc2VarArr.length) {
                                int spanStart2 = spanned.getSpanStart(dc2VarArr[i5]);
                                int spanEnd2 = spanned.getSpanEnd(dc2VarArr[i5]);
                                if (spanEnd2 >= offsetForHorizontal && (i = spanEnd2 - spanStart2) <= length2) {
                                    id = dc2VarArr[i5].h;
                                    length2 = i;
                                }
                                i5++;
                            }
                            return id;
                        }
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    wg0.g("ReactNative", "Crash in HorizontalMeasurementProvider: " + e.getMessage());
                }
            }
        }
        return id;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (tc3.f(this) != null) {
            j1 e = tc3.e(this);
            if (e instanceof pf0) {
                return ((pf0) e).l(motionEvent) || super.dispatchHoverEvent(motionEvent);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        j1 e = tc3.e(this);
        return (e != null && getMovementMethod() == null && (e instanceof sc2) && ((sc2) e).m(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public int getGravityHorizontal() {
        return getGravity() & 8388615;
    }

    public hv1 getOverflow() {
        return this.x;
    }

    public PreparedLayout getPreparedLayout() {
        return this.z;
    }

    public Spannable getSpanned() {
        return this.y;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i() {
        if (!Float.isNaN(this.r)) {
            setTextSize(0, this.r);
        }
        if (Float.isNaN(this.t)) {
            return;
        }
        super.setLetterSpacing(this.t);
    }

    public final void j(Canvas canvas, Spannable spannable, Layout layout, wn[] wnVarArr) {
        getPaint().setColor(getCurrentTextColor());
        getPaint().drawableState = getDrawableState();
        k(canvas, spannable, layout, wnVarArr, true, true);
        canvas.save();
        canvas.translate(getCompoundPaddingLeft(), l(layout) + getExtendedPaddingTop());
        layout.draw(canvas);
        canvas.restore();
        k(canvas, spannable, layout, wnVarArr, false, true);
    }

    public final void k(Canvas canvas, Spannable spannable, Layout layout, wn[] wnVarArr, boolean z, boolean z2) {
        if (wnVarArr.length == 0) {
            return;
        }
        canvas.save();
        canvas.translate(getCompoundPaddingLeft(), getExtendedPaddingTop() + (z2 ? l(layout) : 0));
        for (wn wnVar : wnVarArr) {
            int spanStart = spannable.getSpanStart(wnVar);
            int spanEnd = spannable.getSpanEnd(wnVar);
            if (z) {
                wnVar.getClass();
            } else {
                wnVar.a(spanStart, spanEnd, canvas, layout);
            }
        }
        canvas.restore();
    }

    public final int l(Layout layout) {
        int availableVerticalSpace = getAvailableVerticalSpace();
        if (layout.getHeight() >= availableVerticalSpace) {
            return 0;
        }
        int gravity = getGravity() & WorkletsWebSocket.RSV_BITS;
        if (gravity == 80) {
            return availableVerticalSpace - layout.getHeight();
        }
        if (gravity == 16) {
            return (availableVerticalSpace - layout.getHeight()) / 2;
        }
        return 0;
    }

    public final void m() {
        this.o = Integer.MAX_VALUE;
        this.q = false;
        this.u = 0;
        this.v = false;
        this.w = false;
        this.p = TextUtils.TruncateAt.END;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = 0.0f;
        this.x = hv1.i;
        this.y = null;
        this.z = null;
    }

    public final void n() {
        m();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
        if (getBackground() instanceof fu) {
            Drawable background = getBackground();
            background.getClass();
            setBackground(((fu) background).i);
        }
        setBreakStrategy(0);
        setMovementMethod(getDefaultMovementMethod());
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            setJustificationMode(0);
        }
        setLayoutParams(A);
        TextUtils.TruncateAt truncateAt = null;
        setText((CharSequence) null);
        i();
        setGravity(8388659);
        setNumberOfLines(this.o);
        setAdjustFontSizeToFit(this.q);
        setLinkifyMask(this.u);
        setTextIsSelectable(this.v);
        setIncludeFontPadding(true);
        setEnabled(true);
        setLinkifyMask(0);
        setEllipsizeLocation(this.p);
        setEnabled(true);
        if (i >= 26) {
            setFocusable(16);
        }
        setHyphenationFrequency(0);
        if (this.o != Integer.MAX_VALUE && !this.q) {
            truncateAt = this.p;
        }
        setEllipsize(truncateAt);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.v) {
            setTextIsSelectable(false);
        } else {
            setTextIsSelectable(false);
            setTextIsSelectable(true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Trace.beginSection(f00.p0("ReactTextView.onDraw"));
        try {
            Spannable spanned = getSpanned();
            if (this.q && spanned != null && this.w) {
                this.w = false;
                m23.a(spanned, getWidth(), getHeight(), kj3.i, this.s, this.o, getIncludeFontPadding(), getBreakStrategy(), getHyphenationFrequency(), Layout.Alignment.ALIGN_NORMAL, Build.VERSION.SDK_INT < 26 ? -1 : getJustificationMode(), getPaint());
                spanned = spanned;
                setText(spanned);
            }
            hv1 hv1Var = this.x;
            hv1 hv1Var2 = hv1.i;
            if (hv1Var != hv1Var2) {
                canvas.getClass();
                f00.o(this, canvas, null);
            }
            if (spanned != null) {
                Layout layout = getLayout();
                if (layout != null) {
                    wn[] wnVarArr = (wn[]) spanned.getSpans(0, spanned.length(), wn.class);
                    if (this.x == hv1Var2 && !this.v && getMovementMethod() == null) {
                        j(canvas, spanned, layout, wnVarArr);
                    } else if (wnVarArr.length > 0) {
                        k(canvas, spanned, layout, wnVarArr, true, false);
                        super.onDraw(canvas);
                        k(canvas, spanned, layout, wnVarArr, false, false);
                    } else {
                        super.onDraw(canvas);
                    }
                } else {
                    super.onDraw(canvas);
                }
            } else {
                super.onDraw(canvas);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        j1 e = tc3.e(this);
        if (e != null && (e instanceof sc2) && getMovementMethod() == null) {
            ((sc2) e).r(z, i, rect);
        }
    }

    @Override // defpackage.na, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // defpackage.na, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection(f00.p0("ReactTextView.onMeasure"));
        try {
            super.onMeasure(i, i2);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.q) {
            if (i == i3 && i2 == i4) {
                return;
            }
            this.w = true;
        }
    }

    public void setAdjustFontSizeToFit(boolean z) {
        this.q = z;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        f00.a0(this, Integer.valueOf(i));
    }

    public void setBorderRadius(float f) {
        f00.c0(this, ni.values()[0], Float.isNaN(f) ? null : new df1(jo0.b0(f), ef1.h));
    }

    public void setBorderStyle(String str) {
        pi k;
        if (str == null) {
            k = null;
        } else {
            pi.h.getClass();
            k = ks1.k(str);
        }
        f00.d0(this, k);
    }

    @Override // android.widget.TextView
    public void setBreakStrategy(int i) {
        super.setBreakStrategy(i);
        this.w = true;
    }

    public void setEllipsizeLocation(TextUtils.TruncateAt truncateAt) {
        this.p = truncateAt;
    }

    public void setFontSize(float f) {
        this.r = (float) (this.q ? Math.ceil(jo0.d0(f, Float.NaN)) : Math.ceil(jo0.c0(f)));
        i();
    }

    public void setGravityHorizontal(int i) {
        if (i == 0) {
            i = 8388611;
        }
        setGravity(i | (getGravity() & (-8388616)));
    }

    public void setGravityVertical(int i) {
        if (i == 0) {
            i = 48;
        }
        setGravity(i | (getGravity() & (-113)));
    }

    @Override // android.widget.TextView
    public void setHyphenationFrequency(int i) {
        super.setHyphenationFrequency(i);
        this.w = true;
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z) {
        super.setIncludeFontPadding(z);
        this.w = true;
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float f) {
        if (Float.isNaN(f)) {
            return;
        }
        this.t = jo0.c0(f) / this.r;
        i();
    }

    public void setLinkifyMask(int i) {
        this.u = i;
    }

    public void setMinimumFontSize(float f) {
        this.s = f;
        this.w = true;
    }

    public void setNumberOfLines(int i) {
        if (i == 0) {
            i = Integer.MAX_VALUE;
        }
        this.o = i;
        setMaxLines(i);
        this.w = true;
    }

    public void setOverflow(String str) {
        hv1.h.getClass();
        this.x = ls1.C(str, hv1.i);
        invalidate();
    }

    public void setPreparedLayout(PreparedLayout preparedLayout) {
        this.z = preparedLayout;
    }

    public void setSpanned(Spannable spannable) {
        this.y = spannable;
        this.w = true;
    }

    public void setText(nc2 nc2Var) {
        int justificationMode;
        Trace.beginSection(f00.p0("ReactTextView.setText(ReactTextUpdate)"));
        try {
            if (getLayoutParams() == null) {
                setLayoutParams(A);
            }
            Spannable spannable = nc2Var.a;
            int i = this.u;
            if (i > 0) {
                Linkify.addLinks(spannable, i);
                setMovementMethod(LinkMovementMethod.getInstance());
            }
            setText(spannable);
            int i2 = nc2Var.c;
            if (i2 != getGravityHorizontal()) {
                setGravityHorizontal(i2);
            }
            int breakStrategy = getBreakStrategy();
            int i3 = nc2Var.d;
            if (breakStrategy != i3) {
                setBreakStrategy(i3);
            }
            if (Build.VERSION.SDK_INT >= 26) {
                justificationMode = getJustificationMode();
                int i4 = nc2Var.e;
                if (justificationMode != i4) {
                    setJustificationMode(i4);
                }
            }
            requestLayout();
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.widget.TextView
    public void setTextIsSelectable(boolean z) {
        this.v = z;
        super.setTextIsSelectable(z);
    }
}
