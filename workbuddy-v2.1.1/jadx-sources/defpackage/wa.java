package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.modal.ReactModalHostManager;
import expo.modules.kotlin.records.Field;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class wa implements jr0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ wa(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        ImageDecoder.Source createSource;
        Bitmap decodeBitmap;
        jp0 jp0Var;
        boolean z;
        f21 f21Var;
        Collection values;
        Object obj;
        Object obj2;
        Pair pair;
        List list = null;
        switch (this.h) {
            case 0:
                return new oi3((xa) this.i, (WeakReference) this.j);
            case 1:
                ((sq) this.i).a.remove((Class) this.j);
                return Unit.INSTANCE;
            case 2:
                Context context = (Context) this.i;
                Uri uri = (Uri) this.j;
                ContentResolver contentResolver = context.getContentResolver();
                if (Build.VERSION.SDK_INT < 28) {
                    return MediaStore.Images.Media.getBitmap(contentResolver, uri);
                }
                createSource = ImageDecoder.createSource(contentResolver, uri);
                createSource.getClass();
                decodeBitmap = ImageDecoder.decodeBitmap(createSource);
                return decodeBitmap;
            case 3:
                h21 h21Var = (h21) this.i;
                p63 p63Var = (p63) this.j;
                mv1 b = ((r63) h21Var.h).a.b();
                if (b == null) {
                    ya.i("Introspectable data is required for IntrospectableRecordConversionStrategy");
                    return null;
                }
                ov1[] ov1VarArr = b.a;
                ArrayList arrayList = new ArrayList();
                for (ov1 ov1Var : ov1VarArr) {
                    jp0[] jp0VarArr = ov1Var.b;
                    String str = ov1Var.a;
                    int length = jp0VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            jp0Var = jp0VarArr[i];
                            if (!((Class) jp0Var.i).equals(Field.class)) {
                                i++;
                            }
                        } else {
                            jp0Var = null;
                        }
                    }
                    if (jp0Var == null) {
                        f21Var = null;
                    } else {
                        Object orDefault = ((Map) jp0Var.j).getOrDefault("key", str);
                        orDefault.getClass();
                        String str2 = (String) orDefault;
                        String str3 = str2.length() == 0 ? str : str2;
                        jp0[] jp0VarArr2 = ov1Var.b;
                        int length2 = jp0VarArr2.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length2) {
                                z = false;
                            } else if (((Class) jp0VarArr2[i2].i).equals(gi2.class)) {
                                z = true;
                            } else {
                                i2++;
                            }
                        }
                        r63 r63Var = new r63(wu1.P(ov1Var.c), new s5(9));
                        g21 g21Var = new g21(2, ov1Var, ov1.class, "set", "set(Ljava/lang/Object;Ljava/lang/Object;)V", 0, 0);
                        f73.k(g21Var);
                        f21Var = new f21(str3, r63Var, g21Var, p63Var.a(r63Var), z);
                    }
                    if (f21Var != null) {
                        arrayList.add(f21Var);
                    }
                }
                return arrayList;
            case 4:
                return tj1.p0((Map) ((ot1) this.i).a.invoke(), (Map) ((ot1) this.j).a.invoke());
            case BinaryTag.DOUBLE /* 5 */:
                z42 z42Var = (z42) this.i;
                ut0 ut0Var = (ut0) this.j;
                synchronized (z42Var) {
                    try {
                        Map map = (Map) z42Var.d.get(Integer.valueOf(ut0Var.d));
                        if (map != null && (values = map.values()) != null) {
                            list = us.G0(values);
                        }
                        if (list == null) {
                            list = zc0.h;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(ut0Var);
                }
                return Unit.INSTANCE;
            case BinaryTag.LIST /* 6 */:
                return e92.c((e92) this.i, (Canvas) this.j);
            case BinaryTag.MAP /* 7 */:
                s92 s92Var = (s92) this.i;
                du duVar = (du) this.j;
                q92 q92Var = s92Var.k;
                if (q92Var == null) {
                    w82.r("onRequestClose callback must be set if back key is expected to close the modal");
                    return null;
                }
                dd ddVar = (dd) q92Var;
                ReactModalHostManager.addEventEmitters$lambda$0((EventDispatcher) ddVar.i, (v23) ddVar.j, (s92) ddVar.k, duVar);
                return Unit.INSTANCE;
            default:
                r63 r63Var2 = (r63) this.i;
                p63 p63Var2 = (p63) this.j;
                ArrayList q = fr0.q(pa3.I(r63Var2.a.a()));
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = q.iterator();
                while (it2.hasNext()) {
                    o91 o91Var = (o91) it2.next();
                    Iterator it3 = o91Var.getAnnotations().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj = it3.next();
                            if (((Annotation) obj) instanceof Field) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    Field field = (Field) obj;
                    if (field == null) {
                        pair = null;
                    } else {
                        n63 a = p63Var2.a(bq1.Q(o91Var.getReturnType()));
                        String key = field.key();
                        if (yx2.M0(key)) {
                            key = null;
                        }
                        if (key == null) {
                            key = o91Var.getName();
                        }
                        Iterator it4 = o91Var.getAnnotations().iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                obj2 = it4.next();
                                if (((Annotation) obj2) instanceof gi2) {
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        pair = new Pair(o91Var, new eh2(a, key, ((gi2) obj2) != null));
                    }
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                }
                return tj1.s0(arrayList2);
        }
    }
}
