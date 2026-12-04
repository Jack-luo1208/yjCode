package defpackage;

import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class th0 {
    public final File a;

    public th0(File file) {
        this.a = file;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof th0)) {
            return false;
        }
        return this.a.equals(((th0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
