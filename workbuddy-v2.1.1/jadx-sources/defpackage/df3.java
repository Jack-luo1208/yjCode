package defpackage;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.virtual.view.ReactVirtualViewManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class df3 extends o0 {
    @Override // defpackage.o0, defpackage.fd3
    public final void e0(View view, String str, Object obj) {
        BaseViewManager baseViewManager;
        baseViewManager = (BaseViewManager) this.h;
        str.getClass();
        switch (str) {
            case "renderState":
                ((ReactVirtualViewManager) baseViewManager).setRenderState(view, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "initialHidden":
                ((ReactVirtualViewManager) baseViewManager).setInitialHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "removeClippedSubviews":
                ((ReactVirtualViewManager) baseViewManager).setRemoveClippedSubviews(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.e0(view, str, obj);
                break;
        }
    }
}
