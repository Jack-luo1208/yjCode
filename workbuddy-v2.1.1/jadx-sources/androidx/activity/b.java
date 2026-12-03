package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import defpackage.am2;
import defpackage.bu1;
import defpackage.cu1;
import defpackage.du1;
import defpackage.eu1;
import defpackage.gu1;
import defpackage.hu1;
import defpackage.if1;
import defpackage.iu1;
import defpackage.wb;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b {
    public final Runnable a;
    public final wb b = new wb();
    public bu1 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public b(Runnable runnable) {
        OnBackInvokedCallback a;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                a = gu1.a.a(new cu1(this, 0), new cu1(this, 1), new du1(this, 0), new du1(this, 1));
            } else {
                a = eu1.a.a(new du1(this, 2));
            }
            this.d = a;
        }
    }

    public final void a(am2 am2Var, bu1 bu1Var) {
        bu1Var.getClass();
        androidx.lifecycle.a h = am2Var.h();
        if (h.d == if1.h) {
            return;
        }
        bu1Var.i.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, h, bu1Var));
        e();
        bu1Var.j = new iu1(0, this, b.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
    }

    public final hu1 b(bu1 bu1Var) {
        bu1Var.getClass();
        this.b.addLast(bu1Var);
        hu1 hu1Var = new hu1(this, bu1Var);
        bu1Var.i.add(hu1Var);
        e();
        bu1Var.j = new iu1(0, this, b.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
        return hu1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void c() {
        bu1 bu1Var;
        bu1 bu1Var2 = this.c;
        if (bu1Var2 == null) {
            wb wbVar = this.b;
            ListIterator listIterator = wbVar.listIterator(wbVar.c());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    bu1Var = 0;
                    break;
                } else {
                    bu1Var = listIterator.previous();
                    if (((bu1) bu1Var).h) {
                        break;
                    }
                }
            }
            bu1Var2 = bu1Var;
        }
        this.c = null;
        if (bu1Var2 != null) {
            bu1Var2.c();
        } else {
            this.a.run();
        }
    }

    public final void d(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        eu1 eu1Var = eu1.a;
        if (z && !this.f) {
            eu1Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            eu1Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void e() {
        boolean z = this.g;
        boolean z2 = false;
        wb wbVar = this.b;
        if (wbVar == null || !wbVar.isEmpty()) {
            Iterator<E> it = wbVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((bu1) it.next()).h) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        d(z2);
    }
}
