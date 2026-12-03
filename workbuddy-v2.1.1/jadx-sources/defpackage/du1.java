package defpackage;

import androidx.activity.b;
import java.util.ListIterator;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class du1 extends md1 implements jr0 {
    public final /* synthetic */ int i;
    public final /* synthetic */ b j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ du1(b bVar, int i) {
        super(0);
        this.i = i;
        this.j = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    @Override // defpackage.jr0
    public final Object invoke() {
        bu1 bu1Var;
        int i = this.i;
        b bVar = this.j;
        switch (i) {
            case 0:
                bVar.c();
                break;
            case 1:
                bu1 bu1Var2 = bVar.c;
                if (bu1Var2 == null) {
                    wb wbVar = bVar.b;
                    ListIterator listIterator = wbVar.listIterator(wbVar.c());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            bu1Var = listIterator.previous();
                            if (((bu1) bu1Var).h) {
                            }
                        } else {
                            bu1Var = 0;
                        }
                    }
                    bu1Var2 = bu1Var;
                }
                bVar.c = null;
                if (bu1Var2 != null) {
                    bu1Var2.a();
                }
                break;
            default:
                bVar.c();
                break;
        }
        return Unit.INSTANCE;
    }
}
