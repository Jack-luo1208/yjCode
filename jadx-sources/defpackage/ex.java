package defpackage;

import android.net.Uri;
import android.os.Build;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ex extends fr0 {
    public final /* synthetic */ int r;
    public final n93 s;

    public /* synthetic */ ex(n93 n93Var, int i) {
        this.r = i;
        this.s = n93Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    @Override // defpackage.fr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.aq1 D(defpackage.n93 r7, defpackage.a60 r8) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex.D(n93, a60):aq1");
    }

    @Override // defpackage.fr0
    public Uri M(aq1 aq1Var) {
        Object cj2Var;
        Path path;
        Path path2;
        StandardCopyOption standardCopyOption;
        switch (this.r) {
            case 2:
                o31 o31Var = (o31) this.s;
                aq1Var.getClass();
                if (!(aq1Var instanceof y50)) {
                    return null;
                }
                o31 o31Var2 = ((y50) aq1Var).u;
                if (o31Var.renameTo(o31Var2)) {
                    return o31Var2.h;
                }
                if (Build.VERSION.SDK_INT < 26) {
                    return null;
                }
                try {
                    path = o31Var.toPath();
                    path.getClass();
                    path2 = ((y50) aq1Var).u.toPath();
                    path2.getClass();
                    standardCopyOption = StandardCopyOption.REPLACE_EXISTING;
                    Files.move(path, path2, standardCopyOption);
                    cj2Var = ((y50) aq1Var).u.h;
                } catch (Throwable th) {
                    cj2Var = new cj2(th);
                }
                return (Uri) (cj2Var instanceof cj2 ? null : cj2Var);
            default:
                return super.M(aq1Var);
        }
    }

    @Override // defpackage.fr0
    public final n93 n() {
        int i = this.r;
        n93 n93Var = this.s;
        switch (i) {
            case 0:
                return (wc) n93Var;
            case 1:
                return (fw) n93Var;
            default:
                return (o31) n93Var;
        }
    }

    @Override // defpackage.fr0
    public Object z(a60 a60Var, xj0 xj0Var) {
        switch (this.r) {
            case 0:
                throw new tl2("Assets cannot be moved (provider-dependent)", 6);
            case 1:
                throw new tl2("Content provider file cannot be moved (provider-dependent)", 6);
            default:
                return super.z(a60Var, xj0Var);
        }
    }
}
