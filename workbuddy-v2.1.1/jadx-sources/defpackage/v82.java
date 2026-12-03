package defpackage;

import android.app.Activity;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v82 {
    public final ReactHostImpl a;

    public v82(ReactHostImpl reactHostImpl) {
        this.a = reactHostImpl;
    }

    public final Activity a() {
        WeakReference weakReference = (WeakReference) this.a.m.get();
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }
}
