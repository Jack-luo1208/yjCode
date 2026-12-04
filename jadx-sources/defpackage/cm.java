package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cm {
    public static final cm c = new cm(new fm(Integer.MIN_VALUE, false, true), 0.0f);
    public float a;
    public Object b;

    public cm(fm fmVar, float f) {
        this.b = fmVar;
        this.a = f;
    }

    public void a(Dynamic dynamic) {
        boolean isNull = dynamic.isNull();
        oj3 oj3Var = oj3.UNDEFINED;
        if (isNull) {
            this.b = oj3Var;
            this.a = Float.NaN;
            return;
        }
        if (dynamic.getType() != ReadableType.String) {
            if (dynamic.getType() == ReadableType.Number) {
                this.b = oj3.POINT;
                this.a = jo0.c0((float) dynamic.asDouble());
                return;
            } else {
                this.b = oj3Var;
                this.a = Float.NaN;
                return;
            }
        }
        String asString = dynamic.asString();
        if (a21.h(asString, "auto")) {
            this.b = oj3.AUTO;
            this.a = Float.NaN;
        } else {
            if (asString != null && asString.endsWith("%")) {
                this.b = oj3.PERCENT;
                this.a = Float.parseFloat(asString.substring(0, asString.length() - 1));
                return;
            }
            wg0.t("ReactNative", "Unknown value: " + asString);
            this.b = oj3Var;
            this.a = Float.NaN;
        }
    }
}
