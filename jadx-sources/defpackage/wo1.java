package defpackage;

import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wo1 extends zh2 {
    public static final fl1 e;
    public static final fl1 f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public final fl1 a;
    public long b;
    public final nl c;
    public final List d;

    static {
        Pattern pattern = fl1.d;
        e = aq1.z("multipart/mixed");
        aq1.z("multipart/alternative");
        aq1.z("multipart/digest");
        aq1.z("multipart/parallel");
        f = aq1.z("multipart/form-data");
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    public wo1(nl nlVar, fl1 fl1Var, List list) {
        nlVar.getClass();
        fl1Var.getClass();
        this.c = nlVar;
        this.d = list;
        Pattern pattern = fl1.d;
        this.a = aq1.z(fl1Var + "; boundary=" + nlVar.k());
        this.b = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long a(tk tkVar, boolean z) {
        ik ikVar;
        tk tkVar2;
        if (z) {
            tkVar2 = new ik();
            ikVar = tkVar2;
        } else {
            ikVar = 0;
            tkVar2 = tkVar;
        }
        List list = this.d;
        int size = list.size();
        long j = 0;
        int i2 = 0;
        while (true) {
            nl nlVar = this.c;
            byte[] bArr = i;
            byte[] bArr2 = h;
            if (i2 >= size) {
                tkVar2.getClass();
                tkVar2.write(bArr);
                tkVar2.g(nlVar);
                tkVar2.write(bArr);
                tkVar2.write(bArr2);
                if (!z) {
                    return j;
                }
                ikVar.getClass();
                long j2 = j + ikVar.i;
                ikVar.b();
                return j2;
            }
            vo1 vo1Var = (vo1) list.get(i2);
            xu0 xu0Var = vo1Var.a;
            zh2 zh2Var = vo1Var.b;
            tkVar2.getClass();
            tkVar2.write(bArr);
            tkVar2.g(nlVar);
            tkVar2.write(bArr2);
            int size2 = xu0Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                tkVar2.B(xu0Var.h(i3)).write(g).B(xu0Var.m(i3)).write(bArr2);
            }
            fl1 contentType = zh2Var.getContentType();
            if (contentType != null) {
                tkVar2.B("Content-Type: ").B(contentType.a).write(bArr2);
            }
            long contentLength = zh2Var.contentLength();
            if (contentLength != -1) {
                tkVar2.B("Content-Length: ").C(contentLength).write(bArr2);
            } else if (z) {
                ikVar.getClass();
                ikVar.b();
                return -1L;
            }
            tkVar2.write(bArr2);
            if (z) {
                j += contentLength;
            } else {
                zh2Var.writeTo(tkVar2);
            }
            tkVar2.write(bArr2);
            i2++;
        }
    }

    @Override // defpackage.zh2
    public final long contentLength() {
        long j = this.b;
        if (j != -1) {
            return j;
        }
        long a = a(null, true);
        this.b = a;
        return a;
    }

    @Override // defpackage.zh2
    /* renamed from: contentType */
    public final fl1 getContentType() {
        return this.a;
    }

    @Override // defpackage.zh2
    public final void writeTo(tk tkVar) {
        a(tkVar, false);
    }
}
