package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.services.AppDirectoriesService;
import expo.modules.kotlin.services.FilePermissionService;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xa {
    public final bo1 a;
    public final dj1 b;
    public final qz2 c;
    public final k92 d;
    public boolean e;
    public final mw f;
    public final mw g;
    public final mw h;
    public final ao1 i;
    public final jp0 j;
    public WeakReference k;
    public final q3 l;
    public final a10 m;
    public final qz2 n;

    public xa(fo1 fo1Var, bo1 bo1Var, WeakReference weakReference) {
        bo1Var.getClass();
        this.a = bo1Var;
        this.b = new dj1(this, weakReference);
        this.c = new qz2(new wa(this, 0, weakReference));
        k92 k92Var = new k92(this);
        this.d = k92Var;
        HandlerThread handlerThread = new HandlerThread("expo.modules.AsyncFunctionQueue");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        int i = ou0.a;
        nu0 nu0Var = new nu0(handler, false);
        l20 l20Var = k80.a;
        this.f = wu1.a(a20.h.plus(new ry2()).plus(new zx("expo.modules.BackgroundCoroutineScope")));
        this.g = wu1.a(nu0Var.plus(new ry2()).plus(new zx("expo.modules.AsyncFunctionQueue")));
        this.h = wu1.a(zi1.a.plus(new ry2()).plus(new zx("expo.modules.MainQueue")));
        this.i = new ao1(new WeakReference(this));
        jp0 jp0Var = new jp0(new WeakReference(this));
        this.j = jp0Var;
        q3 q3Var = new q3(this);
        this.l = q3Var;
        this.m = new a10(q3Var);
        Object obj = weakReference.get();
        if (obj == null) {
            ya.i("The app context should be created with valid react context.");
            throw null;
        }
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        new WeakReference(this);
        reactApplicationContext.addLifecycleEventListener(k92Var);
        reactApplicationContext.addActivityEventListener(k92Var);
        jp0Var.Y0(FilePermissionService.class);
        jp0Var.Y0(AppDirectoriesService.class);
        List services = fo1Var.getServices();
        services.getClass();
        Iterator it = services.iterator();
        while (it.hasNext()) {
            jp0Var.Y0((Class) it.next());
        }
        this.i.n(new dq1(), null);
        this.i.n(new t21(), null);
        this.i.o(fo1Var);
        try {
            Object newInstance = yf0.class.getConstructor(null).newInstance(null);
            newInstance.getClass();
            this.i.o((fo1) newInstance);
        } catch (ClassNotFoundException unused) {
        }
        ix.a.a(bi1.Info, "✅ AppContext was initialized", null);
        this.n = new qz2(new c7(1, this));
    }

    public final AppDirectoriesService a() {
        Object obj = ((LinkedHashMap) this.j.j).get(AppDirectoriesService.class);
        if (!(obj instanceof AppDirectoriesService)) {
            obj = null;
        }
        AppDirectoriesService appDirectoriesService = (AppDirectoriesService) obj;
        if (appDirectoriesService != null) {
            return appDirectoriesService;
        }
        w82.r("AppDirectoriesService is not registered in the ServicesRegistry.");
        return null;
    }

    public final Activity b() {
        Object obj;
        Activity currentActivity;
        try {
            obj = this.a.a.get(u83.class);
        } catch (Exception unused) {
            obj = null;
        }
        u83 u83Var = (u83) obj;
        if (u83Var != null && (currentActivity = u83Var.a.getCurrentActivity()) != null) {
            return currentActivity;
        }
        ReactApplicationContext f = this.b.f();
        if (f == null) {
            f = null;
        }
        if (f != null) {
            return f.getCurrentActivity();
        }
        return null;
    }

    public final FilePermissionService c() {
        Object obj = ((LinkedHashMap) this.j.j).get(FilePermissionService.class);
        if (!(obj instanceof FilePermissionService)) {
            obj = null;
        }
        FilePermissionService filePermissionService = (FilePermissionService) obj;
        if (filePermissionService != null) {
            return filePermissionService;
        }
        w82.r("FilePermissionService is not registered in the ServicesRegistry.");
        return null;
    }

    public final Activity d() {
        Object obj;
        Activity currentActivity;
        Activity activity = null;
        try {
            obj = this.a.a.get(u83.class);
        } catch (Exception unused) {
            obj = null;
        }
        u83 u83Var = (u83) obj;
        if (u83Var == null || (currentActivity = u83Var.a.getCurrentActivity()) == null) {
            ReactApplicationContext f = this.b.f();
            if (f == null) {
                f = null;
            }
            if (f != null) {
                activity = f.getCurrentActivity();
            }
        } else {
            activity = currentActivity;
        }
        if (activity != null) {
            return activity;
        }
        throw new bs(15);
    }
}
