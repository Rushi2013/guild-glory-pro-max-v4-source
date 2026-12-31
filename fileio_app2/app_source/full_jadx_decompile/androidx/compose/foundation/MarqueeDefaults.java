package androidx.compose.foundation;
/* compiled from: BasicMarquee.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0004X\u0086D¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/MarqueeDefaults;", "", "()V", "Iterations", "", "getIterations$annotations", "getIterations", "()I", "RepeatDelayMillis", "getRepeatDelayMillis$annotations", "getRepeatDelayMillis", "Spacing", "Landroidx/compose/foundation/MarqueeSpacing;", "getSpacing", "()Landroidx/compose/foundation/MarqueeSpacing;", "Velocity", "Landroidx/compose/ui/unit/Dp;", "getVelocity-D9Ej5fM", "()F", "F", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MarqueeDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.MarqueeDefaults INSTANCE = null;
    private static final int Iterations = 0;
    private static final int RepeatDelayMillis = 0;
    private static final androidx.compose.foundation.MarqueeSpacing Spacing = null;
    private static final float Velocity = 0.0f;

    static {
            androidx.compose.foundation.MarqueeDefaults r0 = new androidx.compose.foundation.MarqueeDefaults
            r0.<init>()
            androidx.compose.foundation.MarqueeDefaults.INSTANCE = r0
            r0 = 3
            androidx.compose.foundation.MarqueeDefaults.Iterations = r0
            r0 = 1200(0x4b0, float:1.682E-42)
            androidx.compose.foundation.MarqueeDefaults.RepeatDelayMillis = r0
            androidx.compose.foundation.MarqueeSpacing$Companion r0 = androidx.compose.foundation.MarqueeSpacing.Companion
            r1 = 1051372203(0x3eaaaaab, float:0.33333334)
            androidx.compose.foundation.MarqueeSpacing r0 = r0.fractionOfContainer(r1)
            androidx.compose.foundation.MarqueeDefaults.Spacing = r0
            r0 = 30
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.MarqueeDefaults.Velocity = r0
            return
    }

    private MarqueeDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void getIterations$annotations() {
            return
    }

    public static /* synthetic */ void getRepeatDelayMillis$annotations() {
            return
    }

    public final int getIterations() {
            r1 = this;
            int r0 = androidx.compose.foundation.MarqueeDefaults.Iterations
            return r0
    }

    public final int getRepeatDelayMillis() {
            r1 = this;
            int r0 = androidx.compose.foundation.MarqueeDefaults.RepeatDelayMillis
            return r0
    }

    public final androidx.compose.foundation.MarqueeSpacing getSpacing() {
            r1 = this;
            androidx.compose.foundation.MarqueeSpacing r0 = androidx.compose.foundation.MarqueeDefaults.Spacing
            return r0
    }

    /* renamed from: getVelocity-D9Ej5fM  reason: not valid java name */
    public final float m316getVelocityD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.MarqueeDefaults.Velocity
            return r0
    }
}
