package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class v0 implements Future {
    public static final boolean k = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger l = Logger.getLogger(v0.class.getName());
    public static final tx2 m;
    public static final Object n;
    public volatile Object h;
    public volatile r0 i;
    public volatile u0 j;

    static {
        tx2 t0Var;
        try {
            t0Var = new s0(AtomicReferenceFieldUpdater.newUpdater(u0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(u0.class, u0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(v0.class, u0.class, "j"), AtomicReferenceFieldUpdater.newUpdater(v0.class, r0.class, "i"), AtomicReferenceFieldUpdater.newUpdater(v0.class, Object.class, "h"));
            th = null;
        } catch (Throwable th) {
            th = th;
            t0Var = new t0();
        }
        m = t0Var;
        if (th != null) {
            l.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        n = new Object();
    }

    public static void b(v0 v0Var) {
        u0 u0Var;
        r0 r0Var;
        do {
            u0Var = v0Var.j;
        } while (!m.p(v0Var, u0Var, u0.c));
        while (u0Var != null) {
            Thread thread = u0Var.a;
            if (thread != null) {
                u0Var.a = null;
                LockSupport.unpark(thread);
            }
            u0Var = u0Var.b;
        }
        do {
            r0Var = v0Var.i;
        } while (!m.n(v0Var, r0Var));
        r0 r0Var2 = null;
        while (r0Var != null) {
            r0 r0Var3 = r0Var.a;
            r0Var.a = r0Var2;
            r0Var2 = r0Var;
            r0Var = r0Var3;
        }
        while (r0Var2 != null) {
            r0Var2 = r0Var2.a;
            try {
                throw null;
            } catch (RuntimeException e) {
                l.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", (Throwable) e);
            }
        }
    }

    public static Object c(Object obj) {
        if (obj instanceof p0) {
            Throwable th = ((p0) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof q0) {
            throw new ExecutionException((Throwable) null);
        }
        if (obj == n) {
            return null;
        }
        return obj;
    }

    public static Object d(v0 v0Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = v0Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public final void a(StringBuilder sb) {
        try {
            Object d = d(this);
            sb.append("SUCCESS, result=[");
            sb.append(d == this ? "this future" : String.valueOf(d));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.h;
        if (obj != null) {
            return false;
        }
        if (!m.o(this, obj, k ? new p0(new CancellationException("Future.cancel() was called."), z) : z ? p0.b : p0.c)) {
            return false;
        }
        b(this);
        return true;
    }

    public final void e(u0 u0Var) {
        u0Var.a = null;
        while (true) {
            u0 u0Var2 = this.j;
            if (u0Var2 == u0.c) {
                return;
            }
            u0 u0Var3 = null;
            while (u0Var2 != null) {
                u0 u0Var4 = u0Var2.b;
                if (u0Var2.a != null) {
                    u0Var3 = u0Var2;
                } else if (u0Var3 != null) {
                    u0Var3.b = u0Var4;
                    if (u0Var3.a == null) {
                        break;
                    }
                } else if (!m.p(this, u0Var2, u0Var4)) {
                    break;
                }
                u0Var2 = u0Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        u0 u0Var = u0.c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.h;
        if (obj2 != null) {
            return c(obj2);
        }
        u0 u0Var2 = this.j;
        if (u0Var2 != u0Var) {
            u0 u0Var3 = new u0();
            do {
                tx2 tx2Var = m;
                tx2Var.O(u0Var3, u0Var2);
                if (tx2Var.p(this, u0Var2, u0Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            e(u0Var3);
                            throw new InterruptedException();
                        }
                        obj = this.h;
                    } while (obj == null);
                    return c(obj);
                }
                u0Var2 = this.j;
            } while (u0Var2 != u0Var);
        }
        return c(this.h);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        u0 u0Var = u0.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.h;
        if (obj != null) {
            return c(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            u0 u0Var2 = this.j;
            if (u0Var2 != u0Var) {
                u0 u0Var3 = new u0();
                do {
                    tx2 tx2Var = m;
                    tx2Var.O(u0Var3, u0Var2);
                    if (tx2Var.p(this, u0Var2, u0Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                e(u0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.h;
                            if (obj2 != null) {
                                return c(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        e(u0Var3);
                    } else {
                        u0Var2 = this.j;
                    }
                } while (u0Var2 != u0Var);
            }
            return c(this.h);
        }
        while (nanos > 0) {
            Object obj3 = this.h;
            if (obj3 != null) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String v0Var = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z) {
                concat = concat + nanos2 + " nanoseconds ";
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(st2.k(str, " for ", v0Var));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.h instanceof p0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.h != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.h instanceof p0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
