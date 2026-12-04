package defpackage;

import io.github.expo.kolibri.binary.StringScratch;
import io.github.expo.modules.v2.args.BufferTrampolineArguments;
import io.github.expo.modules.v2.args.Trampoline;
import io.github.expo.modules.v2.args.Trampoline$_overflowArguments$1$1;
import io.github.expo.modules.v2.args.Trampoline$_overflowResult$1$1;
import java.util.function.Supplier;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class sg extends ThreadLocal {
    public final /* synthetic */ int a;
    public final /* synthetic */ Supplier b;

    public /* synthetic */ sg(Supplier supplier, int i) {
        this.a = i;
        this.b = supplier;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        Trampoline$_overflowArguments$1$1 _overflowArguments$lambda$0;
        Trampoline$_overflowResult$1$1 _overflowResult$lambda$1;
        BufferTrampolineArguments _argumentsView$lambda$2;
        int i = this.a;
        Supplier supplier = this.b;
        switch (i) {
            case 0:
                return supplier.get();
            case 1:
                ((wx2) supplier).getClass();
                return new StringScratch();
            case 2:
                ((wx2) supplier).getClass();
                _overflowArguments$lambda$0 = Trampoline._overflowArguments$lambda$0();
                return _overflowArguments$lambda$0;
            case 3:
                ((wx2) supplier).getClass();
                _overflowResult$lambda$1 = Trampoline._overflowResult$lambda$1();
                return _overflowResult$lambda$1;
            default:
                ((wx2) supplier).getClass();
                _argumentsView$lambda$2 = Trampoline._argumentsView$lambda$2();
                return _argumentsView$lambda$2;
        }
    }
}
