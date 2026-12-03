package com.swmansion.rnscreens.gamma.stack.host;

import android.view.View;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.a21;
import defpackage.dc1;
import defpackage.dw2;
import defpackage.ew2;
import defpackage.fd3;
import defpackage.fw2;
import defpackage.hw2;
import defpackage.n4;
import defpackage.oj2;
import defpackage.pd3;
import defpackage.q32;
import defpackage.t92;
import defpackage.us;
import defpackage.v23;
import defpackage.w82;
import defpackage.ya;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001*B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/host/StackHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Ldw2;", "", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lfd3;", "getDelegate", "()Lfd3;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Ldw2;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Ldw2;Landroid/view/View;I)V", "view", "removeView", "(Ldw2;Landroid/view/View;)V", "removeViewAt", "(Ldw2;I)V", "removeAllViews", "(Ldw2;)V", "getChildAt", "(Ldw2;I)Landroid/view/View;", "getChildCount", "(Ldw2;)I", "onDropViewInstance", "", "needsCustomLayoutForChildren", "()Z", "delegate", "Lfd3;", "Companion", "ew2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = StackHostViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class StackHostViewManager extends ViewGroupManager<dw2> implements pd3 {
    public static final ew2 Companion = new ew2();
    public static final String REACT_CLASS = "RNSStackHost";
    private final fd3 delegate;

    public StackHostViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 23);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(dw2 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof hw2)) {
            ya.i("[RNScreens] Attempt to attach child that is not of type javaClass");
            return;
        }
        hw2 hw2Var = (hw2) child;
        parent.i.add(index, hw2Var);
        hw2Var.setStackHost$react_native_screens_release(new WeakReference<>(parent));
        if (hw2Var.getActivityMode() == fw2.i) {
            dc1 dc1Var = parent.k;
            dc1Var.getClass();
            dc1Var.a.add(new q32(hw2Var));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public dw2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new dw2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(dw2 parent, int index) {
        parent.getClass();
        return (View) us.l0(index, parent.getRenderedScreens$react_native_screens_release());
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(dw2 parent) {
        parent.getClass();
        return parent.getRenderedScreens$react_native_screens_release().size();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.xx0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(dw2 view) {
        view.getClass();
        v23 v23Var = view.h;
        v23Var.getClass();
        UIManager E = a21.E(v23Var);
        if (E == null) {
            w82.r("[RNScreens] UIManager must not be null");
        } else {
            E.removeUIManagerEventListener(view);
            super.onDropViewInstance((StackHostViewManager) view);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public void removeAllViews(dw2 parent) {
        parent.getClass();
        ArrayList arrayList = parent.i;
        Iterator it = us.a0(arrayList).iterator();
        while (true) {
            ListIterator listIterator = ((oj2) it).i;
            if (!listIterator.hasPrevious()) {
                arrayList.clear();
                return;
            }
            parent.a((hw2) listIterator.previous());
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(dw2 parent, View view) {
        parent.getClass();
        view.getClass();
        if (!(view instanceof hw2)) {
            ya.i("[RNScreens] Attempt to attach child that is not of type javaClass");
            return;
        }
        hw2 hw2Var = (hw2) view;
        parent.i.remove(hw2Var);
        parent.a(hw2Var);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(dw2 parent, int index) {
        parent.getClass();
        Object remove = parent.i.remove(index);
        remove.getClass();
        parent.a((hw2) remove);
    }
}
