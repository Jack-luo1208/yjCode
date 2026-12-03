package defpackage;

import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.RelocationOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xj0 extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ FileSystemPath j;
    public final /* synthetic */ FileSystemPath k;
    public final /* synthetic */ RelocationOptions l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xj0(FileSystemPath fileSystemPath, FileSystemPath fileSystemPath2, RelocationOptions relocationOptions, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.j = fileSystemPath;
        this.k = fileSystemPath2;
        this.l = relocationOptions;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        switch (this.h) {
            case 0:
                return new xj0(this.j, this.k, this.l, pwVar, 0);
            default:
                return new xj0(this.j, this.k, this.l, pwVar, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((xj0) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        RelocationOptions relocationOptions = this.l;
        FileSystemPath fileSystemPath = this.k;
        FileSystemPath fileSystemPath2 = this.j;
        fy fyVar = fy.h;
        switch (i) {
            case 0:
                int i2 = this.i;
                if (i2 == 0) {
                    f73.f0(obj);
                    n93 J = fileSystemPath2.J();
                    boolean overwrite = relocationOptions.getOverwrite();
                    fileSystemPath.getClass();
                    a60 a60Var = new a60(fileSystemPath.J(), overwrite, fileSystemPath instanceof FileSystemDirectory);
                    this.i = 1;
                    fr0 c = J.c();
                    n93 n = c.n();
                    n.getClass();
                    Object e0 = a60Var.a.c().D(n, a60Var).e0(c.n(), this);
                    if (e0 != fyVar) {
                        e0 = Unit.INSTANCE;
                    }
                    if (e0 != fyVar) {
                        e0 = Unit.INSTANCE;
                    }
                    if (e0 == fyVar) {
                        return fyVar;
                    }
                } else {
                    if (i2 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
            default:
                int i3 = this.i;
                if (i3 != 0) {
                    if (i3 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                n93 J2 = fileSystemPath2.J();
                boolean overwrite2 = relocationOptions.getOverwrite();
                fileSystemPath.getClass();
                a60 a60Var2 = new a60(fileSystemPath.J(), overwrite2, fileSystemPath instanceof FileSystemDirectory);
                this.i = 1;
                Object f = J2.f(a60Var2, this);
                return f == fyVar ? fyVar : f;
        }
    }
}
