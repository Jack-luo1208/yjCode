package defpackage;

import android.os.StrictMode;
import com.facebook.soloader.SoLoader;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i70 extends mt2 {
    public jp0 a;
    public HashSet b;

    @Override // defpackage.mt2
    public final String b() {
        return "DirectSplitSoSource";
    }

    @Override // defpackage.mt2
    public final int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        String str2;
        HashSet hashSet = this.b;
        if (hashSet == null) {
            w82.r("prepare not called");
            return 0;
        }
        if (hashSet.contains(str)) {
            HashSet hashSet2 = this.b;
            if (hashSet2 != null && this.a != null) {
                if (hashSet2.contains(str)) {
                    str2 = SoLoader.d.getApplicationInfo().sourceDir + "!/lib/" + ((String) this.a.i) + "/" + str;
                } else {
                    str2 = null;
                }
                str2.getClass();
                System.load(str2);
                return 1;
            }
            w82.r("prepare not called");
        }
        return 0;
    }

    @Override // defpackage.mt2
    public final void d(int i) {
        InputStream open = SoLoader.d.getAssets().open("base.soloader-manifest");
        try {
            this.a = jp0.X0(open);
            if (open != null) {
                open.close();
            }
            this.b = new HashSet((List) this.a.j);
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
