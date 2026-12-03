package defpackage;

import android.net.Uri;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zh0 implements Serializable {
    public final Uri h;
    public final List i;
    public final boolean j;
    public final hx1 k;

    public zh0(Uri uri, List list, boolean z, hx1 hx1Var) {
        this.h = uri;
        this.i = list;
        this.j = z;
        this.k = hx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zh0)) {
            return false;
        }
        zh0 zh0Var = (zh0) obj;
        return a21.h(this.h, zh0Var.h) && this.i.equals(zh0Var.i) && this.j == zh0Var.j && this.k == zh0Var.k;
    }

    public final int hashCode() {
        Uri uri = this.h;
        return this.k.hashCode() + jv1.b((this.i.hashCode() + ((uri == null ? 0 : uri.hashCode()) * 31)) * 31, 31, this.j);
    }

    public final String toString() {
        return "FilePickerContractOptions(initialUri=" + this.h + ", mimeTypes=" + this.i + ", multipleFiles=" + this.j + ", pickerType=" + this.k + ")";
    }
}
