package com.facebook.soloader;

import defpackage.mf0;
import defpackage.u93;
import defpackage.vh0;
import java.io.File;
import java.io.FileInputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b extends e {
    public final mf0[] h;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e9, code lost:
    
        throw new java.lang.RuntimeException("illegal line in exopackage metadata: [" + r11 + "]");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(defpackage.nf0 r18, defpackage.nf0 r19) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.b.<init>(nf0, nf0):void");
    }

    @Override // com.facebook.soloader.e
    public final u93[] j() {
        return this.h;
    }

    @Override // com.facebook.soloader.e
    public final void m(File file) {
        byte[] bArr = new byte[32768];
        for (mf0 mf0Var : this.h) {
            FileInputStream fileInputStream = new FileInputStream(mf0Var.j);
            try {
                vh0 vh0Var = new vh0(mf0Var, fileInputStream);
                fileInputStream = null;
                try {
                    e.b(vh0Var, bArr, file);
                    vh0Var.close();
                } finally {
                }
            } catch (Throwable th) {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        }
    }
}
