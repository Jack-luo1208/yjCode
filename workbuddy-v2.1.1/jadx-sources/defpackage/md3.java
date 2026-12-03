package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class md3 implements ComponentCallbacks2 {
    public final LinkedHashMap h;
    public final nd3 i;

    public md3(List list) {
        int j0 = uj1.j0(ws.T(list));
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0 < 16 ? 16 : j0);
        for (Object obj : list) {
            linkedHashMap.put(((ViewManager) obj).getName(), obj);
        }
        this.h = new LinkedHashMap(linkedHashMap);
        this.i = null;
    }

    public md3(nd3 nd3Var) {
        this.h = new LinkedHashMap();
        this.i = nd3Var;
    }

    public final synchronized ViewManager a(String str) {
        try {
            str.getClass();
            ViewManager viewManager = (ViewManager) this.h.get(str);
            if (viewManager != null) {
                return viewManager;
            }
            String concat = "RCT".concat(str);
            ViewManager viewManager2 = (ViewManager) this.h.get(concat);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.i == null) {
                throw new by0("No ViewManager found for class ".concat(str));
            }
            ViewManager b = b(str);
            if (b != null) {
                return b;
            }
            ViewManager b2 = b(concat);
            if (b2 != null) {
                return b2;
            }
            throw new by0("Can't find ViewManager '" + str + "' nor '" + concat + "' in ViewManagerRegistry, existing names are: " + ((l) this.i).x());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final ViewManager b(String str) {
        nd3 nd3Var = this.i;
        ViewManager w = nd3Var != null ? ((l) nd3Var).w(str) : null;
        if (w != null) {
            this.h.put(str, w);
        }
        return w;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(40);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.h.values());
        }
        kd3 kd3Var = new kd3(arrayList, 1);
        if (UiThreadUtil.isOnUiThread()) {
            kd3Var.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new ek1(24, kd3Var));
        }
    }
}
