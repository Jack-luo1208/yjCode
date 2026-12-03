package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dj0 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ fj0 i;

    public /* synthetic */ dj0(fj0 fj0Var, int i) {
        this.h = i;
        this.i = fj0Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        Object obj;
        int i = this.h;
        fj0 fj0Var = this.i;
        switch (i) {
            case 0:
                Object obj2 = fj0Var.b().a().a.get();
                if (obj2 == null) {
                    ya.i("Required value was null.");
                    return null;
                }
                File filesDir = ((Context) obj2).getFilesDir();
                filesDir.getClass();
                return Uri.fromFile(filesDir) + "/";
            case 1:
                Object obj3 = fj0Var.b().a().a.get();
                if (obj3 == null) {
                    ya.i("Required value was null.");
                    return null;
                }
                File cacheDir = ((Context) obj3).getCacheDir();
                cacheDir.getClass();
                return Uri.fromFile(cacheDir) + "/";
            case 2:
                try {
                    obj = fj0Var.b().a().a.get();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (obj == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                File filesDir2 = ((Context) obj).getFilesDir();
                filesDir2.getClass();
                fj0.g(fj0Var, filesDir2);
                Object obj4 = fj0Var.b().a().a.get();
                if (obj4 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                File cacheDir2 = ((Context) obj4).getCacheDir();
                cacheDir2.getClass();
                fj0.g(fj0Var, cacheDir2);
                return Unit.INSTANCE;
            default:
                try {
                    wu1.f(fj0Var.f, new lw(1));
                } catch (IllegalStateException unused) {
                    Log.e(gj0.a, "The scope does not have a job in it");
                }
                return Unit.INSTANCE;
        }
    }
}
