package com.facebook.yoga;

import defpackage.fj3;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0014\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/facebook/yoga/YogaNodeJNIBase;", "", "", "width", "", "widthMode", "height", "heightMode", "", "measure", "(FIFI)J", "measureMinContent", "baseline", "(FF)F", "newNode", "childIndex", "replaceChild", "(Lcom/facebook/yoga/YogaNodeJNIBase;I)J", "", "arr", "[F", "mLayoutDirection", "I", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class YogaNodeJNIBase implements Cloneable {
    private float[] arr;
    public fj3 h;
    public long i;
    private int mLayoutDirection;

    private final long replaceChild(YogaNodeJNIBase newNode, int childIndex) {
        throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
    }

    public final float baseline(float width, float height) {
        throw new IllegalStateException("Baseline function isn't defined!");
    }

    public Object clone() {
        return super.clone();
    }

    public final long measure(float width, int widthMode, float height, int heightMode) {
        throw new IllegalStateException("Measure function isn't defined!");
    }

    public final long measureMinContent(float width, int widthMode, float height, int heightMode) {
        throw new IllegalStateException("Min-content measure function isn't defined!");
    }
}
