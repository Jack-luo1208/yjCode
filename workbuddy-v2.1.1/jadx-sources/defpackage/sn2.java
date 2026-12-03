package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.WritableNativeMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sn2 extends yg0 {
    public int m;
    public int n;
    public boolean o;
    public rn2 p;
    public boolean q;

    public final on2 getConfig() {
        ViewParent parent = getParent();
        iz izVar = parent instanceof iz ? (iz) parent : null;
        if (izVar != null) {
            return izVar.getConfig();
        }
        return null;
    }

    public final rn2 getType() {
        return this.p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.o) {
                float G = wu1.G(this, i5);
                float G2 = wu1.G(this, i6);
                float G3 = wu1.G(this, i);
                float G4 = wu1.G(this, i2);
                if (Math.abs(this.i - G) >= 0.9f || Math.abs(this.j - G2) >= 0.9f || Math.abs(this.k - G3) >= 0.9f || Math.abs(this.l - G4) >= 0.9f) {
                    this.i = G;
                    this.j = G2;
                    this.k = G3;
                    this.l = G4;
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putDouble("frameWidth", G);
                    writableNativeMap.putDouble("frameHeight", G2);
                    writableNativeMap.putDouble("contentOffsetX", G3);
                    writableNativeMap.putDouble("contentOffsetY", G4);
                    mx2 mx2Var = this.h;
                    if (mx2Var != null) {
                        mx2Var.updateState(writableNativeMap);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            this.m = View.MeasureSpec.getSize(i);
            this.n = View.MeasureSpec.getSize(i2);
            this.o = true;
            Object parent = getParent();
            if (parent != null) {
                forceLayout();
                ((View) parent).requestLayout();
            }
        }
        setMeasuredDimension(this.m, this.n);
    }

    public final void setHiddenBySearchBar$react_native_screens_release(boolean z) {
        this.q = z;
        super.setVisibility(z ? 8 : 0);
    }

    public final void setType(rn2 rn2Var) {
        rn2Var.getClass();
        this.p = rn2Var;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (!this.q || i == 8) {
            super.setVisibility(i);
        }
    }
}
