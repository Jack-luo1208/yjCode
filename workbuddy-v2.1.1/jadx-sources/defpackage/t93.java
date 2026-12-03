package defpackage;

import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t93 implements Runnable {
    public final /* synthetic */ boolean h;
    public final /* synthetic */ File i;
    public final /* synthetic */ vh0 j;
    public final /* synthetic */ v93 k;

    public t93(v93 v93Var, boolean z, File file, vh0 vh0Var) {
        this.k = v93Var;
        this.h = z;
        this.i = file;
        this.j = vh0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = this.k.a;
        wa2.h0("fb-UnpackingSoSource", "starting syncer worker");
        vh0 vh0Var = this.j;
        boolean z = this.h;
        if (z) {
            try {
                try {
                    uz2.c(file);
                } catch (Throwable th) {
                    wa2.h0("fb-UnpackingSoSource", "releasing dso store lock for " + file + " (from syncer thread)");
                    vh0Var.close();
                    throw th;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        v93.i(this.i, (byte) 1, z);
        wa2.h0("fb-UnpackingSoSource", "releasing dso store lock for " + file + " (from syncer thread)");
        vh0Var.close();
    }
}
