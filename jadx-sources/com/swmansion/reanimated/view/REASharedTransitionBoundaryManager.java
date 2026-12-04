package com.swmansion.reanimated.view;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.v23;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swmansion/reanimated/view/REASharedTransitionBoundaryManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/swmansion/reanimated/view/REASharedTransitionBoundaryView;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "themedReactContext", "createViewInstance", "(Lv23;)Lcom/swmansion/reanimated/view/REASharedTransitionBoundaryView;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class REASharedTransitionBoundaryManager extends ViewGroupManager<REASharedTransitionBoundaryView> {
    public REASharedTransitionBoundaryManager() {
        super(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public REASharedTransitionBoundaryView createViewInstance(v23 themedReactContext) {
        themedReactContext.getClass();
        return new REASharedTransitionBoundaryView(themedReactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "REASharedTransitionBoundary";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }
}
