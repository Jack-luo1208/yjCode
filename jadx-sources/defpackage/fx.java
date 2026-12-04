package defpackage;

import android.net.Uri;
import android.provider.DocumentsContract;
import com.facebook.react.bridge.ReactApplicationContext;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fx extends fr0 {
    public final tk2 r;
    public final ReactApplicationContext s;

    public fx(tk2 tk2Var, ReactApplicationContext reactApplicationContext) {
        this.r = tk2Var;
        this.s = reactApplicationContext;
    }

    @Override // defpackage.fr0
    public final aq1 D(n93 n93Var, a60 a60Var) {
        Uri y0;
        n93Var.getClass();
        boolean z = a60Var.b;
        String fileName = n93Var.getFileName();
        tk2 tk2Var = null;
        if (fileName == null) {
            throw new bs(st2.i("Source ", n93Var.m(), " has no file name"), (Throwable) null);
        }
        boolean z2 = a60Var.c;
        tk2 tk2Var2 = this.r;
        if (!z2) {
            if (tk2Var2.exists()) {
                if (!z) {
                    throw new bs(5);
                }
                tk2Var2.i();
            }
            return new z50(a60Var, tk2Var2, false);
        }
        if (tk2Var2.exists()) {
            tk2 n = tk2Var2.n(fileName);
            if (n != null) {
                if (!z) {
                    throw new bs(5);
                }
                n.i();
            }
            return new z50(a60Var, tk2Var2, true);
        }
        if (!n93Var.isDirectory()) {
            throw new bs(6);
        }
        o0 o0Var = (o0) tk2Var2.o().h;
        if (o0Var != null && (y0 = o0Var.y0()) != null) {
            tk2Var = new tk2(tk2Var2.h, y0);
        }
        if (tk2Var == null || !tk2Var.exists()) {
            throw new bs(6);
        }
        return new z50(a60Var, tk2Var2, false);
    }

    @Override // defpackage.fr0
    public final Uri M(aq1 aq1Var) {
        Uri y0;
        o0 o0Var;
        Uri y02;
        Object cj2Var;
        aq1Var.getClass();
        if (!(aq1Var instanceof z50)) {
            return null;
        }
        tk2 tk2Var = ((z50) aq1Var).u;
        tk2 tk2Var2 = this.r;
        o0 o0Var2 = (o0) tk2Var2.o().h;
        if (o0Var2 == null || (y0 = o0Var2.y0()) == null || (o0Var = (o0) tk2Var.o().h) == null || (y02 = o0Var.y0()) == null) {
            return null;
        }
        try {
            cj2Var = DocumentsContract.moveDocument(this.s.getContentResolver(), tk2Var2.i, y0, y02);
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        return (Uri) (cj2Var instanceof cj2 ? null : cj2Var);
    }

    @Override // defpackage.fr0
    public final n93 n() {
        return this.r;
    }
}
