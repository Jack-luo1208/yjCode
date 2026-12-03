package defpackage;

import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o10 {
    public final String a;
    public final th0 b;
    public long c = -1;
    public long d = -1;

    public o10(String str, File file) {
        this.a = str;
        this.b = new th0(file);
    }

    public final long a() {
        if (this.d < 0) {
            this.d = this.b.a.lastModified();
        }
        return this.d;
    }
}
