package defpackage;

import java.io.InputStream;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ny extends zh2 {
    public final /* synthetic */ int a;
    public final qz2 b;
    public final Object c;
    public final Object d;

    public ny(n93 n93Var, String str) {
        this.a = 1;
        this.c = n93Var;
        this.d = str;
        this.b = new qz2(new c7(11, n93Var));
    }

    public ny(zh2 zh2Var, Function2 function2) {
        this.a = 0;
        this.c = zh2Var;
        this.d = function2;
        this.b = new qz2(new c7(8, this));
    }

    @Override // defpackage.zh2
    public final long contentLength() {
        switch (this.a) {
        }
        return ((Number) this.b.getValue()).longValue();
    }

    @Override // defpackage.zh2
    /* renamed from: contentType */
    public final fl1 getContentType() {
        switch (this.a) {
            case 0:
                return ((zh2) this.c).getContentType();
            default:
                String str = (String) this.d;
                if (str == null) {
                    return null;
                }
                Pattern pattern = fl1.d;
                try {
                    return aq1.z(str);
                } catch (IllegalArgumentException unused) {
                    return null;
                }
        }
    }

    @Override // defpackage.zh2
    public final void writeTo(tk tkVar) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                qd2 qd2Var = new qd2(new py(tkVar, ((Number) this.b.getValue()).longValue(), (Function2) this.d));
                ((zh2) obj).writeTo(qd2Var);
                qd2Var.flush();
                return;
            default:
                InputStream e = ((n93) obj).e();
                try {
                    tkVar.s(zk2.I(e));
                    e.close();
                    return;
                } finally {
                }
        }
    }
}
