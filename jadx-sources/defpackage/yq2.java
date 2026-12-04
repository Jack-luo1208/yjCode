package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yq2 extends er2 {
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ Matrix d;

    public yq2(ArrayList arrayList, Matrix matrix) {
        this.c = arrayList;
        this.d = matrix;
    }

    @Override // defpackage.er2
    public final void a(Matrix matrix, rq2 rq2Var, int i, Canvas canvas) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((er2) it.next()).a(this.d, rq2Var, i, canvas);
        }
    }
}
