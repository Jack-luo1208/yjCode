package defpackage;

import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.types.Either;
import java.net.URI;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pj0 extends ez2 implements xr0 {
    public final /* synthetic */ int h;
    public int i;
    public /* synthetic */ Object[] j;
    public final /* synthetic */ wj0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj0(pw pwVar, wj0 wj0Var, int i) {
        super(3, pwVar);
        this.h = i;
        this.k = wj0Var;
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i = this.h;
        wj0 wj0Var = this.k;
        Object[] objArr = (Object[]) obj2;
        pw pwVar = (pw) obj3;
        switch (i) {
            case 0:
                pj0 pj0Var = new pj0(pwVar, wj0Var, 0);
                pj0Var.j = objArr;
                return pj0Var.invokeSuspend(Unit.INSTANCE);
            default:
                pj0 pj0Var2 = new pj0(pwVar, wj0Var, 1);
                pj0Var2.j = objArr;
                return pj0Var2.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        fy fyVar = fy.h;
        switch (i) {
            case 0:
                Object[] objArr = this.j;
                int i2 = this.i;
                if (i2 != 0) {
                    if (i2 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                String str = (String) objArr[3];
                URI uri = (URI) obj2;
                wj0 wj0Var = this.k;
                tw2 tw2Var = wj0Var.c;
                lj0 lj0Var = new lj0(wj0Var);
                this.j = null;
                this.i = 1;
                Object a = mi0.a(uri, (FileSystemPath) obj3, (DownloadOptions) obj4, str, tw2Var, lj0Var, this);
                return a == fyVar ? fyVar : a;
            default:
                Object[] objArr2 = this.j;
                int i3 = this.i;
                if (i3 == 0) {
                    f73.f0(obj);
                    Object obj5 = objArr2[0];
                    Object obj6 = objArr2[1];
                    WriteOptions writeOptions = (WriteOptions) objArr2[2];
                    FileSystemFile fileSystemFile = (FileSystemFile) obj5;
                    l20 l20Var = k80.a;
                    a20 a20Var = a20.h;
                    jj0 jj0Var = new jj0(this.k, fileSystemFile, (Either) obj6, writeOptions, null, 0);
                    this.j = null;
                    this.i = 1;
                    if (wa2.i0(a20Var, jj0Var, this) == fyVar) {
                        return fyVar;
                    }
                } else {
                    if (i3 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
