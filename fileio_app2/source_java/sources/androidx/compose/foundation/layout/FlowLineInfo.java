package androidx.compose.foundation.layout;
/* compiled from: ContextualFlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ2\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0007\u001a\u00020\u0006X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u0006X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/layout/FlowLineInfo;", "", "lineIndex", "", "positionInLine", "maxMainAxisSize", "Landroidx/compose/ui/unit/Dp;", "maxCrossAxisSize", "(IIFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLineIndex$foundation_layout_release", "()I", "setLineIndex$foundation_layout_release", "(I)V", "getMaxCrossAxisSize-D9Ej5fM$foundation_layout_release", "()F", "setMaxCrossAxisSize-0680j_4$foundation_layout_release", "(F)V", "F", "getMaxMainAxisSize-D9Ej5fM$foundation_layout_release", "setMaxMainAxisSize-0680j_4$foundation_layout_release", "getPositionInLine$foundation_layout_release", "setPositionInLine$foundation_layout_release", "update", "", "update-4j6BHR0$foundation_layout_release", "(IIFF)V", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FlowLineInfo {
    public static final int $stable = 8;
    private int lineIndex;
    private float maxCrossAxisSize;
    private float maxMainAxisSize;
    private int positionInLine;

    static {
            return
    }

    private FlowLineInfo(int r1, int r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.lineIndex = r1
            r0.positionInLine = r2
            r0.maxMainAxisSize = r3
            r0.maxCrossAxisSize = r4
            return
    }

    public /* synthetic */ FlowLineInfo(int r8, int r9, float r10, float r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r7 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L7
            r2 = r0
            goto L8
        L7:
            r2 = r8
        L8:
            r8 = r12 & 2
            if (r8 == 0) goto Le
            r3 = r0
            goto Lf
        Le:
            r3 = r9
        Lf:
            r8 = r12 & 4
            if (r8 == 0) goto L18
            float r8 = (float) r0
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
        L18:
            r4 = r10
            r8 = r12 & 8
            if (r8 == 0) goto L22
            float r8 = (float) r0
            float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
        L22:
            r5 = r11
            r6 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ FlowLineInfo(int r1, int r2, float r3, float r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public final int getLineIndex$foundation_layout_release() {
            r1 = this;
            int r0 = r1.lineIndex
            return r0
    }

    /* renamed from: getMaxCrossAxisSize-D9Ej5fM$foundation_layout_release  reason: not valid java name */
    public final float m613getMaxCrossAxisSizeD9Ej5fM$foundation_layout_release() {
            r1 = this;
            float r0 = r1.maxCrossAxisSize
            return r0
    }

    /* renamed from: getMaxMainAxisSize-D9Ej5fM$foundation_layout_release  reason: not valid java name */
    public final float m614getMaxMainAxisSizeD9Ej5fM$foundation_layout_release() {
            r1 = this;
            float r0 = r1.maxMainAxisSize
            return r0
    }

    public final int getPositionInLine$foundation_layout_release() {
            r1 = this;
            int r0 = r1.positionInLine
            return r0
    }

    public final void setLineIndex$foundation_layout_release(int r1) {
            r0 = this;
            r0.lineIndex = r1
            return
    }

    /* renamed from: setMaxCrossAxisSize-0680j_4$foundation_layout_release  reason: not valid java name */
    public final void m615setMaxCrossAxisSize0680j_4$foundation_layout_release(float r1) {
            r0 = this;
            r0.maxCrossAxisSize = r1
            return
    }

    /* renamed from: setMaxMainAxisSize-0680j_4$foundation_layout_release  reason: not valid java name */
    public final void m616setMaxMainAxisSize0680j_4$foundation_layout_release(float r1) {
            r0 = this;
            r0.maxMainAxisSize = r1
            return
    }

    public final void setPositionInLine$foundation_layout_release(int r1) {
            r0 = this;
            r0.positionInLine = r1
            return
    }

    /* renamed from: update-4j6BHR0$foundation_layout_release  reason: not valid java name */
    public final void m617update4j6BHR0$foundation_layout_release(int r1, int r2, float r3, float r4) {
            r0 = this;
            r0.lineIndex = r1
            r0.positionInLine = r2
            r0.maxMainAxisSize = r3
            r0.maxCrossAxisSize = r4
            return
    }
}
