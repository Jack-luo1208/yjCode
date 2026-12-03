package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Size;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fh1 extends nx2 {
    public final /* synthetic */ qz1 m;
    public final /* synthetic */ tf n;
    public final /* synthetic */ xy0 o;
    public final /* synthetic */ CancellationSignal p;
    public final /* synthetic */ gh1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh1(gh1 gh1Var, lf lfVar, qz1 qz1Var, tf tfVar, qz1 qz1Var2, tf tfVar2, xy0 xy0Var, CancellationSignal cancellationSignal) {
        super(lfVar, qz1Var, tfVar, "LocalThumbnailBitmapSdk29Producer");
        this.q = gh1Var;
        this.m = qz1Var2;
        this.n = tfVar2;
        this.o = xy0Var;
        this.p = cancellationSignal;
    }

    @Override // defpackage.nx2
    public final void b(Object obj) {
        j10.n((j10) obj);
    }

    @Override // defpackage.nx2
    public final Map c(Object obj) {
        return gz0.a("createdThumbnail", String.valueOf(((j10) obj) != null));
    }

    @Override // defpackage.nx2
    public final Object d() {
        String str;
        Bitmap bitmap;
        String str2;
        xy0 xy0Var = this.o;
        ki2 ki2Var = xy0Var.h;
        Uri uri = xy0Var.b;
        Size size = new Size(ki2Var != null ? ki2Var.a : 2048, ki2Var != null ? ki2Var.b : 2048);
        gh1 gh1Var = this.q;
        ContentResolver contentResolver = gh1Var.b;
        boolean booleanValue = gh1Var.c.booleanValue();
        CancellationSignal cancellationSignal = this.p;
        if (booleanValue) {
            bitmap = (!gh1Var.d.booleanValue() || "content".equals(uri.getScheme())) ? contentResolver.loadThumbnail(uri, size, cancellationSignal) : null;
            if (bitmap == null) {
                try {
                    str2 = ha3.a(contentResolver, uri);
                } catch (IllegalArgumentException unused) {
                    str2 = null;
                }
                if (str2 != null) {
                    String a = gl1.a(str2);
                    bitmap = a != null ? gy2.D0(a, "video/", false) : false ? ThumbnailUtils.createVideoThumbnail(new File(str2), size, cancellationSignal) : ThumbnailUtils.createImageThumbnail(new File(str2), size, cancellationSignal);
                }
            }
        } else {
            try {
                str = ha3.a(contentResolver, uri);
            } catch (IllegalArgumentException unused2) {
                str = null;
            }
            if (str != null) {
                String a2 = gl1.a(str);
                bitmap = a2 != null ? gy2.D0(a2, "video/", false) : false ? ThumbnailUtils.createVideoThumbnail(new File(str), size, cancellationSignal) : ThumbnailUtils.createImageThumbnail(new File(str), size, cancellationSignal);
            } else {
                bitmap = null;
            }
            if (bitmap == null) {
                bitmap = contentResolver.loadThumbnail(uri, size, cancellationSignal);
            }
        }
        if (bitmap == null) {
            return null;
        }
        if (ms1.v == null) {
            ms1.v = new ms1(28);
        }
        ms1 ms1Var = ms1.v;
        hz0 hz0Var = hz0.d;
        int i = k10.p;
        k10 k10Var = new k10(bitmap, ms1Var, hz0Var);
        tf tfVar = this.n;
        tfVar.h("image_format", "thumbnail");
        k10Var.b(tfVar.f);
        return j10.J(k10Var);
    }

    @Override // defpackage.nx2
    public final void e() {
        super.e();
        this.p.cancel();
    }

    @Override // defpackage.nx2
    public final void f(Exception exc) {
        super.f(exc);
        qz1 qz1Var = this.m;
        tf tfVar = this.n;
        qz1Var.c(tfVar, "LocalThumbnailBitmapSdk29Producer", false);
        tfVar.j("local", "thumbnail_bitmap");
    }

    @Override // defpackage.nx2
    public final void g(Object obj) {
        j10 j10Var = (j10) obj;
        super.g(j10Var);
        boolean z = j10Var != null;
        qz1 qz1Var = this.m;
        tf tfVar = this.n;
        qz1Var.c(tfVar, "LocalThumbnailBitmapSdk29Producer", z);
        tfVar.j("local", "thumbnail_bitmap");
    }
}
