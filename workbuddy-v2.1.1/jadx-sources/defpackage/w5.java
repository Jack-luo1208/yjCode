package defpackage;

import android.net.Uri;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w5 implements gm {
    public final boolean a;
    public final String b;

    public w5(int i, boolean z) {
        this.a = z;
        this.b = jv1.d(i, "anim://");
    }

    @Override // defpackage.gm
    public final boolean a() {
        return false;
    }

    @Override // defpackage.gm
    public final boolean b(Uri uri) {
        uri.getClass();
        String uri2 = uri.toString();
        uri2.getClass();
        return gy2.D0(uri2, this.b, false);
    }

    @Override // defpackage.gm
    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (!this.a) {
            return this == obj;
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || !w5.class.equals(obj.getClass())) {
            return false;
        }
        return a21.h(this.b, ((w5) obj).b);
    }

    public final int hashCode() {
        return !this.a ? super.hashCode() : this.b.hashCode();
    }
}
