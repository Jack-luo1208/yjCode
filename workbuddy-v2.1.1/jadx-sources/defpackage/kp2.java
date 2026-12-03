package defpackage;

import android.content.SharedPreferences;
import expo.modules.securestore.SecureStoreOptions;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kp2 extends rw {
    public String h;
    public String i;
    public SecureStoreOptions j;
    public String k;
    public SharedPreferences l;
    public boolean m;
    public /* synthetic */ Object n;
    public final /* synthetic */ lp2 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp2(lp2 lp2Var, rw rwVar) {
        super(rwVar);
        this.o = lp2Var;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.o(null, null, null, false, this);
    }
}
