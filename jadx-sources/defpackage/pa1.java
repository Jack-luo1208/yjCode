package defpackage;

import android.app.Activity;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pa1 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ qa1 i;

    public /* synthetic */ pa1(qa1 qa1Var, int i) {
        this.h = i;
        this.i = qa1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        qa1 qa1Var = this.i;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                String str = (String) objArr[0];
                zf0 zf0Var = (zf0) qa1Var.c.getValue();
                zf0Var.getClass();
                str.getClass();
                Activity d = zf0Var.a.d();
                LinkedHashSet linkedHashSet = zf0Var.b;
                if (linkedHashSet.isEmpty()) {
                    d.runOnUiThread(new g3(d, 2));
                }
                linkedHashSet.add(str);
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                ((zf0) qa1Var.c.getValue()).a((String) objArr2[0]);
                return Unit.INSTANCE;
            default:
                ((Object[]) obj).getClass();
                return Boolean.valueOf(!((zf0) qa1Var.c.getValue()).b.isEmpty());
        }
    }
}
