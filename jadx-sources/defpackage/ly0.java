package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.util.Log;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ly0 extends of {
    public final /* synthetic */ q a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Uri c;

    public ly0(q qVar, Context context, Uri uri) {
        this.a = qVar;
        this.b = context;
        this.c = uri;
    }

    @Override // defpackage.of, defpackage.uz
    public final void c(sz szVar) {
        this.a.invoke(null);
    }

    @Override // defpackage.of
    public final void e(sz szVar) {
        Log.e("ImageLoader", jv1.e(this.c, "[RNScreens] Error loading image: "), ((v) szVar).d());
        this.a.invoke(null);
    }

    @Override // defpackage.of
    public final void f(v vVar) {
        Bitmap bitmap;
        if (!vVar.g()) {
            return;
        }
        j10 j10Var = (j10) vVar.a();
        BitmapDrawable bitmapDrawable = null;
        if (j10Var == null) {
            this.a.invoke(null);
            return;
        }
        Context context = this.b;
        try {
            hs hsVar = (hs) j10Var.u();
            if ((hsVar instanceof k10) && (bitmap = ((k10) hsVar).l) != null) {
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                Bitmap copy = bitmap.copy(config, false);
                if (copy != null) {
                    Resources resources = context.getResources();
                    resources.getClass();
                    bitmapDrawable = new BitmapDrawable(resources, copy);
                }
            }
            j10Var.close();
            this.a.invoke(bitmapDrawable);
        } finally {
        }
    }
}
