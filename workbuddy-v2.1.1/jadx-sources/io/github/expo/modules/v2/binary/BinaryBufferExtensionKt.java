package io.github.expo.modules.v2.binary;

import io.github.expo.kolibri.binary.BinaryBuffer;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"newSharedView", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;", "limit", "", "(Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;I)Ljava/nio/ByteBuffer;", "rewind", "rewind-uOnPpUM", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;", "react_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BinaryBufferExtensionKt {
    public static final ByteBuffer newSharedView(BinaryBuffer.Companion companion, int i) {
        companion.getClass();
        ByteBuffer m12duplicateViewBdoBPnE = BinaryBuffer.m12duplicateViewBdoBPnE(BinaryBuffer.INSTANCE.m81sharedBdoBPnE());
        if (i > 0) {
            BinaryBuffer.m75setLimitimpl(m12duplicateViewBdoBPnE, i);
        }
        return m12duplicateViewBdoBPnE;
    }

    public static /* synthetic */ ByteBuffer newSharedView$default(BinaryBuffer.Companion companion, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return newSharedView(companion, i);
    }

    /* renamed from: rewind-uOnPpUM, reason: not valid java name */
    public static final ByteBuffer m102rewinduOnPpUM(ByteBuffer byteBuffer, int i) {
        byteBuffer.getClass();
        BinaryBuffer.m76setPositionimpl(byteBuffer, 0);
        if (i > 0) {
            BinaryBuffer.m75setLimitimpl(byteBuffer, i);
        }
        return byteBuffer;
    }

    /* renamed from: rewind-uOnPpUM$default, reason: not valid java name */
    public static /* synthetic */ ByteBuffer m103rewinduOnPpUM$default(ByteBuffer byteBuffer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return m102rewinduOnPpUM(byteBuffer, i);
    }
}
