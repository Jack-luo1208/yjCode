package androidx.savedstate;

import android.os.Bundle;
import defpackage.am2;
import defpackage.de3;
import defpackage.ee3;
import defpackage.g8;
import defpackage.hf1;
import defpackage.jo0;
import defpackage.jv1;
import defpackage.lf1;
import defpackage.nf1;
import defpackage.st2;
import defpackage.w82;
import defpackage.yl2;
import defpackage.zd3;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/savedstate/Recreator;", "Llf1;", "v7", "savedstate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Recreator implements lf1 {
    public final am2 h;

    public Recreator(am2 am2Var) {
        this.h = am2Var;
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        if (hf1Var != hf1.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        nf1Var.h().f(this);
        am2 am2Var = this.h;
        Bundle e = am2Var.b().e("androidx.savedstate.Restarter");
        if (e == null) {
            return;
        }
        ArrayList<String> stringArrayList = e.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            w82.r("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            return;
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> asSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(yl2.class);
                asSubclass.getClass();
                try {
                    Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object newInstance = declaredConstructor.newInstance(null);
                        newInstance.getClass();
                        if (!(am2Var instanceof ee3)) {
                            w82.r("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                            return;
                        }
                        de3 g = ((ee3) am2Var).g();
                        g8 b = am2Var.b();
                        g.getClass();
                        LinkedHashMap linkedHashMap = g.a;
                        Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            str2.getClass();
                            zd3 zd3Var = (zd3) linkedHashMap.get(str2);
                            zd3Var.getClass();
                            jo0.d(zd3Var, b, am2Var.h());
                        }
                        if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                            b.l();
                        }
                    } catch (Exception e2) {
                        w82.l(st2.j("Failed to instantiate ", str), e2);
                        return;
                    }
                } catch (NoSuchMethodException e3) {
                    throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e3);
                }
            } catch (ClassNotFoundException e4) {
                w82.l(jv1.g("Class ", str, " wasn't found"), e4);
                return;
            }
        }
    }
}
