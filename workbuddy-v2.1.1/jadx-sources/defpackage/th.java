package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.common.time.RealtimeSinceBootClock;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class th implements gm {
    public final String a;
    public final ki2 b;
    public final ak2 c;
    public final dy0 d;
    public final gm e;
    public final String f;
    public final int g;

    public th(String str, ki2 ki2Var, ak2 ak2Var, dy0 dy0Var, gm gmVar, String str2) {
        str.getClass();
        ak2Var.getClass();
        dy0Var.getClass();
        this.a = str;
        this.b = ki2Var;
        this.c = ak2Var;
        this.d = dy0Var;
        this.e = gmVar;
        this.f = str2;
        this.g = ((((dy0Var.hashCode() + ((ak2Var.hashCode() + (((str.hashCode() * 31) + (ki2Var != null ? ki2Var.hashCode() : 0)) * 31)) * 31)) * 31) + (gmVar != null ? gmVar.hashCode() : 0)) * 31) + (str2 != null ? str2.hashCode() : 0);
        RealtimeSinceBootClock.get().getClass();
        SystemClock.elapsedRealtime();
    }

    @Override // defpackage.gm
    public final boolean a() {
        return false;
    }

    @Override // defpackage.gm
    public final boolean b(Uri uri) {
        uri.getClass();
        String uri2 = uri.toString();
        uri2.getClass();
        return yx2.F0(this.a, uri2);
    }

    @Override // defpackage.gm
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!th.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        th thVar = (th) obj;
        return a21.h(this.a, thVar.a) && a21.h(this.b, thVar.b) && a21.h(this.c, thVar.c) && a21.h(this.d, thVar.d) && a21.h(this.e, thVar.e) && a21.h(this.f, thVar.f);
    }

    public final int hashCode() {
        return this.g;
    }

    public final String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.a + ", resizeOptions=" + this.b + ", rotationOptions=" + this.c + ", imageDecodeOptions=" + this.d + ", postprocessorCacheKey=" + this.e + ", postprocessorName=" + this.f + ")";
    }
}
