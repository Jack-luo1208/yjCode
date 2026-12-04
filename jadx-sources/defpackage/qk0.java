package defpackage;

import java.io.File;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qk0 implements zp2 {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;
    public final es0 d;

    public qk0(File file, uk0 uk0Var, wk0 wk0Var) {
        this.b = file;
        this.c = uk0Var;
        this.d = wk0Var;
    }

    public qk0(zp2 zp2Var, Function1 function1, Function1 function12) {
        function1.getClass();
        this.b = zp2Var;
        this.c = function1;
        this.d = function12;
    }

    @Override // defpackage.zp2
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new ok0(this);
            default:
                return new sa0(this);
        }
    }
}
