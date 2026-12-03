package defpackage;

import android.os.Looper;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tw0 extends uf {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tw0(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ tw0(Object obj, Object obj2, int i, boolean z) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // defpackage.uf
    public final void a() {
        boolean remove;
        tf tfVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        ed0 ed0Var;
        ArrayList arrayList3 = null;
        switch (this.a) {
            case 0:
                if (((Future) this.b).cancel(false)) {
                    ((jp0) this.c).T0();
                    return;
                }
                return;
            case 1:
                synchronized (((xo1) this.c)) {
                    try {
                        remove = ((xo1) this.c).b.remove((Pair) this.b);
                        if (remove) {
                            boolean isEmpty = ((xo1) this.c).b.isEmpty();
                            xo1 xo1Var = (xo1) this.c;
                            if (isEmpty) {
                                tfVar = xo1Var.f;
                                arrayList = null;
                            } else {
                                ArrayList k = xo1Var.k();
                                arrayList = ((xo1) this.c).l();
                                arrayList2 = ((xo1) this.c).j();
                                tfVar = null;
                                arrayList3 = k;
                            }
                        } else {
                            tfVar = null;
                            arrayList = null;
                        }
                        arrayList2 = arrayList;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                tf.c(arrayList3);
                tf.d(arrayList);
                tf.b(arrayList2);
                if (tfVar != null) {
                    tfVar.e();
                }
                if (remove) {
                    ((lf) ((Pair) this.b).first).a();
                    return;
                }
                return;
            case 2:
                vd2 vd2Var = (vd2) this.b;
                if (a21.h(Looper.myLooper(), Looper.getMainLooper())) {
                    ((xt1) this.c).l.execute(new ek1(3, vd2Var));
                    return;
                } else {
                    vd2Var.d();
                    return;
                }
            case 3:
                ii2 ii2Var = (ii2) this.c;
                a51 a51Var = ii2Var.g;
                synchronized (a51Var) {
                    ed0Var = a51Var.e;
                    a51Var.e = null;
                    a51Var.f = 0;
                }
                ed0.j(ed0Var);
                ii2Var.f = true;
                ((lf) this.b).a();
                return;
            default:
                ((dh1) this.b).a();
                qs2 qs2Var = (qs2) ((x23) this.c).c;
                dh1 dh1Var = (dh1) this.b;
                synchronized (qs2Var) {
                    ((ArrayDeque) qs2Var.i).remove(dh1Var);
                }
                return;
        }
    }

    @Override // defpackage.uf
    public void b() {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 1:
                tf.b(((xo1) obj).j());
                break;
            case 3:
                ii2 ii2Var = (ii2) obj;
                if (ii2Var.e.f()) {
                    ii2Var.g.c();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.uf
    public void c() {
        switch (this.a) {
            case 1:
                tf.c(((xo1) this.c).k());
                break;
        }
    }

    @Override // defpackage.uf
    public void d() {
        switch (this.a) {
            case 1:
                tf.d(((xo1) this.c).l());
                break;
        }
    }
}
