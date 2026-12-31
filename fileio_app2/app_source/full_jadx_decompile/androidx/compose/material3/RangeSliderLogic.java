package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/RangeSliderLogic;", "", "state", "Landroidx/compose/material3/RangeSliderState;", "startInteractionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "endInteractionSource", "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "getEndInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getStartInteractionSource", "getState", "()Landroidx/compose/material3/RangeSliderState;", "activeInteraction", "draggingStart", "", "captureThumb", "", "posX", "", "interaction", "Landroidx/compose/foundation/interaction/Interaction;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "compareOffsets", "", "eventX", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RangeSliderLogic {
    private final androidx.compose.foundation.interaction.MutableInteractionSource endInteractionSource;
    private final androidx.compose.foundation.interaction.MutableInteractionSource startInteractionSource;
    private final androidx.compose.material3.RangeSliderState state;

    public RangeSliderLogic(androidx.compose.material3.RangeSliderState r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.foundation.interaction.MutableInteractionSource r3) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.startInteractionSource = r2
            r0.endInteractionSource = r3
            return
    }

    public final androidx.compose.foundation.interaction.MutableInteractionSource activeInteraction(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L5
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r0.startInteractionSource
            goto L7
        L5:
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r0.endInteractionSource
        L7:
            return r1
    }

    public final void captureThumb(boolean r8, float r9, androidx.compose.foundation.interaction.Interaction r10, kotlinx.coroutines.CoroutineScope r11) {
            r7 = this;
            androidx.compose.material3.RangeSliderState r0 = r7.state
            if (r8 == 0) goto L9
            float r1 = r0.getRawOffsetStart$material3_release()
            goto Ld
        L9:
            float r1 = r0.getRawOffsetEnd$material3_release()
        Ld:
            float r9 = r9 - r1
            r0.onDrag$material3_release(r8, r9)
            androidx.compose.material3.RangeSliderLogic$captureThumb$1 r9 = new androidx.compose.material3.RangeSliderLogic$captureThumb$1
            r0 = 0
            r9.<init>(r7, r8, r10, r0)
            r4 = r9
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r2 = 0
            r3 = 0
            r1 = r11
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
    }

    public final int compareOffsets(float r3) {
            r2 = this;
            androidx.compose.material3.RangeSliderState r0 = r2.state
            float r0 = r0.getRawOffsetStart$material3_release()
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            androidx.compose.material3.RangeSliderState r1 = r2.state
            float r1 = r1.getRawOffsetEnd$material3_release()
            float r1 = r1 - r3
            float r3 = java.lang.Math.abs(r1)
            int r3 = java.lang.Float.compare(r0, r3)
            return r3
    }

    public final androidx.compose.foundation.interaction.MutableInteractionSource getEndInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.endInteractionSource
            return r0
    }

    public final androidx.compose.foundation.interaction.MutableInteractionSource getStartInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.startInteractionSource
            return r0
    }

    public final androidx.compose.material3.RangeSliderState getState() {
            r1 = this;
            androidx.compose.material3.RangeSliderState r0 = r1.state
            return r0
    }
}
