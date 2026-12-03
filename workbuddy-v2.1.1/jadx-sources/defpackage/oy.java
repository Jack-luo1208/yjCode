package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oy extends to0 {
    public final my h;
    public final yi0 i;
    public long j;

    public oy(tk tkVar, my myVar, yi0 yi0Var) {
        super(tkVar);
        this.h = myVar;
        this.i = yi0Var;
    }

    @Override // defpackage.to0, defpackage.rs2
    public final void write(ik ikVar, long j) {
        ikVar.getClass();
        super.write(ikVar, j);
        long j2 = this.j + j;
        this.j = j2;
        long contentLength = this.h.contentLength();
        yi0 yi0Var = this.i;
        yi0Var.getClass();
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis > yi0Var.a + 100 || j2 == contentLength) {
            yi0Var.a = currentTimeMillis;
            bundle2.putDouble("totalBytesSent", j2);
            bundle2.putDouble("totalBytesExpectedToSend", contentLength);
            bundle.putString("uuid", yi0Var.b);
            bundle.putBundle("data", bundle2);
            yi0Var.c.c("expo-file-system.uploadProgress", bundle);
        }
    }
}
