package defpackage;

import android.widget.ImageView;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class t83 {
    public static final Map a;
    public static final Map b;
    public static final Map c;

    static {
        Pair pair = new Pair("topChange", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onChange"), new Pair("captured", "onChangeCapture")))));
        Pair pair2 = new Pair("topSelect", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onSelect"), new Pair("captured", "onSelectCapture")))));
        k43.i.getClass();
        a = tj1.n0(pair, pair2, new Pair("topTouchStart", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onTouchStart"), new Pair("captured", "onTouchStartCapture"))))), new Pair("topTouchMove", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onTouchMove"), new Pair("captured", "onTouchMoveCapture"))))), new Pair("topTouchEnd", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onTouchEnd"), new Pair("captured", "onTouchEndCapture"))))), new Pair("topTouchCancel", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onTouchCancel"), new Pair("captured", "onTouchCancelCapture"))))));
        b = tj1.n0(new Pair("topContentSizeChange", st2.r("registrationName", "onContentSizeChange")), new Pair("topLayout", st2.r("registrationName", "onLayout")), new Pair("topLoadingError", st2.r("registrationName", "onLoadingError")), new Pair("topLoadingFinish", st2.r("registrationName", "onLoadingFinish")), new Pair("topLoadingStart", st2.r("registrationName", "onLoadingStart")), new Pair("topSelectionChange", st2.r("registrationName", "onSelectionChange")), new Pair("topMessage", st2.r("registrationName", "onMessage")), new Pair("topScrollBeginDrag", st2.r("registrationName", "onScrollBeginDrag")), new Pair("topScrollEndDrag", st2.r("registrationName", "onScrollEndDrag")), new Pair("topScroll", st2.r("registrationName", "onScroll")), new Pair("topMomentumScrollBegin", st2.r("registrationName", "onMomentumScrollBegin")), new Pair("topMomentumScrollEnd", st2.r("registrationName", "onMomentumScrollEnd")));
        c = tj1.n0(new Pair("UIView", uj1.k0(new Pair("ContentMode", tj1.n0(new Pair("ScaleAspectFit", Integer.valueOf(ImageView.ScaleType.FIT_CENTER.ordinal())), new Pair("ScaleAspectFill", Integer.valueOf(ImageView.ScaleType.CENTER_CROP.ordinal())), new Pair("ScaleAspectCenter", Integer.valueOf(ImageView.ScaleType.CENTER_INSIDE.ordinal())))))), new Pair("StyleConstants", uj1.k0(new Pair("PointerEventsValues", tj1.n0(new Pair("none", 0), new Pair("boxNone", 1), new Pair("boxOnly", 2), new Pair("unspecified", 3))))), new Pair("AccessibilityEventTypes", tj1.n0(new Pair("typeWindowStateChanged", 32), new Pair("typeViewFocused", 8), new Pair("typeViewClicked", 1))));
    }
}
