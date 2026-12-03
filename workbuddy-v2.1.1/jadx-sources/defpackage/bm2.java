package defpackage;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1;
import androidx.lifecycle.SavedStateHandleController;
import androidx.lifecycle.a;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bm2 implements ce3 {
    public final Application h;
    public final be3 i;
    public final Bundle j;
    public final a k;
    public final g8 l;

    public bm2(Application application, am2 am2Var, Bundle bundle) {
        be3 be3Var;
        this.l = am2Var.b();
        this.k = am2Var.h();
        this.j = bundle;
        this.h = application;
        if (application != null) {
            if (be3.j == null) {
                be3.j = new be3(application);
            }
            be3Var = be3.j;
            be3Var.getClass();
        } else {
            be3Var = new be3(null);
        }
        this.i = be3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zd3 a(String str, Class cls) {
        Object obj;
        Application application;
        a aVar = this.k;
        if (aVar == null) {
            w82.t("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom = y4.class.isAssignableFrom(cls);
        Constructor a = (!isAssignableFrom || this.h == null) ? cm2.a(cls, cm2.b) : cm2.a(cls, cm2.a);
        if (a == null) {
            if (this.h != null) {
                return this.i.b(cls);
            }
            if (a63.h == null) {
                a63.h = new a63();
            }
            a63 a63Var = a63.h;
            a63Var.getClass();
            return a63Var.b(cls);
        }
        g8 g8Var = this.l;
        g8Var.getClass();
        Bundle bundle = this.j;
        Bundle e = g8Var.e(str);
        Class[] clsArr = ul2.f;
        ul2 h = fr0.h(e, bundle);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, h);
        savedStateHandleController.a(g8Var, aVar);
        if1 if1Var = aVar.d;
        if (if1Var == if1.i || if1Var.compareTo(if1.k) >= 0) {
            g8Var.l();
        } else {
            aVar.a(new LegacySavedStateHandleController$tryToAddRecreator$1(g8Var, aVar));
        }
        zd3 b = (!isAssignableFrom || (application = this.h) == null) ? cm2.b(cls, a, h) : cm2.b(cls, a, application, h);
        synchronized (b.a) {
            try {
                obj = b.a.get("androidx.lifecycle.savedstate.vm.tag");
                if (obj == 0) {
                    b.a.put("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != 0) {
            savedStateHandleController = obj;
        }
        if (b.c) {
            zd3.a(savedStateHandleController);
        }
        return b;
    }

    @Override // defpackage.ce3
    public final zd3 b(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return a(canonicalName, cls);
        }
        ya.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.ce3
    public final zd3 o(Class cls, ap1 ap1Var) {
        jj1 jj1Var = jj1.p;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ap1Var.h;
        String str = (String) linkedHashMap.get(jj1Var);
        if (str == null) {
            w82.r("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(bq1.m) == null || linkedHashMap.get(bq1.n) == null) {
            if (this.k != null) {
                return a(str, cls);
            }
            w82.r("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(nb0.t);
        boolean isAssignableFrom = y4.class.isAssignableFrom(cls);
        Constructor a = (!isAssignableFrom || application == null) ? cm2.a(cls, cm2.b) : cm2.a(cls, cm2.a);
        return a == null ? this.i.o(cls, ap1Var) : (!isAssignableFrom || application == null) ? cm2.b(cls, a, bq1.m(ap1Var)) : cm2.b(cls, a, application, bq1.m(ap1Var));
    }
}
