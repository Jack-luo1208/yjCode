package defpackage;

import android.view.View;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sl implements Function2 {
    public final /* synthetic */ int h;
    public final Object i;
    public final Object j;

    public /* synthetic */ sl(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.h;
        Object obj3 = this.j;
        Object obj4 = this.i;
        switch (i) {
            case 0:
                View view = (View) obj;
                view.getClass();
                ((zs0) obj4).f(view, obj3, obj2);
                return Unit.INSTANCE;
            case 1:
                return Boolean.valueOf(a21.h((k00) obj, (mm) obj4) && a21.h((k00) obj2, (mm) obj3));
            default:
                Object obj5 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj5.getClass();
                String str = (String) obj5;
                Iterator it = ((nt1) obj4).j.iterator();
                while (it.hasNext()) {
                    ((cf0) it.next()).a((bf0) obj3, str);
                }
                return Unit.INSTANCE;
        }
    }
}
