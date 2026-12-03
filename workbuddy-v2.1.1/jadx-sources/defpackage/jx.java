package defpackage;

import android.os.Trace;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.WorkletRuntimeInstaller;
import expo.modules.kotlin.jni.worklets.WorkletNativeRuntime;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jx extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ long i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jx(Object obj, long j, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.j = obj;
        this.i = j;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        int i = this.h;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                return new jx((nx) obj2, this.i, pwVar, 0);
            default:
                return new jx((FileSystemFileHandle) obj2, this.i, pwVar, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((jx) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                f73.f0(obj);
                oi3 oi3Var = (oi3) ((nx) this.j).b().c.getValue();
                long j = this.i;
                synchronized (oi3Var) {
                    if (oi3Var.a != null) {
                        di1.b(ix.a, "⚠️ JSI interop was already installed");
                    } else {
                        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(oi3Var + ".install on runtime " + j)));
                        try {
                            new WorkletNativeRuntime(j);
                            JSIContext a = new WorkletRuntimeInstaller(oi3Var).a(j);
                            a.getClass();
                            oi3Var.a = a;
                            oi3Var.d().installModuleClasses();
                            ix.a.a(bi1.Info, "✅ JSI interop was installed", null);
                        } finally {
                            Trace.endSection();
                        }
                    }
                }
                return Unit.INSTANCE;
            default:
                f73.f0(obj);
                return ((FileSystemFileHandle) this.j).r(this.i);
        }
    }
}
