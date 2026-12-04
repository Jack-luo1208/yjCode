package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d02 extends zh2 {
    public final zh2 a;
    public final as1 b;
    public long c;

    public d02(zh2 zh2Var, as1 as1Var) {
        this.a = zh2Var;
        this.b = as1Var;
    }

    @Override // defpackage.zh2
    public final long contentLength() {
        if (this.c == 0) {
            this.c = this.a.contentLength();
        }
        return this.c;
    }

    @Override // defpackage.zh2
    /* renamed from: contentType */
    public final fl1 getContentType() {
        return this.a.getContentType();
    }

    @Override // defpackage.zh2
    public final void writeTo(tk tkVar) {
        qd2 qd2Var = new qd2(new id(new c02(this, tkVar.E()), 1, new k33()));
        contentLength();
        this.a.writeTo(qd2Var);
        qd2Var.flush();
    }
}
