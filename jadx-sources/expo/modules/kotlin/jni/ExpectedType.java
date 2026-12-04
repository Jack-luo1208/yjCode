package expo.modules.kotlin.jni;

import defpackage.a21;
import defpackage.mc;
import defpackage.qy;
import java.util.Arrays;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lexpo/modules/kotlin/jni/ExpectedType;", "", "", "getCombinedTypes", "()I", "", "Lexpo/modules/kotlin/jni/SingleType;", "getPossibleTypes", "()[Lexpo/modules/kotlin/jni/SingleType;", "getFirstType", "()Lexpo/modules/kotlin/jni/SingleType;", "pa3", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ExpectedType {
    public final SingleType[] a;
    public final int b;

    public ExpectedType(SingleType... singleTypeArr) {
        this.a = singleTypeArr;
        int i = 0;
        for (SingleType singleType : singleTypeArr) {
            i |= singleType.getCppType();
        }
        this.b = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExpectedType(defpackage.qy... r8) {
        /*
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.length
            r0.<init>(r1)
            int r1 = r8.length
            r2 = 0
            r3 = r2
        L9:
            if (r3 >= r1) goto L19
            r4 = r8[r3]
            expo.modules.kotlin.jni.SingleType r5 = new expo.modules.kotlin.jni.SingleType
            r6 = 0
            r5.<init>(r4, r6)
            r0.add(r5)
            int r3 = r3 + 1
            goto L9
        L19:
            expo.modules.kotlin.jni.SingleType[] r8 = new expo.modules.kotlin.jni.SingleType[r2]
            java.lang.Object[] r8 = r0.toArray(r8)
            expo.modules.kotlin.jni.SingleType[] r8 = (expo.modules.kotlin.jni.SingleType[]) r8
            int r0 = r8.length
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r0)
            expo.modules.kotlin.jni.SingleType[] r8 = (expo.modules.kotlin.jni.SingleType[]) r8
            r7.<init>(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.kotlin.jni.ExpectedType.<init>(qy[]):void");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ExpectedType)) {
            return false;
        }
        SingleType[] singleTypeArr = this.a;
        int length = singleTypeArr.length;
        SingleType[] singleTypeArr2 = ((ExpectedType) obj).a;
        if (length != singleTypeArr2.length) {
            return false;
        }
        int length2 = singleTypeArr.length;
        for (int i = 0; i < length2; i++) {
            SingleType singleType = singleTypeArr[i];
            qy qyVar = singleType.a;
            SingleType singleType2 = singleTypeArr2[i];
            if (qyVar != singleType2.a || !a21.h(singleType, singleType2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: getCombinedTypes, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final SingleType getFirstType() {
        return (SingleType) mc.o0(this.a);
    }

    /* renamed from: getPossibleTypes, reason: from getter */
    public final SingleType[] getA() {
        return this.a;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a) + (this.b * 31);
    }
}
