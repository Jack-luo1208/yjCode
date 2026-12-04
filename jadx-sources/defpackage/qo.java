package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qo extends kg3 {
    public final ArrayList k;
    public int l;

    public qo(tv tvVar, int i) {
        super(tvVar);
        tv tvVar2;
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.f = i;
        tv tvVar3 = this.b;
        tv m = tvVar3.m(i);
        while (true) {
            tvVar2 = tvVar3;
            tvVar3 = m;
            if (tvVar3 == null) {
                break;
            } else {
                m = tvVar3.m(this.f);
            }
        }
        this.b = tvVar2;
        int i2 = this.f;
        arrayList.add(i2 == 0 ? tvVar2.d : i2 == 1 ? tvVar2.e : null);
        tv l = tvVar2.l(this.f);
        while (l != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? l.d : i3 == 1 ? l.e : null);
            l = l.l(this.f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            kg3 kg3Var = (kg3) it.next();
            int i4 = this.f;
            if (i4 == 0) {
                kg3Var.b.b = this;
            } else if (i4 == 1) {
                kg3Var.b.c = this;
            }
        }
        if (this.f == 0 && ((uv) this.b.S).u0 && arrayList.size() > 1) {
            this.b = ((kg3) arrayList.get(arrayList.size() - 1)).b;
        }
        int i5 = this.f;
        tv tvVar4 = this.b;
        this.l = i5 == 0 ? tvVar4.h0 : tvVar4.i0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:288:0x0390, code lost:
    
        r0 = r0 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    @Override // defpackage.x30
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.x30 r28) {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo.a(x30):void");
    }

    @Override // defpackage.kg3
    public final void d() {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((kg3) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        tv tvVar = ((kg3) arrayList.get(0)).b;
        tv tvVar2 = ((kg3) arrayList.get(size - 1)).b;
        int i = this.f;
        z30 z30Var = this.i;
        z30 z30Var2 = this.h;
        if (i == 0) {
            ev evVar = tvVar.H;
            ev evVar2 = tvVar2.J;
            z30 i2 = kg3.i(evVar, 0);
            int e = evVar.e();
            tv m = m();
            if (m != null) {
                e = m.H.e();
            }
            if (i2 != null) {
                kg3.b(z30Var2, i2, e);
            }
            z30 i3 = kg3.i(evVar2, 0);
            int e2 = evVar2.e();
            tv n = n();
            if (n != null) {
                e2 = n.J.e();
            }
            if (i3 != null) {
                kg3.b(z30Var, i3, -e2);
            }
        } else {
            ev evVar3 = tvVar.I;
            ev evVar4 = tvVar2.K;
            z30 i4 = kg3.i(evVar3, 1);
            int e3 = evVar3.e();
            tv m2 = m();
            if (m2 != null) {
                e3 = m2.I.e();
            }
            if (i4 != null) {
                kg3.b(z30Var2, i4, e3);
            }
            z30 i5 = kg3.i(evVar4, 1);
            int e4 = evVar4.e();
            tv n2 = n();
            if (n2 != null) {
                e4 = n2.K.e();
            }
            if (i5 != null) {
                kg3.b(z30Var, i5, -e4);
            }
        }
        z30Var2.a = this;
        z30Var.a = this;
    }

    @Override // defpackage.kg3
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((kg3) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // defpackage.kg3
    public final void f() {
        this.c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((kg3) it.next()).f();
        }
    }

    @Override // defpackage.kg3
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = r4.i.f + ((kg3) arrayList.get(i)).j() + j + r4.h.f;
        }
        return j;
    }

    @Override // defpackage.kg3
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((kg3) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final tv m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            tv tvVar = ((kg3) arrayList.get(i)).b;
            if (tvVar.f0 != 8) {
                return tvVar;
            }
            i++;
        }
    }

    public final tv n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            tv tvVar = ((kg3) arrayList.get(size)).b;
            if (tvVar.f0 != 8) {
                return tvVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            kg3 kg3Var = (kg3) it.next();
            sb.append("<");
            sb.append(kg3Var);
            sb.append("> ");
        }
        return sb.toString();
    }
}
