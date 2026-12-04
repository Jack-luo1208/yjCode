package com.facebook.react.views.text;

import defpackage.rp2;
import defpackage.vc2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/views/text/SelectableTextViewManager;", "Lcom/facebook/react/views/text/ReactTextViewManager;", "Lvc2;", "reactTextViewManagerCallback", "<init>", "(Lvc2;)V", "", "getName", "()Ljava/lang/String;", "Companion", "rp2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SelectableTextViewManager extends ReactTextViewManager {
    public static final rp2 Companion = new rp2();
    public static final String REACT_CLASS = "RCTSelectableText";

    /* JADX WARN: Multi-variable type inference failed */
    public SelectableTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public SelectableTextViewManager(vc2 vc2Var) {
        super(vc2Var);
    }

    public /* synthetic */ SelectableTextViewManager(vc2 vc2Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : vc2Var);
    }

    @Override // com.facebook.react.views.text.ReactTextViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }
}
