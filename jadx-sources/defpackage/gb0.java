package defpackage;

import com.facebook.react.bridge.Dynamic;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class gb0 extends ss1 {
    @Override // defpackage.ss1
    public final Object d(Object obj, xa xaVar, boolean z) {
        return obj instanceof Dynamic ? f((Dynamic) obj, xaVar, z) : e(obj, xaVar, z);
    }

    public abstract Object e(Object obj, xa xaVar, boolean z);

    public abstract Object f(Dynamic dynamic, xa xaVar, boolean z);
}
