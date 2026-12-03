package defpackage;

import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.RelocationOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kj0 extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public int i;
    public final /* synthetic */ FileSystemDirectory j;
    public final /* synthetic */ FileSystemPath k;
    public final /* synthetic */ RelocationOptions l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj0(FileSystemDirectory fileSystemDirectory, FileSystemPath fileSystemPath, RelocationOptions relocationOptions, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.j = fileSystemDirectory;
        this.k = fileSystemPath;
        this.l = relocationOptions;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        switch (this.h) {
            case 0:
                return new kj0(this.j, this.k, this.l, pwVar, 0);
            default:
                return new kj0(this.j, this.k, this.l, pwVar, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((kj0) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        RelocationOptions relocationOptions = this.l;
        FileSystemPath fileSystemPath = this.k;
        FileSystemDirectory fileSystemDirectory = this.j;
        fy fyVar = fy.h;
        switch (i) {
            case 0:
                int i2 = this.i;
                if (i2 == 0) {
                    f73.f0(obj);
                    if (relocationOptions == null) {
                        relocationOptions = new RelocationOptions(false, 1, null);
                    }
                    this.i = 1;
                    if (fileSystemDirectory.y(fileSystemPath, relocationOptions, this) == fyVar) {
                    }
                } else if (i2 != 1) {
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    f73.f0(obj);
                }
                break;
            default:
                int i3 = this.i;
                if (i3 == 0) {
                    f73.f0(obj);
                    if (relocationOptions == null) {
                        relocationOptions = new RelocationOptions(false, 1, null);
                    }
                    this.i = 1;
                    if (fileSystemDirectory.M(fileSystemPath, relocationOptions, this) == fyVar) {
                    }
                } else if (i3 != 1) {
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    f73.f0(obj);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
