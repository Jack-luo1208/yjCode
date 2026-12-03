package defpackage;

import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class e03 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ s03 i;

    public /* synthetic */ e03(s03 s03Var, int i) {
        this.h = i;
        this.i = s03Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        s03 s03Var = this.i;
        switch (i) {
            case 0:
                TabsScreenFragment tabsScreenFragment = (TabsScreenFragment) obj;
                tabsScreenFragment.getClass();
                return Boolean.valueOf(tabsScreenFragment.e0 == s03Var);
            default:
                s03 s03Var2 = (s03) obj;
                s03Var2.getClass();
                return Boolean.valueOf(s03Var2 == s03Var);
        }
    }
}
