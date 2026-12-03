package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kc0 implements jc0 {
    public final /* synthetic */ int h;
    public final String i;

    public /* synthetic */ kc0(String str, int i) {
        this.h = i;
        this.i = str;
    }

    @Override // defpackage.jc0
    public Object a() {
        return this;
    }

    @Override // defpackage.jc0
    public boolean m(CharSequence charSequence, int i, int i2, i83 i83Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.i)) {
            return true;
        }
        i83Var.c = (i83Var.c & 3) | 4;
        return false;
    }

    public String toString() {
        int i = this.h;
        String str = this.i;
        switch (i) {
            case 1:
                return str;
            case 2:
                return st2.n(new StringBuilder("<"), str, '>');
            default:
                return super.toString();
        }
    }
}
