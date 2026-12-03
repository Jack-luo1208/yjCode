package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import expo.modules.kotlin.records.Record;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class o0 implements he2, d6, fd3, zc1 {
    public final Object h;

    public o0(int i) {
        switch (i) {
            case BinaryTag.LIST /* 6 */:
                this.h = new ArrayList();
                break;
            default:
                this.h = new LinkedHashMap();
                break;
        }
    }

    public o0(BaseViewManager baseViewManager) {
        baseViewManager.getClass();
        this.h = baseViewManager;
    }

    public o0(du2 du2Var) {
        du2Var.getClass();
        this.h = du2Var;
    }

    public o0(ed1 ed1Var) {
        if (ed1Var != null) {
            this.h = ed1Var;
        } else {
            k0(0);
            throw null;
        }
    }

    public o0(o0 o0Var) {
        this.h = o0Var;
    }

    public o0(p63 p63Var, r63 r63Var) {
        r63Var.getClass();
        this.h = r63Var;
    }

    public o0(w6 w6Var) {
        if (w6Var != null) {
            this.h = w6Var;
        } else {
            l0(0);
            throw null;
        }
    }

    public static /* synthetic */ void k0(int i) {
        String str = (i == 1 || i == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2) ? 2 : 3];
        if (i == 1 || i == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i == 1) {
            objArr[1] = "getType";
        } else if (i != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i != 1 && i != 2) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public static /* synthetic */ void l0(int i) {
        String str = i != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 1 ? 3 : 2];
        if (i != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i != 1) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i == 1) {
            throw new IllegalStateException(format);
        }
    }

    public static ps2 u0(ReactApplicationContext reactApplicationContext, Uri uri) {
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        if (DocumentsContract.isDocumentUri(reactApplicationContext, uri)) {
            treeDocumentId = DocumentsContract.getDocumentId(uri);
        }
        if (treeDocumentId == null) {
            ya.i(jv1.e(uri, "Could not get document ID from Uri: "));
            return null;
        }
        Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, treeDocumentId);
        if (buildDocumentUriUsingTree != null) {
            return new ps2(null, reactApplicationContext, buildDocumentUriUsingTree);
        }
        ya.v(jv1.e(uri, "Failed to build documentUri from a tree: "));
        return null;
    }

    public abstract boolean A0();

    public boolean B0() {
        int i;
        du2 du2Var = (du2) this.h;
        View view = du2Var.c.O;
        if (view != null) {
            i = 4;
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    i = 2;
                } else if (visibility != 4) {
                    if (visibility != 8) {
                        ya.i(jv1.d(visibility, "Unknown visibility "));
                        return false;
                    }
                    i = 3;
                }
            }
        } else {
            i = 0;
        }
        int i2 = du2Var.a;
        if (i != i2) {
            return (i == 2 || i2 == 2) ? false : true;
        }
        return true;
    }

    public abstract long C0();

    public abstract long D0();

    public abstract o0[] E0();

    public abstract void F0(String[] strArr);

    public void L(View view, String str, ReadableArray readableArray) {
        view.getClass();
        str.getClass();
        readableArray.getClass();
    }

    @Override // defpackage.zc1
    public void d0(Object obj) {
        if (obj instanceof String) {
            ((ArrayList) this.h).add((String) obj);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public void e0(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.h;
        view.getClass();
        str.getClass();
        switch (str.hashCode()) {
            case -2018402664:
                if (str.equals("mixBlendMode")) {
                    baseViewManager.setMixBlendMode(view, (String) obj);
                    break;
                }
                break;
            case -1898517556:
                if (str.equals("onPointerEnterCapture")) {
                    Boolean bool = (Boolean) obj;
                    baseViewManager.setPointerEnterCapture(view, bool != null ? bool.booleanValue() : false);
                    break;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    Double d = (Double) obj;
                    baseViewManager.setTranslateX(view, d != null ? (float) d.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    Double d2 = (Double) obj;
                    baseViewManager.setTranslateY(view, d2 != null ? (float) d2.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -1589741021:
                if (str.equals("shadowColor")) {
                    Context context = view.getContext();
                    context.getClass();
                    baseViewManager.setShadowColor(view, ColorPropConverter.getColor(obj, context, 0));
                    break;
                }
                break;
            case -1489432511:
                if (str.equals("outlineColor")) {
                    Context context2 = view.getContext();
                    context2.getClass();
                    baseViewManager.setOutlineColor(view, ColorPropConverter.getColor(obj, context2));
                    break;
                }
                break;
            case -1474494833:
                if (str.equals("outlineStyle")) {
                    baseViewManager.setOutlineStyle(view, (String) obj);
                    break;
                }
                break;
            case -1471148380:
                if (str.equals("outlineWidth")) {
                    Double d3 = (Double) obj;
                    baseViewManager.setOutlineWidth(view, d3 != null ? (float) d3.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case -1351902487:
                if (str.equals("onClick")) {
                    Boolean bool2 = (Boolean) obj;
                    baseViewManager.setClick(view, bool2 != null ? bool2.booleanValue() : false);
                    break;
                }
                break;
            case -1274492040:
                if (str.equals("filter")) {
                    baseViewManager.setFilter(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    Double d4 = (Double) obj;
                    baseViewManager.setOpacity(view, d4 != null ? (float) d4.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -1247970794:
                if (str.equals("onPointerOutCapture")) {
                    Boolean bool3 = (Boolean) obj;
                    baseViewManager.setPointerOutCapture(view, bool3 != null ? bool3.booleanValue() : false);
                    break;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    Double d5 = (Double) obj;
                    baseViewManager.setBorderTopLeftRadius(view, d5 != null ? (float) d5.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case -1219666915:
                if (str.equals("onClickCapture")) {
                    Boolean bool4 = (Boolean) obj;
                    baseViewManager.setClickCapture(view, bool4 != null ? bool4.booleanValue() : false);
                    break;
                }
                break;
            case -1036769289:
                if (str.equals("onPointerMoveCapture")) {
                    Boolean bool5 = (Boolean) obj;
                    baseViewManager.setPointerMoveCapture(view, bool5 != null ? bool5.booleanValue() : false);
                    break;
                }
                break;
            case -994557277:
                if (str.equals("screenReaderFocusable")) {
                    Boolean bool6 = (Boolean) obj;
                    baseViewManager.setScreenReaderFocusable(view, bool6 != null ? bool6.booleanValue() : false);
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    Double d6 = (Double) obj;
                    baseViewManager.setScaleX(view, d6 != null ? (float) d6.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    Double d7 = (Double) obj;
                    baseViewManager.setScaleY(view, d7 != null ? (float) d7.doubleValue() : 1.0f);
                    break;
                }
                break;
            case -877170387:
                if (str.equals("testID")) {
                    baseViewManager.setTestId(view, (String) obj);
                    break;
                }
                break;
            case -781597262:
                if (str.equals("transformOrigin")) {
                    baseViewManager.setTransformOrigin(view, (ReadableArray) obj);
                    break;
                }
                break;
            case -731417480:
                if (str.equals("zIndex")) {
                    Double d8 = (Double) obj;
                    baseViewManager.setZIndex(view, d8 != null ? (float) d8.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -112141555:
                if (str.equals("onPointerLeaveCapture")) {
                    Boolean bool7 = (Boolean) obj;
                    baseViewManager.setPointerLeaveCapture(view, bool7 != null ? bool7.booleanValue() : false);
                    break;
                }
                break;
            case -101663499:
                if (str.equals("accessibilityHint")) {
                    baseViewManager.setAccessibilityHint(view, (String) obj);
                    break;
                }
                break;
            case -101359900:
                if (str.equals("accessibilityRole")) {
                    baseViewManager.setAccessibilityRole(view, (String) obj);
                    break;
                }
                break;
            case -80891667:
                if (str.equals("renderToHardwareTextureAndroid")) {
                    Boolean bool8 = (Boolean) obj;
                    baseViewManager.setRenderToHardwareTexture(view, bool8 != null ? bool8.booleanValue() : false);
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    Double d9 = (Double) obj;
                    baseViewManager.setRotation(view, d9 != null ? (float) d9.doubleValue() : 0.0f);
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    Double d10 = (Double) obj;
                    baseViewManager.setElevation(view, d10 != null ? (float) d10.doubleValue() : 0.0f);
                    break;
                }
                break;
            case 3506294:
                if (str.equals("role")) {
                    baseViewManager.setRole(view, (String) obj);
                    break;
                }
                break;
            case 17941018:
                if (str.equals("onPointerEnter")) {
                    Boolean bool9 = (Boolean) obj;
                    baseViewManager.setPointerEnter(view, bool9 != null ? bool9.booleanValue() : false);
                    break;
                }
                break;
            case 24119801:
                if (str.equals("onPointerLeave")) {
                    Boolean bool10 = (Boolean) obj;
                    baseViewManager.setPointerLeave(view, bool10 != null ? bool10.booleanValue() : false);
                    break;
                }
                break;
            case 36255470:
                if (str.equals("accessibilityLiveRegion")) {
                    baseViewManager.setAccessibilityLiveRegion(view, (String) obj);
                    break;
                }
                break;
            case 132353428:
                if (str.equals("onPointerOverCapture")) {
                    Boolean bool11 = (Boolean) obj;
                    baseViewManager.setPointerOverCapture(view, bool11 != null ? bool11.booleanValue() : false);
                    break;
                }
                break;
            case 317346576:
                if (str.equals("onPointerOut")) {
                    Boolean bool12 = (Boolean) obj;
                    baseViewManager.setPointerOut(view, bool12 != null ? bool12.booleanValue() : false);
                    break;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    Double d11 = (Double) obj;
                    baseViewManager.setBorderTopRightRadius(view, d11 != null ? (float) d11.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    Double d12 = (Double) obj;
                    baseViewManager.setBorderBottomLeftRadius(view, d12 != null ? (float) d12.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    Double d13 = (Double) obj;
                    baseViewManager.setBorderBottomRightRadius(view, d13 != null ? (float) d13.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 743055051:
                if (str.equals("boxShadow")) {
                    baseViewManager.setBoxShadow(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 746986311:
                if (str.equals("importantForAccessibility")) {
                    baseViewManager.setImportantForAccessibility(view, (String) obj);
                    break;
                }
                break;
            case 1052666732:
                if (str.equals("transform")) {
                    baseViewManager.setTransform(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1146842694:
                if (str.equals("accessibilityLabel")) {
                    baseViewManager.setAccessibilityLabel(view, (String) obj);
                    break;
                }
                break;
            case 1153872867:
                if (str.equals("accessibilityState")) {
                    baseViewManager.setViewState(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1156088003:
                if (str.equals("accessibilityValue")) {
                    baseViewManager.setAccessibilityValue(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1247744079:
                if (str.equals("onPointerMove")) {
                    Boolean bool13 = (Boolean) obj;
                    baseViewManager.setPointerMove(view, bool13 != null ? bool13.booleanValue() : false);
                    break;
                }
                break;
            case 1247809874:
                if (str.equals("onPointerOver")) {
                    Boolean bool14 = (Boolean) obj;
                    baseViewManager.setPointerOver(view, bool14 != null ? bool14.booleanValue() : false);
                    break;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    Context context3 = view.getContext();
                    context3.getClass();
                    baseViewManager.setBackgroundColor(view, ColorPropConverter.getColor(obj, context3, 0));
                    break;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    Double d14 = (Double) obj;
                    baseViewManager.setBorderRadius(view, d14 != null ? (float) d14.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 1407295349:
                if (str.equals("outlineOffset")) {
                    Double d15 = (Double) obj;
                    baseViewManager.setOutlineOffset(view, d15 != null ? (float) d15.doubleValue() : Float.NaN);
                    break;
                }
                break;
            case 1505602511:
                if (str.equals("accessibilityActions")) {
                    baseViewManager.setAccessibilityActions(view, (ReadableArray) obj);
                    break;
                }
                break;
            case 1761903244:
                if (str.equals("accessibilityCollection")) {
                    baseViewManager.setAccessibilityCollection(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 1865277756:
                if (str.equals("accessibilityLabelledBy")) {
                    baseViewManager.setAccessibilityLabelledBy(view, new DynamicFromObject(obj));
                    break;
                }
                break;
            case 1993034687:
                if (str.equals("accessibilityCollectionItem")) {
                    baseViewManager.setAccessibilityCollectionItem(view, (ReadableMap) obj);
                    break;
                }
                break;
            case 2045685618:
                if (str.equals("nativeID")) {
                    baseViewManager.setNativeId(view, (String) obj);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zc1
    public void g() {
        F0((String[]) ((ArrayList) this.h).toArray(new String[0]));
    }

    public w6 getAnnotations() {
        w6 w6Var = (w6) this.h;
        if (w6Var != null) {
            return w6Var;
        }
        l0(1);
        throw null;
    }

    @Override // defpackage.he2, defpackage.wa3
    public ed1 getType() {
        ed1 ed1Var = (ed1) this.h;
        if (ed1Var != null) {
            return ed1Var;
        }
        k0(1);
        throw null;
    }

    @Override // defpackage.zc1
    public void h0(oq oqVar) {
    }

    @Override // defpackage.zc1
    public void k(lq lqVar, gp1 gp1Var) {
    }

    @Override // defpackage.zc1
    public yc1 m(lq lqVar) {
        return null;
    }

    public abstract boolean m0();

    public abstract boolean n0();

    public abstract Record o0(Map map, xa xaVar, boolean z);

    public abstract Record p0(ReadableMap readableMap, xa xaVar, boolean z);

    public abstract o0 q0(String str);

    public abstract o0 r0(String str, String str2);

    public abstract boolean s0();

    public abstract boolean t0();

    public abstract String v0();

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0063, code lost:
    
        if (r2 == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.ej w0(defpackage.p71 r8) {
        /*
            r7 = this;
            r8.getClass()
            java.lang.Class r7 = defpackage.pa3.F(r8)
            r0 = 1
            r1 = 0
            java.lang.reflect.Constructor r7 = r7.getDeclaredConstructor(r1)     // Catch: java.lang.NoSuchMethodException -> L1e
            boolean r2 = r7.isAccessible()     // Catch: java.lang.NoSuchMethodException -> L1e
            if (r2 != 0) goto L16
            r7.setAccessible(r0)     // Catch: java.lang.NoSuchMethodException -> L1e
        L16:
            ej r2 = new ej     // Catch: java.lang.NoSuchMethodException -> L1e
            r3 = 10
            r2.<init>(r3, r7)     // Catch: java.lang.NoSuchMethodException -> L1e
            goto L1f
        L1e:
            r2 = r1
        L1f:
            if (r2 != 0) goto Le5
            java.util.Collection r7 = r8.d()
            java.util.Iterator r7 = r7.iterator()
            r2 = 0
            r3 = r1
        L2b:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L63
            java.lang.Object r4 = r7.next()
            r5 = r4
            k81 r5 = (defpackage.k81) r5
            java.util.List r5 = r5.getParameters()
            if (r5 == 0) goto L45
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L45
            goto L5c
        L45:
            java.util.Iterator r5 = r5.iterator()
        L49:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L5c
            java.lang.Object r6 = r5.next()
            h91 r6 = (defpackage.h91) r6
            boolean r6 = r6.m()
            if (r6 != 0) goto L49
            goto L2b
        L5c:
            if (r2 == 0) goto L60
        L5e:
            r3 = r1
            goto L66
        L60:
            r2 = r0
            r3 = r4
            goto L2b
        L63:
            if (r2 != 0) goto L66
            goto L5e
        L66:
            k81 r3 = (defpackage.k81) r3
            if (r3 != 0) goto L6c
            r2 = r1
            goto L74
        L6c:
            ej r7 = new ej
            r2 = 11
            r7.<init>(r2, r3)
            r2 = r7
        L74:
            if (r2 != 0) goto Le5
            java.lang.Class r7 = defpackage.pa3.F(r8)
            java.lang.Class<java.io.ObjectStreamClass> r8 = java.io.ObjectStreamClass.class
            java.lang.Class<java.lang.Class> r2 = java.lang.Class.class
            java.lang.String r3 = "getConstructorId"
            java.lang.Class[] r4 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> Lb3
            java.lang.reflect.Method r3 = r8.getDeclaredMethod(r3, r4)     // Catch: java.lang.Throwable -> Lb3
            r3.setAccessible(r0)     // Catch: java.lang.Throwable -> Lb3
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r3 = r3.invoke(r1, r4)     // Catch: java.lang.Throwable -> Lb3
            r3.getClass()     // Catch: java.lang.Throwable -> Lb3
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> Lb3
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r4 = "newInstance"
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> Lb3
            java.lang.Class[] r5 = new java.lang.Class[]{r2, r5}     // Catch: java.lang.Throwable -> Lb3
            java.lang.reflect.Method r8 = r8.getDeclaredMethod(r4, r5)     // Catch: java.lang.Throwable -> Lb3
            r8.setAccessible(r0)     // Catch: java.lang.Throwable -> Lb3
            v00 r4 = new v00     // Catch: java.lang.Throwable -> Lb3
            r4.<init>(r8, r3, r7)     // Catch: java.lang.Throwable -> Lb3
            goto Lde
        Lb3:
            java.lang.String r8 = "sun.misc.Unsafe"
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r3 = "theUnsafe"
            java.lang.reflect.Field r3 = r8.getDeclaredField(r3)     // Catch: java.lang.Throwable -> Ld7
            r3.setAccessible(r0)     // Catch: java.lang.Throwable -> Ld7
            java.lang.Object r0 = r3.get(r1)     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r1 = "allocateInstance"
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> Ld7
            java.lang.reflect.Method r8 = r8.getMethod(r1, r2)     // Catch: java.lang.Throwable -> Ld7
            dd r4 = new dd     // Catch: java.lang.Throwable -> Ld7
            r1 = 5
            r4.<init>(r8, r0, r7, r1)     // Catch: java.lang.Throwable -> Ld7
            goto Lde
        Ld7:
            ej r4 = new ej
            r8 = 15
            r4.<init>(r8, r7)
        Lde:
            ej r2 = new ej
            r7 = 9
            r2.<init>(r7, r4)
        Le5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o0.w0(p71):ej");
    }

    public abstract String x0();

    public abstract Uri y0();

    public abstract boolean z0();
}
