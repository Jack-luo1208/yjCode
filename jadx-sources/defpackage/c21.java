package defpackage;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c21 extends rw {
    public int h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ pw j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c21(pw pwVar, vx vxVar, Function2 function2, pw pwVar2) {
        super(pwVar, vxVar);
        this.i = function2;
        this.j = pwVar2;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                w82.r("This coroutine had already completed");
                return null;
            }
            this.h = 2;
            f73.f0(obj);
            return obj;
        }
        this.h = 1;
        f73.f0(obj);
        Function2 function2 = this.i;
        function2.getClass();
        f73.k(function2);
        return function2.invoke(this.j, this);
    }
}
