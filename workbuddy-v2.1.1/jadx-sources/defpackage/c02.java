package defpackage;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c02 extends FilterOutputStream {
    public long h;
    public final /* synthetic */ d02 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c02(d02 d02Var, OutputStream outputStream) {
        super(outputStream);
        this.i = d02Var;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        super.write(i);
        long j = this.h + 1;
        this.h = j;
        d02 d02Var = this.i;
        long contentLength = d02Var.contentLength();
        d02Var.b.a(j, contentLength, j == contentLength);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        super.write(bArr, i, i2);
        long j = this.h + i2;
        this.h = j;
        d02 d02Var = this.i;
        long contentLength = d02Var.contentLength();
        d02Var.b.a(j, contentLength, j == contentLength);
    }
}
