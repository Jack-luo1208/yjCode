package defpackage;

import android.view.View;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class g00 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    public /* synthetic */ g00(int i, int i2, Object obj) {
        this.h = i2;
        this.j = obj;
        this.i = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        int i2 = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                h00 h00Var = (h00) obj;
                h00Var.i.remove(Integer.valueOf(i2));
                h00Var.j.remove(Integer.valueOf(i2));
                h00Var.invalidate();
                break;
            case 1:
                Iterator it = ((zu0) obj).a.iterator();
                while (it.hasNext()) {
                    ((av0) it.next()).onHeadlessJsTaskFinish(i2);
                }
                break;
            case 2:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                ReactInstance reactInstance = (ReactInstance) ((WeakReference) obj).get();
                if (reactInstance != null) {
                    reactInstance.e(i2);
                    break;
                }
                break;
            case 3:
                ((zk2) obj).z(i2);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.p.get();
                if (view != null) {
                    sideSheetBehavior.z(i2, view, false);
                    break;
                }
                break;
        }
    }
}
