package defpackage;

import android.content.Context;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.runtime.JSRuntimeFactory;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hg0 {
    public final WeakReference a;
    public final ArrayList b;
    public final String c;
    public final ka2 d;
    public final ArrayList e;
    public final JSRuntimeFactory f;

    public hg0(WeakReference weakReference, ArrayList arrayList, String str, String str2, ArrayList arrayList2, JSRuntimeFactory jSRuntimeFactory) {
        e30 e30Var = new e30();
        this.a = weakReference;
        this.b = arrayList;
        this.c = str2;
        this.d = e30Var;
        this.e = arrayList2;
        this.f = jSRuntimeFactory;
    }

    public final JSBundleLoader a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            w82.r("Unable to get concrete Context");
            return null;
        }
        ArrayList arrayList = this.e;
        String str = (String) bq2.Q(bq2.T(us.b0(arrayList), new xp(6)));
        String str2 = str != null ? str : null;
        if (str2 != null) {
            return gy2.D0(str2, "assets://", false) ? JSBundleLoader.INSTANCE.createAssetLoader(context, str2, true) : JSBundleLoader.INSTANCE.createFileLoader(str2);
        }
        JSBundleLoader.Companion companion = JSBundleLoader.INSTANCE;
        String str3 = (String) bq2.Q(bq2.T(new pc(1, arrayList), new xp(5)));
        if (str3 == null) {
            str3 = this.c;
        }
        return companion.createAssetLoader(context, "assets://" + str3, true);
    }

    public final void b(Exception exc) {
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            throw exc;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                ya.a();
            } else {
                throw null;
            }
        }
    }
}
