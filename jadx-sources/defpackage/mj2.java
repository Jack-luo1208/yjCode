package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mj2 extends cp {
    public final int b;

    public mj2(int i) {
        this.b = i;
    }

    @Override // defpackage.cp
    public final void a(ArrayList arrayList) {
        arrayList.getClass();
        if (this.a) {
            int i = this.b;
            for (int size = arrayList.size() - 1; i < size; size--) {
                Collections.swap(arrayList, i, size);
                i++;
            }
        }
    }
}
