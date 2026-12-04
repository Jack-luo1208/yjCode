package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bw0 extends i13 {
    public final /* synthetic */ int e;
    public final /* synthetic */ d1 f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw0(String str, d1 d1Var, Object obj, int i) {
        super(str, true);
        this.e = i;
        this.f = d1Var;
        this.g = obj;
    }

    @Override // defpackage.i13
    public final long a() {
        int i;
        long a;
        ow0[] ow0VarArr;
        switch (this.e) {
            case 0:
                hw0 hw0Var = (hw0) this.f.j;
                hw0Var.h.a(hw0Var, (oq2) ((qf2) this.g).h);
                return -1L;
            default:
                d1 d1Var = this.f;
                oq2 oq2Var = (oq2) this.g;
                qf2 qf2Var = new qf2();
                synchronized (((hw0) d1Var.j).D) {
                    synchronized (((hw0) d1Var.j)) {
                        try {
                            oq2 oq2Var2 = ((hw0) d1Var.j).x;
                            oq2 oq2Var3 = new oq2();
                            oq2Var2.getClass();
                            i = 0;
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & oq2Var2.a) != 0) {
                                    oq2Var3.b(i2, oq2Var2.b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & oq2Var.a) != 0) {
                                    oq2Var3.b(i3, oq2Var.b[i3]);
                                }
                            }
                            qf2Var.h = oq2Var3;
                            a = oq2Var3.a() - oq2Var2.a();
                            if (a != 0 && !((hw0) d1Var.j).i.isEmpty()) {
                                Object[] array = ((hw0) d1Var.j).i.values().toArray(new ow0[0]);
                                if (array == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                                ow0VarArr = (ow0[]) array;
                                hw0 hw0Var2 = (hw0) d1Var.j;
                                oq2 oq2Var4 = (oq2) qf2Var.h;
                                oq2Var4.getClass();
                                hw0Var2.x = oq2Var4;
                                ((hw0) d1Var.j).q.c(new bw0(((hw0) d1Var.j).j + " onSettings", d1Var, qf2Var, i), 0L);
                            }
                            ow0VarArr = null;
                            hw0 hw0Var22 = (hw0) d1Var.j;
                            oq2 oq2Var42 = (oq2) qf2Var.h;
                            oq2Var42.getClass();
                            hw0Var22.x = oq2Var42;
                            ((hw0) d1Var.j).q.c(new bw0(((hw0) d1Var.j).j + " onSettings", d1Var, qf2Var, i), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        ((hw0) d1Var.j).D.b((oq2) qf2Var.h);
                    } catch (IOException e) {
                        ((hw0) d1Var.j).b(2, 2, e);
                    }
                }
                ow0[] ow0VarArr2 = ow0VarArr;
                if (ow0VarArr2 != null) {
                    int length = ow0VarArr2.length;
                    while (i < length) {
                        ow0 ow0Var = ow0VarArr2[i];
                        synchronized (ow0Var) {
                            ow0Var.d += a;
                            if (a > 0) {
                                ow0Var.notifyAll();
                            }
                        }
                        i++;
                    }
                }
                return -1L;
        }
    }
}
