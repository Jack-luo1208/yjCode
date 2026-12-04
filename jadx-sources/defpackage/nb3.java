package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nb3 extends ob3 {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public nb3() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public nb3(nb3 nb3Var, fc fcVar) {
        lb3 lb3Var;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = nb3Var.c;
        this.d = nb3Var.d;
        this.e = nb3Var.e;
        this.f = nb3Var.f;
        this.g = nb3Var.g;
        this.h = nb3Var.h;
        this.i = nb3Var.i;
        String str = nb3Var.k;
        this.k = str;
        if (str != null) {
            fcVar.put(str, this);
        }
        matrix.set(nb3Var.j);
        ArrayList arrayList = nb3Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof nb3) {
                this.b.add(new nb3((nb3) obj, fcVar));
            } else {
                if (obj instanceof mb3) {
                    mb3 mb3Var = (mb3) obj;
                    mb3 mb3Var2 = new mb3(mb3Var);
                    mb3Var2.e = 0.0f;
                    mb3Var2.g = 1.0f;
                    mb3Var2.h = 1.0f;
                    mb3Var2.i = 0.0f;
                    mb3Var2.j = 1.0f;
                    mb3Var2.k = 0.0f;
                    mb3Var2.l = Paint.Cap.BUTT;
                    mb3Var2.m = Paint.Join.MITER;
                    mb3Var2.n = 4.0f;
                    mb3Var2.d = mb3Var.d;
                    mb3Var2.e = mb3Var.e;
                    mb3Var2.g = mb3Var.g;
                    mb3Var2.f = mb3Var.f;
                    mb3Var2.c = mb3Var.c;
                    mb3Var2.h = mb3Var.h;
                    mb3Var2.i = mb3Var.i;
                    mb3Var2.j = mb3Var.j;
                    mb3Var2.k = mb3Var.k;
                    mb3Var2.l = mb3Var.l;
                    mb3Var2.m = mb3Var.m;
                    mb3Var2.n = mb3Var.n;
                    lb3Var = mb3Var2;
                } else {
                    if (!(obj instanceof lb3)) {
                        w82.r("Unknown object in the tree!");
                        throw null;
                    }
                    lb3Var = new lb3((lb3) obj);
                }
                this.b.add(lb3Var);
                Object obj2 = lb3Var.b;
                if (obj2 != null) {
                    fcVar.put(obj2, lb3Var);
                }
            }
        }
    }

    @Override // defpackage.ob3
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((ob3) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.ob3
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((ob3) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }
}
