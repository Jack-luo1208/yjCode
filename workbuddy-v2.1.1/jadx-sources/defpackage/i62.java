package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i62 extends ez2 implements Function2 {
    public fp1 h;
    public ez2 i;
    public int j;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ o62 m;
    public final /* synthetic */ Function2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i62(o62 o62Var, Function2 function2, pw pwVar) {
        super(2, pwVar);
        this.m = o62Var;
        this.n = function2;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        i62 i62Var = new i62(this.m, this.n, pwVar);
        i62Var.l = obj;
        return i62Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i62) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        fp1 fp1Var;
        Function2 function2;
        int i;
        Throwable th;
        fp1 fp1Var2;
        ey eyVar = (ey) this.l;
        int i2 = this.k;
        fy fyVar = fy.h;
        try {
            if (i2 == 0) {
                f73.f0(obj);
                fp1Var = this.m.n;
                this.l = eyVar;
                this.h = fp1Var;
                Function2 function22 = this.n;
                this.i = (ez2) function22;
                this.j = 0;
                this.k = 1;
                if (fp1Var.d(this) != fyVar) {
                    function2 = function22;
                    i = 0;
                }
                return fyVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fp1Var2 = this.h;
                try {
                    f73.f0(obj);
                    fp1Var2.f(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    fp1Var2.f(null);
                    throw th;
                }
            }
            i = this.j;
            function2 = (Function2) this.i;
            fp1 fp1Var3 = this.h;
            f73.f0(obj);
            fp1Var = fp1Var3;
            this.l = null;
            this.h = fp1Var;
            this.i = null;
            this.j = i;
            this.k = 2;
            if (function2.invoke(eyVar, this) != fyVar) {
                fp1Var2 = fp1Var;
                fp1Var2.f(null);
                return Unit.INSTANCE;
            }
            return fyVar;
        } catch (Throwable th3) {
            fp1 fp1Var4 = fp1Var;
            th = th3;
            fp1Var2 = fp1Var4;
            fp1Var2.f(null);
            throw th;
        }
    }
}
