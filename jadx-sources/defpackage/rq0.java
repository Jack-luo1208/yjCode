package defpackage;

import ai.workbuddy.mobile.R;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class rq0 extends nq0 {
    @Override // defpackage.nq0
    public final void a(View view, Object obj) {
        ((l53) obj).b(view);
    }

    @Override // defpackage.nq0
    public final void b(Object obj, ArrayList arrayList) {
        l53 l53Var = (l53) obj;
        if (l53Var == null) {
            return;
        }
        int i = 0;
        if (l53Var instanceof r53) {
            r53 r53Var = (r53) l53Var;
            int size = r53Var.M.size();
            while (i < size) {
                b(r53Var.Q(i), arrayList);
                i++;
            }
            return;
        }
        if (nq0.i(l53Var.l) && nq0.i(l53Var.m)) {
            int size2 = arrayList.size();
            while (i < size2) {
                l53Var.b((View) arrayList.get(i));
                i++;
            }
        }
    }

    @Override // defpackage.nq0
    public final void c(Object obj) {
        ((j53) obj).h();
    }

    @Override // defpackage.nq0
    public final void d(Object obj, z7 z7Var) {
        j53 j53Var = (j53) obj;
        j53Var.g = z7Var;
        if (!j53Var.b) {
            j53Var.d = 2;
        } else {
            j53Var.i();
            j53Var.e.a(0.0f);
        }
    }

    @Override // defpackage.nq0
    public final void e(ViewGroup viewGroup, Object obj) {
        p53.a(viewGroup, (l53) obj);
    }

    @Override // defpackage.nq0
    public final boolean f(Object obj) {
        return obj instanceof l53;
    }

    @Override // defpackage.nq0
    public final Object g(Object obj) {
        if (obj != null) {
            return ((l53) obj).clone();
        }
        return null;
    }

    @Override // defpackage.nq0
    public final Object h(ViewGroup viewGroup, Object obj) {
        l53 l53Var = (l53) obj;
        ArrayList arrayList = p53.c;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut() && Build.VERSION.SDK_INT >= 34) {
            if (l53Var.v()) {
                arrayList.add(viewGroup);
                l53 clone = l53Var.clone();
                r53 r53Var = new r53();
                r53Var.P(clone);
                p53.c(viewGroup, r53Var);
                viewGroup.setTag(R.id.transition_current_scene, null);
                o53 o53Var = new o53();
                o53Var.h = r53Var;
                o53Var.i = viewGroup;
                viewGroup.addOnAttachStateChangeListener(o53Var);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(o53Var);
                viewGroup.invalidate();
                j53 j53Var = new j53(r53Var);
                r53Var.G = j53Var;
                r53Var.a(j53Var);
                return r53Var.G;
            }
            ya.i("The Transition must support seeking.");
        }
        return null;
    }

    @Override // defpackage.nq0
    public final boolean j() {
        return true;
    }

    @Override // defpackage.nq0
    public final boolean k(Object obj) {
        boolean v = ((l53) obj).v();
        if (!v) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return v;
    }

    @Override // defpackage.nq0
    public final Object l(Object obj, Object obj2) {
        l53 l53Var = (l53) obj;
        l53 l53Var2 = (l53) obj2;
        if (l53Var == null || l53Var2 == null) {
            if (l53Var != null) {
                return l53Var;
            }
            if (l53Var2 != null) {
                return l53Var2;
            }
            return null;
        }
        r53 r53Var = new r53();
        r53Var.P(l53Var);
        r53Var.P(l53Var2);
        r53Var.T(1);
        return r53Var;
    }

    @Override // defpackage.nq0
    public final Object m(Object obj, Object obj2) {
        r53 r53Var = new r53();
        if (obj != null) {
            r53Var.P((l53) obj);
        }
        r53Var.P((l53) obj2);
        return r53Var;
    }

    @Override // defpackage.nq0
    public final void n(Object obj, View view, ArrayList arrayList) {
        ((l53) obj).a(new oq0(view, arrayList));
    }

    @Override // defpackage.nq0
    public final void o(Object obj, Object obj2, ArrayList arrayList) {
        ((l53) obj).a(new pq0(this, obj2, arrayList));
    }

    @Override // defpackage.nq0
    public final void p(Object obj, float f) {
        j53 j53Var = (j53) obj;
        boolean z = j53Var.b;
        if (z) {
            r53 r53Var = j53Var.h;
            long j = r53Var.F;
            long j2 = (long) (f * j);
            if (j2 == 0) {
                j2 = 1;
            }
            if (j2 == j) {
                j2 = j - 1;
            }
            if (j53Var.e != null) {
                w82.r("setCurrentPlayTimeMillis() called after animation has been started");
                return;
            }
            long j3 = j53Var.a;
            if (j2 == j3 || !z) {
                return;
            }
            if (!j53Var.c) {
                if (j2 == 0 && j3 > 0) {
                    j2 = -1;
                } else if (j2 == j && j3 < j) {
                    j2 = j + 1;
                }
                if (j2 != j3) {
                    r53Var.G(j2, j3);
                    j53Var.a = j2;
                }
            }
            i9 i9Var = j53Var.f;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            int i = (i9Var.b + 1) % 20;
            i9Var.b = i;
            ((long[]) i9Var.c)[i] = currentAnimationTimeMillis;
            ((float[]) i9Var.d)[i] = j2;
        }
    }

    @Override // defpackage.nq0
    public final void q(Object obj) {
    }

    @Override // defpackage.nq0
    public final void r(dp0 dp0Var, Object obj, tn tnVar, Runnable runnable) {
        s(obj, tnVar, null, runnable);
    }

    @Override // defpackage.nq0
    public final void s(Object obj, tn tnVar, x4 x4Var, Runnable runnable) {
        l53 l53Var = (l53) obj;
        dd ddVar = new dd(x4Var, l53Var, runnable, 1);
        synchronized (tnVar) {
            while (tnVar.c) {
                try {
                    try {
                        tnVar.wait();
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
            if (tnVar.b != ddVar) {
                tnVar.b = ddVar;
                if (tnVar.a) {
                    Runnable runnable2 = (Runnable) ddVar.i;
                    l53 l53Var2 = (l53) ddVar.j;
                    Runnable runnable3 = (Runnable) ddVar.k;
                    if (runnable2 == null) {
                        l53Var2.d();
                        runnable3.run();
                    } else {
                        runnable2.run();
                    }
                }
            }
        }
        l53Var.a(new qq0(runnable));
    }

    @Override // defpackage.nq0
    public final void t(ArrayList arrayList, ArrayList arrayList2) {
    }

    public final void u(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        l53 l53Var = (l53) obj;
        int i = 0;
        if (l53Var instanceof r53) {
            r53 r53Var = (r53) l53Var;
            int size = r53Var.M.size();
            while (i < size) {
                u(r53Var.Q(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (nq0.i(l53Var.l)) {
            ArrayList arrayList3 = l53Var.m;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    l53Var.b((View) arrayList2.get(i));
                    i++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    l53Var.D((View) arrayList.get(size3));
                }
            }
        }
    }
}
