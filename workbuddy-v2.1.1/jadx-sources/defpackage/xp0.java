package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xp0 extends zd3 {
    public static final is1 j = new is1(19);
    public final boolean g;
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public boolean h = false;
    public boolean i = false;

    public xp0(boolean z) {
        this.g = z;
    }

    @Override // defpackage.zd3
    public final void b() {
        if (up0.L(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.h = true;
    }

    public final void c(dp0 dp0Var, boolean z) {
        if (up0.L(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + dp0Var);
        }
        e(dp0Var.l, z);
    }

    public final void d(String str, boolean z) {
        if (up0.L(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        e(str, z);
    }

    public final void e(String str, boolean z) {
        HashMap hashMap = this.e;
        xp0 xp0Var = (xp0) hashMap.get(str);
        if (xp0Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(xp0Var.e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    xp0Var.d((String) it.next(), true);
                }
            }
            xp0Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f;
        de3 de3Var = (de3) hashMap2.get(str);
        if (de3Var != null) {
            de3Var.a();
            hashMap2.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xp0.class == obj.getClass()) {
            xp0 xp0Var = (xp0) obj;
            if (this.d.equals(xp0Var.d) && this.e.equals(xp0Var.e) && this.f.equals(xp0Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final void f(dp0 dp0Var) {
        if (this.i) {
            if (up0.L(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.d.remove(dp0Var.l) == null || !up0.L(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + dp0Var);
        }
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + (this.d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
