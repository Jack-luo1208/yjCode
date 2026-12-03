package defpackage;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenViewManager;
import com.swmansion.rnscreens.gamma.tabs.host.TabsHostViewManager;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenViewManager;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n4 extends o0 {
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4(BaseViewManager baseViewManager, int i) {
        super(baseViewManager);
        this.i = i;
    }

    private final void G0(View view, String str, Object obj) {
        BaseViewManager baseViewManager;
        baseViewManager = (BaseViewManager) this.h;
        str.getClass();
        switch (str) {
            case "preventNativeDismiss":
                ((StackScreenViewManager) baseViewManager).setPreventNativeDismiss(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "screenKey":
                ((StackScreenViewManager) baseViewManager).setScreenKey(view, obj == null ? null : (String) obj);
                break;
            case "activityMode":
                ((StackScreenViewManager) baseViewManager).setActivityMode(view, (String) obj);
                break;
            default:
                super.e0(view, str, obj);
                break;
        }
    }

    private final void H0(View view, String str, Object obj) {
        BaseViewManager baseViewManager;
        baseViewManager = (BaseViewManager) this.h;
        str.getClass();
        switch (str) {
            case "rejectStaleNavStateUpdates":
                ((TabsHostViewManager) baseViewManager).setRejectStaleNavStateUpdates(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "tabBarHidden":
                ((TabsHostViewManager) baseViewManager).setTabBarHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "nativeContainerBackgroundColor":
                ((TabsHostViewManager) baseViewManager).setNativeContainerBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                break;
            case "tabBarRespectsIMEInsets":
                ((TabsHostViewManager) baseViewManager).setTabBarRespectsIMEInsets(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "colorScheme":
                ((TabsHostViewManager) baseViewManager).setColorScheme(view, (String) obj);
                break;
            case "navStateRequest":
                ((TabsHostViewManager) baseViewManager).setNavStateRequest(view, (ReadableMap) obj);
                break;
            default:
                super.e0(view, str, obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void I0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.h;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1952567218:
                if (str.equals("iconTinting")) {
                    c = 0;
                    break;
                }
                break;
            case -1770963447:
                if (str.equals("specialEffects")) {
                    c = 1;
                    break;
                }
                break;
            case -558395241:
                if (str.equals("tabBarItemAccessibilityLabel")) {
                    c = 2;
                    break;
                }
                break;
            case -113697461:
                if (str.equals("selectedDrawableIconResourceName")) {
                    c = 3;
                    break;
                }
                break;
            case -10721392:
                if (str.equals("drawableIconResourceName")) {
                    c = 4;
                    break;
                }
                break;
            case 28389121:
                if (str.equals("standardAppearance")) {
                    c = 5;
                    break;
                }
                break;
            case 110371416:
                if (str.equals("title")) {
                    c = 6;
                    break;
                }
                break;
            case 125075027:
                if (str.equals("screenKey")) {
                    c = 7;
                    break;
                }
                break;
            case 432391859:
                if (str.equals("selectedIconTinting")) {
                    c = '\b';
                    break;
                }
                break;
            case 1072026510:
                if (str.equals("badgeValue")) {
                    c = '\t';
                    break;
                }
                break;
            case 1465115197:
                if (str.equals("preventNativeSelection")) {
                    c = '\n';
                    break;
                }
                break;
            case 1479286599:
                if (str.equals("selectedImageIconResource")) {
                    c = 11;
                    break;
                }
                break;
            case 1577043198:
                if (str.equals("tabBarItemTestID")) {
                    c = '\f';
                    break;
                }
                break;
            case 2109188258:
                if (str.equals("imageIconResource")) {
                    c = '\r';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ((TabsScreenViewManager) baseViewManager).setIconTinting(view, (String) obj);
                break;
            case 1:
                ((TabsScreenViewManager) baseViewManager).setSpecialEffects(view, (ReadableMap) obj);
                break;
            case 2:
                ((TabsScreenViewManager) baseViewManager).setTabBarItemAccessibilityLabel(view, obj != null ? (String) obj : null);
                break;
            case 3:
                ((TabsScreenViewManager) baseViewManager).setSelectedDrawableIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case 4:
                ((TabsScreenViewManager) baseViewManager).setDrawableIconResourceName(view, obj != null ? (String) obj : null);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                ((TabsScreenViewManager) baseViewManager).setStandardAppearance(view, (ReadableMap) obj);
                break;
            case BinaryTag.LIST /* 6 */:
                ((TabsScreenViewManager) baseViewManager).setTitle(view, obj != null ? (String) obj : null);
                break;
            case BinaryTag.MAP /* 7 */:
                ((TabsScreenViewManager) baseViewManager).setScreenKey(view, obj != null ? (String) obj : null);
                break;
            case '\b':
                ((TabsScreenViewManager) baseViewManager).setSelectedIconTinting(view, (String) obj);
                break;
            case '\t':
                ((TabsScreenViewManager) baseViewManager).setBadgeValue(view, obj != null ? (String) obj : null);
                break;
            case '\n':
                ((TabsScreenViewManager) baseViewManager).setPreventNativeSelection(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((TabsScreenViewManager) baseViewManager).setSelectedImageIconResource(view, (ReadableMap) obj);
                break;
            case '\f':
                ((TabsScreenViewManager) baseViewManager).setTabBarItemTestID(view, obj != null ? (String) obj : null);
                break;
            case '\r':
                ((TabsScreenViewManager) baseViewManager).setImageIconResource(view, (ReadableMap) obj);
                break;
            default:
                super.e0(view, str, obj);
                break;
        }
    }

    private final void J0(View view, String str, Object obj) {
        str.getClass();
        if (str.equals("name")) {
            ((ReactUnimplementedViewManager) ((BaseViewManager) this.h)).setName(view, obj == null ? "" : (String) obj);
        } else {
            super.e0(view, str, obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005c, code lost:
    
        if (r8.equals("toggleCancelButton") == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b8, code lost:
    
        if (r8.equals("highlightElements") == false) goto L48;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.o0, defpackage.fd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void L(android.view.View r7, java.lang.String r8, com.facebook.react.bridge.ReadableArray r9) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4.L(android.view.View, java.lang.String, com.facebook.react.bridge.ReadableArray):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1008:0x0eb8, code lost:
    
        if (r28.equals("initialDetentIndex") == false) goto L970;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1054:0x0fd6, code lost:
    
        if (r28.equals("unstable_forceActive") == false) goto L1048;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0089, code lost:
    
        if (r28.equals("toolbarMenu") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1080:0x103b, code lost:
    
        if (r28.equals("handlerTags") == false) goto L1076;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1599:0x1827, code lost:
    
        if (r28.equals("animationType") == false) goto L1580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1668:0x1958, code lost:
    
        if (r28.equals("trackColorForTrue") == false) goto L1663;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1724:0x1a6c, code lost:
    
        if (r28.equals("size") == false) goto L1729;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1783:0x1b1d, code lost:
    
        if (r28.equals(com.facebook.react.views.progressbar.ReactProgressBarViewManager.PROP_STYLE) == false) goto L1776;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1824:0x1bf1, code lost:
    
        if (r28.equals("drawerLockMode") == false) goto L1840;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0285, code lost:
    
        if (r28.equals("placement") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0462, code lost:
    
        if (r28.equals("rightScrollEdgeEffect") == false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x04e7, code lost:
    
        if (r28.equals("hidesSharedBackground") == false) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:896:0x0b06, code lost:
    
        if (r28.equals("stackAnimation") == false) goto L639;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.o0, defpackage.fd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e0(android.view.View r27, java.lang.String r28, java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 8878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4.e0(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
