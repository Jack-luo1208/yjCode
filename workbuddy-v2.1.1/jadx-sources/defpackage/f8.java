package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f8 extends CheckedTextView {
    public final g8 h;
    public final b8 i;
    public final ja j;
    public g9 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0087 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x004e, B:5:0x0054, B:8:0x005a, B:9:0x0080, B:11:0x0087, B:12:0x008e, B:14:0x0095, B:21:0x0069, B:23:0x006f, B:25:0x0075), top: B:2:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0095 A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #1 {all -> 0x0066, blocks: (B:3:0x004e, B:5:0x0054, B:8:0x005a, B:9:0x0080, B:11:0x0087, B:12:0x008e, B:14:0x0095, B:21:0x0069, B:23:0x006f, B:25:0x0075), top: B:2:0x004e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f8(android.content.Context r10, android.util.AttributeSet r11) {
        /*
            r9 = this;
            defpackage.m33.a(r10)
            r5 = 2130968783(0x7f0400cf, float:1.754623E38)
            r9.<init>(r10, r11, r5)
            android.content.Context r10 = r9.getContext()
            defpackage.u23.a(r9, r10)
            ja r10 = new ja
            r10.<init>(r9)
            r9.j = r10
            r10.f(r11, r5)
            r10.b()
            b8 r10 = new b8
            r10.<init>(r9)
            r9.i = r10
            r10.e(r11, r5)
            g8 r10 = new g8
            r7 = 0
            r10.<init>(r9, r7)
            r9.h = r10
            android.content.Context r10 = r9.getContext()
            int[] r2 = defpackage.b42.l
            rz r10 = defpackage.rz.O(r10, r11, r2, r5)
            java.lang.Object r0 = r10.j
            r8 = r0
            android.content.res.TypedArray r8 = (android.content.res.TypedArray) r8
            android.content.Context r1 = r9.getContext()
            java.lang.Object r0 = r10.j
            r4 = r0
            android.content.res.TypedArray r4 = (android.content.res.TypedArray) r4
            r6 = 0
            r0 = r9
            r3 = r11
            defpackage.tc3.o(r0, r1, r2, r3, r4, r5, r6)
            r9 = 1
            boolean r11 = r8.hasValue(r9)     // Catch: java.lang.Throwable -> L66
            if (r11 == 0) goto L69
            int r9 = r8.getResourceId(r9, r7)     // Catch: java.lang.Throwable -> L66
            if (r9 == 0) goto L69
            android.content.Context r11 = r0.getContext()     // Catch: java.lang.Throwable -> L66 android.content.res.Resources.NotFoundException -> L69
            android.graphics.drawable.Drawable r9 = defpackage.bq1.v(r11, r9)     // Catch: java.lang.Throwable -> L66 android.content.res.Resources.NotFoundException -> L69
            r0.setCheckMarkDrawable(r9)     // Catch: java.lang.Throwable -> L66 android.content.res.Resources.NotFoundException -> L69
            goto L80
        L66:
            r0 = move-exception
            r9 = r0
            goto Lad
        L69:
            boolean r9 = r8.hasValue(r7)     // Catch: java.lang.Throwable -> L66
            if (r9 == 0) goto L80
            int r9 = r8.getResourceId(r7, r7)     // Catch: java.lang.Throwable -> L66
            if (r9 == 0) goto L80
            android.content.Context r11 = r0.getContext()     // Catch: java.lang.Throwable -> L66
            android.graphics.drawable.Drawable r9 = defpackage.bq1.v(r11, r9)     // Catch: java.lang.Throwable -> L66
            r0.setCheckMarkDrawable(r9)     // Catch: java.lang.Throwable -> L66
        L80:
            r9 = 2
            boolean r11 = r8.hasValue(r9)     // Catch: java.lang.Throwable -> L66
            if (r11 == 0) goto L8e
            android.content.res.ColorStateList r9 = r10.C(r9)     // Catch: java.lang.Throwable -> L66
            r0.setCheckMarkTintList(r9)     // Catch: java.lang.Throwable -> L66
        L8e:
            r9 = 3
            boolean r11 = r8.hasValue(r9)     // Catch: java.lang.Throwable -> L66
            if (r11 == 0) goto La2
            r11 = -1
            int r9 = r8.getInt(r9, r11)     // Catch: java.lang.Throwable -> L66
            r11 = 0
            android.graphics.PorterDuff$Mode r9 = defpackage.s90.c(r9, r11)     // Catch: java.lang.Throwable -> L66
            r0.setCheckMarkTintMode(r9)     // Catch: java.lang.Throwable -> L66
        La2:
            r10.R()
            g9 r9 = r0.getEmojiTextViewHelper()
            r9.b(r3, r5)
            return
        Lad:
            r10.R()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private g9 getEmojiTextViewHelper() {
        if (this.k == null) {
            this.k = new g9(this);
        }
        return this.k;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ja jaVar = this.j;
        if (jaVar != null) {
            jaVar.b();
        }
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.a();
        }
        g8 g8Var = this.h;
        if (g8Var != null) {
            g8Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return wa2.g0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        b8 b8Var = this.i;
        if (b8Var != null) {
            return b8Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        b8 b8Var = this.i;
        if (b8Var != null) {
            return b8Var.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        g8 g8Var = this.h;
        if (g8Var != null) {
            return (ColorStateList) g8Var.b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        g8 g8Var = this.h;
        if (g8Var != null) {
            return (PorterDuff.Mode) g8Var.c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.j.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.j.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        aq1.Q(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.g(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(bq1.v(getContext(), i));
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        g8 g8Var = this.h;
        if (g8Var != null) {
            if (g8Var.f) {
                g8Var.f = false;
            } else {
                g8Var.f = true;
                g8Var.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ja jaVar = this.j;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ja jaVar = this.j;
        if (jaVar != null) {
            jaVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(wa2.j0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        b8 b8Var = this.i;
        if (b8Var != null) {
            b8Var.j(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        g8 g8Var = this.h;
        if (g8Var != null) {
            g8Var.b = colorStateList;
            g8Var.d = true;
            g8Var.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        g8 g8Var = this.h;
        if (g8Var != null) {
            g8Var.c = mode;
            g8Var.e = true;
            g8Var.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ja jaVar = this.j;
        jaVar.l(colorStateList);
        jaVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ja jaVar = this.j;
        jaVar.m(mode);
        jaVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ja jaVar = this.j;
        if (jaVar != null) {
            jaVar.g(context, i);
        }
    }
}
