package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dh1 extends nx2 {
    public final /* synthetic */ int m = 0;
    public final /* synthetic */ qz1 n;
    public final /* synthetic */ tf o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ oz1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh1(eh1 eh1Var, lf lfVar, qz1 qz1Var, tf tfVar, String str, xy0 xy0Var, qz1 qz1Var2, tf tfVar2) {
        super(lfVar, qz1Var, tfVar, str);
        this.q = eh1Var;
        this.p = xy0Var;
        this.n = qz1Var2;
        this.o = tfVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh1(lf lfVar, qz1 qz1Var, tf tfVar, x23 x23Var) {
        super(lfVar, qz1Var, tfVar, "BackgroundThreadHandoffProducer");
        this.p = lfVar;
        this.n = qz1Var;
        this.o = tfVar;
        this.q = x23Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh1(x23 x23Var, lf lfVar, qz1 qz1Var, tf tfVar, qz1 qz1Var2, tf tfVar2, xy0 xy0Var) {
        super(lfVar, qz1Var, tfVar, "VideoThumbnailProducer");
        this.q = x23Var;
        this.n = qz1Var2;
        this.o = tfVar2;
        this.p = xy0Var;
    }

    private final void h(Object obj) {
    }

    @Override // defpackage.nx2
    public final void b(Object obj) {
        switch (this.m) {
            case 0:
                ed0.j((ed0) obj);
                break;
            case 1:
                j10.n((j10) obj);
                break;
        }
    }

    @Override // defpackage.nx2
    public Map c(Object obj) {
        switch (this.m) {
            case 1:
                return gz0.a("createdThumbnail", String.valueOf(((j10) obj) != null));
            default:
                return super.c(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.nx2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh1.d():java.lang.Object");
    }

    @Override // defpackage.nx2
    public void f(Exception exc) {
        switch (this.m) {
            case 1:
                super.f(exc);
                qz1 qz1Var = this.n;
                tf tfVar = this.o;
                qz1Var.c(tfVar, "VideoThumbnailProducer", false);
                tfVar.j("local", "video");
                break;
            default:
                super.f(exc);
                break;
        }
    }

    @Override // defpackage.nx2
    public void g(Object obj) {
        int i = this.m;
        tf tfVar = this.o;
        qz1 qz1Var = this.n;
        switch (i) {
            case 1:
                j10 j10Var = (j10) obj;
                super.g(j10Var);
                qz1Var.c(tfVar, "VideoThumbnailProducer", j10Var != null);
                tfVar.j("local", "video");
                break;
            case 2:
                qz1Var.b(tfVar, "BackgroundThreadHandoffProducer", null);
                ((oz1) ((x23) this.q).b).b((lf) this.p, tfVar);
                break;
            default:
                super.g(obj);
                break;
        }
    }
}
