package defpackage;

import android.content.res.AssetManager;
import com.facebook.react.bridge.JSBundleLoaderDelegate;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.ComponentNameResolver;
import java.util.HashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g92 implements ComponentNameResolver, JSBundleLoaderDelegate {
    public final /* synthetic */ ReactInstance a;

    public /* synthetic */ g92(ReactInstance reactInstance) {
        this.a = reactInstance;
    }

    @Override // com.facebook.react.uimanager.ComponentNameResolver
    public String[] getComponentNames() {
        HashSet x = this.a.d.x();
        if (!x.isEmpty()) {
            return (String[]) x.toArray(new String[0]);
        }
        int i = ReactInstance.h;
        wg0.g("ReactInstance", "No ViewManager names found");
        return new String[0];
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadScriptFromAssets(AssetManager assetManager, String str, boolean z) {
        assetManager.getClass();
        str.getClass();
        ReactInstance reactInstance = this.a;
        reactInstance.a.b.set(str);
        reactInstance.loadJSBundleFromAssets(assetManager, str);
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadScriptFromFile(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        ReactInstance reactInstance = this.a;
        reactInstance.a.b.set(str2);
        reactInstance.loadJSBundleFromFile(str, str2);
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void loadSplitBundleFromFile(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.loadJSBundleFromFile(str, str2);
    }

    @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
    public void setSourceURLs(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.a.b.set(str);
    }
}
