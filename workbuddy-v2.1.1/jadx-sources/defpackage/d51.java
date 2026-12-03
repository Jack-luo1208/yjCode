package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d51 implements nz0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(d51.class, "_isCompleting$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(d51.class, Object.class, "_rootCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final os1 h;

    static {
        Unsafe unsafe = rl2.a;
        m = unsafe.objectFieldOffset(d51.class.getDeclaredField("_rootCause$volatile"));
        k = AtomicReferenceFieldUpdater.newUpdater(d51.class, Object.class, "_exceptionsHolder$volatile");
        l = unsafe.objectFieldOffset(d51.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public d51(os1 os1Var, Throwable th) {
        this.h = os1Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable e = e();
        if (e == null) {
            i(th);
            return;
        }
        if (th == e) {
            return;
        }
        Object c = c();
        if (c == null) {
            h(th);
            return;
        }
        if (!(c instanceof Throwable)) {
            if (c instanceof ArrayList) {
                ((ArrayList) c).add(th);
                return;
            } else {
                ya.w("State is ", c);
                return;
            }
        }
        if (th == c) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(c);
        arrayList.add(th);
        h(arrayList);
    }

    @Override // defpackage.nz0
    public final boolean b() {
        return e() == null;
    }

    public final Object c() {
        k.getClass();
        return rl2.a.getObjectVolatile(this, l);
    }

    @Override // defpackage.nz0
    public final os1 d() {
        return this.h;
    }

    public final Throwable e() {
        j.getClass();
        return (Throwable) rl2.a.getObjectVolatile(this, m);
    }

    public final boolean f() {
        return e() != null;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        Object c = c();
        if (c == null) {
            arrayList = new ArrayList(4);
        } else if (c instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(c);
            arrayList = arrayList2;
        } else {
            if (!(c instanceof ArrayList)) {
                ya.w("State is ", c);
                return null;
            }
            arrayList = (ArrayList) c;
        }
        Throwable e = e();
        if (e != null) {
            arrayList.add(0, e);
        }
        if (th != null && !th.equals(e)) {
            arrayList.add(th);
        }
        h(bq1.j);
        return arrayList;
    }

    public final void h(Object obj) {
        k.getClass();
        rl2.a.putObjectVolatile(this, l, obj);
    }

    public final void i(Throwable th) {
        j.getClass();
        rl2.a.putObjectVolatile(this, m, th);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(f());
        sb.append(", completing=");
        sb.append(i.get(this) == 1);
        sb.append(", rootCause=");
        sb.append(e());
        sb.append(", exceptions=");
        sb.append(c());
        sb.append(", list=");
        sb.append(this.h);
        sb.append(']');
        return sb.toString();
    }
}
