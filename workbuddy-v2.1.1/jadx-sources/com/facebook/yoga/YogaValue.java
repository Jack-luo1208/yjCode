package com.facebook.yoga;

import defpackage.oj3;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class YogaValue {
    public static final YogaValue c = new YogaValue(Float.NaN, oj3.UNDEFINED);
    public static final YogaValue d = new YogaValue(Float.NaN, oj3.AUTO);
    public final float a;
    public final oj3 b;

    public YogaValue(float f, oj3 oj3Var) {
        this.a = f;
        this.b = oj3Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof YogaValue)) {
            return false;
        }
        YogaValue yogaValue = (YogaValue) obj;
        oj3 oj3Var = yogaValue.b;
        oj3 oj3Var2 = this.b;
        if (oj3Var2 == oj3Var) {
            return oj3Var2 == oj3.UNDEFINED || oj3Var2 == oj3.AUTO || Float.compare(this.a, yogaValue.a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.a) + this.b.h;
    }

    public final String toString() {
        int ordinal = this.b.ordinal();
        if (ordinal == 0) {
            return "undefined";
        }
        float f = this.a;
        if (ordinal == 1) {
            return String.valueOf(f);
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return "auto";
            }
            throw new IllegalStateException();
        }
        return f + "%";
    }
}
