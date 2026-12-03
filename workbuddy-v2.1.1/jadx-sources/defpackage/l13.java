package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l13 {
    public boolean a;
    public i13 b;
    public final ArrayList c = new ArrayList();
    public boolean d;
    public final n13 e;
    public final String f;

    public l13(n13 n13Var, String str) {
        this.e = n13Var;
        this.f = str;
    }

    public final void a() {
        byte[] bArr = ka3.a;
        synchronized (this.e) {
            if (b()) {
                this.e.d(this);
            }
        }
    }

    public final boolean b() {
        i13 i13Var = this.b;
        if (i13Var != null && i13Var.d) {
            this.d = true;
        }
        ArrayList arrayList = this.c;
        boolean z = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((i13) arrayList.get(size)).d) {
                i13 i13Var2 = (i13) arrayList.get(size);
                n13 n13Var = n13.h;
                if (n13.i.isLoggable(Level.FINE)) {
                    a21.d(i13Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(i13 i13Var, long j) {
        i13Var.getClass();
        synchronized (this.e) {
            if (!this.a) {
                if (e(i13Var, j, false)) {
                    this.e.d(this);
                }
            } else if (i13Var.d) {
                n13 n13Var = n13.h;
                if (n13.i.isLoggable(Level.FINE)) {
                    a21.d(i13Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                n13 n13Var2 = n13.h;
                if (n13.i.isLoggable(Level.FINE)) {
                    a21.d(i13Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean e(i13 i13Var, long j, boolean z) {
        i13Var.getClass();
        l13 l13Var = i13Var.a;
        if (l13Var != this) {
            if (l13Var != null) {
                w82.r("task is in multiple queues");
                return false;
            }
            i13Var.a = this;
        }
        long nanoTime = System.nanoTime();
        long j2 = nanoTime + j;
        ArrayList arrayList = this.c;
        int indexOf = arrayList.indexOf(i13Var);
        if (indexOf != -1) {
            if (i13Var.b <= j2) {
                n13 n13Var = n13.h;
                if (n13.i.isLoggable(Level.FINE)) {
                    a21.d(i13Var, this, "already scheduled");
                    return false;
                }
            }
            arrayList.remove(indexOf);
        }
        i13Var.b = j2;
        n13 n13Var2 = n13.h;
        if (n13.i.isLoggable(Level.FINE)) {
            a21.d(i13Var, this, z ? "run again after ".concat(a21.w(j2 - nanoTime)) : "scheduled after ".concat(a21.w(j2 - nanoTime)));
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((i13) it.next()).b - nanoTime > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = arrayList.size();
        }
        arrayList.add(i, i13Var);
        return i == 0;
    }

    public final void f() {
        byte[] bArr = ka3.a;
        synchronized (this.e) {
            this.a = true;
            if (b()) {
                this.e.d(this);
            }
        }
    }

    public final String toString() {
        return this.f;
    }
}
