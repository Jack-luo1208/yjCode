package defpackage;

import android.app.Activity;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oa1 implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ qa1 i;

    public /* synthetic */ oa1(qa1 qa1Var, int i) {
        this.h = i;
        this.i = qa1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.h;
        qa1 qa1Var = this.i;
        switch (i) {
            case 0:
                Object obj3 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                String str = (String) obj3;
                zf0 zf0Var = (zf0) qa1Var.c.getValue();
                zf0Var.getClass();
                Activity d = zf0Var.a.d();
                LinkedHashSet linkedHashSet = zf0Var.b;
                if (linkedHashSet.isEmpty()) {
                    d.runOnUiThread(new g3(d, 2));
                }
                linkedHashSet.add(str);
                break;
            default:
                Object obj4 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                ((zf0) qa1Var.c.getValue()).a((String) obj4);
                break;
        }
        return Unit.INSTANCE;
    }
}
