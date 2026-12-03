package com.facebook.react.views.text;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import defpackage.a03;
import defpackage.ay1;
import defpackage.df1;
import defpackage.ef1;
import defpackage.f00;
import defpackage.f73;
import defpackage.hv1;
import defpackage.ij;
import defpackage.ir0;
import defpackage.ks1;
import defpackage.mx2;
import defpackage.n20;
import defpackage.nc2;
import defpackage.nd1;
import defpackage.ni;
import defpackage.pa3;
import defpackage.pc2;
import defpackage.pi;
import defpackage.qa2;
import defpackage.qi1;
import defpackage.ra2;
import defpackage.rc2;
import defpackage.rf2;
import defpackage.sc2;
import defpackage.st2;
import defpackage.t92;
import defpackage.tc2;
import defpackage.tc3;
import defpackage.ub2;
import defpackage.uc2;
import defpackage.uj1;
import defpackage.v23;
import defpackage.vc2;
import defpackage.xx0;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001sB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001b\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b!\u0010\u0013J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J)\u0010)\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0017\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J7\u00107\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u0002022\u0006\u00106\u001a\u000202H\u0016¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010<\u001a\u00020\"H\u0007¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010?\u001a\u000202H\u0007¢\u0006\u0004\b@\u0010AJ!\u0010C\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010B\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bC\u0010;J\u001f\u0010E\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\"H\u0007¢\u0006\u0004\bE\u0010>J\u001f\u0010H\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010G\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010J\u001a\u00020FH\u0007¢\u0006\u0004\bK\u0010IJ!\u0010M\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bM\u0010;J\u001f\u0010O\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\"H\u0007¢\u0006\u0004\bO\u0010>J!\u0010Q\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010P\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bT\u0010;J'\u0010W\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010U\u001a\u0002022\u0006\u0010V\u001a\u00020FH\u0007¢\u0006\u0004\bW\u0010XJ!\u0010Z\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010Y\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bZ\u0010;J'\u0010\\\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010U\u001a\u0002022\u0006\u0010[\u001a\u00020FH\u0007¢\u0006\u0004\b\\\u0010XJ)\u0010]\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010U\u001a\u0002022\b\u0010P\u001a\u0004\u0018\u000102H\u0007¢\u0006\u0004\b]\u0010^J\u001f\u0010`\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010_\u001a\u00020\"H\u0007¢\u0006\u0004\b`\u0010>J\u001f\u0010b\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010a\u001a\u00020\"H\u0007¢\u0006\u0004\bb\u0010>J!\u0010d\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010c\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\bd\u0010;J'\u0010g\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bg\u0010hJ\u001f\u0010l\u001a\u00020k2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bl\u0010mR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010\b¨\u0006t"}, d2 = {"Lcom/facebook/react/views/text/ReactTextViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lpc2;", "Lnd1;", "Lxx0;", "Lvc2;", "reactTextViewManagerCallback", "<init>", "(Lvc2;)V", "Lv23;", "reactContext", "view", "prepareToRecycleView", "(Lv23;Lpc2;)Lpc2;", "", "getName", "()Ljava/lang/String;", "", "updateViewAccessibility", "(Lpc2;)V", "context", "createViewInstance", "(Lv23;)Lpc2;", "", "extraData", "updateExtraData", "(Lpc2;Ljava/lang/Object;)V", "createShadowNodeInstance", "()Lnd1;", "(Lvc2;)Lnd1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "onAfterUpdateTransaction", "", "needsCustomLayoutForChildren", "()Z", "Lub2;", "props", "Lmx2;", "stateWrapper", "updateState", "(Lpc2;Lub2;Lmx2;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "", "left", "top", "right", "bottom", "setPadding", "(Lpc2;IIII)V", "overflow", "setOverflow", "(Lpc2;Ljava/lang/String;)V", "accessible", "setAccessible", "(Lpc2;Z)V", "numberOfLines", "setNumberOfLines", "(Lpc2;I)V", "ellipsizeMode", "setEllipsizeMode", "adjustsFontSizeToFit", "setAdjustFontSizeToFit", "", "fontSize", "setFontSize", "(Lpc2;F)V", "letterSpacing", "setLetterSpacing", "textAlignVertical", "setTextAlignVertical", "isSelectable", "setSelectable", "color", "setSelectionColor", "(Lpc2;Ljava/lang/Integer;)V", "frequency", "setAndroidHyphenationFrequency", "index", "borderRadius", "setBorderRadius", "(Lpc2;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lpc2;ILjava/lang/Integer;)V", "includepad", "setIncludeFontPadding", "disabled", "setDisabled", "type", "setDataDetectorType", "Lmj1;", "state", "getReactTextUpdate", "(Lpc2;Lub2;Lmj1;)Ljava/lang/Object;", "Lcom/facebook/react/views/text/PreparedLayout;", "preparedLayout", "Lnc2;", "getReactTextUpdateFromPreparedLayout", "(Lpc2;Lcom/facebook/react/views/text/PreparedLayout;)Lnc2;", "Lvc2;", "getReactTextViewManagerCallback", "()Lvc2;", "setReactTextViewManagerCallback", "Companion", "tc2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "RCTText")
/* loaded from: classes.dex */
public class ReactTextViewManager extends BaseViewManager<pc2, nd1> implements xx0, vc2 {
    public static final tc2 Companion = new tc2();
    public static final String REACT_CLASS = "RCTText";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private vc2 reactTextViewManagerCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public ReactTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ReactTextViewManager(vc2 vc2Var) {
        this.reactTextViewManagerCallback = vc2Var;
        if (ir0.d.enableViewRecyclingForText()) {
            setupViewRecycling();
        }
    }

    public /* synthetic */ ReactTextViewManager(vc2 vc2Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : vc2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008a, code lost:
    
        if (r4 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        r9 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008f, code lost:
    
        if (r4 != false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object getReactTextUpdate(defpackage.pc2 r13, defpackage.ub2 r14, defpackage.mj1 r15) {
        /*
            r12 = this;
            r0 = 0
            mj1 r1 = r15.e(r0)
            r2 = 1
            mj1 r15 = r15.e(r2)
            yz r3 = defpackage.m23.a
            android.content.Context r3 = r13.getContext()
            android.content.res.AssetManager r3 = r3.getAssets()
            r3.getClass()
            android.content.Context r4 = r13.getContext()
            r4.getClass()
            int r4 = defpackage.m83.x(r4)
            vc2 r12 = r12.reactTextViewManagerCallback
            r5 = 0
            android.text.Spannable r7 = defpackage.m23.h(r3, r4, r1, r12, r5)
            r13.setSpanned(r7)
            r12 = 6
            double r3 = r15.getDouble(r12)
            float r12 = (float) r3
            r13.setMinimumFontSize(r12)
            r13.setPreparedLayout(r5)
            r12 = 2
            java.lang.String r15 = r15.getString(r12)
            if (r15 != 0) goto L41
        L3f:
            r10 = r2
            goto L54
        L41:
            java.lang.String r3 = "simple"
            boolean r3 = r15.equals(r3)
            if (r3 == 0) goto L4b
            r10 = r0
            goto L54
        L4b:
            java.lang.String r3 = "balanced"
            boolean r15 = r15.equals(r3)
            if (r15 == 0) goto L3f
            r10 = r12
        L54:
            int r15 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            if (r15 >= r3) goto L5c
            r13 = r0
            goto L60
        L5c:
            int r13 = defpackage.vz.b(r13)
        L60:
            nc2 r6 = new nc2
            java.lang.String r4 = defpackage.m23.j(r1)
            android.text.Layout$Alignment r1 = defpackage.m23.i(r1, r7, r4)
            android.text.TextDirectionHeuristic r4 = android.text.TextDirectionHeuristics.FIRSTSTRONG_LTR
            int r8 = r7.length()
            boolean r4 = r4.isRtl(r7, r0, r8)
            int[] r8 = defpackage.l23.a
            int r1 = r1.ordinal()
            r1 = r8[r1]
            r8 = 5
            r9 = 3
            if (r1 == r2) goto L8f
            if (r1 == r12) goto L8a
            if (r1 != r9) goto L86
            r9 = r2
            goto L92
        L86:
            defpackage.ka1.a()
            return r5
        L8a:
            if (r4 == 0) goto L8d
            goto L92
        L8d:
            r9 = r8
            goto L92
        L8f:
            if (r4 == 0) goto L92
            goto L8d
        L92:
            r14.getClass()
            com.facebook.react.bridge.ReadableMap r12 = r14.a
            java.lang.String r14 = "textAlign"
            boolean r1 = r12.hasKey(r14)
            if (r1 != 0) goto La1
            r11 = r13
            goto Lb2
        La1:
            java.lang.String r12 = r12.getString(r14)
            java.lang.String r13 = "justify"
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto Lb1
            if (r15 < r3) goto Lb1
            r11 = r2
            goto Lb2
        Lb1:
            r11 = r0
        Lb2:
            r8 = -1
            r6.<init>(r7, r8, r9, r10, r11)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextViewManager.getReactTextUpdate(pc2, ub2, mj1):java.lang.Object");
    }

    private final nc2 getReactTextUpdateFromPreparedLayout(pc2 view, PreparedLayout preparedLayout) {
        Layout layout = preparedLayout.a;
        CharSequence text = layout.getText();
        text.getClass();
        Spannable spannableString = text instanceof Spannable ? (Spannable) text : new SpannableString(text);
        view.setSpanned(spannableString);
        view.setPreparedLayout(preparedLayout);
        int i = uc2.a[layout.getAlignment().ordinal()];
        return new nc2(spannableString, -1, i != 1 ? i != 2 ? 8388611 : 8388613 : 1, preparedLayout.e, preparedLayout.f);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public nd1 createShadowNodeInstance() {
        return new nd1();
    }

    public final nd1 createShadowNodeInstance(vc2 reactTextViewManagerCallback) {
        return new nd1();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public pc2 createViewInstance(v23 context) {
        context.getClass();
        pc2 pc2Var = new pc2(context, null);
        pc2Var.x = hv1.i;
        pc2Var.m();
        return pc2Var;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(uj1.k0(new Pair("topTextLayout", st2.r("registrationName", "onTextLayout"))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTText";
    }

    public final vc2 getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<nd1> getShadowNodeClass() {
        return nd1.class;
    }

    @Override // defpackage.xx0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(pc2 view) {
        view.getClass();
        super.onAfterUpdateTransaction((ReactTextViewManager) view);
        view.setEllipsize((view.o == Integer.MAX_VALUE || view.q) ? null : view.p);
    }

    @Override // defpackage.vc2
    public void onPostProcessSpannable(Spannable text) {
        text.getClass();
        vc2 vc2Var = this.reactTextViewManagerCallback;
        if (vc2Var != null) {
            vc2Var.onPostProcessSpannable(text);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public pc2 prepareToRecycleView(v23 reactContext, pc2 view) {
        reactContext.getClass();
        view.getClass();
        pc2 pc2Var = (pc2) super.prepareToRecycleView(reactContext, (v23) view);
        if (pc2Var != null) {
            pc2Var.n();
            setSelectionColor(pc2Var, null);
        }
        return pc2Var;
    }

    @qa2(name = "accessible")
    public final void setAccessible(pc2 view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @qa2(name = "adjustsFontSizeToFit")
    public final void setAdjustFontSizeToFit(pc2 view, boolean adjustsFontSizeToFit) {
        view.getClass();
        view.setAdjustFontSizeToFit(adjustsFontSizeToFit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r4.equals("none") == false) goto L21;
     */
    @defpackage.qa2(name = "android_hyphenationFrequency")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setAndroidHyphenationFrequency(defpackage.pc2 r3, java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            r2 = 0
            if (r4 == 0) goto L4d
            int r0 = r4.hashCode()
            r1 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r0 == r1) goto L31
            r1 = 3154575(0x30228f, float:4.420501E-39)
            if (r0 == r1) goto L23
            r1 = 3387192(0x33af38, float:4.746467E-39)
            if (r0 == r1) goto L1a
            goto L39
        L1a:
            java.lang.String r0 = "none"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4d
            goto L39
        L23:
            java.lang.String r0 = "full"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2c
            goto L39
        L2c:
            r2 = 2
            r3.setHyphenationFrequency(r2)
            return
        L31:
            java.lang.String r0 = "normal"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L48
        L39:
            java.lang.String r0 = "Invalid android_hyphenationFrequency: "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            defpackage.wg0.t(r0, r4)
            r3.setHyphenationFrequency(r2)
            return
        L48:
            r2 = 1
            r3.setHyphenationFrequency(r2)
            return
        L4d:
            r3.setHyphenationFrequency(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextViewManager.setAndroidHyphenationFrequency(pc2, java.lang.String):void");
    }

    @ra2(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(pc2 view, int index, Integer color) {
        view.getClass();
        f00.b0(view, qi1.values()[index], color);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(pc2 view, int index, float borderRadius) {
        view.getClass();
        f00.c0(view, ni.values()[index], Float.isNaN(borderRadius) ? null : new df1(borderRadius, ef1.h));
    }

    @qa2(name = "borderStyle")
    public final void setBorderStyle(pc2 view, String borderStyle) {
        pi k;
        view.getClass();
        if (borderStyle == null) {
            k = null;
        } else {
            pi.h.getClass();
            k = ks1.k(borderStyle);
        }
        f00.d0(view, k);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public final void setBorderWidth(pc2 view, int index, float width) {
        view.getClass();
        f00.e0(view, qi1.values()[index], Float.valueOf(width));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @qa2(name = "dataDetectorType")
    public final void setDataDetectorType(pc2 view, String type) {
        view.getClass();
        if (type != null) {
            switch (type.hashCode()) {
                case -1192969641:
                    if (type.equals("phoneNumber")) {
                        view.setLinkifyMask(4);
                        return;
                    }
                    break;
                case 96673:
                    if (type.equals("all")) {
                        view.setLinkifyMask(15);
                        return;
                    }
                    break;
                case 3321850:
                    if (type.equals("link")) {
                        view.setLinkifyMask(1);
                        return;
                    }
                    break;
                case 96619420:
                    if (type.equals("email")) {
                        view.setLinkifyMask(2);
                        return;
                    }
                    break;
            }
        }
        view.setLinkifyMask(0);
    }

    @qa2(defaultBoolean = false, name = "disabled")
    public final void setDisabled(pc2 view, boolean disabled) {
        view.getClass();
        view.setEnabled(!disabled);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r2.equals("tail") == false) goto L22;
     */
    @defpackage.qa2(name = "ellipsizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setEllipsizeMode(defpackage.pc2 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L52
            int r0 = r2.hashCode()
            switch(r0) {
                case -1074341483: goto L33;
                case 3056464: goto L25;
                case 3198432: goto L16;
                case 3552336: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L3b
        Ld:
            java.lang.String r0 = "tail"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L52
            goto L3b
        L16:
            java.lang.String r0 = "head"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1f
            goto L3b
        L1f:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.START
            r1.setEllipsizeLocation(r0)
            return
        L25:
            java.lang.String r0 = "clip"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2e
            goto L3b
        L2e:
            r0 = 0
            r1.setEllipsizeLocation(r0)
            return
        L33:
            java.lang.String r0 = "middle"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4c
        L3b:
            java.lang.String r0 = "Invalid ellipsizeMode: "
            java.lang.String r0 = r0.concat(r2)
            java.lang.String r2 = "ReactNative"
            defpackage.wg0.t(r2, r0)
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r1.setEllipsizeLocation(r0)
            return
        L4c:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.MIDDLE
            r1.setEllipsizeLocation(r0)
            return
        L52:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r1.setEllipsizeLocation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextViewManager.setEllipsizeMode(pc2, java.lang.String):void");
    }

    @qa2(name = "fontSize")
    public final void setFontSize(pc2 view, float fontSize) {
        view.getClass();
        view.setFontSize(fontSize);
    }

    @qa2(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(pc2 view, boolean includepad) {
        view.getClass();
        view.setIncludeFontPadding(includepad);
    }

    @qa2(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(pc2 view, float letterSpacing) {
        view.getClass();
        view.setLetterSpacing(letterSpacing);
    }

    @qa2(defaultInt = Integer.MAX_VALUE, name = "numberOfLines")
    public final void setNumberOfLines(pc2 view, int numberOfLines) {
        view.getClass();
        view.setNumberOfLines(numberOfLines);
    }

    @qa2(name = "overflow")
    public final void setOverflow(pc2 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
        hv1 overflow2 = view.getOverflow();
        overflow2.getClass();
        n20.e0(view, ay1.l, overflow2);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(pc2 view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    public final void setReactTextViewManagerCallback(vc2 vc2Var) {
        this.reactTextViewManagerCallback = vc2Var;
    }

    @qa2(name = "selectable")
    public final void setSelectable(pc2 view, boolean isSelectable) {
        view.getClass();
        view.setTextIsSelectable(isSelectable);
    }

    @qa2(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(pc2 view, Integer color) {
        int s;
        view.getClass();
        if (color != null) {
            s = color.intValue();
        } else {
            Context context = view.getContext();
            context.getClass();
            s = ij.s(context);
        }
        view.setHighlightColor(s);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r3.equals("auto") == false) goto L22;
     */
    @defpackage.qa2(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlignVertical(defpackage.pc2 r2, java.lang.String r3) {
        /*
            r1 = this;
            r2.getClass()
            r1 = 0
            if (r3 == 0) goto L52
            int r0 = r3.hashCode()
            switch(r0) {
                case -1383228885: goto L35;
                case -1364013995: goto L26;
                case 115029: goto L17;
                case 3005871: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L3d
        Le:
            java.lang.String r0 = "auto"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L52
            goto L3d
        L17:
            java.lang.String r0 = "top"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L20
            goto L3d
        L20:
            r1 = 48
            r2.setGravityVertical(r1)
            return
        L26:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L2f
            goto L3d
        L2f:
            r1 = 16
            r2.setGravityVertical(r1)
            return
        L35:
            java.lang.String r0 = "bottom"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
        L3d:
            java.lang.String r0 = "Invalid textAlignVertical: "
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ReactNative"
            defpackage.wg0.t(r0, r3)
            r2.setGravityVertical(r1)
            return
        L4c:
            r1 = 80
            r2.setGravityVertical(r1)
            return
        L52:
            r2.setGravityVertical(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextViewManager.setTextAlignVertical(pc2, java.lang.String):void");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(pc2 view, Object extraData) {
        view.getClass();
        extraData.getClass();
        a03 a03Var = new a03("ReactTextViewManager.updateExtraData");
        try {
            nc2 nc2Var = (nc2) extraData;
            Spannable spannable = nc2Var.a;
            view.setText(nc2Var);
            rc2 rc2Var = new rc2(spannable);
            if (rc2Var.a.size() <= 0) {
                rc2Var = null;
            }
            view.setTag(R.id.accessibility_links, rc2Var);
            int i = sc2.y;
            tc3.p(view, new sc2(view.getImportantForAccessibility(), view, view.isFocusable()));
            pa3.g(a03Var, null);
        } finally {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(pc2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        a03 a03Var = new a03("ReactTextViewManager.updateState");
        try {
            rf2 rf2Var = stateWrapper instanceof rf2 ? (rf2) stateWrapper : null;
            Object stateDataReference = rf2Var != null ? rf2Var.getStateDataReference() : null;
            if (stateDataReference instanceof PreparedLayout) {
                nc2 reactTextUpdateFromPreparedLayout = getReactTextUpdateFromPreparedLayout(view, (PreparedLayout) stateDataReference);
                pa3.g(a03Var, null);
                return reactTextUpdateFromPreparedLayout;
            }
            ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
            Object reactTextUpdate = stateDataMapBuffer != null ? getReactTextUpdate(view, props, stateDataMapBuffer) : null;
            pa3.g(a03Var, null);
            return reactTextUpdate;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                pa3.g(a03Var, th);
                throw th2;
            }
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void updateViewAccessibility(pc2 view) {
        view.getClass();
        int i = sc2.y;
        f73.V(view.getImportantForAccessibility(), view, view.isFocusable());
    }
}
