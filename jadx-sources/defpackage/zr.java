package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lzr;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "sr", "expo-clipboard_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class zr extends qn1 {
    public final qz2 c = new qz2(new c7(5, this));
    public sr d;

    public static final ClipData.Item d(zr zrVar, ClipboardManager clipboardManager) {
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip != null) {
            if (primaryClip.getItemCount() <= 0) {
                primaryClip = null;
            }
            if (primaryClip != null) {
                return primaryClip.getItemAt(0);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0256 A[Catch: all -> 0x04a7, TryCatch #2 {all -> 0x04a7, blocks: (B:3:0x002c, B:6:0x0052, B:7:0x0136, B:10:0x0184, B:121:0x01b8, B:124:0x01bd, B:127:0x01ca, B:128:0x01c2, B:12:0x01d0, B:14:0x01e0, B:16:0x0242, B:18:0x0256, B:20:0x02bc, B:81:0x02ff, B:84:0x0304, B:87:0x0311, B:88:0x0309, B:22:0x0316, B:25:0x037a, B:31:0x03b1, B:34:0x03b6, B:37:0x03c3, B:38:0x03bb, B:41:0x03ac, B:42:0x03c8, B:44:0x03ea, B:46:0x0450, B:51:0x03fc, B:53:0x0406, B:54:0x0410, B:56:0x0416, B:57:0x0420, B:59:0x0426, B:60:0x0430, B:62:0x0436, B:63:0x0444, B:67:0x0362, B:70:0x0367, B:73:0x0374, B:74:0x036c, B:77:0x035d, B:91:0x02fa, B:92:0x0268, B:94:0x0272, B:95:0x027c, B:97:0x0282, B:98:0x028c, B:100:0x0292, B:101:0x029c, B:103:0x02a2, B:104:0x02b0, B:105:0x01f0, B:107:0x01f8, B:108:0x0202, B:110:0x0208, B:111:0x0212, B:113:0x0218, B:114:0x0222, B:116:0x0228, B:117:0x0236, B:131:0x01b3, B:135:0x016b, B:138:0x0170, B:141:0x017d, B:142:0x0175, B:145:0x0166, B:146:0x006e, B:168:0x00a2, B:171:0x00a7, B:174:0x00b4, B:175:0x00ac, B:148:0x00ba, B:150:0x00cb, B:152:0x00e7, B:154:0x00fa, B:155:0x0103, B:157:0x0109, B:158:0x0112, B:160:0x0118, B:161:0x0121, B:163:0x0127, B:164:0x0130, B:178:0x009d, B:119:0x019e, B:133:0x0156, B:79:0x02e5, B:29:0x039a, B:166:0x0088, B:65:0x034d), top: B:2:0x002c, inners: #0, #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03ea A[Catch: all -> 0x04a7, TryCatch #2 {all -> 0x04a7, blocks: (B:3:0x002c, B:6:0x0052, B:7:0x0136, B:10:0x0184, B:121:0x01b8, B:124:0x01bd, B:127:0x01ca, B:128:0x01c2, B:12:0x01d0, B:14:0x01e0, B:16:0x0242, B:18:0x0256, B:20:0x02bc, B:81:0x02ff, B:84:0x0304, B:87:0x0311, B:88:0x0309, B:22:0x0316, B:25:0x037a, B:31:0x03b1, B:34:0x03b6, B:37:0x03c3, B:38:0x03bb, B:41:0x03ac, B:42:0x03c8, B:44:0x03ea, B:46:0x0450, B:51:0x03fc, B:53:0x0406, B:54:0x0410, B:56:0x0416, B:57:0x0420, B:59:0x0426, B:60:0x0430, B:62:0x0436, B:63:0x0444, B:67:0x0362, B:70:0x0367, B:73:0x0374, B:74:0x036c, B:77:0x035d, B:91:0x02fa, B:92:0x0268, B:94:0x0272, B:95:0x027c, B:97:0x0282, B:98:0x028c, B:100:0x0292, B:101:0x029c, B:103:0x02a2, B:104:0x02b0, B:105:0x01f0, B:107:0x01f8, B:108:0x0202, B:110:0x0208, B:111:0x0212, B:113:0x0218, B:114:0x0222, B:116:0x0228, B:117:0x0236, B:131:0x01b3, B:135:0x016b, B:138:0x0170, B:141:0x017d, B:142:0x0175, B:145:0x0166, B:146:0x006e, B:168:0x00a2, B:171:0x00a7, B:174:0x00b4, B:175:0x00ac, B:148:0x00ba, B:150:0x00cb, B:152:0x00e7, B:154:0x00fa, B:155:0x0103, B:157:0x0109, B:158:0x0112, B:160:0x0118, B:161:0x0121, B:163:0x0127, B:164:0x0130, B:178:0x009d, B:119:0x019e, B:133:0x0156, B:79:0x02e5, B:29:0x039a, B:166:0x0088, B:65:0x034d), top: B:2:0x002c, inners: #0, #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03fc A[Catch: all -> 0x04a7, TryCatch #2 {all -> 0x04a7, blocks: (B:3:0x002c, B:6:0x0052, B:7:0x0136, B:10:0x0184, B:121:0x01b8, B:124:0x01bd, B:127:0x01ca, B:128:0x01c2, B:12:0x01d0, B:14:0x01e0, B:16:0x0242, B:18:0x0256, B:20:0x02bc, B:81:0x02ff, B:84:0x0304, B:87:0x0311, B:88:0x0309, B:22:0x0316, B:25:0x037a, B:31:0x03b1, B:34:0x03b6, B:37:0x03c3, B:38:0x03bb, B:41:0x03ac, B:42:0x03c8, B:44:0x03ea, B:46:0x0450, B:51:0x03fc, B:53:0x0406, B:54:0x0410, B:56:0x0416, B:57:0x0420, B:59:0x0426, B:60:0x0430, B:62:0x0436, B:63:0x0444, B:67:0x0362, B:70:0x0367, B:73:0x0374, B:74:0x036c, B:77:0x035d, B:91:0x02fa, B:92:0x0268, B:94:0x0272, B:95:0x027c, B:97:0x0282, B:98:0x028c, B:100:0x0292, B:101:0x029c, B:103:0x02a2, B:104:0x02b0, B:105:0x01f0, B:107:0x01f8, B:108:0x0202, B:110:0x0208, B:111:0x0212, B:113:0x0218, B:114:0x0222, B:116:0x0228, B:117:0x0236, B:131:0x01b3, B:135:0x016b, B:138:0x0170, B:141:0x017d, B:142:0x0175, B:145:0x0166, B:146:0x006e, B:168:0x00a2, B:171:0x00a7, B:174:0x00b4, B:175:0x00ac, B:148:0x00ba, B:150:0x00cb, B:152:0x00e7, B:154:0x00fa, B:155:0x0103, B:157:0x0109, B:158:0x0112, B:160:0x0118, B:161:0x0121, B:163:0x0127, B:164:0x0130, B:178:0x009d, B:119:0x019e, B:133:0x0156, B:79:0x02e5, B:29:0x039a, B:166:0x0088, B:65:0x034d), top: B:2:0x002c, inners: #0, #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x034d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0268 A[Catch: all -> 0x04a7, TryCatch #2 {all -> 0x04a7, blocks: (B:3:0x002c, B:6:0x0052, B:7:0x0136, B:10:0x0184, B:121:0x01b8, B:124:0x01bd, B:127:0x01ca, B:128:0x01c2, B:12:0x01d0, B:14:0x01e0, B:16:0x0242, B:18:0x0256, B:20:0x02bc, B:81:0x02ff, B:84:0x0304, B:87:0x0311, B:88:0x0309, B:22:0x0316, B:25:0x037a, B:31:0x03b1, B:34:0x03b6, B:37:0x03c3, B:38:0x03bb, B:41:0x03ac, B:42:0x03c8, B:44:0x03ea, B:46:0x0450, B:51:0x03fc, B:53:0x0406, B:54:0x0410, B:56:0x0416, B:57:0x0420, B:59:0x0426, B:60:0x0430, B:62:0x0436, B:63:0x0444, B:67:0x0362, B:70:0x0367, B:73:0x0374, B:74:0x036c, B:77:0x035d, B:91:0x02fa, B:92:0x0268, B:94:0x0272, B:95:0x027c, B:97:0x0282, B:98:0x028c, B:100:0x0292, B:101:0x029c, B:103:0x02a2, B:104:0x02b0, B:105:0x01f0, B:107:0x01f8, B:108:0x0202, B:110:0x0208, B:111:0x0212, B:113:0x0218, B:114:0x0222, B:116:0x0228, B:117:0x0236, B:131:0x01b3, B:135:0x016b, B:138:0x0170, B:141:0x017d, B:142:0x0175, B:145:0x0166, B:146:0x006e, B:168:0x00a2, B:171:0x00a7, B:174:0x00b4, B:175:0x00ac, B:148:0x00ba, B:150:0x00cb, B:152:0x00e7, B:154:0x00fa, B:155:0x0103, B:157:0x0109, B:158:0x0112, B:160:0x0118, B:161:0x0121, B:163:0x0127, B:164:0x0130, B:178:0x009d, B:119:0x019e, B:133:0x0156, B:79:0x02e5, B:29:0x039a, B:166:0x0088, B:65:0x034d), top: B:2:0x002c, inners: #0, #1, #3, #4, #5, #6 }] */
    @Override // defpackage.qn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.un1 a() {
        /*
            Method dump skipped, instructions count: 1196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zr.a():un1");
    }

    public final ClipboardManager e() {
        Object systemService = f().getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        throw new bs(0);
    }

    public final ReactApplicationContext f() {
        ReactApplicationContext f = b().b.f();
        if (f != null) {
            return f;
        }
        ya.i("React Application Context is null");
        return null;
    }
}
