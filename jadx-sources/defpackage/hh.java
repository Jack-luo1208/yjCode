package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hh implements je2, zb0 {
    public final Context h;

    public hh(Context context, int i) {
        switch (i) {
            case 2:
                this.h = context.getApplicationContext();
                break;
            default:
                this.h = context;
                break;
        }
    }

    public hh(ContextWrapper contextWrapper) {
        this.h = contextWrapper.getApplicationContext();
    }

    @Override // defpackage.zb0
    public void a(a21 a21Var) {
        ku kuVar = new ku("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), kuVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new nk(this, a21Var, threadPoolExecutor, 3));
    }

    @Override // defpackage.je2
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, mt2[] mt2VarArr) {
        if (!(unsatisfiedLinkError instanceof lt2)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/app missing libraries.");
        File file = new File(this.h.getApplicationInfo().nativeLibraryDir);
        if (!file.exists()) {
            Log.e("SoLoader", "Native library directory " + file + " does not exist, exiting /data/app recovery.");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int length = mt2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            mt2 mt2Var = mt2VarArr[i];
            if (mt2Var instanceof cf) {
                cf cfVar = (cf) mt2Var;
                try {
                    for (u93 u93Var : cfVar.f()) {
                        if (!new File(file, u93Var.h).exists()) {
                            arrayList.add(u93Var.h);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        Log.e("SoLoader", "No libraries missing from " + file);
                        return false;
                    }
                    Log.e("SoLoader", "Missing libraries from " + file + ": " + arrayList.toString() + ", will run prepare on tbe backup so source");
                    cfVar.d(0);
                } catch (Exception e) {
                    Log.e("SoLoader", "Encountered an exception while recovering from /data/app failure ", e);
                    return false;
                }
            } else {
                i++;
            }
        }
        for (mt2 mt2Var2 : mt2VarArr) {
            if ((mt2Var2 instanceof k70) && !(mt2Var2 instanceof cf)) {
                k70 k70Var = (k70) mt2Var2;
                k70Var.b = 1 | k70Var.b;
            }
        }
        Log.e("SoLoader", "Successfully recovered from /data/app disk failure.");
        return true;
    }
}
