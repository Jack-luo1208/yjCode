package defpackage;

import expo.modules.filesystem.FileSystemPath;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yj0 extends rw {
    public /* synthetic */ Object h;
    public final /* synthetic */ FileSystemPath i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj0(FileSystemPath fileSystemPath, rw rwVar) {
        super(rwVar);
        this.i = fileSystemPath;
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return this.i.M(null, null, this);
    }
}
