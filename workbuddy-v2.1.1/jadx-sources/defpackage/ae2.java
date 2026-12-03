package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ae2 extends yi2 {
    public final /* synthetic */ int h = 0;
    public final long i;
    public final Object j;
    public final Object k;

    public ae2(String str, long j, rd2 rd2Var) {
        this.j = str;
        this.i = j;
        this.k = rd2Var;
    }

    public ae2(uk ukVar, fl1 fl1Var, long j) {
        this.j = ukVar;
        this.k = fl1Var;
        this.i = j;
    }

    @Override // defpackage.yi2
    public final long m() {
        switch (this.h) {
        }
        return this.i;
    }

    @Override // defpackage.yi2
    public final fl1 n() {
        switch (this.h) {
            case 0:
                String str = (String) this.j;
                if (str == null) {
                    return null;
                }
                Pattern pattern = fl1.d;
                try {
                    return aq1.z(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            default:
                return (fl1) this.k;
        }
    }

    @Override // defpackage.yi2
    public final uk r() {
        switch (this.h) {
            case 0:
                return (rd2) this.k;
            default:
                return (uk) this.j;
        }
    }
}
