package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class my extends zh2 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ my(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.zh2
    public final long contentLength() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return ((File) ((my) obj).b).length();
            case 1:
                return ((File) obj).length();
            case 2:
                return ((nl) obj).c();
            default:
                try {
                    return ((InputStream) this.c).available();
                } catch (IOException unused) {
                    return 0L;
                }
        }
    }

    @Override // defpackage.zh2
    /* renamed from: contentType */
    public final fl1 getContentType() {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return (fl1) ((my) obj2).c;
            case 1:
                return (fl1) obj;
            case 2:
                return (fl1) obj;
            default:
                return (fl1) obj2;
        }
    }

    @Override // defpackage.zh2
    public boolean isOneShot() {
        switch (this.a) {
            case 3:
                return true;
            default:
                return super.isOneShot();
        }
    }

    @Override // defpackage.zh2
    public final void writeTo(tk tkVar) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                qd2 qd2Var = new qd2(new oy(tkVar, this, (yi0) obj));
                ((my) obj2).writeTo(qd2Var);
                qd2Var.flush();
                return;
            case 1:
                File file = (File) obj2;
                file.getClass();
                jd jdVar = new jd(new FileInputStream(file), k33.d);
                try {
                    tkVar.s(jdVar);
                    jdVar.close();
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wu1.h(jdVar, th);
                        throw th2;
                    }
                }
            case 2:
                tkVar.g((nl) obj2);
                return;
            default:
                jd jdVar2 = null;
                try {
                    jdVar2 = zk2.I((InputStream) obj);
                    tkVar.s(jdVar2);
                    try {
                        jdVar2.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                        return;
                    }
                } catch (Throwable th3) {
                    if (jdVar2 != null) {
                        try {
                            jdVar2.close();
                        } catch (RuntimeException e2) {
                            throw e2;
                        } catch (Exception unused2) {
                        }
                    }
                    throw th3;
                }
        }
    }
}
