package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fr2 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public fr2() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.b;
        float f5 = this.c;
        br2 br2Var = new br2(f4, f5, f4, f5);
        br2Var.f = this.d;
        br2Var.g = f3;
        this.g.add(new zq2(br2Var));
        this.d = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((dr2) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        cr2 cr2Var = new cr2();
        cr2Var.b = f;
        cr2Var.c = f2;
        this.f.add(cr2Var);
        ar2 ar2Var = new ar2(cr2Var, this.b, this.c);
        float b = ar2Var.b() + 270.0f;
        float b2 = ar2Var.b() + 270.0f;
        a(b);
        this.g.add(ar2Var);
        this.d = b2;
        this.b = f;
        this.c = f2;
    }

    public final void d(float f, float f2, float f3) {
        this.a = f;
        this.b = 0.0f;
        this.c = f;
        this.d = f2;
        this.e = (f2 + f3) % 360.0f;
        this.f.clear();
        this.g.clear();
    }
}
