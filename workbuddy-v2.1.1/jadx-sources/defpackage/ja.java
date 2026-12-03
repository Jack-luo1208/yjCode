package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ja {
    public final TextView a;
    public ru b;
    public ru c;
    public ru d;
    public ru e;
    public ru f;
    public ru g;
    public ru h;
    public final sa i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public ja(TextView textView) {
        this.a = textView;
        this.i = new sa(textView);
    }

    public static ru c(Context context, d9 d9Var, int i) {
        ColorStateList f;
        synchronized (d9Var) {
            f = d9Var.a.f(context, i);
        }
        if (f == null) {
            return null;
        }
        ru ruVar = new ru();
        ruVar.b = true;
        ruVar.c = f;
        return ruVar;
    }

    public static void h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            v1.e(editorInfo, text);
            return;
        }
        text.getClass();
        if (i >= 30) {
            v1.e(editorInfo, text);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = text.length();
        if (i4 < 0 || i2 > length) {
            n20.g0(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            n20.g0(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            n20.g0(editorInfo, text, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int min = Math.min(text.length() - i2, i8 - Math.min(i4, (int) (i8 * 0.8d)));
        int min2 = Math.min(i4, i8 - min);
        int i9 = i4 - min2;
        if (Character.isLowSurrogate(text.charAt(i9))) {
            i9++;
            min2--;
        }
        if (Character.isHighSurrogate(text.charAt((i2 + min) - 1))) {
            min--;
        }
        int i10 = min2 + i7;
        n20.g0(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + min2), text.subSequence(i2, min + i2)) : text.subSequence(i9, i10 + min + i9), min2, i10);
    }

    public final void a(Drawable drawable, ru ruVar) {
        if (drawable == null || ruVar == null) {
            return;
        }
        d9.e(drawable, ruVar, this.a.getDrawableState());
    }

    public final void b() {
        ru ruVar = this.b;
        TextView textView = this.a;
        if (ruVar != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final ColorStateList d() {
        ru ruVar = this.h;
        if (ruVar != null) {
            return (ColorStateList) ruVar.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        ru ruVar = this.h;
        if (ruVar != null) {
            return (PorterDuff.Mode) ruVar.d;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(android.util.AttributeSet r25, int r26) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja.f(android.util.AttributeSet, int):void");
    }

    public final void g(Context context, int i) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, b42.x);
        rz rzVar = new rz(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, rzVar);
        if (Build.VERSION.SDK_INT >= 26 && obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            ha.d(textView, string);
        }
        rzVar.R();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void i(int i, int i2, int i3, int i4) {
        sa saVar = this.i;
        if (saVar.j()) {
            DisplayMetrics displayMetrics = saVar.j.getResources().getDisplayMetrics();
            saVar.k(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (saVar.h()) {
                saVar.a();
            }
        }
    }

    public final void j(int[] iArr, int i) {
        sa saVar = this.i;
        if (saVar.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = saVar.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                saVar.f = sa.b(iArr2);
                if (!saVar.i()) {
                    ya.r("None of the preset sizes is valid: ", Arrays.toString(iArr));
                    return;
                }
            } else {
                saVar.g = false;
            }
            if (saVar.h()) {
                saVar.a();
            }
        }
    }

    public final void k(int i) {
        sa saVar = this.i;
        if (saVar.j()) {
            if (i == 0) {
                saVar.a = 0;
                saVar.d = -1.0f;
                saVar.e = -1.0f;
                saVar.c = -1.0f;
                saVar.f = new int[0];
                saVar.b = false;
                return;
            }
            if (i != 1) {
                ya.i(jv1.d(i, "Unknown auto-size text type: "));
                return;
            }
            DisplayMetrics displayMetrics = saVar.j.getResources().getDisplayMetrics();
            saVar.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (saVar.h()) {
                saVar.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new ru();
        }
        ru ruVar = this.h;
        ruVar.c = colorStateList;
        ruVar.b = colorStateList != null;
        this.b = ruVar;
        this.c = ruVar;
        this.d = ruVar;
        this.e = ruVar;
        this.f = ruVar;
        this.g = ruVar;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new ru();
        }
        ru ruVar = this.h;
        ruVar.d = mode;
        ruVar.a = mode != null;
        this.b = ruVar;
        this.c = ruVar;
        this.d = ruVar;
        this.e = ruVar;
        this.f = ruVar;
        this.g = ruVar;
    }

    public final void n(Context context, rz rzVar) {
        String string;
        int i = this.j;
        TypedArray typedArray = (TypedArray) rzVar.j;
        this.j = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.k = i3;
            if (i3 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.k;
        int i7 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface F = rzVar.F(i5, this.j, new ea(this, i6, i7, new WeakReference(this.a)));
                if (F != null) {
                    if (i2 < 28 || this.k == -1) {
                        this.l = F;
                    } else {
                        this.l = ia.a(Typeface.create(F, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(string, this.j);
        } else {
            this.l = ia.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }
}
