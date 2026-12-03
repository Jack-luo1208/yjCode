package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class su {
    public static final su e;
    public static final su f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        pp ppVar = pp.q;
        pp ppVar2 = pp.r;
        pp ppVar3 = pp.s;
        pp ppVar4 = pp.k;
        pp ppVar5 = pp.m;
        pp ppVar6 = pp.l;
        pp ppVar7 = pp.n;
        pp ppVar8 = pp.p;
        pp ppVar9 = pp.o;
        pp[] ppVarArr = {ppVar, ppVar2, ppVar3, ppVar4, ppVar5, ppVar6, ppVar7, ppVar8, ppVar9};
        pp[] ppVarArr2 = {ppVar, ppVar2, ppVar3, ppVar4, ppVar5, ppVar6, ppVar7, ppVar8, ppVar9, pp.i, pp.j, pp.g, pp.h, pp.e, pp.f, pp.d};
        ru ruVar = new ru();
        ruVar.b((pp[]) Arrays.copyOf(ppVarArr, 9));
        p33 p33Var = p33.TLS_1_3;
        p33 p33Var2 = p33.TLS_1_2;
        ruVar.e(p33Var, p33Var2);
        ruVar.b = true;
        ruVar.a();
        ru ruVar2 = new ru();
        ruVar2.b((pp[]) Arrays.copyOf(ppVarArr2, 16));
        ruVar2.e(p33Var, p33Var2);
        ruVar2.b = true;
        e = ruVar2.a();
        ru ruVar3 = new ru();
        ruVar3.b((pp[]) Arrays.copyOf(ppVarArr2, 16));
        ruVar3.e(p33Var, p33Var2, p33.TLS_1_1, p33.TLS_1_0);
        ruVar3.b = true;
        ruVar3.a();
        f = new su(false, false, null, null);
    }

    public su(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(pp.t.q(str));
        }
        return us.G0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !ka3.i(strArr, sSLSocket.getEnabledProtocols(), vq1.i)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || ka3.i(strArr2, sSLSocket.getEnabledCipherSuites(), pp.b);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(f73.z(str));
        }
        return us.G0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof su)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        su suVar = (su) obj;
        boolean z = suVar.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, suVar.c) && Arrays.equals(this.d, suVar.d) && this.b == suVar.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int hashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((hashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
