package defpackage;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qb extends mt2 implements ie2 {
    public final int a;
    public k70 b;

    public qb(Context context, int i) {
        this.a = i;
        this.b = new k70(new File(context.getApplicationInfo().nativeLibraryDir), i);
    }

    @Override // defpackage.ie2
    public final mt2 a(Context context) {
        this.b = new k70(new File(context.getApplicationInfo().nativeLibraryDir), this.a | 1);
        return this;
    }

    @Override // defpackage.mt2
    public final String b() {
        return "ApplicationSoSource";
    }

    @Override // defpackage.mt2
    public final int c(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return this.b.c(str, i, threadPolicy);
    }

    @Override // defpackage.mt2
    public final void d(int i) {
        this.b.getClass();
    }

    @Override // defpackage.mt2
    public final String toString() {
        return "ApplicationSoSource[" + this.b.toString() + "]";
    }
}
