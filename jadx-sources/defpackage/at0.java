package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class at0 {
    public int a;
    public int b;
    public int[] c;
    public int d;

    public final void a(int i, int i2) {
        if (i < 0) {
            ya.i("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            ya.i("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.d;
        int i4 = i3 * 2;
        int[] iArr = this.c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.c;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.d++;
    }

    public final void b(RecyclerView recyclerView, boolean z) {
        this.d = 0;
        int[] iArr = this.c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        ve2 ve2Var = recyclerView.s;
        if (recyclerView.r == null || ve2Var == null || !ve2Var.i) {
            return;
        }
        if (z) {
            if (!recyclerView.k.i()) {
                ve2Var.i(recyclerView.r.a(), this);
            }
        } else if (!recyclerView.K()) {
            ve2Var.h(this.a, this.b, recyclerView.k0, this);
        }
        int i = this.d;
        if (i > ve2Var.j) {
            ve2Var.j = i;
            ve2Var.k = z;
            recyclerView.i.l();
        }
    }
}
