package defpackage;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nj0 implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ wj0 i;

    public /* synthetic */ nj0(wj0 wj0Var, int i) {
        this.h = i;
        this.i = wj0Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        wj0 wj0Var = this.i;
        switch (i) {
            case 0:
                Object obj = wj0Var.b().a().a.get();
                if (obj == null) {
                    ya.i("Required value was null.");
                    break;
                } else {
                    File filesDir = ((Context) obj).getFilesDir();
                    filesDir.getClass();
                    break;
                }
            default:
                Object obj2 = wj0Var.b().a().a.get();
                if (obj2 == null) {
                    ya.i("Required value was null.");
                    break;
                } else {
                    File cacheDir = ((Context) obj2).getCacheDir();
                    cacheDir.getClass();
                    break;
                }
        }
        return null;
    }
}
