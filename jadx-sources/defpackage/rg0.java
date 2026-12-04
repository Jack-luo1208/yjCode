package defpackage;

import android.animation.FloatEvaluator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rg0 extends FloatEvaluator {
    public final q a;
    public final kr2 b;
    public Number c;
    public Number d;

    public rg0(q qVar, kr2 kr2Var) {
        this.a = qVar;
        this.b = kr2Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.TypeEvaluator
    public final Float evaluate(float f, Number number, Number number2) {
        if (this.c == null) {
            this.c = (Number) this.a.invoke(number);
        }
        Number number3 = this.c;
        if (this.d == null) {
            this.b.invoke(number2);
            this.d = Float.valueOf(0.0f);
        }
        Number number4 = this.d;
        if (number3 == null || number4 == null) {
            return null;
        }
        return super.evaluate(f, number3, number4);
    }
}
