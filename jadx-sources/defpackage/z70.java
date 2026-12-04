package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z70 extends i13 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z70(int i, Object obj, String str) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z70(String str, hw0 hw0Var) {
        super(str, true);
        this.e = 1;
        this.f = hw0Var;
    }

    @Override // defpackage.i13
    public final long a() {
        int i = 0;
        switch (this.e) {
            case 0:
                synchronized (((a80) this.f)) {
                    a80 a80Var = (a80) this.f;
                    if (a80Var.r && !a80Var.s) {
                        try {
                            a80Var.N();
                        } catch (IOException unused) {
                            ((a80) this.f).t = true;
                        }
                        try {
                            if (((a80) this.f).u()) {
                                ((a80) this.f).L();
                                ((a80) this.f).o = 0;
                            }
                        } catch (IOException unused2) {
                            a80 a80Var2 = (a80) this.f;
                            a80Var2.u = true;
                            a80Var2.m = new qd2(new zh());
                        }
                    }
                }
                return -1L;
            case 1:
                hw0 hw0Var = (hw0) this.f;
                hw0Var.getClass();
                try {
                    hw0Var.D.u(2, 0, false);
                } catch (IOException e) {
                    hw0Var.b(2, 2, e);
                }
                return -1L;
            case 2:
                zi0 zi0Var = (zi0) this.f;
                long nanoTime = System.nanoTime();
                Iterator it = ((ConcurrentLinkedQueue) zi0Var.d).iterator();
                long j = Long.MIN_VALUE;
                yd2 yd2Var = null;
                int i2 = 0;
                while (it.hasNext()) {
                    yd2 yd2Var2 = (yd2) it.next();
                    yd2Var2.getClass();
                    synchronized (yd2Var2) {
                        if (zi0Var.b(yd2Var2, nanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = nanoTime - yd2Var2.p;
                            if (j2 > j) {
                                yd2Var = yd2Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = zi0Var.a;
                if (j < j3 && i <= 5) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                yd2Var.getClass();
                synchronized (yd2Var) {
                    if (!yd2Var.o.isEmpty()) {
                        return 0L;
                    }
                    if (yd2Var.p + j != nanoTime) {
                        return 0L;
                    }
                    yd2Var.i = true;
                    ((ConcurrentLinkedQueue) zi0Var.d).remove(yd2Var);
                    Socket socket = yd2Var.c;
                    socket.getClass();
                    ka3.d(socket);
                    if (!((ConcurrentLinkedQueue) zi0Var.d).isEmpty()) {
                        return 0L;
                    }
                    ((l13) zi0Var.b).a();
                    return 0L;
                }
            default:
                ((jr0) this.f).invoke();
                return -1L;
        }
    }
}
