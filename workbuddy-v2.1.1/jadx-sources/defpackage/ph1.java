package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ph1 implements jr0 {
    public final sh1 h;
    public final jr0 i;
    public volatile Object j;

    public ph1(sh1 sh1Var, jr0 jr0Var) {
        if (sh1Var == null) {
            c(0);
            throw null;
        }
        this.j = rh1.h;
        this.h = sh1Var;
        this.i = jr0Var;
    }

    public static /* synthetic */ void c(int i) {
        String str = (i == 2 || i == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 2 || i == 3) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i == 2 || i == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 2) {
            objArr[1] = "recursionDetected";
        } else if (i != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i != 2 && i != 3) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 2 && i != 3) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public void d(Object obj) {
    }

    public xi g(boolean z) {
        xi d = this.h.d("in a lazy value", null);
        if (d != null) {
            return d;
        }
        c(2);
        throw null;
    }

    @Override // defpackage.jr0
    public Object invoke() {
        Object invoke;
        rh1 rh1Var = rh1.j;
        rh1 rh1Var2 = rh1.i;
        Object obj = this.j;
        if (!(obj instanceof rh1)) {
            fr0.N(obj);
            return obj;
        }
        this.h.a.lock();
        try {
            Object obj2 = this.j;
            if (!(obj2 instanceof rh1)) {
                fr0.N(obj2);
                return obj2;
            }
            try {
                if (obj2 == rh1Var2) {
                    this.j = rh1Var;
                    xi g = g(true);
                    if (!g.i) {
                        invoke = g.j;
                        return invoke;
                    }
                }
                if (obj2 == rh1Var) {
                    xi g2 = g(false);
                    if (!g2.i) {
                        invoke = g2.j;
                        return invoke;
                    }
                }
                invoke = this.i.invoke();
                d(invoke);
                this.j = invoke;
                return invoke;
            } catch (Throwable th) {
                if (tx2.L(th)) {
                    this.j = rh1.h;
                    throw th;
                }
                if (this.j == rh1Var2) {
                    this.j = new vi3(th);
                }
                this.h.b.getClass();
                throw th;
            }
            this.j = rh1Var2;
        } finally {
            this.h.a.unlock();
        }
    }
}
