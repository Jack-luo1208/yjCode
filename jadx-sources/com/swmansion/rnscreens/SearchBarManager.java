package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.fd3;
import defpackage.mo2;
import defpackage.n4;
import defpackage.pd3;
import defpackage.t92;
import defpackage.tj1;
import defpackage.to2;
import defpackage.v23;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J!\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b!\u0010\u0015J!\u0010#\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b#\u0010\u0015J!\u0010$\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b$\u0010\u001dJ!\u0010%\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b%\u0010\u001dJ!\u0010&\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010\u001dJ\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0016H\u0016¢\u0006\u0004\b(\u0010\u0019J\u001b\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020*0)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b-\u0010\u0012J\u0019\u0010.\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b.\u0010\u0012J\u0019\u0010/\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b/\u0010\u0012J!\u00101\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u00100\u001a\u00020\u0016H\u0016¢\u0006\u0004\b1\u0010\u0019J#\u00103\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00102\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b3\u0010\u0015J\u0019\u00104\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b4\u0010\u0012J!\u00105\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b5\u0010\u0015J\u001f\u00107\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u00106\u001a\u00020\u0016H\u0016¢\u0006\u0004\b7\u0010\u0019J!\u00108\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u00106\u001a\u00020\u0016H\u0016¢\u0006\u0004\b8\u0010\u0019J#\u00109\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b9\u0010\u0015J#\u0010:\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b:\u0010\u0015J#\u0010;\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b;\u0010\u0015J#\u0010<\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u00106\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b<\u0010\u001dR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/swmansion/rnscreens/SearchBarManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lto2;", "<init>", "()V", "Lfd3;", "getDelegate", "()Lfd3;", "", "getName", "()Ljava/lang/String;", "Lv23;", "context", "createViewInstance", "(Lv23;)Lto2;", "view", "", "onAfterUpdateTransaction", "(Lto2;)V", "autoCapitalize", "setAutoCapitalize", "(Lto2;Ljava/lang/String;)V", "", "autoFocus", "setAutoFocus", "(Lto2;Z)V", "", "color", "setBarTintColor", "(Lto2;Ljava/lang/Integer;)V", "disableBackButtonOverride", "setDisableBackButtonOverride", "inputType", "setInputType", "placeholder", "setPlaceholder", "setTextColor", "setHeaderIconColor", "setHintTextColor", "shouldShowHintSearchIcon", "setShouldShowHintSearchIcon", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "blur", "focus", "clearText", "flag", "toggleCancelButton", "text", "setText", "cancelSearch", "setPlacement", "value", "setAllowToolbarIntegration", "setHideWhenScrolling", "setObscureBackground", "setHideNavigationBar", "setCancelButtonText", "setTintColor", "delegate", "Lfd3;", "Companion", "mo2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = SearchBarManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class SearchBarManager extends ViewGroupManager<to2> implements pd3 {
    public static final mo2 Companion = new mo2();
    public static final String REACT_CLASS = "RNSSearchBar";
    private final fd3 delegate;

    public SearchBarManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 20);
    }

    public /* bridge */ void blur(View view) {
        blur((to2) view);
    }

    public void blur(to2 view) {
        if (view != null) {
            view.t();
        }
    }

    public /* bridge */ void cancelSearch(View view) {
        cancelSearch((to2) view);
    }

    public void cancelSearch(to2 view) {
        if (view != null) {
            view.u();
        }
    }

    public /* bridge */ void clearText(View view) {
        clearText((to2) view);
    }

    public void clearText(to2 view) {
        if (view != null) {
            view.v();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public to2 createViewInstance(v23 context) {
        context.getClass();
        return new to2(context);
    }

    public /* bridge */ void focus(View view) {
        focus((to2) view);
    }

    public void focus(to2 view) {
        if (view != null) {
            view.w();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return tj1.m0(new Pair("topSearchBlur", tj1.m0(new Pair("registrationName", "onSearchBlur"))), new Pair("topChangeText", tj1.m0(new Pair("registrationName", "onChangeText"))), new Pair("topClose", tj1.m0(new Pair("registrationName", "onClose"))), new Pair("topSearchFocus", tj1.m0(new Pair("registrationName", "onSearchFocus"))), new Pair("topOpen", tj1.m0(new Pair("registrationName", "onOpen"))), new Pair("topSearchButtonPress", tj1.m0(new Pair("registrationName", "onSearchButtonPress"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(to2 view) {
        view.getClass();
        super.onAfterUpdateTransaction((SearchBarManager) view);
        view.z();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setAllowToolbarIntegration(View view, boolean z) {
        setAllowToolbarIntegration((to2) view, z);
    }

    public void setAllowToolbarIntegration(to2 view, boolean value) {
        view.getClass();
    }

    public /* bridge */ void setAutoCapitalize(View view, String str) {
        setAutoCapitalize((to2) view, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r2.equals("none") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r2.equals("systemDefault") != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setAutoCapitalize(defpackage.to2 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L46
            int r0 = r2.hashCode()
            switch(r0) {
                case -721225454: goto L37;
                case 3387192: goto L2e;
                case 113318569: goto L23;
                case 490141296: goto L18;
                case 1245424234: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L40
        Ld:
            java.lang.String r0 = "characters"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            no2 r0 = defpackage.no2.k
            goto L48
        L18:
            java.lang.String r0 = "sentences"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            no2 r0 = defpackage.no2.j
            goto L48
        L23:
            java.lang.String r0 = "words"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            no2 r0 = defpackage.no2.i
            goto L48
        L2e:
            java.lang.String r0 = "none"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            goto L46
        L37:
            java.lang.String r0 = "systemDefault"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L40
            goto L46
        L40:
            java.lang.String r0 = "Forbidden auto capitalize value passed"
            defpackage.w82.g(r0)
            return
        L46:
            no2 r0 = defpackage.no2.h
        L48:
            r1.setAutoCapitalize(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setAutoCapitalize(to2, java.lang.String):void");
    }

    public /* bridge */ void setAutoFocus(View view, boolean z) {
        setAutoFocus((to2) view, z);
    }

    public void setAutoFocus(to2 view, boolean autoFocus) {
        view.getClass();
        view.setAutoFocus(autoFocus);
    }

    public /* bridge */ void setBarTintColor(View view, Integer num) {
        setBarTintColor((to2) view, num);
    }

    public void setBarTintColor(to2 view, Integer color) {
        view.getClass();
        view.setTintColor(color);
    }

    public /* bridge */ void setCancelButtonText(View view, String str) {
        setCancelButtonText((to2) view, str);
    }

    public void setCancelButtonText(to2 view, String value) {
    }

    public /* bridge */ void setDisableBackButtonOverride(View view, boolean z) {
        setDisableBackButtonOverride((to2) view, z);
    }

    public void setDisableBackButtonOverride(to2 view, boolean disableBackButtonOverride) {
        view.getClass();
        view.setShouldOverrideBackButton(!disableBackButtonOverride);
    }

    public /* bridge */ void setHeaderIconColor(View view, Integer num) {
        setHeaderIconColor((to2) view, num);
    }

    public void setHeaderIconColor(to2 view, Integer color) {
        view.getClass();
        view.setHeaderIconColor(color);
    }

    public /* bridge */ void setHideNavigationBar(View view, String str) {
        setHideNavigationBar((to2) view, str);
    }

    public void setHideNavigationBar(to2 view, String value) {
    }

    public /* bridge */ void setHideWhenScrolling(View view, boolean z) {
        setHideWhenScrolling((to2) view, z);
    }

    public void setHideWhenScrolling(to2 view, boolean value) {
    }

    public /* bridge */ void setHintTextColor(View view, Integer num) {
        setHintTextColor((to2) view, num);
    }

    public void setHintTextColor(to2 view, Integer color) {
        view.getClass();
        view.setHintTextColor(color);
    }

    public /* bridge */ void setInputType(View view, String str) {
        setInputType((to2) view, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if (r2.equals("text") != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setInputType(defpackage.to2 r1, java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L3d
            int r0 = r2.hashCode()
            switch(r0) {
                case -1034364087: goto L2c;
                case 3556653: goto L23;
                case 96619420: goto L18;
                case 106642798: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L37
        Ld:
            java.lang.String r0 = "phone"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            qo2 r0 = defpackage.so2.i
            goto L3f
        L18:
            java.lang.String r0 = "email"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            oo2 r0 = defpackage.so2.k
            goto L3f
        L23:
            java.lang.String r0 = "text"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            goto L3d
        L2c:
            java.lang.String r0 = "number"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            po2 r0 = defpackage.so2.j
            goto L3f
        L37:
            java.lang.String r0 = "Forbidden input type value"
            defpackage.w82.g(r0)
            return
        L3d:
            ro2 r0 = defpackage.so2.h
        L3f:
            r1.setInputType(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.SearchBarManager.setInputType(to2, java.lang.String):void");
    }

    public /* bridge */ void setObscureBackground(View view, String str) {
        setObscureBackground((to2) view, str);
    }

    public void setObscureBackground(to2 view, String value) {
    }

    public /* bridge */ void setPlaceholder(View view, String str) {
        setPlaceholder((to2) view, str);
    }

    public void setPlaceholder(to2 view, String placeholder) {
        view.getClass();
        if (placeholder != null) {
            view.setPlaceholder(placeholder);
        }
    }

    public /* bridge */ void setPlacement(View view, String str) {
        setPlacement((to2) view, str);
    }

    public void setPlacement(to2 view, String placeholder) {
        view.getClass();
    }

    public /* bridge */ void setShouldShowHintSearchIcon(View view, boolean z) {
        setShouldShowHintSearchIcon((to2) view, z);
    }

    public void setShouldShowHintSearchIcon(to2 view, boolean shouldShowHintSearchIcon) {
        view.getClass();
        view.setShouldShowHintSearchIcon(shouldShowHintSearchIcon);
    }

    public /* bridge */ void setText(View view, String str) {
        setText((to2) view, str);
    }

    public void setText(to2 view, String text) {
        if (view != null) {
            view.x(text);
        }
    }

    public /* bridge */ void setTextColor(View view, Integer num) {
        setTextColor((to2) view, num);
    }

    public void setTextColor(to2 view, Integer color) {
        view.getClass();
        view.setTextColor(color);
    }

    public /* bridge */ void setTintColor(View view, Integer num) {
        setTintColor((to2) view, num);
    }

    public void setTintColor(to2 view, Integer value) {
    }

    public /* bridge */ void toggleCancelButton(View view, boolean z) {
        toggleCancelButton((to2) view, z);
    }

    public void toggleCancelButton(to2 view, boolean flag) {
    }
}
