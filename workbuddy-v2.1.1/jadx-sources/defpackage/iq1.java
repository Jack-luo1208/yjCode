package defpackage;

import java.io.Closeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iq1 extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Closeable i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iq1(Closeable closeable, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.i = closeable;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Closeable closeable = this.i;
        switch (i) {
            case 0:
                return new iq1((xi2) closeable, pwVar, 0);
            default:
                return new iq1((uk) closeable, pwVar, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((iq1) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        Closeable closeable = this.i;
        switch (i) {
            case 0:
                f73.f0(obj);
                ((xi2) closeable).close();
                return Unit.INSTANCE;
            default:
                f73.f0(obj);
                uk ukVar = (uk) closeable;
                if (ukVar.q()) {
                    return null;
                }
                ik c = ukVar.c();
                return c.y(c.i);
        }
    }
}
