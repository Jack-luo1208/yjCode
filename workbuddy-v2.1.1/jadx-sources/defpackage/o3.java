package defpackage;

import expo.modules.filesystem.FileSystemWatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o3 extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o3(int i, pw pwVar, Object obj) {
        super(2, pwVar);
        this.h = i;
        this.j = obj;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                return new o3(0, pwVar, (q3) obj2);
            default:
                return new o3(1, pwVar, (FileSystemWatcher) obj2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((o3) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.List] */
    @Override // defpackage.mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
