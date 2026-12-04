package defpackage;

import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class az2 extends ez2 implements Function2 {
    public bz2 h;
    public String i;
    public PromiseImpl j;
    public ey k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ PromiseImpl n;
    public final /* synthetic */ bz2 o;
    public final /* synthetic */ String p;
    public final /* synthetic */ Object[] q;
    public final /* synthetic */ xa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az2(PromiseImpl promiseImpl, bz2 bz2Var, String str, Object[] objArr, xa xaVar, pw pwVar) {
        super(2, pwVar);
        this.n = promiseImpl;
        this.o = bz2Var;
        this.p = str;
        this.q = objArr;
        this.r = xaVar;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        az2 az2Var = new az2(this.n, this.o, this.p, this.q, this.r, pwVar);
        az2Var.m = obj;
        return az2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((az2) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:18:0x006a, B:20:0x006e, B:21:0x0079, B:22:0x0080, B:23:0x0076, B:27:0x0025), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:18:0x006a, B:20:0x006e, B:21:0x0079, B:22:0x0080, B:23:0x0076, B:27:0x0025), top: B:2:0x000a }] */
    @Override // defpackage.mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.m
            ey r0 = (defpackage.ey) r0
            int r1 = r8.l
            r2 = 0
            expo.modules.kotlin.jni.PromiseImpl r3 = r8.n
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 != r4) goto L1c
            ey r0 = r8.k
            expo.modules.kotlin.jni.PromiseImpl r1 = r8.j
            java.lang.String r2 = r8.i
            bz2 r8 = r8.h
            defpackage.f73.f0(r9)     // Catch: java.lang.Throwable -> L1a
            goto L4d
        L1a:
            r9 = move-exception
            goto L6a
        L1c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r8)
            return r2
        L22:
            defpackage.f73.f0(r9)
            bz2 r9 = r8.o     // Catch: java.lang.Throwable -> L74
            java.lang.String r1 = r8.p     // Catch: java.lang.Throwable -> L74
            java.lang.Object[] r5 = r8.q     // Catch: java.lang.Throwable -> L74
            xa r6 = r8.r     // Catch: java.lang.Throwable -> L74
            xr0 r7 = r9.h     // Catch: java.lang.Throwable -> L65
            java.lang.Object[] r5 = defpackage.b7.b(r9, r5, r6)     // Catch: java.lang.Throwable -> L65
            r8.m = r2     // Catch: java.lang.Throwable -> L65
            r8.h = r9     // Catch: java.lang.Throwable -> L65
            r8.i = r1     // Catch: java.lang.Throwable -> L65
            r8.j = r3     // Catch: java.lang.Throwable -> L65
            r8.k = r0     // Catch: java.lang.Throwable -> L65
            r8.l = r4     // Catch: java.lang.Throwable -> L65
            java.lang.Object r8 = r7.f(r0, r5, r8)     // Catch: java.lang.Throwable -> L65
            fy r2 = defpackage.fy.h
            if (r8 != r2) goto L48
            return r2
        L48:
            r2 = r9
            r9 = r8
            r8 = r2
            r2 = r1
            r1 = r3
        L4d:
            vx r0 = r0.getI()     // Catch: java.lang.Throwable -> L1a
            is1 r5 = defpackage.is1.q     // Catch: java.lang.Throwable -> L1a
            tx r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L1a
            u41 r0 = (defpackage.u41) r0     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L5f
            boolean r4 = r0.b()     // Catch: java.lang.Throwable -> L1a
        L5f:
            if (r4 == 0) goto L99
            r1.resolve(r9)     // Catch: java.lang.Throwable -> L1a
            goto L99
        L65:
            r8 = move-exception
            r2 = r9
            r9 = r8
            r8 = r2
            r2 = r1
        L6a:
            boolean r0 = r9 instanceof expo.modules.kotlin.exception.CodedException     // Catch: java.lang.Throwable -> L74
            if (r0 != 0) goto L76
            expo.modules.kotlin.exception.UnexpectedException r0 = new expo.modules.kotlin.exception.UnexpectedException     // Catch: java.lang.Throwable -> L74
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L74
            goto L79
        L74:
            r8 = move-exception
            goto L81
        L76:
            r0 = r9
            expo.modules.kotlin.exception.CodedException r0 = (expo.modules.kotlin.exception.CodedException) r0     // Catch: java.lang.Throwable -> L74
        L79:
            tb r9 = new tb     // Catch: java.lang.Throwable -> L74
            java.lang.String r8 = r8.a     // Catch: java.lang.Throwable -> L74
            r9.<init>(r8, r2, r0)     // Catch: java.lang.Throwable -> L74
            throw r9     // Catch: java.lang.Throwable -> L74
        L81:
            java.util.concurrent.atomic.AtomicBoolean r9 = r3.a
            boolean r9 = r9.get()
            if (r9 != 0) goto L9c
            boolean r9 = r8 instanceof expo.modules.kotlin.exception.CodedException
            if (r9 == 0) goto L90
            expo.modules.kotlin.exception.CodedException r8 = (expo.modules.kotlin.exception.CodedException) r8
            goto L96
        L90:
            expo.modules.kotlin.exception.UnexpectedException r9 = new expo.modules.kotlin.exception.UnexpectedException
            r9.<init>(r8)
            r8 = r9
        L96:
            r3.f(r8)
        L99:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L9c:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
