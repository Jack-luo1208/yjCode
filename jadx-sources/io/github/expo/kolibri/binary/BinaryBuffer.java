package io.github.expo.kolibri.binary;

import defpackage.a21;
import defpackage.sg;
import defpackage.w82;
import defpackage.ya;
import defpackage.zo;
import io.github.expo.kolibri.Kolibri;
import io.github.expo.kolibri.StringExtensionsKt;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0087@\u0018\u0000 Ã\u00012\u00020\u0001:\u0002Ã\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\nJ\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u0017J\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b1\u0010/J\u0015\u00102\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0004\b3\u0010/J\u001f\u00104\u001a\u0002052\u0006\u0010\u0006\u001a\u00020-2\u0006\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020-2\u0006\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u001b¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\nJ\r\u0010A\u001a\u00020!¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020%¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020)¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020-¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020-¢\u0006\u0004\bN\u0010LJ\r\u0010O\u001a\u00020-¢\u0006\u0004\bP\u0010LJ\u0015\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020S¢\u0006\u0004\bT\u0010UJ\u0015\u0010V\u001a\u00020\u00002\u0006\u0010R\u001a\u00020W¢\u0006\u0004\bX\u0010YJ\u0015\u0010Z\u001a\u00020\u00002\u0006\u0010R\u001a\u00020[¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020\u00002\u0006\u0010R\u001a\u00020_¢\u0006\u0004\b`\u0010aJ\u0015\u0010b\u001a\u00020\u00002\u0006\u0010R\u001a\u00020c¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\u001b\u0010j\u001a\u00020\u00002\f\u0010R\u001a\b\u0012\u0004\u0012\u00020-0k¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020S¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020W¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020[¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020_¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020c¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020g¢\u0006\u0004\b~\u0010\u007fJ\u0017\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020S¢\u0006\u0005\b\u0081\u0001\u0010UJ\u0017\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020W¢\u0006\u0005\b\u0083\u0001\u0010YJ\u0017\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020[¢\u0006\u0005\b\u0085\u0001\u0010]J\u0017\u0010\u0086\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020_¢\u0006\u0005\b\u0087\u0001\u0010aJ\u0017\u0010\u0088\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0005\b\u0089\u0001\u0010iJ\u0019\u0010\u008a\u0001\u001a\u00020S2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0019\u0010\u008e\u0001\u001a\u00020W2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0019\u0010\u0091\u0001\u001a\u00020[2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010\u0094\u0001\u001a\u00020_2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0097\u0001\u001a\u00020g2\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\u0000¢\u0006\u0005\b\u009b\u0001\u0010\u0005J\u0017\u0010\u009c\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u001b¢\u0006\u0005\b\u009d\u0001\u0010\u001dJ\u0017\u0010\u009e\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0005\b\u009f\u0001\u0010\u0017J\u0017\u0010 \u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020!¢\u0006\u0005\b¡\u0001\u0010#J\u0017\u0010¢\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020%¢\u0006\u0005\b£\u0001\u0010'J\u0017\u0010¤\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020)¢\u0006\u0005\b¥\u0001\u0010+J\u0017\u0010¦\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020-¢\u0006\u0005\b§\u0001\u0010/J\u0017\u0010¨\u0001\u001a\u00020\u00002\u0006\u0010R\u001a\u00020g¢\u0006\u0005\b©\u0001\u0010iJ\"\u0010ª\u0001\u001a\u00020\u00002\u0007\u0010\u008b\u0001\u001a\u00020\u00072\u0007\u0010«\u0001\u001a\u00020\u0007¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u0011\u0010®\u0001\u001a\u00030¯\u0001¢\u0006\u0006\b°\u0001\u0010±\u0001J\u0018\u0010²\u0001\u001a\u00020\u00002\u0007\u0010\u008b\u0001\u001a\u00020\u0007¢\u0006\u0005\b³\u0001\u0010\u0017J\u000f\u0010´\u0001\u001a\u00020\u0007¢\u0006\u0005\bµ\u0001\u0010\nJ\u0018\u0010¶\u0001\u001a\u00020\u00002\u0007\u0010·\u0001\u001a\u00020\u0007¢\u0006\u0005\b¸\u0001\u0010\u0017J\u000f\u0010¹\u0001\u001a\u00020\u0007¢\u0006\u0005\bº\u0001\u0010\nJ\u001e\u0010»\u0001\u001a\u00020\u001b2\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0012\u0010¿\u0001\u001a\u00020\u0007HÖ\u0001¢\u0006\u0005\bÀ\u0001\u0010\nJ\u0012\u0010Á\u0001\u001a\u00020-HÖ\u0001¢\u0006\u0005\bÂ\u0001\u0010LR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006Ä\u0001"}, d2 = {"Lio/github/expo/kolibri/binary/BinaryBuffer;", "", "buffer", "Ljava/nio/ByteBuffer;", "constructor-impl", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "value", "", "position", "getPosition-impl", "(Ljava/nio/ByteBuffer;)I", "setPosition-impl", "(Ljava/nio/ByteBuffer;I)V", "limit", "getLimit-impl", "setLimit-impl", "remaining", "getRemaining-impl", "duplicateView", "duplicateView-BdoBPnE", "putTag", "tag", "putTag-WPjWIpM", "(Ljava/nio/ByteBuffer;I)Ljava/nio/ByteBuffer;", "getTag", "getTag-impl", "putBoolean", "", "putBoolean-WPjWIpM", "(Ljava/nio/ByteBuffer;Z)Ljava/nio/ByteBuffer;", "putInt", "putInt-WPjWIpM", "putLong", "", "putLong-WPjWIpM", "(Ljava/nio/ByteBuffer;J)Ljava/nio/ByteBuffer;", "putFloat", "", "putFloat-WPjWIpM", "(Ljava/nio/ByteBuffer;F)Ljava/nio/ByteBuffer;", "putDouble", "", "putDouble-WPjWIpM", "(Ljava/nio/ByteBuffer;D)Ljava/nio/ByteBuffer;", "putString", "", "putString-WPjWIpM", "(Ljava/nio/ByteBuffer;Ljava/lang/String;)Ljava/nio/ByteBuffer;", "putAsciiString", "putAsciiString-WPjWIpM", "putUtf16String", "putUtf16String-WPjWIpM", "putUtf16", "", "size", "putUtf16-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/String;I)V", "tryPutAscii", "tryPutAscii-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/String;I)I", "getBoolean", "getBoolean-impl", "(Ljava/nio/ByteBuffer;)Z", "getInt", "getInt-impl", "getLong", "getLong-impl", "(Ljava/nio/ByteBuffer;)J", "getFloat", "getFloat-impl", "(Ljava/nio/ByteBuffer;)F", "getDouble", "getDouble-impl", "(Ljava/nio/ByteBuffer;)D", "getString", "getString-impl", "(Ljava/nio/ByteBuffer;)Ljava/lang/String;", "getAsciiString", "getAsciiString-impl", "getUtf16String", "getUtf16String-impl", "putDoubleArray", "values", "", "putDoubleArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[D)Ljava/nio/ByteBuffer;", "putIntArray", "", "putIntArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[I)Ljava/nio/ByteBuffer;", "putLongArray", "", "putLongArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[J)Ljava/nio/ByteBuffer;", "putFloatArray", "", "putFloatArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[F)Ljava/nio/ByteBuffer;", "putBooleanArray", "", "putBooleanArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[Z)Ljava/nio/ByteBuffer;", "putByteArray", "", "putByteArray-WPjWIpM", "(Ljava/nio/ByteBuffer;[B)Ljava/nio/ByteBuffer;", "putStringCollection", "", "putStringCollection-WPjWIpM", "(Ljava/nio/ByteBuffer;Ljava/util/Collection;)Ljava/nio/ByteBuffer;", "getDoubleArray", "getDoubleArray-impl", "(Ljava/nio/ByteBuffer;)[D", "getIntArray", "getIntArray-impl", "(Ljava/nio/ByteBuffer;)[I", "getLongArray", "getLongArray-impl", "(Ljava/nio/ByteBuffer;)[J", "getFloatArray", "getFloatArray-impl", "(Ljava/nio/ByteBuffer;)[F", "getBooleanArray", "getBooleanArray-impl", "(Ljava/nio/ByteBuffer;)[Z", "getByteArray", "getByteArray-impl", "(Ljava/nio/ByteBuffer;)[B", "putDoubles", "putDoubles-WPjWIpM", "putInts", "putInts-WPjWIpM", "putLongs", "putLongs-WPjWIpM", "putFloats", "putFloats-WPjWIpM", "putBytes", "putBytes-WPjWIpM", "getDoubles", "count", "getDoubles-impl", "(Ljava/nio/ByteBuffer;I)[D", "getInts", "getInts-impl", "(Ljava/nio/ByteBuffer;I)[I", "getLongs", "getLongs-impl", "(Ljava/nio/ByteBuffer;I)[J", "getFloats", "getFloats-impl", "(Ljava/nio/ByteBuffer;I)[F", "getBytes", "getBytes-impl", "(Ljava/nio/ByteBuffer;I)[B", "putTaggedNull", "putTaggedNull-BdoBPnE", "putTaggedBoolean", "putTaggedBoolean-WPjWIpM", "putTaggedInt", "putTaggedInt-WPjWIpM", "putTaggedLong", "putTaggedLong-WPjWIpM", "putTaggedFloat", "putTaggedFloat-WPjWIpM", "putTaggedDouble", "putTaggedDouble-WPjWIpM", "putTaggedString", "putTaggedString-WPjWIpM", "putTaggedByteArray", "putTaggedByteArray-WPjWIpM", "putListHeader", "elementTag", "putListHeader-cwiCPus", "(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer;", "getListHeader", "Lio/github/expo/kolibri/binary/ListHeader;", "getListHeader-impl", "(Ljava/nio/ByteBuffer;)Lio/github/expo/kolibri/binary/ListHeader;", "putMapHeader", "putMapHeader-WPjWIpM", "getMapSize", "getMapSize-impl", "putExternalSchemaHeader", "schemaId", "putExternalSchemaHeader-WPjWIpM", "getExternalSchemaId", "getExternalSchemaId-impl", "equals", "other", "equals-impl", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "Companion", "runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BinaryBuffer {
    private static final int FOUND_NON_ASCII = 1;
    private static final int NO_ROOM = 2;
    private static final int WROTE_ASCII = 0;
    private final ByteBuffer buffer;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean LITTLE_ENDIAN = a21.h(ByteOrder.nativeOrder(), ByteOrder.LITTLE_ENDIAN);
    private static final ThreadLocal<BinaryBuffer> threadBuffer = new sg(new Supplier() { // from class: io.github.expo.kolibri.binary.BinaryBuffer$Companion$threadBuffer$1
        @Override // java.util.function.Supplier
        public /* bridge */ /* synthetic */ Object get() {
            ByteBuffer m82getOo0jTjA = m82getOo0jTjA();
            if (m82getOo0jTjA != null) {
                return BinaryBuffer.m10boximpl(m82getOo0jTjA);
            }
            return null;
        }

        /* renamed from: get-Oo0jTjA, reason: not valid java name */
        public final ByteBuffer m82getOo0jTjA() {
            ByteBuffer nativeGetBuffer;
            Kolibri.INSTANCE.load();
            nativeGetBuffer = BinaryBuffer.INSTANCE.nativeGetBuffer();
            ByteBuffer order = nativeGetBuffer.order(ByteOrder.nativeOrder());
            order.getClass();
            return BinaryBuffer.m11constructorimpl(order);
        }
    }, 0);

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0015\u001a\u00020\u0016H\u0083 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R2\u0010\u0012\u001a&\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u000b0\u000b \u0014*\u0012\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lio/github/expo/kolibri/binary/BinaryBuffer$Companion;", "", "<init>", "()V", "LITTLE_ENDIAN", "", "WROTE_ASCII", "", "FOUND_NON_ASCII", "NO_ROOM", "shared", "Lio/github/expo/kolibri/binary/BinaryBuffer;", "shared-BdoBPnE", "()Ljava/nio/ByteBuffer;", "allocate", "capacity", "allocate-WPjWIpM", "(I)Ljava/nio/ByteBuffer;", "threadBuffer", "Ljava/lang/ThreadLocal;", "kotlin.jvm.PlatformType", "nativeGetBuffer", "Ljava/nio/ByteBuffer;", "runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ByteBuffer nativeGetBuffer() {
            return BinaryBuffer.nativeGetBuffer();
        }

        /* renamed from: allocate-WPjWIpM, reason: not valid java name */
        public final ByteBuffer m80allocateWPjWIpM(int capacity) {
            ByteBuffer order = ByteBuffer.allocateDirect(capacity).order(ByteOrder.nativeOrder());
            order.getClass();
            return BinaryBuffer.m11constructorimpl(order);
        }

        /* renamed from: shared-BdoBPnE, reason: not valid java name */
        public final ByteBuffer m81sharedBdoBPnE() {
            Object obj = BinaryBuffer.threadBuffer.get();
            obj.getClass();
            return ((BinaryBuffer) obj).getBuffer();
        }
    }

    private /* synthetic */ BinaryBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BinaryBuffer m10boximpl(ByteBuffer byteBuffer) {
        return new BinaryBuffer(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: constructor-impl, reason: not valid java name */
    public static ByteBuffer m11constructorimpl(ByteBuffer byteBuffer) {
        return byteBuffer;
    }

    /* renamed from: duplicateView-BdoBPnE, reason: not valid java name */
    public static final ByteBuffer m12duplicateViewBdoBPnE(ByteBuffer byteBuffer) {
        ByteBuffer order = byteBuffer.duplicate().order(ByteOrder.nativeOrder());
        return m11constructorimpl(order);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m13equalsimpl(ByteBuffer byteBuffer, Object obj) {
        return (obj instanceof BinaryBuffer) && a21.h(byteBuffer, ((BinaryBuffer) obj).getBuffer());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m14equalsimpl0(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        return a21.h(byteBuffer, byteBuffer2);
    }

    /* renamed from: getAsciiString-impl, reason: not valid java name */
    public static final String m15getAsciiStringimpl(ByteBuffer byteBuffer) {
        if (byteBuffer.getInt(byteBuffer.position()) >= 0) {
            return m38getStringimpl(byteBuffer);
        }
        w82.r("Expected an ASCII string, found a UTF-16 one");
        return null;
    }

    /* renamed from: getBoolean-impl, reason: not valid java name */
    public static final boolean m16getBooleanimpl(ByteBuffer byteBuffer) {
        return byteBuffer.get() != 0;
    }

    /* renamed from: getBooleanArray-impl, reason: not valid java name */
    public static final boolean[] m17getBooleanArrayimpl(ByteBuffer byteBuffer) {
        int m27getIntimpl = m27getIntimpl(byteBuffer);
        boolean[] zArr = new boolean[m27getIntimpl];
        for (int i = 0; i < m27getIntimpl; i++) {
            zArr[i] = m16getBooleanimpl(byteBuffer);
        }
        return zArr;
    }

    /* renamed from: getByteArray-impl, reason: not valid java name */
    public static final byte[] m18getByteArrayimpl(ByteBuffer byteBuffer) {
        return m19getBytesimpl(byteBuffer, m27getIntimpl(byteBuffer));
    }

    /* renamed from: getBytes-impl, reason: not valid java name */
    public static final byte[] m19getBytesimpl(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }

    /* renamed from: getDouble-impl, reason: not valid java name */
    public static final double m20getDoubleimpl(ByteBuffer byteBuffer) {
        return byteBuffer.getDouble();
    }

    /* renamed from: getDoubleArray-impl, reason: not valid java name */
    public static final double[] m21getDoubleArrayimpl(ByteBuffer byteBuffer) {
        return m22getDoublesimpl(byteBuffer, m27getIntimpl(byteBuffer));
    }

    /* renamed from: getDoubles-impl, reason: not valid java name */
    public static final double[] m22getDoublesimpl(ByteBuffer byteBuffer, int i) {
        double[] dArr = new double[i];
        byteBuffer.asDoubleBuffer().get(dArr);
        m76setPositionimpl(byteBuffer, (i * 8) + m36getPositionimpl(byteBuffer));
        return dArr;
    }

    /* renamed from: getExternalSchemaId-impl, reason: not valid java name */
    public static final int m23getExternalSchemaIdimpl(ByteBuffer byteBuffer) {
        return m27getIntimpl(byteBuffer);
    }

    /* renamed from: getFloat-impl, reason: not valid java name */
    public static final float m24getFloatimpl(ByteBuffer byteBuffer) {
        return byteBuffer.getFloat();
    }

    /* renamed from: getFloatArray-impl, reason: not valid java name */
    public static final float[] m25getFloatArrayimpl(ByteBuffer byteBuffer) {
        return m26getFloatsimpl(byteBuffer, m27getIntimpl(byteBuffer));
    }

    /* renamed from: getFloats-impl, reason: not valid java name */
    public static final float[] m26getFloatsimpl(ByteBuffer byteBuffer, int i) {
        float[] fArr = new float[i];
        byteBuffer.asFloatBuffer().get(fArr);
        m76setPositionimpl(byteBuffer, (i * 4) + m36getPositionimpl(byteBuffer));
        return fArr;
    }

    /* renamed from: getInt-impl, reason: not valid java name */
    public static final int m27getIntimpl(ByteBuffer byteBuffer) {
        return byteBuffer.getInt();
    }

    /* renamed from: getIntArray-impl, reason: not valid java name */
    public static final int[] m28getIntArrayimpl(ByteBuffer byteBuffer) {
        return m29getIntsimpl(byteBuffer, m27getIntimpl(byteBuffer));
    }

    /* renamed from: getInts-impl, reason: not valid java name */
    public static final int[] m29getIntsimpl(ByteBuffer byteBuffer, int i) {
        int[] iArr = new int[i];
        byteBuffer.asIntBuffer().get(iArr);
        m76setPositionimpl(byteBuffer, (i * 4) + m36getPositionimpl(byteBuffer));
        return iArr;
    }

    /* renamed from: getLimit-impl, reason: not valid java name */
    public static final int m30getLimitimpl(ByteBuffer byteBuffer) {
        return byteBuffer.limit();
    }

    /* renamed from: getListHeader-impl, reason: not valid java name */
    public static final ListHeader m31getListHeaderimpl(ByteBuffer byteBuffer) {
        return new ListHeader(m27getIntimpl(byteBuffer), m39getTagimpl(byteBuffer));
    }

    /* renamed from: getLong-impl, reason: not valid java name */
    public static final long m32getLongimpl(ByteBuffer byteBuffer) {
        return byteBuffer.getLong();
    }

    /* renamed from: getLongArray-impl, reason: not valid java name */
    public static final long[] m33getLongArrayimpl(ByteBuffer byteBuffer) {
        return m34getLongsimpl(byteBuffer, m27getIntimpl(byteBuffer));
    }

    /* renamed from: getLongs-impl, reason: not valid java name */
    public static final long[] m34getLongsimpl(ByteBuffer byteBuffer, int i) {
        long[] jArr = new long[i];
        byteBuffer.asLongBuffer().get(jArr);
        m76setPositionimpl(byteBuffer, (i * 8) + m36getPositionimpl(byteBuffer));
        return jArr;
    }

    /* renamed from: getMapSize-impl, reason: not valid java name */
    public static final int m35getMapSizeimpl(ByteBuffer byteBuffer) {
        return m27getIntimpl(byteBuffer);
    }

    /* renamed from: getPosition-impl, reason: not valid java name */
    public static final int m36getPositionimpl(ByteBuffer byteBuffer) {
        return byteBuffer.position();
    }

    /* renamed from: getRemaining-impl, reason: not valid java name */
    public static final int m37getRemainingimpl(ByteBuffer byteBuffer) {
        return byteBuffer.remaining();
    }

    /* renamed from: getString-impl, reason: not valid java name */
    public static final String m38getStringimpl(ByteBuffer byteBuffer) {
        String str;
        int i = byteBuffer.getInt();
        if (i >= 0) {
            if (i <= 4096) {
                byte[] bytes = StringScratchKt.getStringScratch().get().bytes(i);
                byteBuffer.get(bytes, 0, i);
                return new String(bytes, 0, i, zo.c);
            }
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return new String(bArr, zo.c);
        }
        int i2 = -i;
        if (i2 <= 4096) {
            char[] chars = StringScratchKt.getStringScratch().get().chars(i2);
            byteBuffer.asCharBuffer().get(chars, 0, i2);
            str = new String(chars, 0, i2);
        } else {
            char[] cArr = new char[i2];
            byteBuffer.asCharBuffer().get(cArr);
            str = new String(cArr);
        }
        m76setPositionimpl(byteBuffer, (i2 * 2) + m36getPositionimpl(byteBuffer));
        return str;
    }

    /* renamed from: getTag-impl, reason: not valid java name */
    public static final int m39getTagimpl(ByteBuffer byteBuffer) {
        return byteBuffer.get() & 255;
    }

    /* renamed from: getUtf16String-impl, reason: not valid java name */
    public static final String m40getUtf16Stringimpl(ByteBuffer byteBuffer) {
        if (byteBuffer.getInt(byteBuffer.position()) <= 0) {
            return m38getStringimpl(byteBuffer);
        }
        w82.r("Expected a UTF-16 string, found an ASCII one");
        return null;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m41hashCodeimpl(ByteBuffer byteBuffer) {
        return byteBuffer.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native ByteBuffer nativeGetBuffer();

    /* renamed from: putAsciiString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m42putAsciiStringWPjWIpM(ByteBuffer byteBuffer, String str) {
        str.getClass();
        int m78tryPutAsciiimpl = m78tryPutAsciiimpl(byteBuffer, str, str.length());
        if (m78tryPutAsciiimpl == 0) {
            return byteBuffer;
        }
        if (m78tryPutAsciiimpl != 1) {
            throw new BufferOverflowException();
        }
        ya.i("Not an ASCII string");
        return null;
    }

    /* renamed from: putBoolean-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m43putBooleanWPjWIpM(ByteBuffer byteBuffer, boolean z) {
        byteBuffer.put(z ? (byte) 1 : (byte) 0);
        return byteBuffer;
    }

    /* renamed from: putBooleanArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m44putBooleanArrayWPjWIpM(ByteBuffer byteBuffer, boolean[] zArr) {
        zArr.getClass();
        byteBuffer.putInt(zArr.length);
        for (boolean z : zArr) {
            m43putBooleanWPjWIpM(byteBuffer, z);
        }
        return byteBuffer;
    }

    /* renamed from: putByteArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m45putByteArrayWPjWIpM(ByteBuffer byteBuffer, byte[] bArr) {
        bArr.getClass();
        byteBuffer.putInt(bArr.length);
        byteBuffer.put(bArr);
        return byteBuffer;
    }

    /* renamed from: putBytes-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m46putBytesWPjWIpM(ByteBuffer byteBuffer, byte[] bArr) {
        bArr.getClass();
        byteBuffer.put(bArr);
        return byteBuffer;
    }

    /* renamed from: putDouble-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m47putDoubleWPjWIpM(ByteBuffer byteBuffer, double d) {
        byteBuffer.putDouble(d);
        return byteBuffer;
    }

    /* renamed from: putDoubleArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m48putDoubleArrayWPjWIpM(ByteBuffer byteBuffer, double[] dArr) {
        dArr.getClass();
        byteBuffer.putInt(dArr.length);
        m49putDoublesWPjWIpM(byteBuffer, dArr);
        return byteBuffer;
    }

    /* renamed from: putDoubles-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m49putDoublesWPjWIpM(ByteBuffer byteBuffer, double[] dArr) {
        dArr.getClass();
        byteBuffer.asDoubleBuffer().put(dArr);
        m76setPositionimpl(byteBuffer, (dArr.length * 8) + m36getPositionimpl(byteBuffer));
        return byteBuffer;
    }

    /* renamed from: putExternalSchemaHeader-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m50putExternalSchemaHeaderWPjWIpM(ByteBuffer byteBuffer, int i) {
        m64putTagWPjWIpM(byteBuffer, 10);
        m54putIntWPjWIpM(byteBuffer, i);
        return byteBuffer;
    }

    /* renamed from: putFloat-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m51putFloatWPjWIpM(ByteBuffer byteBuffer, float f) {
        byteBuffer.putFloat(f);
        return byteBuffer;
    }

    /* renamed from: putFloatArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m52putFloatArrayWPjWIpM(ByteBuffer byteBuffer, float[] fArr) {
        fArr.getClass();
        byteBuffer.putInt(fArr.length);
        m53putFloatsWPjWIpM(byteBuffer, fArr);
        return byteBuffer;
    }

    /* renamed from: putFloats-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m53putFloatsWPjWIpM(ByteBuffer byteBuffer, float[] fArr) {
        fArr.getClass();
        byteBuffer.asFloatBuffer().put(fArr);
        m76setPositionimpl(byteBuffer, (fArr.length * 4) + m36getPositionimpl(byteBuffer));
        return byteBuffer;
    }

    /* renamed from: putInt-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m54putIntWPjWIpM(ByteBuffer byteBuffer, int i) {
        byteBuffer.putInt(i);
        return byteBuffer;
    }

    /* renamed from: putIntArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m55putIntArrayWPjWIpM(ByteBuffer byteBuffer, int[] iArr) {
        iArr.getClass();
        byteBuffer.putInt(iArr.length);
        m56putIntsWPjWIpM(byteBuffer, iArr);
        return byteBuffer;
    }

    /* renamed from: putInts-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m56putIntsWPjWIpM(ByteBuffer byteBuffer, int[] iArr) {
        iArr.getClass();
        byteBuffer.asIntBuffer().put(iArr);
        m76setPositionimpl(byteBuffer, (iArr.length * 4) + m36getPositionimpl(byteBuffer));
        return byteBuffer;
    }

    /* renamed from: putListHeader-cwiCPus, reason: not valid java name */
    public static final ByteBuffer m57putListHeadercwiCPus(ByteBuffer byteBuffer, int i, int i2) {
        m64putTagWPjWIpM(byteBuffer, 6);
        m54putIntWPjWIpM(byteBuffer, i);
        m64putTagWPjWIpM(byteBuffer, i2);
        return byteBuffer;
    }

    /* renamed from: putLong-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m58putLongWPjWIpM(ByteBuffer byteBuffer, long j) {
        byteBuffer.putLong(j);
        return byteBuffer;
    }

    /* renamed from: putLongArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m59putLongArrayWPjWIpM(ByteBuffer byteBuffer, long[] jArr) {
        jArr.getClass();
        byteBuffer.putInt(jArr.length);
        m60putLongsWPjWIpM(byteBuffer, jArr);
        return byteBuffer;
    }

    /* renamed from: putLongs-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m60putLongsWPjWIpM(ByteBuffer byteBuffer, long[] jArr) {
        jArr.getClass();
        byteBuffer.asLongBuffer().put(jArr);
        m76setPositionimpl(byteBuffer, (jArr.length * 8) + m36getPositionimpl(byteBuffer));
        return byteBuffer;
    }

    /* renamed from: putMapHeader-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m61putMapHeaderWPjWIpM(ByteBuffer byteBuffer, int i) {
        m64putTagWPjWIpM(byteBuffer, 7);
        m54putIntWPjWIpM(byteBuffer, i);
        return byteBuffer;
    }

    /* renamed from: putString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m62putStringWPjWIpM(ByteBuffer byteBuffer, String str) {
        boolean isAscii;
        str.getClass();
        int length = str.length();
        boolean z = length <= 4096;
        if (z) {
            int m78tryPutAsciiimpl = m78tryPutAsciiimpl(byteBuffer, str, length);
            if (m78tryPutAsciiimpl == 0) {
                return byteBuffer;
            }
            isAscii = m78tryPutAsciiimpl != 1 ? StringExtensionsKt.isAscii(str) : false;
        } else {
            isAscii = StringExtensionsKt.isAscii(str);
        }
        if (!isAscii) {
            m73putUtf16impl(byteBuffer, str, length);
            return byteBuffer;
        }
        byteBuffer.putInt(length);
        if (z) {
            byte[] bytes = StringScratchKt.getStringScratch().get().bytes(length);
            str.getBytes(0, str.length(), bytes, 0);
            byteBuffer.put(bytes, 0, length);
            return byteBuffer;
        }
        byte[] bytes2 = str.getBytes(zo.c);
        bytes2.getClass();
        byteBuffer.put(bytes2);
        return byteBuffer;
    }

    /* renamed from: putStringCollection-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m63putStringCollectionWPjWIpM(ByteBuffer byteBuffer, Collection<String> collection) {
        collection.getClass();
        byteBuffer.putInt(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            m62putStringWPjWIpM(byteBuffer, it.next());
        }
        return byteBuffer;
    }

    /* renamed from: putTag-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m64putTagWPjWIpM(ByteBuffer byteBuffer, int i) {
        byteBuffer.put((byte) i);
        return byteBuffer;
    }

    /* renamed from: putTaggedBoolean-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m65putTaggedBooleanWPjWIpM(ByteBuffer byteBuffer, boolean z) {
        m64putTagWPjWIpM(byteBuffer, 0);
        m43putBooleanWPjWIpM(byteBuffer, z);
        return byteBuffer;
    }

    /* renamed from: putTaggedByteArray-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m66putTaggedByteArrayWPjWIpM(ByteBuffer byteBuffer, byte[] bArr) {
        bArr.getClass();
        m64putTagWPjWIpM(byteBuffer, 9);
        m45putByteArrayWPjWIpM(byteBuffer, bArr);
        return byteBuffer;
    }

    /* renamed from: putTaggedDouble-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m67putTaggedDoubleWPjWIpM(ByteBuffer byteBuffer, double d) {
        m64putTagWPjWIpM(byteBuffer, 5);
        m47putDoubleWPjWIpM(byteBuffer, d);
        return byteBuffer;
    }

    /* renamed from: putTaggedFloat-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m68putTaggedFloatWPjWIpM(ByteBuffer byteBuffer, float f) {
        m64putTagWPjWIpM(byteBuffer, 4);
        m51putFloatWPjWIpM(byteBuffer, f);
        return byteBuffer;
    }

    /* renamed from: putTaggedInt-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m69putTaggedIntWPjWIpM(ByteBuffer byteBuffer, int i) {
        m64putTagWPjWIpM(byteBuffer, 2);
        m54putIntWPjWIpM(byteBuffer, i);
        return byteBuffer;
    }

    /* renamed from: putTaggedLong-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m70putTaggedLongWPjWIpM(ByteBuffer byteBuffer, long j) {
        m64putTagWPjWIpM(byteBuffer, 3);
        m58putLongWPjWIpM(byteBuffer, j);
        return byteBuffer;
    }

    /* renamed from: putTaggedNull-BdoBPnE, reason: not valid java name */
    public static final ByteBuffer m71putTaggedNullBdoBPnE(ByteBuffer byteBuffer) {
        m64putTagWPjWIpM(byteBuffer, 8);
        return byteBuffer;
    }

    /* renamed from: putTaggedString-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m72putTaggedStringWPjWIpM(ByteBuffer byteBuffer, String str) {
        str.getClass();
        m64putTagWPjWIpM(byteBuffer, 1);
        m62putStringWPjWIpM(byteBuffer, str);
        return byteBuffer;
    }

    /* renamed from: putUtf16-impl, reason: not valid java name */
    private static final void m73putUtf16impl(ByteBuffer byteBuffer, String str, int i) {
        byteBuffer.putInt(-i);
        if (i <= 4096) {
            char[] chars = StringScratchKt.getStringScratch().get().chars(i);
            str.getChars(0, i, chars, 0);
            byteBuffer.asCharBuffer().put(chars, 0, i);
        } else {
            byteBuffer.asCharBuffer().put(str);
        }
        m76setPositionimpl(byteBuffer, (i * 2) + m36getPositionimpl(byteBuffer));
    }

    /* renamed from: putUtf16String-WPjWIpM, reason: not valid java name */
    public static final ByteBuffer m74putUtf16StringWPjWIpM(ByteBuffer byteBuffer, String str) {
        str.getClass();
        m73putUtf16impl(byteBuffer, str, str.length());
        return byteBuffer;
    }

    /* renamed from: setLimit-impl, reason: not valid java name */
    public static final void m75setLimitimpl(ByteBuffer byteBuffer, int i) {
    }

    /* renamed from: setPosition-impl, reason: not valid java name */
    public static final void m76setPositionimpl(ByteBuffer byteBuffer, int i) {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m77toStringimpl(ByteBuffer byteBuffer) {
        return "BinaryBuffer(buffer=" + byteBuffer + ")";
    }

    /* renamed from: tryPutAscii-impl, reason: not valid java name */
    private static final int m78tryPutAsciiimpl(ByteBuffer byteBuffer, String str, int i) {
        int i2;
        int i3;
        int i4;
        int position = byteBuffer.position();
        if (i > (byteBuffer.limit() - position) - 4) {
            return 2;
        }
        int i5 = position + 4;
        char c = 128;
        if (LITTLE_ENDIAN) {
            i4 = 0;
            while (true) {
                int i6 = i4 + 8;
                if (i6 > i) {
                    i2 = 0;
                    i3 = 1;
                    break;
                }
                char charAt = str.charAt(i4);
                char charAt2 = str.charAt(i4 + 1);
                char charAt3 = str.charAt(i4 + 2);
                char charAt4 = str.charAt(i4 + 3);
                char charAt5 = str.charAt(i4 + 4);
                char charAt6 = str.charAt(i4 + 5);
                char charAt7 = str.charAt(i4 + 6);
                char charAt8 = str.charAt(i4 + 7);
                if ((charAt | charAt2 | charAt3 | charAt4 | charAt5 | charAt6 | charAt7 | charAt8) >= c) {
                    return 1;
                }
                byteBuffer.putLong(i5, charAt | (charAt2 << 8) | (charAt3 << 16) | (charAt4 << 24) | (charAt5 << 32) | (charAt6 << 40) | (charAt7 << 48) | (charAt8 << 56));
                i5 += 8;
                i4 = i6;
                c = 128;
            }
        } else {
            i2 = 0;
            i3 = 1;
            i4 = 0;
        }
        while (i4 < i) {
            char charAt9 = str.charAt(i4);
            if (charAt9 >= 128) {
                return i3;
            }
            byteBuffer.put(i5, (byte) charAt9);
            i4++;
            i5++;
        }
        byteBuffer.putInt(position, i);
        return i2;
    }

    public boolean equals(Object obj) {
        return m13equalsimpl(this.buffer, obj);
    }

    public int hashCode() {
        return m41hashCodeimpl(this.buffer);
    }

    public String toString() {
        return m77toStringimpl(this.buffer);
    }

    /* renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ ByteBuffer getBuffer() {
        return this.buffer;
    }
}
