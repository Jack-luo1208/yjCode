package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class op2 extends ou implements ts1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(op2.class, "cleanedAndPointers$volatile");
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long e;

    public op2(long j, yp2 yp2Var, int i) {
        super(yp2Var);
        this.e = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.ou
    public final boolean e() {
        if (f.get(this) != i()) {
            return false;
        }
        Object c = c();
        return (c == aq1.i ? null : (ou) c) != null;
    }

    public final boolean h() {
        if (f.addAndGet(this, -65536) != i()) {
            return false;
        }
        Object c = c();
        return (c == aq1.i ? null : (ou) c) != null;
    }

    public abstract int i();

    public abstract void j(int i);

    public final boolean k() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = f;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == i()) {
                Object c = c();
                if ((c == aq1.i ? null : (ou) c) != null) {
                    return false;
                }
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, WorkletsWebSocket.MAX_HANDSHAKE_BYTES + i));
        return true;
    }
}
