package androidx.compose.material3.internal;
/* compiled from: MappedInteractionSource.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002R\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/internal/MappedInteractionSource;", "Landroidx/compose/foundation/interaction/InteractionSource;", "underlyingInteractionSource", "delta", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/foundation/interaction/InteractionSource;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "interactions", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/compose/foundation/interaction/Interaction;", "getInteractions", "()Lkotlinx/coroutines/flow/Flow;", "mappedPresses", "", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "mapPress", "press", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MappedInteractionSource implements androidx.compose.foundation.interaction.InteractionSource {
    public static final int $stable = 0;
    private final long delta;
    private final kotlinx.coroutines.flow.Flow<androidx.compose.foundation.interaction.Interaction> interactions;
    private final java.util.Map<androidx.compose.foundation.interaction.PressInteraction.Press, androidx.compose.foundation.interaction.PressInteraction.Press> mappedPresses;

    static {
            return
    }

    private MappedInteractionSource(androidx.compose.foundation.interaction.InteractionSource r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.delta = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Map r2 = (java.util.Map) r2
            r0.mappedPresses = r2
            kotlinx.coroutines.flow.Flow r1 = r1.getInteractions()
            androidx.compose.material3.internal.MappedInteractionSource$special$$inlined$map$1 r2 = new androidx.compose.material3.internal.MappedInteractionSource$special$$inlined$map$1
            r2.<init>(r1, r0)
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            r0.interactions = r2
            return
    }

    public /* synthetic */ MappedInteractionSource(androidx.compose.foundation.interaction.InteractionSource r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ java.util.Map access$getMappedPresses$p(androidx.compose.material3.internal.MappedInteractionSource r0) {
            java.util.Map<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.foundation.interaction.PressInteraction$Press> r0 = r0.mappedPresses
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.interaction.PressInteraction.Press access$mapPress(androidx.compose.material3.internal.MappedInteractionSource r0, androidx.compose.foundation.interaction.PressInteraction.Press r1) {
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = r0.mapPress(r1)
            return r0
    }

    private final androidx.compose.foundation.interaction.PressInteraction.Press mapPress(androidx.compose.foundation.interaction.PressInteraction.Press r6) {
            r5 = this;
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = new androidx.compose.foundation.interaction.PressInteraction$Press
            long r1 = r6.m528getPressPositionF1C5BW0()
            long r3 = r5.delta
            long r1 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r1, r3)
            r6 = 0
            r0.<init>(r1, r6)
            return r0
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    public kotlinx.coroutines.flow.Flow<androidx.compose.foundation.interaction.Interaction> getInteractions() {
            r1 = this;
            kotlinx.coroutines.flow.Flow<androidx.compose.foundation.interaction.Interaction> r0 = r1.interactions
            return r0
    }
}
