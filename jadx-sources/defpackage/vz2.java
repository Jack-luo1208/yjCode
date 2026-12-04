package defpackage;

import android.os.StrictMode;
import android.util.Log;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vz2 extends mt2 {
    @Override // defpackage.mt2
    public final String b() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // defpackage.mt2
    public final int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        try {
            System.loadLibrary(str.substring(3, str.length() - 3));
            return 1;
        } catch (Exception e) {
            Log.e("SoLoader", "Error loading library: " + str, e);
            return 0;
        }
    }

    @Override // defpackage.mt2
    public final String toString() {
        return "SystemLoadWrapperSoSource[" + uz2.getClassLoaderLdLoadLibrary() + "]";
    }
}
