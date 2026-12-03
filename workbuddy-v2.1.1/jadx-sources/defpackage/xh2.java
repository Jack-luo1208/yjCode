package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xh2 extends zh2 {
    public final /* synthetic */ byte[] a;
    public final /* synthetic */ fl1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public xh2(byte[] bArr, fl1 fl1Var, int i, int i2) {
        this.a = bArr;
        this.b = fl1Var;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.zh2
    public final long contentLength() {
        return this.c;
    }

    @Override // defpackage.zh2
    /* renamed from: contentType */
    public final fl1 getContentType() {
        return this.b;
    }

    @Override // defpackage.zh2
    public final void writeTo(tk tkVar) {
        tkVar.write(this.a, this.d, this.c);
    }
}
