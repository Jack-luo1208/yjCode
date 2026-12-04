package defpackage;

import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lr {
    public final String a;
    public final HashMap b = new HashMap();

    public lr(String str) {
        this.a = str;
    }

    public final File a(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        encodedPath.getClass();
        int J0 = yx2.J0(encodedPath, '/', 1, 4);
        String decode = Uri.decode(encodedPath.substring(1, J0));
        String decode2 = Uri.decode(encodedPath.substring(J0 + 1));
        decode2.getClass();
        File file = (File) this.b.get(decode);
        if (file == null) {
            ya.i(jv1.e(uri, "Unable to find configured root for "));
            return null;
        }
        File file2 = new File(file, decode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            canonicalFile.getClass();
            xh0 J = zk2.J(canonicalFile);
            List list = J.b;
            xh0 J2 = zk2.J(file);
            List list2 = J2.b;
            boolean equals = J.a.equals(J2.a);
            boolean z = false;
            if (equals && list.size() >= list2.size()) {
                z = list.subList(0, list2.size()).equals(list2);
            }
            if (z) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            w82.o("Failed to resolve canonical path for ", file2);
            return null;
        }
    }
}
