package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tk2 implements n93 {
    public final ReactApplicationContext h;
    public final Uri i;
    public final fx j;

    public tk2(ReactApplicationContext reactApplicationContext, Uri uri) {
        uri.getClass();
        this.h = reactApplicationContext;
        this.i = uri;
        this.j = new fx(this, reactApplicationContext);
    }

    @Override // defpackage.n93
    public final OutputStream a(boolean z) {
        String str = z ? "wa" : "w";
        ContentResolver contentResolver = this.h.getContentResolver();
        Uri uri = this.i;
        OutputStream openOutputStream = contentResolver.openOutputStream(uri, str);
        if (openOutputStream != null) {
            return openOutputStream;
        }
        w82.r(jv1.e(uri, "Unable to open output stream for URI: "));
        return null;
    }

    @Override // defpackage.n93
    public final List b() {
        o0[] E0 = o().E0();
        if (E0 == null) {
            return zc0.h;
        }
        ArrayList arrayList = new ArrayList(E0.length);
        for (o0 o0Var : E0) {
            Uri y0 = o0Var.y0();
            y0.getClass();
            arrayList.add(new tk2(this.h, y0));
        }
        return arrayList;
    }

    @Override // defpackage.n93
    public final fr0 c() {
        return this.j;
    }

    @Override // defpackage.n93
    public final Uri d(xa xaVar) {
        return this.i;
    }

    @Override // defpackage.n93
    public final boolean delete() {
        return o().s0();
    }

    @Override // defpackage.n93
    public final InputStream e() {
        ContentResolver contentResolver = this.h.getContentResolver();
        Uri uri = this.i;
        InputStream openInputStream = contentResolver.openInputStream(uri);
        if (openInputStream != null) {
            return openInputStream;
        }
        w82.r(jv1.e(uri, "Unable to open input stream for URI: "));
        return null;
    }

    @Override // defpackage.n93
    public final boolean exists() {
        return o().t0();
    }

    @Override // defpackage.n93
    public final Object f(a60 a60Var, xj0 xj0Var) {
        return c().z(a60Var, xj0Var);
    }

    @Override // defpackage.n93
    public final n93 g(String str, String str2) {
        Uri y0;
        str2.getClass();
        o0 r0 = o().r0(str, str2);
        if (r0 == null || (y0 = r0.y0()) == null) {
            return null;
        }
        return new tk2(this.h, y0);
    }

    @Override // defpackage.n93
    public final Long getCreationTime() {
        return null;
    }

    @Override // defpackage.n93
    public final String getFileName() {
        return o().v0();
    }

    @Override // defpackage.n93
    public final String getType() {
        return o().x0();
    }

    @Override // defpackage.n93
    public final ParcelFileDescriptor h(String str) {
        Object cj2Var;
        try {
            cj2Var = this.h.getContentResolver().openFileDescriptor(this.i, str);
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        if (cj2Var instanceof cj2) {
            cj2Var = null;
        }
        return (ParcelFileDescriptor) cj2Var;
    }

    @Override // defpackage.n93
    public final boolean i() {
        return n20.y(o());
    }

    @Override // defpackage.n93
    public final boolean isDirectory() {
        return o().z0();
    }

    @Override // defpackage.n93
    public final boolean isFile() {
        return o().A0();
    }

    @Override // defpackage.n93
    public final zp2 j() {
        return new pc(2, new vc(this, null, 1));
    }

    @Override // defpackage.n93
    public final n93 k(String str) {
        Uri y0;
        o0 q0 = o().q0(str);
        if (q0 == null || (y0 = q0.y0()) == null) {
            return null;
        }
        return new tk2(this.h, y0);
    }

    @Override // defpackage.n93
    public final Long l() {
        return Long.valueOf(o().C0());
    }

    @Override // defpackage.n93
    public final long length() {
        return o().D0();
    }

    @Override // defpackage.n93
    public final Uri m() {
        return this.i;
    }

    public final tk2 n(String str) {
        o0 o0Var;
        o0[] E0 = o().E0();
        int length = E0.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                o0Var = null;
                break;
            }
            o0Var = E0[i];
            if (str.equals(o0Var.v0())) {
                break;
            }
            i++;
        }
        if (o0Var == null) {
            return null;
        }
        Uri y0 = o0Var.y0();
        y0.getClass();
        return new tk2(this.h, y0);
    }

    public final o0 o() {
        Uri uri = this.i;
        List<String> pathSegments = uri.getPathSegments();
        pathSegments.getClass();
        String str = (String) us.l0(0, pathSegments);
        if (str == null) {
            str = "tree";
        }
        boolean equals = str.equals("document");
        ReactApplicationContext reactApplicationContext = this.h;
        if (!equals) {
            return o0.u0(reactApplicationContext, uri);
        }
        ps2 ps2Var = new ps2(null);
        ps2Var.j = reactApplicationContext;
        ps2Var.k = uri;
        return ps2Var;
    }
}
