package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bz1;
import defpackage.f00;
import defpackage.g5;
import defpackage.hv1;
import defpackage.ij;
import defpackage.j1;
import defpackage.jo0;
import defpackage.kv;
import defpackage.l92;
import defpackage.q43;
import defpackage.sc2;
import defpackage.tc3;
import defpackage.w82;
import defpackage.wn;
import defpackage.x72;
import defpackage.ya;
import defpackage.z62;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002 !R.\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001c8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Landroid/view/ViewGroup;", "Lz62;", "Lcom/facebook/react/views/text/PreparedLayout;", "value", "j", "Lcom/facebook/react/views/text/PreparedLayout;", "getPreparedLayout", "()Lcom/facebook/react/views/text/PreparedLayout;", "setPreparedLayout", "(Lcom/facebook/react/views/text/PreparedLayout;)V", "preparedLayout", "Lhv1;", "k", "Lhv1;", "getOverflow", "()Lhv1;", "setOverflow", "(Lhv1;)V", "overflow", "", "l", "Ljava/lang/Integer;", "getSelectionColor", "()Ljava/lang/Integer;", "setSelectionColor", "(Ljava/lang/Integer;)V", "selectionColor", "", "getText", "()Ljava/lang/CharSequence;", "text", "bz1", "kv", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PreparedLayoutTextView extends ViewGroup implements z62 {
    public static final Paint m = new Paint();
    public List h;
    public kv i;

    /* renamed from: j, reason: from kotlin metadata */
    public PreparedLayout preparedLayout;

    /* renamed from: k, reason: from kotlin metadata */
    public hv1 overflow;

    /* renamed from: l, reason: from kotlin metadata */
    public Integer selectionColor;

    public final void a() {
        this.i = null;
        invalidate();
    }

    @Override // defpackage.z62
    public final int b(float f, float f2) {
        x72 x72Var = (x72) c(jo0.X(f), jo0.X(f2), x72.class);
        if (x72Var != null) {
            int i = x72Var.h;
            PreparedLayout preparedLayout = this.preparedLayout;
            Integer valueOf = preparedLayout != null ? Integer.valueOf(preparedLayout.d[i]) : null;
            if (valueOf != null) {
                return valueOf.intValue();
            }
        }
        return getId();
    }

    public final Object c(int i, int i2, Class cls) {
        float paragraphRight;
        float f;
        int paddingLeft = i - getPaddingLeft();
        int paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        int i3 = 0;
        int X = i2 - (paddingTop + (preparedLayout != null ? jo0.X(preparedLayout.c) : 0));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        int i4 = -1;
        if (preparedLayout2 != null) {
            Layout layout = preparedLayout2.a;
            int lineForVertical = layout.getLineForVertical(X);
            if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
                f = layout.getLineLeft(lineForVertical);
                paragraphRight = layout.getLineRight(lineForVertical);
            } else {
                boolean z = layout.getParagraphDirection(lineForVertical) == -1;
                float width = z ? layout.getWidth() - layout.getLineMax(lineForVertical) : layout.getParagraphLeft(lineForVertical);
                paragraphRight = z ? layout.getParagraphRight(lineForVertical) : layout.getLineMax(lineForVertical);
                f = width;
            }
            float f2 = paddingLeft;
            if (f2 >= f && f2 <= paragraphRight) {
                try {
                    i4 = layout.getOffsetForHorizontal(lineForVertical, f2);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        if (i4 >= 0) {
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned != null) {
                Object[] spans = spanned.getSpans(i4, i4, cls);
                spans.getClass();
                if (spans.length != 0) {
                    if (spans.length > 2) {
                        w82.r("Check failed.");
                        return null;
                    }
                    while (i3 < spans.length) {
                        int i5 = i3 + 1;
                        try {
                            Object obj = spans[i3];
                            int spanFlags = spanned.getSpanFlags(obj);
                            int i6 = spanFlags & 18;
                            int spanStart = (i6 == 0 && (spanFlags & 17) == 0) ? spanned.getSpanStart(obj) + 1 : spanned.getSpanStart(obj);
                            int spanEnd = (i6 == 0 && (spanFlags & 34) == 0) ? spanned.getSpanEnd(obj) - 1 : spanned.getSpanEnd(obj);
                            if (i4 >= spanStart && i4 <= spanEnd) {
                                return obj;
                            }
                            i3 = i5;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            throw new NoSuchElementException(e.getMessage());
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        j1 e = tc3.e(this);
        return ((e instanceof sc2) && ((sc2) e).m(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public final hv1 getOverflow() {
        return this.overflow;
    }

    public final PreparedLayout getPreparedLayout() {
        return this.preparedLayout;
    }

    public final Integer getSelectionColor() {
        return this.selectionColor;
    }

    public final CharSequence getText() {
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout != null) {
            return preparedLayout.a.getText();
        }
        return null;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wn[] wnVarArr;
        int s;
        canvas.getClass();
        if (this.overflow != hv1.i) {
            f00.o(this, canvas, null);
        }
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        canvas.translate(paddingLeft, paddingTop + (preparedLayout != null ? preparedLayout.c : 0.0f));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        Layout layout = preparedLayout2 != null ? preparedLayout2.a : null;
        if (layout != null) {
            kv kvVar = this.i;
            Paint paint = m;
            if (kvVar != null) {
                Integer num = this.selectionColor;
                if (num != null) {
                    s = num.intValue();
                } else {
                    Context context = getContext();
                    context.getClass();
                    s = ij.s(context);
                }
                paint.setColor(s);
            }
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            if (spanned == null || (wnVarArr = (wn[]) spanned.getSpans(0, spanned.length(), wn.class)) == null) {
                wnVarArr = new wn[0];
            }
            if (spanned != null) {
                for (wn wnVar : wnVarArr) {
                    spanned.getSpanStart(wnVar);
                    spanned.getSpanEnd(wnVar);
                    wnVar.getClass();
                }
            }
            int i = Build.VERSION.SDK_INT;
            kv kvVar2 = this.i;
            if (i >= 34) {
                bz1.a.a(layout, canvas, kvVar2 != null ? (Path) kvVar2.c : null, paint);
            } else {
                layout.draw(canvas, kvVar2 != null ? (Path) kvVar2.c : null, paint, 0);
            }
            if (spanned != null) {
                for (wn wnVar2 : wnVarArr) {
                    wnVar2.a(spanned.getSpanStart(wnVar2), spanned.getSpanEnd(wnVar2), canvas, layout);
                }
            }
            if (spanned != null) {
                g5[] g5VarArr = (g5[]) spanned.getSpans(0, spanned.length(), g5.class);
                g5VarArr.getClass();
                if (g5VarArr.length == 0) {
                    return;
                }
                System.nanoTime();
                if (g5VarArr.length <= 0) {
                    return;
                }
                try {
                    g5 g5Var = g5VarArr[0];
                    spanned.getSpanStart(null);
                    spanned.getSpanEnd(null);
                    throw null;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!this.h.isEmpty() && !z) {
            a();
        }
        super.onFocusChanged(z, i, rect);
        j1 e = tc3.e(this);
        if (e == null || !(e instanceof sc2)) {
            return;
        }
        ((sc2) e).r(z, i, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (!isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3) {
            CharSequence text = getText();
            Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
            q43[] q43VarArr = spanned != null ? (q43[]) spanned.getSpans(0, spanned.length(), q43.class) : null;
            if (q43VarArr == null) {
                q43VarArr = new q43[0];
            }
            if (q43VarArr.length <= 0) {
                a();
                return false;
            }
            q43 q43Var = q43VarArr[0];
            throw null;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (c(x, y, q43.class) != null) {
            ya.a();
            return false;
        }
        if (this.h.isEmpty()) {
            return super.onTouchEvent(motionEvent);
        }
        ClickableSpan clickableSpan = (ClickableSpan) c(x, y, ClickableSpan.class);
        if (clickableSpan == null) {
            a();
            return super.onTouchEvent(motionEvent);
        }
        if (actionMasked == 1) {
            a();
            if (!(clickableSpan instanceof l92)) {
                clickableSpan.onClick(this);
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        view.getClass();
        super.onVisibilityChanged(view, i);
    }

    public final void setOverflow(hv1 hv1Var) {
        hv1Var.getClass();
        if (this.overflow != hv1Var) {
            this.overflow = hv1Var;
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Type inference failed for: r1v1, types: [zc0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractList, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPreparedLayout(com.facebook.react.views.text.PreparedLayout r14) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.PreparedLayoutTextView.setPreparedLayout(com.facebook.react.views.text.PreparedLayout):void");
    }

    public final void setSelectionColor(Integer num) {
        this.selectionColor = num;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
