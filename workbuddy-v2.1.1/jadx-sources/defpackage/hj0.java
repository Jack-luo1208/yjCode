package defpackage;

import expo.modules.filesystem.FileSystemFile;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hj0 extends ez2 implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ FileSystemFile i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hj0(FileSystemFile fileSystemFile, pw pwVar, int i) {
        super(2, pwVar);
        this.h = i;
        this.i = fileSystemFile;
    }

    @Override // defpackage.mf
    public final pw create(Object obj, pw pwVar) {
        switch (this.h) {
            case 0:
                return new hj0(this.i, pwVar, 0);
            case 1:
                return new hj0(this.i, pwVar, 1);
            default:
                return new hj0(this.i, pwVar, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ey eyVar = (ey) obj;
        pw pwVar = (pw) obj2;
        switch (this.h) {
        }
        return ((hj0) create(eyVar, pwVar)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        FileSystemFile fileSystemFile = this.i;
        switch (i) {
            case 0:
                f73.f0(obj);
                return fileSystemFile.S();
            case 1:
                f73.f0(obj);
                return fileSystemFile.Y();
            default:
                f73.f0(obj);
                return fileSystemFile.R();
        }
    }
}
