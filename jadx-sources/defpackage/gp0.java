package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gp0 extends AnimationSet implements Runnable {
    public final ViewGroup h;
    public final View i;
    public boolean j;
    public boolean k;
    public boolean l;

    public gp0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.l = true;
        this.h = viewGroup;
        this.i = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.l = true;
        if (this.j) {
            return !this.k;
        }
        if (!super.getTransformation(j, transformation)) {
            this.j = true;
            vu1.a(this.h, this);
        }
        return true;
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.l = true;
        if (this.j) {
            return !this.k;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.j = true;
            vu1.a(this.h, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.j;
        ViewGroup viewGroup = this.h;
        if (z || !this.l) {
            viewGroup.endViewTransition(this.i);
            this.k = true;
        } else {
            this.l = false;
            viewGroup.post(this);
        }
    }
}
