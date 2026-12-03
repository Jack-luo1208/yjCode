package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vb3 {
    public VelocityTracker a;
    public float b;
    public float c;

    public final void a(MotionEvent motionEvent) {
        if (this.a == null) {
            this.a = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action == 1 || action == 3) {
                velocityTracker.computeCurrentVelocity(1);
                this.b = velocityTracker.getXVelocity();
                this.c = velocityTracker.getYVelocity();
                velocityTracker.recycle();
                this.a = null;
            }
        }
    }
}
