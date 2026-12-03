package defpackage;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qg1 implements View.OnTouchListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ qg1(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                rg1 rg1Var = (rg1) obj;
                og1 og1Var = rg1Var.y;
                Handler handler = rg1Var.C;
                l9 l9Var = rg1Var.G;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && l9Var != null && l9Var.isShowing() && x >= 0 && x < l9Var.getWidth() && y >= 0 && y < l9Var.getHeight()) {
                    handler.postDelayed(og1Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(og1Var);
                }
                return false;
            default:
                if (((Checkable) view).isChecked()) {
                    return ((GestureDetector) obj).onTouchEvent(motionEvent);
                }
                return false;
        }
    }
}
