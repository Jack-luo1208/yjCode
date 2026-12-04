package expo.modules.filesystem;

import android.net.Uri;
import defpackage.a21;
import defpackage.bl0;
import defpackage.hi0;
import defpackage.n93;
import defpackage.tl2;
import defpackage.xp;
import defpackage.yh0;
import java.io.File;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemDirectory;", "Lexpo/modules/filesystem/FileSystemPath;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FileSystemDirectory extends FileSystemPath {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemDirectory(Uri uri) {
        super(uri);
        uri.getClass();
    }

    @Override // expo.modules.filesystem.FileSystemPath
    public final void P() {
        if (J().exists() && !J().isDirectory()) {
            throw new hi0(20);
        }
    }

    public final long Q() {
        O(yh0.h);
        P();
        long j = 0;
        for (n93 n93Var : new bl0(J().j(), true, new xp(8))) {
            n93Var.getClass();
            j += n93Var.length();
        }
        return j;
    }

    public final void R(String str) {
        a21.f0(str);
        if (a21.I(this.j)) {
            return;
        }
        Uri uri = this.j;
        uri.getClass();
        if (a21.h(uri.getScheme(), "asset")) {
            return;
        }
        File canonicalFile = K().getCanonicalFile();
        File parentFile = new File(canonicalFile, str).getCanonicalFile().getParentFile();
        if (!a21.h(parentFile != null ? parentFile.getCanonicalPath() : null, canonicalFile.getCanonicalPath())) {
            throw new tl2("child path escapes parent directory", 2);
        }
    }
}
