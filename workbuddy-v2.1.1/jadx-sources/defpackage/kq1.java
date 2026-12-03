package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kq1 {
    public final ArrayList a;
    public final int b;
    public final String c;
    public final String d;
    public final boolean e;

    public kq1(ArrayList arrayList, int i, String str, String str2, boolean z) {
        str.getClass();
        this.a = arrayList;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kq1)) {
            return false;
        }
        kq1 kq1Var = (kq1) obj;
        return this.a.equals(kq1Var.a) && this.b == kq1Var.b && a21.h(this.c, kq1Var.c) && this.d.equals(kq1Var.d) && this.e == kq1Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + st2.b(this.b, this.a.hashCode() * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "NativeResponseInit(headers=" + this.a + ", status=" + this.b + ", statusText=" + this.c + ", url=" + this.d + ", redirected=" + this.e + ")";
    }
}
