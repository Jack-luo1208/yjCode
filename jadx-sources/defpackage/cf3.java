package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cf3 extends af3 {
    public final z11 f;
    public Set g;
    public Set h;
    public HashSet i;

    public cf3(FrameLayout frameLayout) {
        super(frameLayout);
        boolean z = false;
        if (!(frameLayout instanceof ab2) && (frameLayout instanceof b82)) {
            z = true;
        }
        this.f = new z11(z);
        this.g = new LinkedHashSet();
        this.h = new LinkedHashSet();
        this.i = new LinkedHashSet();
    }

    @Override // defpackage.af3
    public final Collection a() {
        return this.f;
    }

    @Override // defpackage.af3
    public final void b(dd2 dd2Var) {
        this.f.add(dd2Var);
        d(dd2Var);
    }

    @Override // defpackage.af3
    public final void c(dd2 dd2Var) {
        ((z11) a()).remove(dd2Var);
        this.g.remove(dd2Var.getVirtualViewID());
        this.h.remove(dd2Var.getVirtualViewID());
        this.i.remove(dd2Var.getVirtualViewID());
    }

    @Override // defpackage.af3
    public final void d(dd2 dd2Var) {
        FrameLayout frameLayout = this.e;
        Rect rect = this.c;
        frameLayout.getDrawingRect(rect);
        boolean isEmpty = rect.isEmpty();
        Rect rect2 = this.d;
        if (isEmpty) {
            rect2.set(rect);
        } else {
            rect2.set(rect);
            double d = -rect2.width();
            double d2 = this.a;
            rect2.inset((int) (d * d2), (int) ((-rect2.height()) * d2));
        }
        ef3 ef3Var = ef3.Prerender;
        ef3 ef3Var2 = ef3.Visible;
        ef3 ef3Var3 = ef3.Hidden;
        Rect rect3 = this.b;
        if (dd2Var != null) {
            Rect containerRelativeRect = dd2Var.getContainerRelativeRect();
            if (bq1.L(containerRelativeRect, rect)) {
                ef3Var = ef3Var2;
            } else if (bq1.L(containerRelativeRect, rect2)) {
                rect = rect2;
            } else {
                ef3Var = ef3Var3;
                rect = rect3;
            }
            dd2Var.q(ef3Var, rect);
            int ordinal = ef3Var.ordinal();
            if (ordinal == 0) {
                this.g.add(dd2Var.getVirtualViewID());
                this.h.remove(dd2Var.getVirtualViewID());
                this.i.add(dd2Var.getVirtualViewID());
                return;
            } else if (ordinal == 1) {
                this.g.add(dd2Var.getVirtualViewID());
                this.h.add(dd2Var.getVirtualViewID());
                this.i.remove(dd2Var.getVirtualViewID());
                return;
            } else {
                if (ordinal != 2) {
                    ka1.a();
                    return;
                }
                this.g.remove(dd2Var.getVirtualViewID());
                this.h.remove(dd2Var.getVirtualViewID());
                this.i.remove(dd2Var.getVirtualViewID());
                return;
            }
        }
        z11 z11Var = this.f;
        z11Var.getClass();
        x11 s = z11Var.s(rect, "");
        HashSet hashSet = new HashSet();
        z11.r(z11Var.i, s, hashSet);
        rect2.getClass();
        x11 s2 = z11Var.s(rect2, "");
        HashSet hashSet2 = new HashSet();
        z11.r(z11Var.i, s2, hashSet2);
        Set n0 = mq2.n0(hashSet2, hashSet);
        Set n02 = mq2.n0(hashSet, this.i);
        Set n03 = mq2.n0(n0, this.h);
        Set n04 = mq2.n0(this.g, hashSet2);
        Iterator it = n02.iterator();
        while (it.hasNext()) {
            dd2 o = z11Var.o((String) it.next());
            if (o != null) {
                o.q(ef3Var2, rect);
            }
        }
        Iterator it2 = n03.iterator();
        while (it2.hasNext()) {
            dd2 o2 = z11Var.o((String) it2.next());
            if (o2 != null) {
                o2.q(ef3Var, rect2);
            }
        }
        Iterator it3 = n04.iterator();
        while (it3.hasNext()) {
            dd2 o3 = z11Var.o((String) it3.next());
            if (o3 != null) {
                o3.q(ef3Var3, rect3);
            }
        }
        this.i = hashSet;
        this.h = us.J0(n0);
        this.g = us.J0(hashSet2);
    }
}
