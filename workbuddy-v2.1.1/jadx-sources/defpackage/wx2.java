package defpackage;

import io.github.expo.kolibri.binary.StringScratch;
import io.github.expo.modules.v2.args.BufferTrampolineArguments;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.args.Trampoline$_overflowArguments$1$1;
import io.github.expo.modules.v2.args.Trampoline$_overflowResult$1$1;
import java.util.function.Supplier;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class wx2 implements Supplier {
    public final /* synthetic */ int a;

    public /* synthetic */ wx2(int i) {
        this.a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        Trampoline$_overflowArguments$1$1 _overflowArguments$lambda$0;
        Trampoline$_overflowResult$1$1 _overflowResult$lambda$1;
        BufferTrampolineArguments _argumentsView$lambda$2;
        switch (this.a) {
            case 0:
                return new StringScratch();
            case 1:
                _overflowArguments$lambda$0 = Trampoline._overflowArguments$lambda$0();
                return _overflowArguments$lambda$0;
            case 2:
                _overflowResult$lambda$1 = Trampoline._overflowResult$lambda$1();
                return _overflowResult$lambda$1;
            default:
                _argumentsView$lambda$2 = Trampoline._argumentsView$lambda$2();
                return _argumentsView$lambda$2;
        }
    }
}
