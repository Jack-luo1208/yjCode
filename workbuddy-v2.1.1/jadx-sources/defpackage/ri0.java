package defpackage;

import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ri0 {
    public final DownloadOptionsLegacy a;
    public final vd2 b;
    public final File c;
    public final boolean d;
    public final h02 e;

    public ri0(DownloadOptionsLegacy downloadOptionsLegacy, vd2 vd2Var, File file, boolean z, h02 h02Var) {
        h02Var.getClass();
        this.a = downloadOptionsLegacy;
        this.b = vd2Var;
        this.c = file;
        this.d = z;
        this.e = h02Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ri0) {
            ri0 ri0Var = (ri0) obj;
            if (this.a.equals(ri0Var.a) && this.b == ri0Var.b && this.c.equals(ri0Var.c) && this.d == ri0Var.d && a21.h(this.e, ri0Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + jv1.b((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "DownloadResumableTaskParams(options=" + this.a + ", call=" + this.b + ", file=" + this.c + ", isResume=" + this.d + ", promise=" + this.e + ")";
    }
}
