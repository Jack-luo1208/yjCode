package defpackage;

import android.app.Activity;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zf0 {
    public final xa a;
    public final LinkedHashSet b = new LinkedHashSet();

    public zf0(xa xaVar) {
        this.a = xaVar;
    }

    public final void a(String str) {
        str.getClass();
        Activity d = this.a.d();
        LinkedHashSet linkedHashSet = this.b;
        if (linkedHashSet.size() == 1 && linkedHashSet.contains(str)) {
            d.runOnUiThread(new g3(d, 1));
        }
        linkedHashSet.remove(str);
    }
}
