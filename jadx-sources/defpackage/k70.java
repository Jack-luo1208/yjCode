package defpackage;

import android.os.StrictMode;
import com.facebook.soloader.SoLoader;
import com.facebook.soloader.d;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class k70 extends mt2 {
    public final File a;
    public int b;
    public final List c = Arrays.asList(new String[0]);

    public k70(File file, int i) {
        this.a = file;
        this.b = i;
    }

    @Override // defpackage.mt2
    public String b() {
        return "DirectorySoSource";
    }

    @Override // defpackage.mt2
    public int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        if (SoLoader.b == null) {
            w82.r("SoLoader.init() not yet called");
            return 0;
        }
        boolean contains = this.c.contains(str);
        File file = this.a;
        if (contains) {
            wa2.n(str + " is on the denyList, skip loading from " + file.getCanonicalPath());
            return 0;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2 = null;
        }
        if (file2 == null) {
            wa2.h0("SoLoader", str + " file not found on " + file.getCanonicalPath());
            return 0;
        }
        String canonicalPath = file2.getCanonicalPath();
        wa2.n(str + " file found at " + canonicalPath);
        if ((i & 1) != 0 && (this.b & 2) != 0) {
            wa2.n(str + " loaded implicitly");
            return 2;
        }
        if ((this.b & 1) != 0) {
            ub0 ub0Var = new ub0();
            ub0Var.h = file2;
            FileInputStream fileInputStream = new FileInputStream(file2);
            ub0Var.i = fileInputStream;
            ub0Var.j = fileInputStream.getChannel();
            try {
                d.b(str, ub0Var, i, threadPolicy);
                ub0Var.close();
            } catch (Throwable th) {
                try {
                    ub0Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            wa2.n("Not resolving dependencies for " + str);
        }
        try {
            SoLoader.b.l(i, canonicalPath);
            return 1;
        } catch (UnsatisfiedLinkError e) {
            throw fr0.f(str, e);
        }
    }

    @Override // defpackage.mt2
    public String toString() {
        String name;
        File file = this.a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        return b() + "[root = " + name + " flags = " + this.b + ']';
    }
}
