package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class l8 {
    public static final k8 h = new k8(new p4(1));
    public static int i = -100;
    public static hh1 j = null;
    public static hh1 k = null;
    public static Boolean l = null;
    public static boolean m = false;
    public static final jc n = new jc();
    public static final Object o = new Object();
    public static final Object p = new Object();

    public static boolean c(Context context) {
        if (l == null) {
            try {
                int i2 = kb.h;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) kb.class), jb.a() | 128).metaData;
                if (bundle != null) {
                    l = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                l = Boolean.FALSE;
            }
        }
        return l.booleanValue();
    }

    public static void f(z8 z8Var) {
        synchronized (o) {
            try {
                jc jcVar = n;
                jcVar.getClass();
                ac acVar = new ac(jcVar);
                while (acVar.hasNext()) {
                    l8 l8Var = (l8) ((WeakReference) acVar.next()).get();
                    if (l8Var == z8Var || l8Var == null) {
                        acVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void l(int i2) {
        if (i2 != -1 && i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (i != i2) {
            i = i2;
            synchronized (o) {
                try {
                    jc jcVar = n;
                    jcVar.getClass();
                    ac acVar = new ac(jcVar);
                    while (acVar.hasNext()) {
                        l8 l8Var = (l8) ((WeakReference) acVar.next()).get();
                        if (l8Var != null) {
                            ((z8) l8Var).n(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean g(int i2);

    public abstract void i(int i2);

    public abstract void j(View view);

    public abstract void k(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void m(CharSequence charSequence);
}
