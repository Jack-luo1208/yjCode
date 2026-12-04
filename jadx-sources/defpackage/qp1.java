package defpackage;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactApplicationContext;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qp1 extends hu0 {
    public final /* synthetic */ NativeAnimatedModule a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp1(ReactApplicationContext reactApplicationContext, NativeAnimatedModule nativeAnimatedModule) {
        super(reactApplicationContext);
        this.a = nativeAnimatedModule;
    }

    @Override // defpackage.hu0
    public final void doFrameGuarded(long j) {
        NativeAnimatedModule nativeAnimatedModule = this.a;
        try {
            nativeAnimatedModule.enqueuedAnimationOnFrame = false;
            yp1 nodesManager = nativeAnimatedModule.getNodesManager();
            if (nodesManager == null) {
                return;
            }
            if (nodesManager.c.size() > 0 || nodesManager.d.size() > 0) {
                nodesManager.m(j);
            }
            nativeAnimatedModule.enqueueFrameCallback();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
