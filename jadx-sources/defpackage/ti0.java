package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ti0 extends uo0 {
    public long i;
    public final /* synthetic */ ui0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti0(uk ukVar, ui0 ui0Var) {
        super(ukVar);
        this.j = ui0Var;
    }

    @Override // defpackage.uo0, defpackage.vt2
    public final long read(ik ikVar, long j) {
        ikVar.getClass();
        long read = super.read(ikVar, 8192L);
        long j2 = this.i + (read != -1 ? read : 0L);
        this.i = j2;
        ui0 ui0Var = this.j;
        zi0 zi0Var = ui0Var.i;
        yi2 yi2Var = ui0Var.h;
        long m = yi2Var != null ? yi2Var.m() : -1L;
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        String str = (String) zi0Var.b;
        long parseLong = j2 + (str != null ? Long.parseLong(str) : 0L);
        long parseLong2 = m + (str != null ? Long.parseLong(str) : 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis <= zi0Var.a + 100 && parseLong != parseLong2) {
            return read;
        }
        zi0Var.a = currentTimeMillis;
        bundle2.putDouble("totalBytesWritten", parseLong);
        bundle2.putDouble("totalBytesExpectedToWrite", parseLong2);
        bundle.putString("uuid", (String) zi0Var.c);
        bundle.putBundle("data", bundle2);
        ((fj0) zi0Var.d).c("expo-file-system.downloadProgress", bundle);
        return read;
    }
}
