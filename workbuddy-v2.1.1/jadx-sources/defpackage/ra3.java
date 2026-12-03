package defpackage;

import android.view.MenuInflater;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ra3 {
    public final /* synthetic */ int h = 2;
    public Object i;
    public boolean j;

    public /* synthetic */ ra3() {
    }

    public ra3(String str, boolean z) {
        this.i = str;
        this.j = z;
    }

    public ra3(boolean z, String str) {
        this.j = z;
        this.i = str;
    }

    public Integer a(ra3 ra3Var) {
        ra3Var.getClass();
        qj1 qj1Var = rf3.a;
        if (this == ra3Var) {
            return 0;
        }
        qj1 qj1Var2 = rf3.a;
        Integer num = (Integer) qj1Var2.get(this);
        Integer num2 = (Integer) qj1Var2.get(ra3Var);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public abstract void b();

    public abstract View c();

    public String d() {
        return (String) this.i;
    }

    public abstract hm1 e();

    public abstract MenuInflater f();

    public abstract CharSequence g();

    public abstract CharSequence i();

    public abstract void j();

    public abstract boolean k();

    public ra3 l() {
        return this;
    }

    public abstract void m(View view);

    public abstract void n(int i);

    public abstract void o(CharSequence charSequence);

    public abstract void p(int i);

    public abstract void q(CharSequence charSequence);

    public abstract void r(boolean z);

    public String toString() {
        switch (this.h) {
            case 1:
                return d();
            default:
                return super.toString();
        }
    }
}
