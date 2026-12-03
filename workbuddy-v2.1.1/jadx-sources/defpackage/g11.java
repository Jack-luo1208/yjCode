package defpackage;

import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.intent.IntentModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g11 implements LifecycleEventListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ g11(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    private final void a() {
    }

    private final void b() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        switch (this.h) {
            case 0:
                break;
            default:
                break;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        switch (this.h) {
            case 0:
                break;
            default:
                break;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        ReactApplicationContext reactApplicationContext;
        List list;
        List list2;
        switch (this.h) {
            case 0:
                reactApplicationContext = ((IntentModule) this.i).getReactApplicationContext();
                reactApplicationContext.removeLifecycleEventListener(this);
                IntentModule intentModule = (IntentModule) this.i;
                synchronized (intentModule) {
                    list = intentModule.pendingOpenURLPromises;
                    ArrayList arrayList = new ArrayList(list);
                    list2 = intentModule.pendingOpenURLPromises;
                    list2.clear();
                    intentModule.initialURLListener = null;
                    Iterator it = arrayList.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        Promise promise = (Promise) it.next();
                        promise.getClass();
                        intentModule.getInitialURL(promise);
                    }
                }
                return;
            default:
                return;
        }
    }
}
