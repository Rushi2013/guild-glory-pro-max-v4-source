package kotlinx.coroutines.debug.internal;
/* compiled from: DebugProbesImpl.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper {
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater sequenceNumber$FU = null;
    @kotlin.jvm.Volatile
    private volatile long sequenceNumber;

    static {
            java.lang.Class<kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper.class
            java.lang.String r1 = "sequenceNumber"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r0, r1)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper.sequenceNumber$FU = r0
            return
    }

    private DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater access$getSequenceNumber$FU$p() {
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl$SequenceNumber$kotlinx$VolatileWrapper.sequenceNumber$FU
            return r0
    }
}
