package defpackage;

import android.content.Context;
import com.facebook.soloader.c;
import com.facebook.soloader.e;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vg0 extends v93 {
    public final File e;
    public final String f;

    public vg0(Context context, String str, File file) {
        super(context, str, true);
        this.e = file;
        this.f = "^lib/([^/]+)/([^/]+\\.so)$";
    }

    @Override // defpackage.k70, defpackage.mt2
    public final String b() {
        return "ExtractFromZipSoSource";
    }

    @Override // defpackage.v93
    public final e g() {
        return new c(this, this);
    }

    @Override // defpackage.k70, defpackage.mt2
    public final String toString() {
        File file = this.e;
        try {
            return file.getCanonicalPath();
        } catch (IOException unused) {
            return file.getName();
        }
    }
}
