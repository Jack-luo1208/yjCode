package defpackage;

import expo.modules.securestore.SecureStoreOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mj0 extends ez2 implements Function2 {
    public final /* synthetic */ int h = 1;
    public int i;
    public Object j;
    public final /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj0(lp2 lp2Var, String str, String str2, SecureStoreOptions secureStoreOptions, pw pwVar) {
        super(2, pwVar);
        this.j = lp2Var;
        this.k = str;
        this.l = str2;
        this.m = secureStoreOptions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj0(n93 n93Var, n93 n93Var2, Function2 function2, pw pwVar) {
        super(2, pwVar);
        this.j = n93Var;
        this.k = n93Var2;
        this.m = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj0(qf2 qf2Var, wj0 wj0Var, pw pwVar) {
        super(2, pwVar);
        this.k = qf2Var;
        this.m = wj0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0157 A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:13:0x0146, B:16:0x0151, B:18:0x0157, B:79:0x016f, B:80:0x0185), top: B:12:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016f A[Catch: all -> 0x014f, TryCatch #1 {all -> 0x014f, blocks: (B:13:0x0146, B:16:0x0151, B:18:0x0157, B:79:0x016f, B:80:0x0185), top: B:12:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x013f -> B:11:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(defpackage.wp2 r16, defpackage.ey r17, kotlin.jvm.functions.Function2 r18, defpackage.n93 r19, defpackage.n93 r20, defpackage.rw r21) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj0.h(wp2, ey, kotlin.jvm.functions.Function2, n93, n93, rw):java.lang.Object");
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Object obj2 = this.m;
        Object obj3 = this.k;
        switch (i) {
            case 0:
                mj0 mj0Var = new mj0((qf2) obj3, (wj0) obj2, pwVar);
                mj0Var.l = obj;
                return mj0Var;
            case 1:
                return new mj0((lp2) this.j, (String) obj3, (String) this.l, (SecureStoreOptions) obj2, pwVar);
            default:
                mj0 mj0Var2 = new mj0((n93) this.j, (n93) obj3, (Function2) obj2, pwVar);
                mj0Var2.l = obj;
                return mj0Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
        }
        return ((mj0) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        qf2 qf2Var;
        int i = this.h;
        Object obj2 = this.m;
        fy fyVar = fy.h;
        Object obj3 = this.k;
        switch (i) {
            case 0:
                za zaVar = (za) this.l;
                int i2 = this.i;
                if (i2 == 0) {
                    f73.f0(obj);
                    qf2 qf2Var2 = (qf2) obj3;
                    oc0 oc0Var = new oc0(2, (wj0) obj2);
                    this.l = null;
                    this.j = qf2Var2;
                    this.i = 1;
                    Object a = zaVar.a(oc0Var, new ya(), this);
                    if (a == fyVar) {
                        return fyVar;
                    }
                    obj = a;
                    qf2Var = qf2Var2;
                } else {
                    if (i2 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qf2Var = (qf2) this.j;
                    f73.f0(obj);
                }
                qf2Var.h = obj;
                return Unit.INSTANCE;
            case 1:
                int i3 = this.i;
                if (i3 == 0) {
                    f73.f0(obj);
                    this.i = 1;
                    if (((lp2) this.j).o((String) obj3, (String) this.l, (SecureStoreOptions) obj2, false, this) == fyVar) {
                        return fyVar;
                    }
                } else {
                    if (i3 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
            default:
                n93 n93Var = (n93) obj3;
                ey eyVar = (ey) this.l;
                int i4 = this.i;
                if (i4 != 0) {
                    if (i4 == 1) {
                        f73.f0(obj);
                        return Unit.INSTANCE;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                if (!((n93) this.j).isDirectory()) {
                    ya.i("Source must be directory");
                } else {
                    if (n93Var.isDirectory()) {
                        int i5 = xp2.a;
                        n93 n93Var2 = (n93) this.j;
                        this.l = null;
                        this.i = 1;
                        if (h(new wp2(4), eyVar, (Function2) obj2, n93Var2, n93Var, this) == fyVar) {
                            return fyVar;
                        }
                        return Unit.INSTANCE;
                    }
                    ya.i("Dest must be directory");
                }
                return null;
        }
    }
}
