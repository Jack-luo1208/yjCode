package defpackage;

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oo1 implements gm {
    public final ArrayList a;

    public oo1(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.gm
    public final boolean a() {
        return false;
    }

    @Override // defpackage.gm
    public final boolean b(Uri uri) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((gm) arrayList.get(i)).b(uri)) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.gm
    public final String c() {
        return ((gm) this.a.get(0)).c();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oo1) {
            return this.a.equals(((oo1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiCacheKey:" + this.a.toString();
    }
}
