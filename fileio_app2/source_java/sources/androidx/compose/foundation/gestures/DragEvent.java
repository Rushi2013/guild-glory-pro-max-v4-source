package androidx.compose.foundation.gestures;
/* compiled from: Draggable.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/gestures/DragEvent;", "", "()V", "DragCancelled", "DragDelta", "DragStarted", "DragStopped", "Landroidx/compose/foundation/gestures/DragEvent$DragCancelled;", "Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Landroidx/compose/foundation/gestures/DragEvent$DragStarted;", "Landroidx/compose/foundation/gestures/DragEvent$DragStopped;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class DragEvent {
    public static final int $stable = 0;

    /* compiled from: Draggable.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/DragEvent$DragCancelled;", "Landroidx/compose/foundation/gestures/DragEvent;", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DragCancelled extends androidx.compose.foundation.gestures.DragEvent {
        public static final int $stable = 0;
        public static final androidx.compose.foundation.gestures.DragEvent.DragCancelled INSTANCE = null;

        static {
                androidx.compose.foundation.gestures.DragEvent$DragCancelled r0 = new androidx.compose.foundation.gestures.DragEvent$DragCancelled
                r0.<init>()
                androidx.compose.foundation.gestures.DragEvent.DragCancelled.INSTANCE = r0
                return
        }

        private DragCancelled() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: Draggable.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/gestures/DragEvent$DragDelta;", "Landroidx/compose/foundation/gestures/DragEvent;", "delta", "Landroidx/compose/ui/geometry/Offset;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDelta-F1C5BW0", "()J", "J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DragDelta extends androidx.compose.foundation.gestures.DragEvent {
        public static final int $stable = 0;
        private final long delta;

        static {
                return
        }

        private DragDelta(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.delta = r2
                return
        }

        public /* synthetic */ DragDelta(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        /* renamed from: getDelta-F1C5BW0  reason: not valid java name */
        public final long m405getDeltaF1C5BW0() {
                r2 = this;
                long r0 = r2.delta
                return r0
        }
    }

    /* compiled from: Draggable.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/gestures/DragEvent$DragStarted;", "Landroidx/compose/foundation/gestures/DragEvent;", "startPoint", "Landroidx/compose/ui/geometry/Offset;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStartPoint-F1C5BW0", "()J", "J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DragStarted extends androidx.compose.foundation.gestures.DragEvent {
        public static final int $stable = 0;
        private final long startPoint;

        static {
                return
        }

        private DragStarted(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.startPoint = r2
                return
        }

        public /* synthetic */ DragStarted(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        /* renamed from: getStartPoint-F1C5BW0  reason: not valid java name */
        public final long m406getStartPointF1C5BW0() {
                r2 = this;
                long r0 = r2.startPoint
                return r0
        }
    }

    /* compiled from: Draggable.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/gestures/DragEvent$DragStopped;", "Landroidx/compose/foundation/gestures/DragEvent;", "velocity", "Landroidx/compose/ui/unit/Velocity;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getVelocity-9UxMQ8M", "()J", "J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DragStopped extends androidx.compose.foundation.gestures.DragEvent {
        public static final int $stable = 0;
        private final long velocity;

        static {
                return
        }

        private DragStopped(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.velocity = r2
                return
        }

        public /* synthetic */ DragStopped(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        /* renamed from: getVelocity-9UxMQ8M  reason: not valid java name */
        public final long m407getVelocity9UxMQ8M() {
                r2 = this;
                long r0 = r2.velocity
                return r0
        }
    }

    static {
            return
    }

    private DragEvent() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ DragEvent(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }
}
