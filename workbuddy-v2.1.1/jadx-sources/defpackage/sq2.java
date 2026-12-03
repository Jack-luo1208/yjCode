package defpackage;

import com.facebook.react.bridge.WritableNativeMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sq2 {
    public final /* synthetic */ int a = 1;
    public boolean b;
    public float c;
    public float d;
    public float e;
    public float f;
    public Object g;

    public /* synthetic */ sq2() {
    }

    public sq2(boolean z) {
        this.b = z;
    }

    public static void e(sq2 sq2Var, float f, Integer num, Integer num2, Integer num3, Integer num4, int i) {
        float f2;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = null;
        }
        if ((i & 16) != 0) {
            num4 = null;
        }
        if (num != null) {
            sq2Var.getClass();
            f2 = wu1.F(num.intValue(), f);
        } else {
            f2 = sq2Var.c;
        }
        float F = num2 != null ? wu1.F(num2.intValue(), f) : sq2Var.d;
        float F2 = num3 != null ? wu1.F(num3.intValue(), f) : sq2Var.e;
        float F3 = num4 != null ? wu1.F(num4.intValue(), f) : sq2Var.f;
        if (Math.abs(sq2Var.c - f2) >= 0.1f || Math.abs(sq2Var.d - F) >= 0.1f || Math.abs(sq2Var.e - F2) >= 0.1f || Math.abs(sq2Var.f - F3) >= 0.1f) {
            sq2Var.c = f2;
            sq2Var.d = F;
            sq2Var.e = F2;
            sq2Var.f = F3;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            if (sq2Var.b) {
                writableNativeMap.putDouble("frameWidth", f2);
                writableNativeMap.putDouble("frameHeight", F);
            }
            writableNativeMap.putDouble("contentOffsetX", F2);
            writableNativeMap.putDouble("contentOffsetY", F3);
            mx2 mx2Var = (mx2) sq2Var.g;
            if (mx2Var != null) {
                mx2Var.updateState(writableNativeMap);
            }
        }
    }

    public int a() {
        float f = !Float.isNaN(this.c) ? this.c : 14.0f;
        return (int) (this.b ? Math.ceil(jo0.d0(f, d())) : Math.ceil(jo0.c0(f)));
    }

    public float b() {
        if (Float.isNaN(this.e)) {
            return Float.NaN;
        }
        boolean z = this.b;
        float f = this.e;
        return (z ? jo0.d0(f, d()) : jo0.c0(f)) / a();
    }

    public float c() {
        if (!Float.isNaN(this.d)) {
            boolean z = this.b;
            float f = this.d;
            float d0 = z ? jo0.d0(f, d()) : jo0.c0(f);
            if (Float.isNaN(Float.NaN) || Float.NaN <= d0) {
                return d0;
            }
        }
        return Float.NaN;
    }

    public float d() {
        if (Float.isNaN(this.f)) {
            return 0.0f;
        }
        return this.f;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return zx2.s0("\n        TextAttributes {\n          getAllowFontScaling(): " + this.b + "\n          getFontSize(): " + this.c + "\n          getEffectiveFontSize(): " + a() + "\n          getHeightOfTallestInlineViewOrImage(): NaN\n          getLetterSpacing(): " + this.e + "\n          getEffectiveLetterSpacing(): " + b() + "\n          getLineHeight(): " + this.d + "\n          getEffectiveLineHeight(): " + c() + "\n          getTextTransform(): " + ((p23) this.g) + "\n          getMaxFontSizeMultiplier(): " + this.f + "\n          getEffectiveMaxFontSizeMultiplier(): " + d() + "\n        }\n      ");
            default:
                return super.toString();
        }
    }
}
