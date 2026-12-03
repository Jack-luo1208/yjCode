package defpackage;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class k01 implements View.OnTouchListener {
    public final Dialog h;
    public final int i;
    public final int j;
    public final int k;

    public k01(Dialog dialog, Rect rect) {
        this.h = dialog;
        this.i = rect.left;
        this.j = rect.top;
        this.k = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View findViewById = view.findViewById(R.id.content);
        int left = findViewById.getLeft() + this.i;
        int width = findViewById.getWidth() + left;
        if (new RectF(left, findViewById.getTop() + this.j, width, findViewById.getHeight() + r4).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            obtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            obtain.setAction(0);
            float f = (-this.k) - 1;
            obtain.setLocation(f, f);
        }
        view.performClick();
        return this.h.onTouchEvent(obtain);
    }
}
