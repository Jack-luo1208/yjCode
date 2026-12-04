package defpackage;

import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z42 {
    public final SparseArray a = new SparseArray();
    public final SparseArray b = new SparseArray();
    public final SparseArray c = new SparseArray();
    public final LinkedHashMap d = new LinkedHashMap();

    public final synchronized boolean a(int i, int i2, int i3, r42 r42Var) {
        boolean z;
        ut0 ut0Var = (ut0) this.a.get(i);
        if (ut0Var != null) {
            d(ut0Var);
            ut0Var.m = i3;
            ut0Var.g = r42Var;
            i(i2, ut0Var);
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final synchronized void b(r42 r42Var, int i) {
        Map map = (Map) this.d.get(Integer.valueOf(i));
        if (map == null) {
            return;
        }
        map.remove(r42Var);
        if (map.isEmpty()) {
            this.d.remove(Integer.valueOf(i));
        }
    }

    public final synchronized void c(r42 r42Var, int i) {
        ut0 ut0Var = (ut0) this.a.get(i);
        if (ut0Var != null) {
            if (!a21.h(ut0Var.g, r42Var)) {
            } else {
                d(ut0Var);
            }
        }
    }

    public final synchronized void d(ut0 ut0Var) {
        try {
            Integer num = (Integer) this.b.get(ut0Var.d);
            if (num != null) {
                this.b.remove(ut0Var.d);
                ArrayList arrayList = (ArrayList) this.c.get(num.intValue());
                if (arrayList != null) {
                    synchronized (arrayList) {
                        arrayList.remove(ut0Var);
                    }
                    if (arrayList.size() == 0) {
                        this.c.remove(num.intValue());
                    }
                }
            }
            if (ut0Var.f != null) {
                UiThreadUtil.runOnUiThread(new rt0(1, ut0Var));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(int i) {
        ut0 ut0Var = (ut0) this.a.get(i);
        if (ut0Var != null) {
            d(ut0Var);
            this.a.remove(i);
        }
    }

    public final synchronized ut0 f(int i) {
        return (ut0) this.a.get(i);
    }

    public final synchronized ArrayList g(View view) {
        ArrayList arrayList;
        int id = view.getId();
        synchronized (this) {
            arrayList = (ArrayList) this.c.get(id);
        }
        return arrayList;
        return arrayList;
    }

    public final void h(ut0 ut0Var) {
        boolean z;
        synchronized (this) {
            this.a.put(ut0Var.d, ut0Var);
            z = false;
            if (((Map) this.d.get(Integer.valueOf(ut0Var.d))) != null) {
                if (!r0.isEmpty()) {
                    z = true;
                }
            }
        }
        if (z) {
            wa waVar = new wa(this, 5, ut0Var);
            if (UiThreadUtil.isOnUiThread()) {
                waVar.invoke();
            } else {
                UiThreadUtil.runOnUiThread(new ek1(7, waVar));
            }
        }
    }

    public final synchronized void i(int i, ut0 ut0Var) {
        try {
            if (this.b.get(ut0Var.d) != null) {
                throw new IllegalStateException(("Handler " + ut0Var + " already attached").toString());
            }
            this.b.put(ut0Var.d, Integer.valueOf(i));
            Object obj = this.c.get(i);
            if (obj == null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ut0Var);
                this.c.put(i, arrayList);
            } else {
                synchronized (obj) {
                    ((ArrayList) obj).add(ut0Var);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
