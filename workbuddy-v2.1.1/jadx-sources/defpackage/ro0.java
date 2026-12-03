package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ro0 implements ei2 {
    public final ArrayList a;

    public ro0(Set set) {
        if (set == null) {
            this.a = new ArrayList();
            return;
        }
        ArrayList arrayList = new ArrayList(set.size());
        this.a = arrayList;
        for (Object obj : set) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
    }

    @Override // defpackage.ei2
    public final void a(nq2 nq2Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).a(nq2Var);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onRequestStart", e);
            }
        }
    }

    @Override // defpackage.qz1
    public final void b(tf tfVar, String str, Map map) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).b(tfVar, str, map);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // defpackage.qz1
    public final void c(tf tfVar, String str, boolean z) {
        tfVar.getClass();
        str.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).c(tfVar, str, z);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithSuccess", e);
            }
        }
    }

    @Override // defpackage.ei2
    public final void d(tf tfVar, Throwable th) {
        tfVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).d(tfVar, th);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onRequestFailure", e);
            }
        }
    }

    @Override // defpackage.ei2
    public final void e(tf tfVar) {
        tfVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).e(tfVar);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onRequestSuccess", e);
            }
        }
    }

    @Override // defpackage.qz1
    public final void f(tf tfVar, String str) {
        tfVar.getClass();
        str.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).f(tfVar, str);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onProducerStart", e);
            }
        }
    }

    @Override // defpackage.qz1
    public final void g(tf tfVar, String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).g(tfVar, str);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithCancellation", e);
            }
        }
    }

    @Override // defpackage.ei2
    public final void h(tf tfVar) {
        tfVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).h(tfVar);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onRequestCancellation", e);
            }
        }
    }

    @Override // defpackage.qz1
    public final void i(tf tfVar, String str, Throwable th, Map map) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).i(tfVar, str, th, map);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onProducerFinishWithFailure", e);
            }
        }
    }

    @Override // defpackage.qz1
    public final boolean j(tf tfVar, String str) {
        tfVar.getClass();
        str.getClass();
        ArrayList arrayList = this.a;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((ei2) it.next()).j(tfVar, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qz1
    public final void k(tf tfVar) {
        tfVar.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                ((ei2) it.next()).k(tfVar);
            } catch (Exception e) {
                wg0.h("ForwardingRequestListener2", "InternalListener exception in onIntermediateChunkStart", e);
            }
        }
    }
}
