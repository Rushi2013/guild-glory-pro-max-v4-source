package androidx.compose.foundation.interaction;
/* compiled from: PressInteraction.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/interaction/PressInteraction;", "Landroidx/compose/foundation/interaction/Interaction;", "Cancel", "Press", "Release", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PressInteraction extends androidx.compose.foundation.interaction.Interaction {

    /* compiled from: PressInteraction.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/interaction/PressInteraction$Cancel;", "Landroidx/compose/foundation/interaction/PressInteraction;", "press", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", "getPress", "()Landroidx/compose/foundation/interaction/PressInteraction$Press;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Cancel implements androidx.compose.foundation.interaction.PressInteraction {
        public static final int $stable = 0;
        private final androidx.compose.foundation.interaction.PressInteraction.Press press;

        static {
                return
        }

        public Cancel(androidx.compose.foundation.interaction.PressInteraction.Press r1) {
                r0 = this;
                r0.<init>()
                r0.press = r1
                return
        }

        public final androidx.compose.foundation.interaction.PressInteraction.Press getPress() {
                r1 = this;
                androidx.compose.foundation.interaction.PressInteraction$Press r0 = r1.press
                return r0
        }
    }

    /* compiled from: PressInteraction.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/interaction/PressInteraction$Press;", "Landroidx/compose/foundation/interaction/PressInteraction;", "pressPosition", "Landroidx/compose/ui/geometry/Offset;", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPressPosition-F1C5BW0", "()J", "J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Press implements androidx.compose.foundation.interaction.PressInteraction {
        public static final int $stable = 0;
        private final long pressPosition;

        static {
                return
        }

        private Press(long r1) {
                r0 = this;
                r0.<init>()
                r0.pressPosition = r1
                return
        }

        public /* synthetic */ Press(long r1, kotlin.jvm.internal.DefaultConstructorMarker r3) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        /* renamed from: getPressPosition-F1C5BW0  reason: not valid java name */
        public final long m528getPressPositionF1C5BW0() {
                r2 = this;
                long r0 = r2.pressPosition
                return r0
        }
    }

    /* compiled from: PressInteraction.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/interaction/PressInteraction$Release;", "Landroidx/compose/foundation/interaction/PressInteraction;", "press", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", "getPress", "()Landroidx/compose/foundation/interaction/PressInteraction$Press;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Release implements androidx.compose.foundation.interaction.PressInteraction {
        public static final int $stable = 0;
        private final androidx.compose.foundation.interaction.PressInteraction.Press press;

        static {
                return
        }

        public Release(androidx.compose.foundation.interaction.PressInteraction.Press r1) {
                r0 = this;
                r0.<init>()
                r0.press = r1
                return
        }

        public final androidx.compose.foundation.interaction.PressInteraction.Press getPress() {
                r1 = this;
                androidx.compose.foundation.interaction.PressInteraction$Press r0 = r1.press
                return r0
        }
    }
}
