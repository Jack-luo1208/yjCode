package defpackage;

import ai.workbuddy.mobile.R;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class p53 {
    public static final ne a = new ne();
    public static final ThreadLocal b = new ThreadLocal();
    public static final ArrayList c = new ArrayList();

    public static void a(ViewGroup viewGroup, l53 l53Var) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (l53Var == null) {
            l53Var = a;
        }
        l53 clone = l53Var.clone();
        c(viewGroup, clone);
        viewGroup.setTag(R.id.transition_current_scene, null);
        o53 o53Var = new o53();
        o53Var.h = clone;
        o53Var.i = viewGroup;
        viewGroup.addOnAttachStateChangeListener(o53Var);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(o53Var);
    }

    public static fc b() {
        fc fcVar;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (fcVar = (fc) weakReference.get()) != null) {
            return fcVar;
        }
        fc fcVar2 = new fc(0);
        threadLocal.set(new WeakReference(fcVar2));
        return fcVar2;
    }

    public static void c(ViewGroup viewGroup, l53 l53Var) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((l53) it.next()).A(viewGroup);
            }
        }
        if (l53Var != null) {
            l53Var.i(viewGroup, true);
        }
        if (viewGroup.getTag(R.id.transition_current_scene) == null) {
            return;
        }
        ya.a();
    }
}
