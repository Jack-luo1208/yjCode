package com.facebook.react.views.textinput;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.method.QwertyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.textinput.ReactTextInputManager;
import defpackage.a21;
import defpackage.ay1;
import defpackage.co2;
import defpackage.df1;
import defpackage.e0;
import defpackage.ef1;
import defpackage.f00;
import defpackage.fc2;
import defpackage.gc2;
import defpackage.hi;
import defpackage.ij;
import defpackage.jc2;
import defpackage.js1;
import defpackage.ks1;
import defpackage.lc2;
import defpackage.mx2;
import defpackage.n20;
import defpackage.nc2;
import defpackage.nd1;
import defpackage.ni;
import defpackage.ni2;
import defpackage.pi;
import defpackage.q72;
import defpackage.qa2;
import defpackage.qi1;
import defpackage.ra2;
import defpackage.st2;
import defpackage.t92;
import defpackage.tj1;
import defpackage.ub2;
import defpackage.uj1;
import defpackage.us;
import defpackage.v23;
import defpackage.vc2;
import defpackage.w82;
import defpackage.wg0;
import defpackage.yx2;
import defpackage.z90;
import defpackage.zc0;
import defpackage.zk2;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\b\u0017\u0018\u0000 ½\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002¾\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011J\u0017\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u001b\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001a0\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J)\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b!\u0010\"J)\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010#J\u001f\u0010&\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u001aH\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u00102\u001a\u00020+H\u0007¢\u0006\u0004\b3\u0010.J!\u00105\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b5\u00101J!\u00107\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b7\u00101J!\u00109\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0004\b9\u0010:J!\u0010<\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b<\u00101J\u001f\u0010?\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@J!\u0010B\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bB\u00101J\u001f\u0010D\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010C\u001a\u00020=H\u0007¢\u0006\u0004\bD\u0010@J!\u0010F\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bF\u00101J\u001f\u0010H\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010G\u001a\u00020=H\u0007¢\u0006\u0004\bH\u0010@J\u001f\u0010J\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010I\u001a\u00020=H\u0007¢\u0006\u0004\bJ\u0010@J\u001f\u0010L\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010K\u001a\u00020=H\u0007¢\u0006\u0004\bL\u0010@J\u001f\u0010N\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010M\u001a\u00020+H\u0007¢\u0006\u0004\bN\u0010.J\u001f\u0010P\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010O\u001a\u00020=H\u0007¢\u0006\u0004\bP\u0010@J!\u0010R\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bR\u00101J!\u0010T\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bT\u0010UJ!\u0010V\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bV\u0010UJ!\u0010W\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bW\u0010UJ!\u0010X\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bX\u0010UJ\u001f\u0010Z\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010Y\u001a\u00020=H\u0007¢\u0006\u0004\bZ\u0010@J\u001f\u0010\\\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010[\u001a\u00020=H\u0007¢\u0006\u0004\b\\\u0010@J\u001f\u0010^\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010]\u001a\u00020=H\u0007¢\u0006\u0004\b^\u0010@J!\u0010_\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b_\u0010UJ!\u0010a\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010`\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\ba\u0010UJ!\u0010c\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bc\u00101J!\u0010e\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010d\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\be\u00101J!\u0010g\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bg\u00101J\u001f\u0010i\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010h\u001a\u00020\u001aH\u0007¢\u0006\u0004\bi\u0010*J\u001f\u0010k\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010j\u001a\u00020=H\u0007¢\u0006\u0004\bk\u0010@J\u001f\u0010m\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010l\u001a\u00020\u001aH\u0007¢\u0006\u0004\bm\u0010*J!\u0010o\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010n\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bo\u0010UJ!\u0010q\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010p\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\bq\u00101J!\u0010s\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010r\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0004\bs\u0010tJ\u001f\u0010v\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010u\u001a\u00020=H\u0007¢\u0006\u0004\bv\u0010@J\u001f\u0010x\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010w\u001a\u00020=H\u0007¢\u0006\u0004\bx\u0010@J\u001f\u0010{\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010z\u001a\u00020yH\u0007¢\u0006\u0004\b{\u0010|J!\u0010~\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010}\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b~\u00101J#\u0010\u0080\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\b\u0010\u007f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0080\u0001\u00101J$\u0010\u0082\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0005\b\u0082\u0001\u0010:J\"\u0010\u0084\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u0083\u0001\u001a\u00020=H\u0007¢\u0006\u0005\b\u0084\u0001\u0010@J$\u0010\u0086\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0086\u0001\u00101J,\u0010\u0089\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u0087\u0001\u001a\u00020\u001a2\u0007\u0010\u0088\u0001\u001a\u00020+H\u0007¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J$\u0010\u008c\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u008c\u0001\u00101J\"\u0010\u008d\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u008d\u0001\u001a\u00020=H\u0007¢\u0006\u0005\b\u008d\u0001\u0010@J\"\u0010\u008f\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u008e\u0001\u001a\u00020=H\u0007¢\u0006\u0005\b\u008f\u0001\u0010@J$\u0010\u0091\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0091\u0001\u00101J,\u0010\u0093\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u0087\u0001\u001a\u00020\u001a2\u0007\u0010\u0092\u0001\u001a\u00020+H\u0007¢\u0006\u0006\b\u0093\u0001\u0010\u008a\u0001J-\u0010\u0094\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u0087\u0001\u001a\u00020\u001a2\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J$\u0010\u0097\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0005\b\u0097\u0001\u00101J\u001a\u0010\u0098\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J$\u0010\u009c\u0001\u001a\u00020 2\u0007\u0010\u009a\u0001\u001a\u00020\t2\u0007\u0010\u009b\u0001\u001a\u00020\u0002H\u0014¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001d\u0010\u009e\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u0018J>\u0010£\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010\u009f\u0001\u001a\u00020\u001a2\u0007\u0010 \u0001\u001a\u00020\u001a2\u0007\u0010¡\u0001\u001a\u00020\u001a2\u0007\u0010¢\u0001\u001a\u00020\u001aH\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001J0\u0010©\u0001\u001a\u0004\u0018\u00010\u00162\u0006\u0010$\u001a\u00020\u00022\b\u0010¦\u0001\u001a\u00030¥\u00012\b\u0010¨\u0001\u001a\u00030§\u0001H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J.\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00162\u0006\u0010$\u001a\u00020\u00022\b\u0010¦\u0001\u001a\u00030¥\u00012\b\u0010¬\u0001\u001a\u00030«\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J'\u0010\u00ad\u0001\u001a\u00030±\u00012\t\u0010¯\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010°\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0006\b\u00ad\u0001\u0010²\u0001J \u0010B\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0007\u0010³\u0001\u001a\u00020\u001aH\u0002¢\u0006\u0004\bB\u0010*J0\u0010¶\u0001\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00022\u0014\u0010µ\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00060´\u0001\"\u00020\u0006H\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001R)\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u0010\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001¨\u0006¿\u0001"}, d2 = {"Lcom/facebook/react/views/textinput/ReactTextInputManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lq72;", "Lnd1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "context", "createViewInstance", "(Lv23;)Lq72;", "createShadowNodeInstance", "()Lnd1;", "Lvc2;", "reactTextViewManagerCallback", "(Lvc2;)Lnd1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "", "", "getExportedCustomBubblingEventTypeConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "", "getCommandsMap", "reactEditText", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "", "receiveCommand", "(Lq72;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lq72;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "view", "extraData", "updateExtraData", "(Lq72;Ljava/lang/Object;)V", "lineHeight", "setLineHeight", "(Lq72;I)V", "", "fontSize", "setFontSize", "(Lq72;F)V", "fontFamily", "setFontFamily", "(Lq72;Ljava/lang/String;)V", "maxFontSizeMultiplier", "setMaxFontSizeMultiplier", "fontWeight", "setFontWeight", "fontStyle", "setFontStyle", "fontVariant", "setFontVariant", "(Lq72;Lcom/facebook/react/bridge/ReadableArray;)V", "fontVariationSettings", "setFontVariationSettings", "", "includepad", "setIncludeFontPadding", "(Lq72;Z)V", "value", "setImportantForAutofill", "onSelectionChange", "setOnSelectionChange", "submitBehavior", "setSubmitBehavior", "onContentSizeChange", "setOnContentSizeChange", "onScroll", "setOnScroll", "onKeyPress", "setOnKeyPress", "letterSpacing", "setLetterSpacing", "allowFontScaling", "setAllowFontScaling", "placeholder", "setPlaceholder", "color", "setPlaceholderTextColor", "(Lq72;Ljava/lang/Integer;)V", "setSelectionColor", "setSelectionHandleColor", "setCursorColor", "caretHidden", "setCaretHidden", "contextMenuHidden", "setContextMenuHidden", "selectTextOnFocus", "setSelectTextOnFocus", "setColor", "underlineColor", "setUnderlineColor", "textAlign", "setTextAlign", "textAlignVertical", "setTextAlignVertical", "resource", "setInlineImageLeft", "padding", "setInlineImagePadding", "editable", "setEditable", "numLines", "setNumLines", "maxLength", "setMaxLength", "autoComplete", "setTextContentType", "autoCorrect", "setAutoCorrect", "(Lq72;Ljava/lang/Boolean;)V", "multiline", "setMultiline", "password", "setSecureTextEntry", "Lcom/facebook/react/bridge/Dynamic;", "autoCapitalize", "setAutoCapitalize", "(Lq72;Lcom/facebook/react/bridge/Dynamic;)V", "keyboardType", "setKeyboardType", "returnKeyType", "setReturnKeyType", "acceptDragAndDropTypes", "setAcceptDragAndDropTypes", "disableFullscreenUI", "setDisableFullscreenUI", "returnKeyLabel", "setReturnKeyLabel", "index", "borderRadius", "setBorderRadius", "(Lq72;IF)V", "borderStyle", "setBorderStyle", "showKeyboardOnFocus", "autoFocus", "setAutoFocus", "textDecorationLineString", "setTextDecorationLine", "width", "setBorderWidth", "setBorderColor", "(Lq72;ILjava/lang/Integer;)V", "overflow", "setOverflow", "onAfterUpdateTransaction", "(Lq72;)V", "reactContext", "editText", "addEventEmitters", "(Lv23;Lq72;)V", "getExportedViewConstants", "left", "top", "right", "bottom", "setPadding", "(Lq72;IIII)V", "Lub2;", "props", "Lmx2;", "stateWrapper", "updateState", "(Lq72;Lub2;Lmx2;)Ljava/lang/Object;", "Lmj1;", "state", "getReactTextUpdate", "(Lq72;Lub2;Lmj1;)Ljava/lang/Object;", "text", "mostRecentEventCount", "Lnc2;", "(Ljava/lang/String;I)Lnc2;", "mode", "", "hints", "setAutofillHints", "(Lq72;[Ljava/lang/String;)V", "Lvc2;", "getReactTextViewManagerCallback", "()Lvc2;", "setReactTextViewManagerCallback", "(Lvc2;)V", "Companion", "jc2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ReactTextInputManager.REACT_CLASS)
/* loaded from: classes.dex */
public class ReactTextInputManager extends BaseViewManager<q72, nd1> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";
    private static final String KEYBOARD_TYPE_URI = "url";
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;
    private static final String TAG = "ReactTextInputManager";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;
    private vc2 reactTextViewManagerCallback;
    public static final jc2 Companion = new jc2();
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP = tj1.n0(new Pair("2fa-app-otp", "2faAppOTPCode"), new Pair("birthdate-day", "birthDateDay"), new Pair("birthdate-full", "birthDateFull"), new Pair("birthdate-month", "birthDateMonth"), new Pair("birthdate-year", "birthDateYear"), new Pair("cc-csc", "creditCardSecurityCode"), new Pair("cc-exp", "creditCardExpirationDate"), new Pair("cc-exp-day", "creditCardExpirationDay"), new Pair("cc-exp-month", "creditCardExpirationMonth"), new Pair("cc-exp-year", "creditCardExpirationYear"), new Pair("cc-number", "creditCardNumber"), new Pair("email", "emailAddress"), new Pair("email-otp", "emailOTPCode"), new Pair("flight-confirmation-code", "flightConfirmationCode"), new Pair("flight-number", "flightNumber"), new Pair("gender", "gender"), new Pair("gift-card-number", "giftCardNumber"), new Pair("gift-card-pin", "giftCardPIN"), new Pair("loyalty-account-number", "loyaltyAccountNumber"), new Pair("name", "personName"), new Pair("name-family", "personFamilyName"), new Pair("name-given", "personGivenName"), new Pair("name-middle", "personMiddleName"), new Pair("name-middle-initial", "personMiddleInitial"), new Pair("name-prefix", "personNamePrefix"), new Pair("name-suffix", "personNameSuffix"), new Pair("password", "password"), new Pair("password-new", "newPassword"), new Pair("postal-address", "postalAddress"), new Pair("postal-address-country", "addressCountry"), new Pair("postal-address-dependent-locality", "dependentLocality"), new Pair("postal-address-extended", "extendedAddress"), new Pair("postal-address-extended-postal-code", "extendedPostalCode"), new Pair("postal-address-locality", "addressLocality"), new Pair("postal-address-region", "addressRegion"), new Pair("postal-address-unit", "aptNumber"), new Pair("postal-code", "postalCode"), new Pair("promo-code", "promoCode"), new Pair("street-address", "streetAddress"), new Pair("sms-otp", "smsOTPCode"), new Pair("tel", "phoneNumber"), new Pair("tel-country-code", "phoneCountryCode"), new Pair("tel-national", "phoneNational"), new Pair("tel-device", "phoneNumberDevice"), new Pair("upi-vpa", "upiVirtualPaymentAddress"), new Pair("wifi-password", "wifiPassword"), new Pair("username", "username"), new Pair("username-new", "newUsername"));
    private static final InputFilter[] EMPTY_FILTERS = new InputFilter[0];
    private static final String[] DRAWABLE_HANDLE_RESOURCES = {"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};
    private static final String[] DRAWABLE_HANDLE_FIELDS = {"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$2(v23 v23Var, q72 q72Var, View view, boolean z) {
        int i = v23Var.b;
        Companion.getClass();
        EventDispatcher x = a21.x(v23Var);
        if (z) {
            x.a(new z90(i, q72Var.getId(), 2));
        } else {
            x.a(new hi(i, q72Var.getId()));
            x.a(new gc2(i, q72Var.getId(), String.valueOf(q72Var.getText()), 0, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addEventEmitters$lambda$3(q72 q72Var, v23 v23Var, TextView textView, int i, KeyEvent keyEvent) {
        if ((i & 255) != 0 || i == 0) {
            boolean e = q72Var.e();
            boolean k = q72Var.k();
            String str = q72Var.w;
            boolean equals = str == null ? !q72Var.e() : str.equals("blurAndSubmit");
            if (k) {
                Companion.getClass();
                a21.x(v23Var).a(new gc2(v23Var.b, q72Var.getId(), String.valueOf(q72Var.getText()), 2, false));
            }
            if (equals) {
                q72Var.d();
            }
            if (!equals && !k && e && i != 5 && i != 7) {
                return false;
            }
        }
        return true;
    }

    private final nc2 getReactTextUpdate(String text, int mostRecentEventCount) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) text);
        return new nc2(spannableStringBuilder, mostRecentEventCount, 0, 0, 0);
    }

    private final void setAutofillHints(q72 view, String... hints) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        view.setAutofillHints((String[]) Arrays.copyOf(hints, hints.length));
    }

    private final void setImportantForAutofill(q72 view, int mode) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        view.setImportantForAutofill(mode);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final v23 reactContext, final q72 editText) {
        reactContext.getClass();
        editText.getClass();
        Companion.getClass();
        editText.setEventDispatcher(a21.x(reactContext));
        editText.addTextChangedListener(new lc2(reactContext, editText));
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: hc2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ReactTextInputManager.addEventEmitters$lambda$2(v23.this, editText, view, z);
            }
        });
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ic2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean addEventEmitters$lambda$3;
                addEventEmitters$lambda$3 = ReactTextInputManager.addEventEmitters$lambda$3(editText, reactContext, textView, i, keyEvent);
                return addEventEmitters$lambda$3;
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public nd1 createShadowNodeInstance() {
        return new nd1();
    }

    public final nd1 createShadowNodeInstance(vc2 reactTextViewManagerCallback) {
        return new nd1();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public q72 createViewInstance(v23 context) {
        context.getClass();
        q72 q72Var = new q72(context);
        q72Var.setInputType(q72Var.getInputType() & (-131073));
        q72Var.setReturnKeyType("done");
        q72Var.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return q72Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return tj1.n0(new Pair("focusTextInput", 1), new Pair("blurTextInput", 2));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.putAll(tj1.n0(new Pair("topSubmitEditing", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onSubmitEditing"), new Pair("captured", "onSubmitEditingCapture"))))), new Pair("topEndEditing", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onEndEditing"), new Pair("captured", "onEndEditingCapture"))))), new Pair("topKeyPress", uj1.k0(new Pair("phasedRegistrationNames", tj1.n0(new Pair("bubbled", "onKeyPress"), new Pair("captured", "onKeyPressCapture")))))));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        co2.h.getClass();
        exportedCustomDirectEventTypeConstants.putAll(uj1.k0(new Pair(js1.i(co2.k), st2.r("registrationName", "onScroll"))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return uj1.k0(new Pair("AutoCapitalizationType", tj1.n0(new Pair("none", 0), new Pair("characters", Integer.valueOf(StringScratchKt.MAX_RETAINED_STRING_UNITS)), new Pair("words", 8192), new Pair("sentences", 16384))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (r0 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        r8 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ab, code lost:
    
        if (r0 != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b7, code lost:
    
        if (r0 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        if (r4.equals("auto") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cc, code lost:
    
        if (r0 != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        if (r4.equals("justify") == false) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getReactTextUpdate(defpackage.q72 r17, defpackage.ub2 r18, defpackage.mj1 r19) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.getReactTextUpdate(q72, ub2, mj1):java.lang.Object");
    }

    public final vc2 getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends nd1> getShadowNodeClass() {
        return nd1.class;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(q72 view) {
        view.getClass();
        super.onAfterUpdateTransaction((ReactTextInputManager) view);
        Companion.getClass();
        int stagedAutoCapitalize$ReactAndroid = (view.getStagedInputType() & 15) == 1 ? view.getStagedAutoCapitalize$ReactAndroid() | (view.getStagedInputType() & (-28673)) : view.getStagedInputType() & (-16385);
        if (view.getStagedInputType() != stagedAutoCapitalize$ReactAndroid) {
            view.setStagedInputType(stagedAutoCapitalize$ReactAndroid);
        }
        if (view.getInputType() != view.u) {
            int selectionStart = view.getSelectionStart();
            int selectionEnd = view.getSelectionEnd();
            view.setInputType(view.u);
            view.f(selectionStart, selectionEnd);
        }
        view.h();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(q72 reactEditText, int commandId, ReadableArray args) {
        reactEditText.getClass();
        if (commandId == 1) {
            receiveCommand(reactEditText, "focus", args);
        } else if (commandId == 2) {
            receiveCommand(reactEditText, "blur", args);
        } else {
            if (commandId != 4) {
                return;
            }
            receiveCommand(reactEditText, "setTextAndSelection", args);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(q72 reactEditText, String commandId, ReadableArray args) {
        reactEditText.getClass();
        commandId.getClass();
        switch (commandId.hashCode()) {
            case -1699362314:
                if (!commandId.equals("blurTextInput")) {
                    return;
                }
                break;
            case 3027047:
                if (!commandId.equals("blur")) {
                    return;
                }
                break;
            case 97604824:
                if (!commandId.equals("focus")) {
                    return;
                }
                reactEditText.j();
                return;
            case 1427010500:
                if (commandId.equals("setTextAndSelection")) {
                    if (args == null) {
                        w82.r("Required value was null.");
                        return;
                    }
                    int i = args.getInt(0);
                    if (i == -1) {
                        return;
                    }
                    int i2 = args.getInt(2);
                    int i3 = args.getInt(3);
                    if (i3 == -1) {
                        i3 = i2;
                    }
                    if (!args.isNull(1)) {
                        nc2 reactTextUpdate = getReactTextUpdate(args.getString(1), i);
                        reactTextUpdate.getClass();
                        reactEditText.p = true;
                        reactEditText.g(reactTextUpdate);
                        reactEditText.p = false;
                    }
                    if (i >= reactEditText.s) {
                        reactEditText.f(i2, i3);
                        return;
                    }
                    return;
                }
                return;
            case 1690703013:
                if (!commandId.equals("focusTextInput")) {
                    return;
                }
                reactEditText.j();
                return;
            default:
                return;
        }
        reactEditText.d();
    }

    @qa2(name = "acceptDragAndDropTypes")
    public final void setAcceptDragAndDropTypes(q72 view, ReadableArray acceptDragAndDropTypes) {
        view.getClass();
        if (acceptDragAndDropTypes == null) {
            view.setDragAndDropFilter(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = acceptDragAndDropTypes.size();
        for (int i = 0; i < size; i++) {
            String string = acceptDragAndDropTypes.getString(i);
            if (string != null) {
                arrayList.add(string);
            }
        }
        view.setDragAndDropFilter(arrayList);
    }

    @qa2(defaultBoolean = true, name = "allowFontScaling")
    public final void setAllowFontScaling(q72 view, boolean allowFontScaling) {
        view.getClass();
        view.setAllowFontScaling(allowFontScaling);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @qa2(name = "autoCapitalize")
    public final void setAutoCapitalize(q72 view, Dynamic autoCapitalize) {
        int i;
        String asString;
        view.getClass();
        autoCapitalize.getClass();
        if (autoCapitalize.getType() == ReadableType.Number) {
            i = autoCapitalize.asInt();
        } else {
            if (autoCapitalize.getType() == ReadableType.String && (asString = autoCapitalize.asString()) != null) {
                switch (asString.hashCode()) {
                    case 3387192:
                        if (asString.equals("none")) {
                            i = 0;
                            break;
                        }
                        break;
                    case 113318569:
                        if (asString.equals("words")) {
                            i = 8192;
                            break;
                        }
                        break;
                    case 490141296:
                        asString.equals("sentences");
                        break;
                    case 1245424234:
                        if (asString.equals("characters")) {
                            i = StringScratchKt.MAX_RETAINED_STRING_UNITS;
                            break;
                        }
                        break;
                }
            }
            i = 16384;
        }
        view.setStagedAutoCapitalize$ReactAndroid(i);
    }

    @qa2(name = "autoCorrect")
    public final void setAutoCorrect(q72 view, Boolean autoCorrect) {
        view.getClass();
        jc2 jc2Var = Companion;
        int i = a21.h(autoCorrect, Boolean.TRUE) ? 32768 : a21.h(autoCorrect, Boolean.FALSE) ? 524288 : 0;
        jc2Var.getClass();
        jc2.c(view, 557056, i);
    }

    @qa2(defaultBoolean = false, name = "autoFocus")
    public final void setAutoFocus(q72 view, boolean autoFocus) {
        view.getClass();
        view.setAutoFocus(autoFocus);
    }

    @ra2(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(q72 view, int index, Integer color) {
        view.getClass();
        f00.b0(view, qi1.i, color);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(q72 view, int index, float borderRadius) {
        view.getClass();
        f00.c0(view, (ni) ni.v.get(index), Float.isNaN(borderRadius) ? null : new df1(borderRadius, ef1.h));
    }

    @qa2(name = "borderStyle")
    public final void setBorderStyle(q72 view, String borderStyle) {
        pi piVar;
        view.getClass();
        if (borderStyle != null) {
            pi.h.getClass();
            piVar = ks1.k(borderStyle);
        } else {
            piVar = null;
        }
        f00.d0(view, piVar);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(q72 view, int index, float width) {
        view.getClass();
        f00.e0(view, (qi1) qi1.v.get(index), Float.valueOf(width));
    }

    @qa2(defaultBoolean = false, name = "caretHidden")
    public final void setCaretHidden(q72 view, boolean caretHidden) {
        view.getClass();
        if (view.getStagedInputType() == 32 && jc2.b(Companion)) {
            return;
        }
        view.setCursorVisible(!caretHidden);
    }

    @qa2(customType = "Color", name = "color")
    public final void setColor(q72 view, Integer color) {
        view.getClass();
        if (color != null) {
            view.setTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColor});
        obtainStyledAttributes.getClass();
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(0);
        if (colorStateList != null) {
            view.setTextColor(colorStateList);
        } else {
            Context context2 = view.getContext();
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException(st2.j("Could not get default text color from View Context: ", context2 != null ? context2.getClass().getCanonicalName() : "null")));
        }
    }

    @qa2(defaultBoolean = false, name = "contextMenuHidden")
    public final void setContextMenuHidden(q72 view, boolean contextMenuHidden) {
        view.getClass();
        view.setContextMenuHidden(contextMenuHidden);
    }

    @qa2(customType = "Color", name = "cursorColor")
    public final void setCursorColor(q72 view, Integer color) {
        view.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            Drawable textCursorDrawable = view.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                if (color != null) {
                    textCursorDrawable.setColorFilter(new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN));
                } else {
                    textCursorDrawable.clearColorFilter();
                }
                view.setTextCursorDrawable(textCursorDrawable);
                return;
            }
            return;
        }
        if (i == 28) {
            return;
        }
        try {
            Field declaredField = q72.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(view);
            if (i2 == 0) {
                return;
            }
            Drawable drawable = view.getContext().getDrawable(i2);
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            if (mutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                mutate.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                mutate.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{mutate, mutate});
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    @qa2(defaultBoolean = false, name = "disableFullscreenUI")
    public final void setDisableFullscreenUI(q72 view, boolean disableFullscreenUI) {
        view.getClass();
        view.setDisableFullscreenUI(disableFullscreenUI);
    }

    @qa2(defaultBoolean = true, name = "editable")
    public final void setEditable(q72 view, boolean editable) {
        view.getClass();
        view.setEnabled(editable);
    }

    @qa2(name = "fontFamily")
    public final void setFontFamily(q72 view, String fontFamily) {
        view.getClass();
        view.setFontFamily(fontFamily);
    }

    @qa2(defaultFloat = 14.0f, name = "fontSize")
    public final void setFontSize(q72 view, float fontSize) {
        view.getClass();
        view.setFontSize(fontSize);
    }

    @qa2(name = "fontStyle")
    public final void setFontStyle(q72 view, String fontStyle) {
        view.getClass();
        view.setFontStyle(fontStyle);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @qa2(name = "fontVariant")
    public final void setFontVariant(q72 view, ReadableArray fontVariant) {
        String str;
        view.getClass();
        if (fontVariant == null || fontVariant.size() == 0) {
            str = null;
        } else {
            ArrayList arrayList = new ArrayList();
            int size = fontVariant.size();
            for (int i = 0; i < size; i++) {
                String string = fontVariant.getString(i);
                if (string != null) {
                    switch (string.hashCode()) {
                        case -1983120972:
                            if (string.equals("stylistic-thirteen")) {
                                arrayList.add("'ss13'");
                                break;
                            } else {
                                break;
                            }
                        case -1933522176:
                            if (string.equals("stylistic-fifteen")) {
                                arrayList.add("'ss15'");
                                break;
                            } else {
                                break;
                            }
                        case -1534462052:
                            if (string.equals("stylistic-eighteen")) {
                                arrayList.add("'ss18'");
                                break;
                            } else {
                                break;
                            }
                        case -1195362251:
                            if (string.equals("proportional-nums")) {
                                arrayList.add("'pnum'");
                                break;
                            } else {
                                break;
                            }
                        case -1061392823:
                            if (string.equals("lining-nums")) {
                                arrayList.add("'lnum'");
                                break;
                            } else {
                                break;
                            }
                        case -899039099:
                            if (string.equals("historical-ligatures")) {
                                arrayList.add("'hlig'");
                                break;
                            } else {
                                break;
                            }
                        case -771984547:
                            if (string.equals("tabular-nums")) {
                                arrayList.add("'tnum'");
                                break;
                            } else {
                                break;
                            }
                        case -672279417:
                            if (string.equals("discretionary-ligatures")) {
                                arrayList.add("'dlig'");
                                break;
                            } else {
                                break;
                            }
                        case -659678800:
                            if (string.equals("oldstyle-nums")) {
                                arrayList.add("'onum'");
                                break;
                            } else {
                                break;
                            }
                        case 249095901:
                            if (string.equals("no-contextual")) {
                                arrayList.add("'calt' off");
                                break;
                            } else {
                                break;
                            }
                        case 273808209:
                            if (string.equals("contextual")) {
                                arrayList.add("'calt'");
                                break;
                            } else {
                                break;
                            }
                        case 289909490:
                            if (string.equals("no-common-ligatures")) {
                                arrayList.add("'liga' off");
                                arrayList.add("'clig' off");
                                break;
                            } else {
                                break;
                            }
                        case 296506098:
                            if (string.equals("stylistic-eight")) {
                                arrayList.add("'ss08'");
                                break;
                            } else {
                                break;
                            }
                        case 309330544:
                            if (string.equals("stylistic-seven")) {
                                arrayList.add("'ss07'");
                                break;
                            } else {
                                break;
                            }
                        case 310339585:
                            if (string.equals("stylistic-three")) {
                                arrayList.add("'ss03'");
                                break;
                            } else {
                                break;
                            }
                        case 604478526:
                            if (string.equals("stylistic-eleven")) {
                                arrayList.add("'ss11'");
                                break;
                            } else {
                                break;
                            }
                        case 915975441:
                            if (string.equals("no-historical-ligatures")) {
                                arrayList.add("'hlig' off");
                                break;
                            } else {
                                break;
                            }
                        case 979426287:
                            if (string.equals("stylistic-five")) {
                                arrayList.add("'ss05'");
                                break;
                            } else {
                                break;
                            }
                        case 979432035:
                            if (string.equals("stylistic-four")) {
                                arrayList.add("'ss04'");
                                break;
                            } else {
                                break;
                            }
                        case 979664367:
                            if (string.equals("stylistic-nine")) {
                                arrayList.add("'ss09'");
                                break;
                            } else {
                                break;
                            }
                        case 1001434505:
                            if (string.equals("stylistic-one")) {
                                arrayList.add("'ss01'");
                                break;
                            } else {
                                break;
                            }
                        case 1001438213:
                            if (string.equals("stylistic-six")) {
                                arrayList.add("'ss06'");
                                break;
                            } else {
                                break;
                            }
                        case 1001439040:
                            if (string.equals("stylistic-ten")) {
                                arrayList.add("'ss10'");
                                break;
                            } else {
                                break;
                            }
                        case 1001439599:
                            if (string.equals("stylistic-two")) {
                                arrayList.add("'ss02'");
                                break;
                            } else {
                                break;
                            }
                        case 1030714463:
                            if (string.equals("stylistic-sixteen")) {
                                arrayList.add("'ss16'");
                                break;
                            } else {
                                break;
                            }
                        case 1044065430:
                            if (string.equals("stylistic-twelve")) {
                                arrayList.add("'ss12'");
                                break;
                            } else {
                                break;
                            }
                        case 1044067310:
                            if (string.equals("stylistic-twenty")) {
                                arrayList.add("'ss20'");
                                break;
                            } else {
                                break;
                            }
                        case 1082592379:
                            if (string.equals("no-discretionary-ligatures")) {
                                arrayList.add("'dlig' off");
                                break;
                            } else {
                                break;
                            }
                        case 1183323111:
                            if (string.equals("small-caps")) {
                                arrayList.add("'smcp'");
                                break;
                            } else {
                                break;
                            }
                        case 1223989350:
                            if (string.equals("common-ligatures")) {
                                arrayList.add("'liga'");
                                arrayList.add("'clig'");
                                break;
                            } else {
                                break;
                            }
                        case 1463562569:
                            if (string.equals("stylistic-nineteen")) {
                                arrayList.add("'ss19'");
                                break;
                            } else {
                                break;
                            }
                        case 1648446397:
                            if (string.equals("stylistic-fourteen")) {
                                arrayList.add("'ss14'");
                                break;
                            } else {
                                break;
                            }
                        case 2097122634:
                            if (string.equals("stylistic-seventeen")) {
                                arrayList.add("'ss17'");
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
            str = us.o0(arrayList, ", ", null, null, null, 62);
        }
        view.setFontFeatureSettings(str);
    }

    @qa2(name = "fontVariationSettings")
    public final void setFontVariationSettings(q72 view, String fontVariationSettings) {
        view.getClass();
        view.setReactFontVariationSettings$ReactAndroid(fontVariationSettings);
    }

    @qa2(name = "fontWeight")
    public final void setFontWeight(q72 view, String fontWeight) {
        view.getClass();
        view.setFontWeight(fontWeight);
    }

    @qa2(name = "importantForAutofill")
    public final void setImportantForAutofill(q72 view, String value) {
        int i;
        view.getClass();
        if (value != null) {
            int hashCode = value.hashCode();
            if (hashCode != 3521) {
                if (hashCode != 119527) {
                    if (hashCode != 1723649149) {
                        if (hashCode == 1828836387 && value.equals("yesExcludeDescendants")) {
                            i = 4;
                        }
                    } else if (value.equals("noExcludeDescendants")) {
                        i = 8;
                    }
                } else if (value.equals("yes")) {
                    i = 1;
                }
            } else if (value.equals("no")) {
                i = 2;
            }
            setImportantForAutofill(view, i);
        }
        i = 0;
        setImportantForAutofill(view, i);
    }

    @qa2(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(q72 view, boolean includepad) {
        view.getClass();
        view.setIncludeFontPadding(includepad);
    }

    @qa2(name = "inlineImageLeft")
    public final void setInlineImageLeft(q72 view, String resource) {
        view.getClass();
        Context context = view.getContext();
        context.getClass();
        view.setCompoundDrawablesWithIntrinsicBounds(ni2.b(context, resource), 0, 0, 0);
    }

    @qa2(name = "inlineImagePadding")
    public final void setInlineImagePadding(q72 view, int padding) {
        view.getClass();
        view.setCompoundDrawablePadding(padding);
    }

    @qa2(name = "keyboardType")
    public final void setKeyboardType(q72 view, String keyboardType) {
        int i;
        view.getClass();
        if (KEYBOARD_TYPE_NUMERIC.equalsIgnoreCase(keyboardType)) {
            i = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (KEYBOARD_TYPE_NUMBER_PAD.equalsIgnoreCase(keyboardType)) {
            i = 2;
        } else if (KEYBOARD_TYPE_DECIMAL_PAD.equalsIgnoreCase(keyboardType)) {
            i = INPUT_TYPE_KEYBOARD_DECIMAL_PAD;
        } else if (KEYBOARD_TYPE_EMAIL_ADDRESS.equalsIgnoreCase(keyboardType)) {
            if (jc2.b(Companion)) {
                view.setCursorVisible(false);
            }
            i = 33;
        } else {
            i = KEYBOARD_TYPE_PHONE_PAD.equalsIgnoreCase(keyboardType) ? 3 : KEYBOARD_TYPE_VISIBLE_PASSWORD.equalsIgnoreCase(keyboardType) ? 144 : KEYBOARD_TYPE_URI.equalsIgnoreCase(keyboardType) ? 16 : 1;
        }
        jc2 jc2Var = Companion;
        jc2Var.getClass();
        jc2.c(view, 15, i);
        jc2.a(jc2Var, view);
    }

    @qa2(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(q72 view, float letterSpacing) {
        view.getClass();
        view.setLetterSpacingPt(letterSpacing);
    }

    @qa2(defaultFloat = 0.0f, name = "lineHeight")
    public final void setLineHeight(q72 view, int lineHeight) {
        view.getClass();
        view.setLineHeight(lineHeight);
    }

    @qa2(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public final void setMaxFontSizeMultiplier(q72 view, float maxFontSizeMultiplier) {
        view.getClass();
        view.setMaxFontSizeMultiplier(maxFontSizeMultiplier);
    }

    @qa2(name = "maxLength")
    public final void setMaxLength(q72 view, Integer maxLength) {
        view.getClass();
        InputFilter[] filters = view.getFilters();
        InputFilter[] inputFilterArr = EMPTY_FILTERS;
        if (maxLength == null) {
            filters.getClass();
            if (!(filters.length == 0)) {
                LinkedList linkedList = new LinkedList();
                e0 e0Var = new e0(filters);
                while (e0Var.hasNext()) {
                    InputFilter inputFilter = (InputFilter) e0Var.next();
                    if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                        linkedList.add(inputFilter);
                    }
                }
                if (!linkedList.isEmpty()) {
                    filters = (InputFilter[]) linkedList.toArray(new InputFilter[0]);
                }
            }
            filters = inputFilterArr;
        } else {
            filters.getClass();
            if (filters.length == 0) {
                filters = new InputFilter[]{new InputFilter.LengthFilter(maxLength.intValue())};
            } else {
                int length = filters.length;
                boolean z = false;
                for (int i = 0; i < length; i++) {
                    if (filters[i] instanceof InputFilter.LengthFilter) {
                        filters[i] = new InputFilter.LengthFilter(maxLength.intValue());
                        z = true;
                    }
                }
                if (!z) {
                    inputFilterArr = new InputFilter[filters.length + 1];
                    System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
                    filters[filters.length] = new InputFilter.LengthFilter(maxLength.intValue());
                    filters = inputFilterArr;
                }
            }
        }
        view.setFilters(filters);
    }

    @qa2(defaultBoolean = false, name = "multiline")
    public final void setMultiline(q72 view, boolean multiline) {
        view.getClass();
        jc2 jc2Var = Companion;
        int i = multiline ? 0 : 131072;
        int i2 = multiline ? 131072 : 0;
        jc2Var.getClass();
        jc2.c(view, i, i2);
    }

    @qa2(defaultInt = 1, name = "numberOfLines")
    public final void setNumLines(q72 view, int numLines) {
        view.getClass();
        view.setLines(numLines);
    }

    @qa2(defaultBoolean = false, name = "onContentSizeChange")
    public final void setOnContentSizeChange(q72 view, boolean onContentSizeChange) {
        view.getClass();
        if (onContentSizeChange) {
            view.setContentSizeWatcher(new fc2(view, 0));
        } else {
            view.setContentSizeWatcher(null);
        }
    }

    @qa2(defaultBoolean = false, name = "onKeyPress")
    public final void setOnKeyPress(q72 view, boolean onKeyPress) {
        view.getClass();
        view.setOnKeyPress(onKeyPress);
    }

    @qa2(defaultBoolean = false, name = "onScroll")
    public final void setOnScroll(q72 view, boolean onScroll) {
        view.getClass();
        if (onScroll) {
            view.setScrollWatcher(new fc2(view, 1));
        } else {
            view.setScrollWatcher(null);
        }
    }

    @qa2(defaultBoolean = false, name = "onSelectionChange")
    public final void setOnSelectionChange(q72 view, boolean onSelectionChange) {
        view.getClass();
        if (onSelectionChange) {
            view.setSelectionWatcher$ReactAndroid(new fc2(view, 2));
        } else {
            view.setSelectionWatcher$ReactAndroid(null);
        }
    }

    @qa2(name = "overflow")
    public final void setOverflow(q72 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
        n20.e0(view, ay1.l, view.getOverflow$ReactAndroid());
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(q72 view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    @qa2(name = "placeholder")
    public final void setPlaceholder(q72 view, String placeholder) {
        view.getClass();
        view.setPlaceholder(placeholder);
    }

    @qa2(customType = "Color", name = "placeholderTextColor")
    public final void setPlaceholderTextColor(q72 view, Integer color) {
        view.getClass();
        if (color != null) {
            view.setHintTextColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.textColorHint});
        obtainStyledAttributes.getClass();
        view.setHintTextColor(obtainStyledAttributes.getColorStateList(0));
    }

    public final void setReactTextViewManagerCallback(vc2 vc2Var) {
        this.reactTextViewManagerCallback = vc2Var;
    }

    @qa2(name = "returnKeyLabel")
    public final void setReturnKeyLabel(q72 view, String returnKeyLabel) {
        view.getClass();
        view.setImeActionLabel(returnKeyLabel, IME_ACTION_ID);
    }

    @qa2(name = "returnKeyType")
    public final void setReturnKeyType(q72 view, String returnKeyType) {
        view.getClass();
        view.setReturnKeyType(returnKeyType);
    }

    @qa2(defaultBoolean = false, name = "secureTextEntry")
    public final void setSecureTextEntry(q72 view, boolean password) {
        view.getClass();
        jc2 jc2Var = Companion;
        int i = password ? 128 : 0;
        jc2Var.getClass();
        jc2.c(view, 144, i);
        jc2.a(jc2Var, view);
    }

    @qa2(defaultBoolean = false, name = "selectTextOnFocus")
    public final void setSelectTextOnFocus(q72 view, boolean selectTextOnFocus) {
        view.getClass();
        view.setSelectTextOnFocus(selectTextOnFocus);
    }

    @qa2(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(q72 view, Integer color) {
        view.getClass();
        if (color != null) {
            view.setHighlightColor(color.intValue());
            return;
        }
        Context context = view.getContext();
        context.getClass();
        view.setHighlightColor(ij.s(context));
    }

    @qa2(customType = "Color", name = "selectionHandleColor")
    public final void setSelectionHandleColor(q72 view, Integer color) {
        int i;
        view.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Drawable textSelectHandle = view.getTextSelectHandle();
            Drawable mutate = textSelectHandle != null ? textSelectHandle.mutate() : null;
            if (mutate == null) {
                w82.r("Required value was null.");
                return;
            }
            Drawable textSelectHandleLeft = view.getTextSelectHandleLeft();
            Drawable mutate2 = textSelectHandleLeft != null ? textSelectHandleLeft.mutate() : null;
            if (mutate2 == null) {
                w82.r("Required value was null.");
                return;
            }
            Drawable textSelectHandleRight = view.getTextSelectHandleRight();
            Drawable mutate3 = textSelectHandleRight != null ? textSelectHandleRight.mutate() : null;
            if (mutate3 == null) {
                w82.r("Required value was null.");
                return;
            }
            if (color != null) {
                BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(color.intValue(), BlendMode.SRC_IN);
                mutate.setColorFilter(blendModeColorFilter);
                mutate2.setColorFilter(blendModeColorFilter);
                mutate3.setColorFilter(blendModeColorFilter);
            } else {
                mutate.clearColorFilter();
                mutate2.clearColorFilter();
                mutate3.clearColorFilter();
            }
            view.setTextSelectHandle(mutate);
            view.setTextSelectHandleLeft(mutate2);
            view.setTextSelectHandleRight(mutate3);
            return;
        }
        if (i2 == 28) {
            return;
        }
        int length = DRAWABLE_HANDLE_RESOURCES.length;
        for (int i3 = 0; i3 < length; i3++) {
            try {
                Field declaredField = q72.class.getDeclaredField(DRAWABLE_HANDLE_RESOURCES[i3]);
                declaredField.setAccessible(true);
                i = declaredField.getInt(view);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
            if (i == 0) {
                return;
            }
            Drawable drawable = view.getContext().getDrawable(i);
            Drawable mutate4 = drawable != null ? drawable.mutate() : null;
            if (mutate4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (color != null) {
                mutate4.setColorFilter(color.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                mutate4.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField(DRAWABLE_HANDLE_FIELDS[i3]);
            declaredField3.setAccessible(true);
            declaredField3.set(obj, mutate4);
        }
    }

    @qa2(name = "submitBehavior")
    public final void setSubmitBehavior(q72 view, String submitBehavior) {
        view.getClass();
        view.setSubmitBehavior(submitBehavior);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r4.equals("auto") == false) goto L42;
     */
    @defpackage.qa2(name = "textAlign")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlign(defpackage.q72 r3, java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            java.lang.String r2 = "justify"
            boolean r2 = r2.equals(r4)
            r0 = 3
            r1 = 26
            if (r2 == 0) goto L19
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r1) goto L15
            defpackage.vz.o(r3)
        L15:
            r3.setGravityHorizontal$ReactAndroid(r0)
            return
        L19:
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r1) goto L20
            defpackage.vz.A(r3)
        L20:
            r2 = 0
            if (r4 == 0) goto L8b
            int r1 = r4.hashCode()
            switch(r1) {
                case -1364013995: goto L6f;
                case 100571: goto L5f;
                case 3005871: goto L56;
                case 3317767: goto L49;
                case 108511772: goto L3b;
                case 109757538: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L77
        L2b:
            java.lang.String r0 = "start"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L34
            goto L77
        L34:
            r2 = 8388611(0x800003, float:1.1754948E-38)
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L3b:
            java.lang.String r0 = "right"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L44
            goto L77
        L44:
            r2 = 5
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L49:
            java.lang.String r1 = "left"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L52
            goto L77
        L52:
            r3.setGravityHorizontal$ReactAndroid(r0)
            return
        L56:
            java.lang.String r0 = "auto"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L8b
            goto L77
        L5f:
            java.lang.String r0 = "end"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L68
            goto L77
        L68:
            r2 = 8388613(0x800005, float:1.175495E-38)
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L6f:
            java.lang.String r0 = "center"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L86
        L77:
            java.lang.String r0 = "Invalid textAlign: "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            defpackage.wg0.t(r0, r4)
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L86:
            r2 = 1
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        L8b:
            r3.setGravityHorizontal$ReactAndroid(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlign(q72, java.lang.String):void");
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
    public final void setTextAlignVertical(defpackage.q72 r2, java.lang.String r3) {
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
            r2.setGravityVertical$ReactAndroid(r1)
            return
        L26:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L2f
            goto L3d
        L2f:
            r1 = 16
            r2.setGravityVertical$ReactAndroid(r1)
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
            r2.setGravityVertical$ReactAndroid(r1)
            return
        L4c:
            r1 = 80
            r2.setGravityVertical$ReactAndroid(r1)
            return
        L52:
            r2.setGravityVertical$ReactAndroid(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlignVertical(q72, java.lang.String):void");
    }

    @qa2(name = "autoComplete")
    public final void setTextContentType(q72 view, String autoComplete) {
        view.getClass();
        if (autoComplete == null) {
            setImportantForAutofill(view, 2);
            return;
        }
        if ("off".equals(autoComplete)) {
            setImportantForAutofill(view, 2);
            return;
        }
        Map<String, String> map = REACT_PROPS_AUTOFILL_HINTS_MAP;
        if (!map.containsKey(autoComplete)) {
            wg0.t("ReactNative", "Invalid autoComplete: ".concat(autoComplete));
            setImportantForAutofill(view, 2);
            return;
        }
        String[] strArr = new String[1];
        String str = map.get(autoComplete);
        if (str == null) {
            w82.r("Required value was null.");
        } else {
            strArr[0] = str;
            setAutofillHints(view, strArr);
        }
    }

    @qa2(name = "textDecorationLine")
    public final void setTextDecorationLine(q72 view, String textDecorationLineString) {
        List list;
        Collection collection;
        view.getClass();
        view.setPaintFlags(view.getPaintFlags() & (-25));
        if (textDecorationLineString == null) {
            return;
        }
        Pattern compile = Pattern.compile(" ");
        compile.getClass();
        yx2.V0(0);
        Matcher matcher = compile.matcher(textDecorationLineString);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i = 0;
            do {
                arrayList.add(textDecorationLineString.subSequence(i, matcher.start()).toString());
                i = matcher.end();
            } while (matcher.find());
            arrayList.add(textDecorationLineString.subSequence(i, textDecorationLineString.length()).toString());
            list = arrayList;
        } else {
            list = zk2.w(textDecorationLineString.toString());
        }
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    collection = us.D0(listIterator.nextIndex() + 1, list);
                    break;
                }
            }
        }
        collection = zc0.h;
        for (String str : (String[]) collection.toArray(new String[0])) {
            if (a21.h(str, "underline")) {
                view.setPaintFlags(view.getPaintFlags() | 8);
            } else if (a21.h(str, "line-through")) {
                view.setPaintFlags(view.getPaintFlags() | 16);
            }
        }
    }

    @qa2(customType = "Color", name = "underlineColorAndroid")
    public final void setUnderlineColor(q72 view, Integer underlineColor) {
        view.getClass();
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                Drawable mutate = background.mutate();
                if (mutate == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                background = mutate;
            } catch (NullPointerException e) {
                wg0.h(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e);
            }
        }
        if (underlineColor == null) {
            background.clearColorFilter();
        } else {
            background.setColorFilter(underlineColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    @qa2(defaultBoolean = true, name = "showSoftInputOnFocus")
    public final void showKeyboardOnFocus(q72 view, boolean showKeyboardOnFocus) {
        view.getClass();
        view.setShowSoftInputOnFocus(showKeyboardOnFocus);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(q72 view, Object extraData) {
        int i;
        view.getClass();
        extraData.getClass();
        if (extraData instanceof nc2) {
            if (view.getSelectionStart() == view.getSelectionEnd()) {
                Editable text = view.getText();
                i = ((nc2) extraData).a.length() - ((text != null ? text.length() : 0) - view.getSelectionStart());
            } else {
                i = -1;
            }
            int i2 = i;
            nc2 nc2Var = (nc2) extraData;
            view.g(nc2Var);
            if (nc2Var.b >= view.s) {
                view.f(i, i2);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(q72 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        QwertyKeyListener qwertyKeyListener = q72.a0;
        if (view.getStateWrapper() == null) {
            view.setPadding(0, 0, 0, 0);
        }
        view.setStateWrapper(stateWrapper);
        ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
        if (stateDataMapBuffer != null) {
            return getReactTextUpdate(view, props, stateDataMapBuffer);
        }
        return null;
    }
}
