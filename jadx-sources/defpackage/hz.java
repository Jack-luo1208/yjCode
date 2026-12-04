package defpackage;

import android.view.Choreographer;
import android.view.View;
import com.facebook.react.modules.core.JavaTimerManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hz implements Choreographer.FrameCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hz(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.a) {
            case 0:
                iz izVar = (iz) this.b;
                izVar.j0 = false;
                izVar.measure(View.MeasureSpec.makeMeasureSpec(izVar.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(izVar.getHeight(), Integer.MIN_VALUE));
                izVar.layout(izVar.getLeft(), izVar.getTop(), izVar.getRight(), izVar.getBottom());
                break;
            case 1:
                if (!((JavaTimerManager) this.b).o.get() || ((JavaTimerManager) this.b).p.get()) {
                    c41 c41Var = ((JavaTimerManager) this.b).s;
                    if (c41Var != null) {
                        c41Var.i = true;
                    }
                    JavaTimerManager javaTimerManager = (JavaTimerManager) this.b;
                    c41 c41Var2 = new c41(javaTimerManager, j);
                    javaTimerManager.s = c41Var2;
                    javaTimerManager.h.runOnJSQueueThread(c41Var2);
                    ((JavaTimerManager) this.b).j.b(u62.l, this);
                    break;
                }
                break;
            default:
                tm2 tm2Var = (tm2) this.b;
                tm2Var.l = false;
                tm2Var.measure(View.MeasureSpec.makeMeasureSpec(tm2Var.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(tm2Var.getHeight(), 1073741824));
                tm2Var.layout(tm2Var.getLeft(), tm2Var.getTop(), tm2Var.getRight(), tm2Var.getBottom());
                break;
        }
    }
}
