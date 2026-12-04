package defpackage;

import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ag0 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ bg0 i;

    public /* synthetic */ ag0(bg0 bg0Var, int i) {
        this.h = i;
        this.i = bg0Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        bg0 bg0Var = this.i;
        switch (i) {
            case 0:
                j jVar = new j(11, new WeakReference(bg0Var));
                bg0.e.add(jVar);
                bg0Var.c = jVar;
                break;
            default:
                LinkedHashSet linkedHashSet = bg0.e;
                j jVar2 = bg0Var.c;
                f73.d(linkedHashSet);
                linkedHashSet.remove(jVar2);
                break;
        }
        return Unit.INSTANCE;
    }
}
