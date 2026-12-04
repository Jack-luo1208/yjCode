package defpackage;

import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.kotlin.exception.CodedException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oi0 extends ez2 implements Function2 {
    public int h;
    public final /* synthetic */ FileSystemDownloadTask i;
    public final /* synthetic */ c9 j;
    public final /* synthetic */ n93 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi0(FileSystemDownloadTask fileSystemDownloadTask, c9 c9Var, n93 n93Var, boolean z, long j, pw pwVar) {
        super(2, pwVar);
        this.i = fileSystemDownloadTask;
        this.j = c9Var;
        this.k = n93Var;
        this.l = z;
        this.m = j;
    }

    public static final void h(AtomicBoolean atomicBoolean, sn snVar, CodedException codedException) {
        if (atomicBoolean.compareAndSet(false, true)) {
            snVar.resumeWith(new cj2(codedException));
        }
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        return new oi0(this.i, this.j, this.k, this.l, this.m, pwVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((oi0) create((ey) obj, (pw) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        if (i != 0) {
            if (i == 1) {
                f73.f0(obj);
                return obj;
            }
            w82.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f73.f0(obj);
        this.h = 1;
        sn snVar = new sn(1, a21.G(this));
        snVar.u();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        vt1 vt1Var = FileSystemDownloadTask.q;
        vt1Var.getClass();
        vd2 vd2Var = new vd2(vt1Var, this.j, false);
        FileSystemDownloadTask fileSystemDownloadTask = this.i;
        fileSystemDownloadTask.j = vd2Var;
        vd2Var.e(new ni0(fileSystemDownloadTask, atomicBoolean, snVar, this.k, this.l, this.m));
        snVar.w(new j(12, fileSystemDownloadTask));
        Object s = snVar.s();
        fy fyVar = fy.h;
        return s == fyVar ? fyVar : s;
    }
}
