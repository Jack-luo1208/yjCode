package defpackage;

import android.os.FileObserver;
import expo.modules.filesystem.FileSystemWatcher;
import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gk0 extends FileObserver {
    public final /* synthetic */ FileSystemWatcher a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk0(File file, FileSystemWatcher fileSystemWatcher) {
        super(file, 4034);
        this.a = fileSystemWatcher;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        FileSystemWatcher.r(this.a, i, str);
    }
}
