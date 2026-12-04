package defpackage;

import android.view.ViewGroup;
import expo.modules.kotlin.views.GroupViewManagerWrapper;
import expo.modules.kotlin.views.SimpleViewManagerWrapper;
import java.util.function.Function;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class co1 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        qd3 qd3Var = (qd3) obj;
        int ordinal = (ViewGroup.class.isAssignableFrom(qd3Var.b.b) ? od3.i : od3.h).ordinal();
        if (ordinal == 0) {
            return new SimpleViewManagerWrapper(qd3Var);
        }
        if (ordinal == 1) {
            return new GroupViewManagerWrapper(qd3Var);
        }
        ka1.a();
        return null;
    }
}
