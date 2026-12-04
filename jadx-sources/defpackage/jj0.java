package defpackage;

import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.types.Either;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jj0 extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj0(Object obj, Object obj2, Object obj3, Object obj4, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
        this.l = obj4;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        switch (i) {
            case 0:
                return new jj0((wj0) obj5, (FileSystemFile) obj4, (Either) obj3, (WriteOptions) obj2, pwVar, 0);
            default:
                return new jj0((Function2) obj5, (n93) obj4, (n93) obj3, (wp2) obj2, pwVar, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((jj0) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.l;
        switch (i) {
            case 0:
                f73.f0(obj);
                wj0.d((wj0) obj4, (FileSystemFile) obj3, (Either) obj2, (WriteOptions) obj5);
                return Unit.INSTANCE;
            default:
                wp2 wp2Var = (wp2) obj5;
                f73.f0(obj);
                try {
                    ((Function2) obj4).invoke((n93) obj3, (n93) obj2);
                    wp2Var.b();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    wp2Var.b();
                    throw th;
                }
        }
    }
}
