package defpackage;

import com.facebook.soloader.c;
import com.facebook.soloader.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bf extends e {
    public final /* synthetic */ cf h;

    public bf(cf cfVar) {
        this.h = cfVar;
    }

    @Override // com.facebook.soloader.e
    public final u93[] j() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.h.e.iterator();
        while (it.hasNext()) {
            vg0 vg0Var = (vg0) it.next();
            vg0Var.getClass();
            c cVar = new c(vg0Var, vg0Var);
            try {
                ug0[] ug0VarArr = cVar.h;
                if (ug0VarArr == null) {
                    ug0VarArr = cVar.n();
                    cVar.h = ug0VarArr;
                }
                arrayList.addAll(Arrays.asList(ug0VarArr));
                cVar.close();
            } catch (Throwable th) {
                try {
                    cVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return (u93[]) arrayList.toArray(new u93[arrayList.size()]);
    }

    @Override // com.facebook.soloader.e
    public final void m(File file) {
        Iterator it = this.h.e.iterator();
        while (it.hasNext()) {
            vg0 vg0Var = (vg0) it.next();
            vg0Var.getClass();
            c cVar = new c(vg0Var, vg0Var);
            try {
                cVar.m(file);
                cVar.close();
            } catch (Throwable th) {
                try {
                    cVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }
}
