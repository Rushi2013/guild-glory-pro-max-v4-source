package kotlinx.coroutines.debug.internal;
/* compiled from: DebugProbesImpl.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class DebugProbesImpl$Installations$kotlinx$VolatileWrapper {
    private static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater installations$FU = null;
    @kotlin.jvm.Volatile
    private volatile int installations;

    static {
            java.lang.Class<kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper> r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper.class
            java.lang.String r1 = "installations"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper.installations$FU = r0
            return
    }

    private DebugProbesImpl$Installations$kotlinx$VolatileWrapper() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ DebugProbesImpl$Installations$kotlinx$VolatileWrapper(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicIntegerFieldUpdater access$getInstallations$FU$p() {
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.debug.internal.DebugProbesImpl$Installations$kotlinx$VolatileWrapper.installations$FU
            return r0
    }
}
