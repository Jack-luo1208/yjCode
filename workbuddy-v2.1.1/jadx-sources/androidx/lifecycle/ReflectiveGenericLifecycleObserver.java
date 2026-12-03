package androidx.lifecycle;

import defpackage.hf1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.nf1;
import defpackage.xq;
import defpackage.zq;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements lf1 {
    public final mf1 h;
    public final xq i;

    public ReflectiveGenericLifecycleObserver(mf1 mf1Var) {
        this.h = mf1Var;
        zq zqVar = zq.c;
        Class<?> cls = mf1Var.getClass();
        xq xqVar = (xq) zqVar.a.get(cls);
        this.i = xqVar == null ? zqVar.a(cls, null) : xqVar;
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        HashMap hashMap = this.i.a;
        List list = (List) hashMap.get(hf1Var);
        mf1 mf1Var = this.h;
        xq.a(list, nf1Var, hf1Var, mf1Var);
        xq.a((List) hashMap.get(hf1.ON_ANY), nf1Var, hf1Var, mf1Var);
    }
}
