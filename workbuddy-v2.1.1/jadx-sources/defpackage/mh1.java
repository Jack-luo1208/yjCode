package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mh1 extends ph1 implements xs1 {
    public volatile qs2 k;
    public final /* synthetic */ j l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh1(sh1 sh1Var, y0 y0Var, j jVar) {
        super(sh1Var, y0Var);
        this.l = jVar;
        if (sh1Var == null) {
            h(0);
            throw null;
        }
        this.k = null;
    }

    public static /* synthetic */ void c(int i) {
        String str = i != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i != 2 ? 2 : 3];
        if (i != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i == 2) {
            objArr[2] = "doPostCompute";
        }
        String format = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalArgumentException(format);
        }
    }

    public static /* synthetic */ void h(int i) {
        String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 2 ? 3 : 2];
        if (i == 1) {
            objArr[0] = "computable";
        } else if (i != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        }
        if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        } else {
            objArr[1] = "invoke";
        }
        if (i != 2) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i == 2) {
            throw new IllegalStateException(format);
        }
    }

    @Override // defpackage.ph1
    public final void d(Object obj) {
        qs2 qs2Var = new qs2();
        qs2Var.h = obj;
        qs2Var.i = Thread.currentThread();
        this.k = qs2Var;
        try {
            if (obj != null) {
                this.l.invoke(obj);
            } else {
                c(2);
                throw null;
            }
        } finally {
            this.k = null;
        }
    }

    @Override // defpackage.ph1
    public final xi g(boolean z) {
        return new xi(new a1(zk2.w(he0.d)), false, 3);
    }

    @Override // defpackage.ph1, defpackage.jr0
    public final Object invoke() {
        Object invoke;
        qs2 qs2Var = this.k;
        if (qs2Var == null || ((Thread) qs2Var.i) != Thread.currentThread()) {
            invoke = super.invoke();
        } else if (((Thread) qs2Var.i) == Thread.currentThread()) {
            invoke = qs2Var.h;
        } else {
            w82.r("No value in this thread (hasValue should be checked before)");
            invoke = null;
        }
        if (invoke != null) {
            return invoke;
        }
        h(2);
        throw null;
    }
}
