package defpackage;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v11 implements Comparator {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ v11(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.h;
        Object obj3 = this.i;
        switch (i) {
            case 0:
                ed1 ed1Var = (ed1) obj;
                Function1 function1 = (Function1) obj3;
                ed1Var.getClass();
                String obj4 = function1.invoke(ed1Var).toString();
                ed1 ed1Var2 = (ed1) obj2;
                ed1Var2.getClass();
                return ij.c(obj4, function1.invoke(ed1Var2).toString());
            default:
                Spanned spanned = (Spanned) obj3;
                return ij.c(Integer.valueOf(spanned.getSpanStart((ClickableSpan) obj)), Integer.valueOf(spanned.getSpanStart((ClickableSpan) obj2)));
        }
    }
}
