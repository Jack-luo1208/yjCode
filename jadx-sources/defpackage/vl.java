package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vl extends yi2 {
    public final rd2 h;
    public final y70 i;
    public final String j;
    public final String k;

    public vl(y70 y70Var, String str, String str2) {
        this.i = y70Var;
        this.j = str;
        this.k = str2;
        this.h = new rd2(new ul(this, (vt2) y70Var.j.get(1)));
    }

    @Override // defpackage.yi2
    public final long m() {
        String str = this.k;
        if (str == null) {
            return -1L;
        }
        byte[] bArr = ka3.a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // defpackage.yi2
    public final fl1 n() {
        String str = this.j;
        if (str != null) {
            Pattern pattern = fl1.d;
            try {
                return aq1.z(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // defpackage.yi2
    public final uk r() {
        return this.h;
    }
}
