package androidx.compose.foundation.gestures;
/* compiled from: Transformable.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/gestures/TransformEvent;", "", "()V", "TransformDelta", "TransformStarted", "TransformStopped", "Landroidx/compose/foundation/gestures/TransformEvent$TransformDelta;", "Landroidx/compose/foundation/gestures/TransformEvent$TransformStarted;", "Landroidx/compose/foundation/gestures/TransformEvent$TransformStopped;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
abstract class TransformEvent {

    /* compiled from: Transformable.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/gestures/TransformEvent$TransformDelta;", "Landroidx/compose/foundation/gestures/TransformEvent;", "zoomChange", "", "panChange", "Landroidx/compose/ui/geometry/Offset;", "rotationChange", "(FJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPanChange-F1C5BW0", "()J", "J", "getRotationChange", "()F", "getZoomChange", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TransformDelta extends androidx.compose.foundation.gestures.TransformEvent {
        public static final int $stable = 0;
        private final long panChange;
        private final float rotationChange;
        private final float zoomChange;

        static {
                return
        }

        private TransformDelta(float r2, long r3, float r5) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.zoomChange = r2
                r1.panChange = r3
                r1.rotationChange = r5
                return
        }

        public /* synthetic */ TransformDelta(float r1, long r2, float r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
                r0 = this;
                r0.<init>(r1, r2, r4)
                return
        }

        /* renamed from: getPanChange-F1C5BW0  reason: not valid java name */
        public final long m507getPanChangeF1C5BW0() {
                r2 = this;
                long r0 = r2.panChange
                return r0
        }

        public final float getRotationChange() {
                r1 = this;
                float r0 = r1.rotationChange
                return r0
        }

        public final float getZoomChange() {
                r1 = this;
                float r0 = r1.zoomChange
                return r0
        }
    }

    /* compiled from: Transformable.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/TransformEvent$TransformStarted;", "Landroidx/compose/foundation/gestures/TransformEvent;", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TransformStarted extends androidx.compose.foundation.gestures.TransformEvent {
        public static final int $stable = 0;
        public static final androidx.compose.foundation.gestures.TransformEvent.TransformStarted INSTANCE = null;

        static {
                androidx.compose.foundation.gestures.TransformEvent$TransformStarted r0 = new androidx.compose.foundation.gestures.TransformEvent$TransformStarted
                r0.<init>()
                androidx.compose.foundation.gestures.TransformEvent.TransformStarted.INSTANCE = r0
                return
        }

        private TransformStarted() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: Transformable.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/TransformEvent$TransformStopped;", "Landroidx/compose/foundation/gestures/TransformEvent;", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TransformStopped extends androidx.compose.foundation.gestures.TransformEvent {
        public static final int $stable = 0;
        public static final androidx.compose.foundation.gestures.TransformEvent.TransformStopped INSTANCE = null;

        static {
                androidx.compose.foundation.gestures.TransformEvent$TransformStopped r0 = new androidx.compose.foundation.gestures.TransformEvent$TransformStopped
                r0.<init>()
                androidx.compose.foundation.gestures.TransformEvent.TransformStopped.INSTANCE = r0
                return
        }

        private TransformStopped() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    private TransformEvent() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ TransformEvent(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }
}
