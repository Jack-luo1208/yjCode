package defpackage;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class lo0 implements tw {
    public final ArrayList h = new ArrayList(2);

    public final synchronized void a(tw twVar) {
        this.h.add(twVar);
    }

    @Override // defpackage.tw
    public final synchronized void b(String str) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            try {
                tw twVar = (tw) this.h.get(i);
                if (twVar != null) {
                    twVar.b(str);
                }
            } catch (Exception e) {
                c("InternalListener exception in onRelease", e);
            }
        }
    }

    public final synchronized void c(String str, Exception exc) {
        Log.e("FdingControllerListener", str, exc);
    }

    @Override // defpackage.tw
    public final void d(String str, Object obj) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                tw twVar = (tw) arrayList.get(i);
                if (twVar != null) {
                    twVar.d(str, obj);
                }
            } catch (Exception e) {
                c("InternalListener exception in onIntermediateImageSet", e);
            }
        }
    }

    @Override // defpackage.tw
    public final synchronized void i(String str, Object obj) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            try {
                tw twVar = (tw) this.h.get(i);
                if (twVar != null) {
                    twVar.i(str, obj);
                }
            } catch (Exception e) {
                c("InternalListener exception in onSubmit", e);
            }
        }
    }

    @Override // defpackage.tw
    public final synchronized void j(String str, Object obj, Animatable animatable) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            try {
                tw twVar = (tw) this.h.get(i);
                if (twVar != null) {
                    twVar.j(str, obj, animatable);
                }
            } catch (Exception e) {
                c("InternalListener exception in onFinalImageSet", e);
            }
        }
    }

    @Override // defpackage.tw
    public final synchronized void k(String str, Throwable th) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            try {
                tw twVar = (tw) this.h.get(i);
                if (twVar != null) {
                    twVar.k(str, th);
                }
            } catch (Exception e) {
                c("InternalListener exception in onIntermediateImageFailed", e);
            }
        }
    }

    @Override // defpackage.tw
    public final synchronized void r(String str, Throwable th) {
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            try {
                tw twVar = (tw) this.h.get(i);
                if (twVar != null) {
                    twVar.r(str, th);
                }
            } catch (Exception e) {
                c("InternalListener exception in onFailure", e);
            }
        }
    }
}
