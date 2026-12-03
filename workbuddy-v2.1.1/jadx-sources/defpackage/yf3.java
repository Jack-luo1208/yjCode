package defpackage;

import expo.modules.filesystem.WatchEventPayload;
import expo.modules.filesystem.WatchEventType;
import expo.modules.kotlin.records.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yf3 implements pv1 {
    public static final mv1 a;

    static {
        yf3 yf3Var = new yf3();
        int i = 22;
        ad0 ad0Var = ad0.h;
        Class<Field> cls = Field.class;
        a = new mv1(WatchEventPayload.class, new jp0[]{new jp0(av1.class, i, ad0Var)}, new ov1[]{new ov1("type", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a(WatchEventType.class, false, null), 0, yf3Var), new ov1("path", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.i, 1, yf3Var), new ov1("isDirectory", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.k, 2, yf3Var), new ov1("nativeEventFlags", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.a, 3, yf3Var), new ov1("newPath", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.j, 4, yf3Var), new ov1("newPathIsDirectory", new jp0[]{new jp0(cls, i, ad0Var)}, wv1.l, 5, yf3Var)}, new h10[]{new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24), new h10(24)});
    }

    @Override // defpackage.pv1
    public final void a(Object obj, int i, Object obj2) {
        if (i == 0) {
            obj2.getClass();
            ((WatchEventPayload) obj).type = (WatchEventType) obj2;
            return;
        }
        if (i == 1) {
            obj2.getClass();
            ((WatchEventPayload) obj).path = (String) obj2;
            return;
        }
        if (i == 2) {
            obj2.getClass();
            ((WatchEventPayload) obj).isDirectory = ((Boolean) obj2).booleanValue();
        } else if (i == 3) {
            obj2.getClass();
            ((WatchEventPayload) obj).nativeEventFlags = ((Integer) obj2).intValue();
        } else if (i == 4) {
            ((WatchEventPayload) obj).newPath = (String) obj2;
        } else if (i != 5) {
            ya.q(String.valueOf(i));
        } else {
            ((WatchEventPayload) obj).newPathIsDirectory = (Boolean) obj2;
        }
    }

    @Override // defpackage.pv1
    public final Object b(int i, Object obj) {
        if (i == 0) {
            obj.getClass();
            return ((WatchEventPayload) obj).getType();
        }
        if (i == 1) {
            obj.getClass();
            return ((WatchEventPayload) obj).getPath();
        }
        if (i == 2) {
            obj.getClass();
            return Boolean.valueOf(((WatchEventPayload) obj).isDirectory());
        }
        if (i == 3) {
            obj.getClass();
            return Integer.valueOf(((WatchEventPayload) obj).getNativeEventFlags());
        }
        if (i == 4) {
            obj.getClass();
            return ((WatchEventPayload) obj).getNewPath();
        }
        if (i == 5) {
            obj.getClass();
            return ((WatchEventPayload) obj).getNewPathIsDirectory();
        }
        ya.q(String.valueOf(i));
        return null;
    }
}
