package defpackage;

import androidx.activity.b;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cu1 extends md1 implements Function1 {
    public final /* synthetic */ int i;
    public final /* synthetic */ b j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cu1(b bVar, int i) {
        super(1);
        this.i = i;
        this.j = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.i;
        Object obj2 = null;
        b bVar = this.j;
        switch (i) {
            case 0:
                oe oeVar = (oe) obj;
                oeVar.getClass();
                wb wbVar = bVar.b;
                ListIterator listIterator = wbVar.listIterator(wbVar.c());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (((bu1) previous).h) {
                            obj2 = previous;
                        }
                    }
                }
                bu1 bu1Var = (bu1) obj2;
                bVar.c = bu1Var;
                if (bu1Var != null) {
                    bu1Var.f(oeVar);
                }
                break;
            default:
                oe oeVar2 = (oe) obj;
                oeVar2.getClass();
                bu1 bu1Var2 = bVar.c;
                if (bu1Var2 == null) {
                    wb wbVar2 = bVar.b;
                    ListIterator listIterator2 = wbVar2.listIterator(wbVar2.c());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            Object previous2 = listIterator2.previous();
                            if (((bu1) previous2).h) {
                                obj2 = previous2;
                            }
                        }
                    }
                    bu1Var2 = (bu1) obj2;
                }
                if (bu1Var2 != null) {
                    bu1Var2.e(oeVar2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
