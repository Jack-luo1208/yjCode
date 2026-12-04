package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ds2 implements gm {
    public final String a;

    public ds2(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.gm
    public final boolean a() {
        return false;
    }

    @Override // defpackage.gm
    public final boolean b(Uri uri) {
        return this.a.contains(uri.toString());
    }

    @Override // defpackage.gm
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ds2) {
            return this.a.equals(((ds2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
