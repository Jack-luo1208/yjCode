package defpackage;

import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zf1 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int b;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((jf2) this.k.get(i2)).a;
            we2 we2Var = (we2) view3.getLayoutParams();
            if (view3 != view && !we2Var.a.h() && (b = (we2Var.a.b() - this.d) * this.e) >= 0 && b < i) {
                view2 = view3;
                if (b == 0) {
                    break;
                } else {
                    i = b;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((we2) view2.getLayoutParams()).a.b();
        }
    }

    public final View b(bf2 bf2Var) {
        List list = this.k;
        if (list == null) {
            View d = bf2Var.d(this.d);
            this.d += this.e;
            return d;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = ((jf2) this.k.get(i)).a;
            we2 we2Var = (we2) view.getLayoutParams();
            if (!we2Var.a.h() && this.d == we2Var.a.b()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}
