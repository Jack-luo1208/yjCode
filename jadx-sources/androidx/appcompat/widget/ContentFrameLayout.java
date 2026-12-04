package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import defpackage.aw;
import defpackage.b3;
import defpackage.c43;
import defpackage.he3;
import defpackage.hm1;
import defpackage.n8;
import defpackage.w2;
import defpackage.z8;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {
    public TypedValue h;
    public TypedValue i;
    public TypedValue j;
    public TypedValue k;
    public TypedValue l;
    public TypedValue m;
    public final Rect n;
    public aw o;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.n = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.l == null) {
            this.l = new TypedValue();
        }
        return this.l;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.m == null) {
            this.m = new TypedValue();
        }
        return this.m;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.j == null) {
            this.j = new TypedValue();
        }
        return this.j;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.k == null) {
            this.k = new TypedValue();
        }
        return this.k;
    }

    public TypedValue getMinWidthMajor() {
        if (this.h == null) {
            this.h = new TypedValue();
        }
        return this.h;
    }

    public TypedValue getMinWidthMinor() {
        if (this.i == null) {
            this.i = new TypedValue();
        }
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.o;
        if (awVar != null) {
            awVar.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b3 b3Var;
        super.onDetachedFromWindow();
        aw awVar = this.o;
        if (awVar != null) {
            z8 z8Var = ((n8) awVar).i;
            ActionBarOverlayLayout actionBarOverlayLayout = z8Var.x;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.h();
                ActionMenuView actionMenuView = ((c43) actionBarOverlayLayout.l).a.h;
                if (actionMenuView != null && (b3Var = actionMenuView.A) != null) {
                    b3Var.c();
                    w2 w2Var = b3Var.B;
                    if (w2Var != null && w2Var.b()) {
                        w2Var.i.dismiss();
                    }
                }
            }
            if (z8Var.C != null) {
                z8Var.s.getDecorView().removeCallbacks(z8Var.D);
                if (z8Var.C.isShowing()) {
                    try {
                        z8Var.C.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                z8Var.C = null;
            }
            he3 he3Var = z8Var.E;
            if (he3Var != null) {
                he3Var.b();
            }
            hm1 hm1Var = z8Var.A(0).h;
            if (hm1Var != null) {
                hm1Var.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(aw awVar) {
        this.o = awVar;
    }
}
