package expo.modules.kotlin.views;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import defpackage.al0;
import defpackage.ed3;
import defpackage.ju;
import defpackage.mg0;
import defpackage.mx2;
import defpackage.qd3;
import defpackage.qj1;
import defpackage.tj1;
import defpackage.ub2;
import defpackage.v23;
import defpackage.xa;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010\u001bJ\u001b\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030 H\u0016¢\u0006\u0004\b!\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lexpo/modules/kotlin/views/SimpleViewManagerWrapper;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Landroid/view/View;", "", "Lqd3;", "viewWrapperDelegate", "<init>", "(Lqd3;)V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Landroid/view/View;", "viewToUpdate", "Lub2;", "props", "", "updateProperties", "(Landroid/view/View;Lub2;)V", "view", "Lmx2;", "stateWrapper", "updateState", "(Landroid/view/View;Lub2;Lmx2;)Ljava/lang/Object;", "onAfterUpdateTransaction", "(Landroid/view/View;)V", "", "getNativeProps", "()Ljava/util/Map;", "onDropViewInstance", "", "getExportedCustomDirectEventTypeConstants", "Lqd3;", "getViewWrapperDelegate", "()Lqd3;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SimpleViewManagerWrapper extends SimpleViewManager<View> {
    private final qd3 viewWrapperDelegate;

    public SimpleViewManagerWrapper(qd3 qd3Var) {
        qd3Var.getClass();
        this.viewWrapperDelegate = qd3Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public View createViewInstance(v23 reactContext) {
        reactContext.getClass();
        qd3 viewWrapperDelegate = getViewWrapperDelegate();
        viewWrapperDelegate.getClass();
        ed3 ed3Var = viewWrapperDelegate.b;
        xa b = viewWrapperDelegate.a.a.b();
        ed3Var.getClass();
        return (View) ed3Var.a.invoke(reactContext, b);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        qj1 a = getViewWrapperDelegate().a();
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        return exportedCustomDirectEventTypeConstants != null ? tj1.p0(exportedCustomDirectEventTypeConstants, a) : a;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ViewManagerAdapter_".concat(getViewWrapperDelegate().b());
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, String> getNativeProps() {
        Map<String, String> nativeProps = super.getNativeProps();
        for (Map.Entry entry : getViewWrapperDelegate().b.c.entrySet()) {
            String str = (String) entry.getKey();
            ju juVar = (ju) entry.getValue();
            nativeProps.getClass();
            nativeProps.put(str, juVar.b.a.a.a().toString());
        }
        nativeProps.getClass();
        return nativeProps;
    }

    public qd3 getViewWrapperDelegate() {
        return this.viewWrapperDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(View view) {
        view.getClass();
        super.onAfterUpdateTransaction(view);
        getViewWrapperDelegate().d(view);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(View view) {
        view.getClass();
        super.onDropViewInstance(view);
        getViewWrapperDelegate().c(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateProperties(View viewToUpdate, ub2 props) {
        viewToUpdate.getClass();
        props.getClass();
        ReadableMap readableMap = props.a;
        readableMap.getClass();
        ArrayList e = getViewWrapperDelegate().e(viewToUpdate, readableMap);
        getViewWrapperDelegate().getClass();
        super.updateProperties(viewToUpdate, new ub2(new al0(readableMap, e)));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(View view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        mg0 mg0Var = view instanceof mg0 ? (mg0) view : null;
        if (mg0Var != null) {
            mg0Var.setStateWrapper(stateWrapper);
        }
        getViewWrapperDelegate().getClass();
        return null;
    }
}
