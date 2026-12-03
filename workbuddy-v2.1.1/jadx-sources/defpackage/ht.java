package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ht implements jt {
    public static final /* synthetic */ v91[] o = {ah2.a.d(new cp1(ht.class, "colorScheme", "getColorScheme$react_native_screens_release()Lcom/swmansion/rnscreens/gamma/common/colorscheme/ColorScheme;", 0))};
    public jt i;
    public Integer k;
    public boolean m;
    public q n;
    public final li h = new li(this);
    public int j = 16;
    public final ArrayList l = new ArrayList();

    @Override // defpackage.jt
    public final void a(ht htVar) {
        htVar.getClass();
        this.l.remove(htVar);
    }

    public final void b() {
        int resolvedUiNightMode = getResolvedUiNightMode();
        Integer num = this.k;
        if (num != null && resolvedUiNightMode == num.intValue()) {
            return;
        }
        this.k = Integer.valueOf(resolvedUiNightMode);
        q qVar = this.n;
        if (qVar != null) {
            qVar.invoke(Integer.valueOf(resolvedUiNightMode));
        }
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            ht htVar = (ht) it.next();
            if (htVar.d() == gt.h) {
                htVar.b();
            }
        }
    }

    @Override // defpackage.jt
    public final void c(ht htVar) {
        htVar.getClass();
        this.l.add(htVar);
    }

    public final gt d() {
        v91 v91Var = o[0];
        li liVar = this.h;
        liVar.getClass();
        v91Var.getClass();
        return (gt) liVar.a;
    }

    @Override // defpackage.jt
    public final int getResolvedUiNightMode() {
        int ordinal = d().ordinal();
        if (ordinal == 0) {
            jt jtVar = this.i;
            return jtVar != null ? jtVar.getResolvedUiNightMode() : this.j;
        }
        if (ordinal == 1) {
            return 16;
        }
        if (ordinal == 2) {
            return 32;
        }
        ka1.a();
        return 0;
    }
}
