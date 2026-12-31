package androidx.compose.material3;
/* compiled from: Tooltip.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/RichTooltipColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "titleContentColor", "actionContentColor", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getActionContentColor-0d7_KjU", "()J", "J", "getContainerColor-0d7_KjU", "getContentColor-0d7_KjU", "getTitleContentColor-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Landroidx/compose/material3/RichTooltipColors;", "equals", "", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RichTooltipColors {
    public static final int $stable = 0;
    private final long actionContentColor;
    private final long containerColor;
    private final long contentColor;
    private final long titleContentColor;

    static {
            return
    }

    private RichTooltipColors(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.containerColor = r1
            r0.contentColor = r3
            r0.titleContentColor = r5
            r0.actionContentColor = r7
            return
    }

    public /* synthetic */ RichTooltipColors(long r1, long r3, long r5, long r7, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7)
            return
    }

    /* renamed from: copy-jRlVdoo$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.RichTooltipColors m2076copyjRlVdoo$default(androidx.compose.material3.RichTooltipColors r9, long r10, long r12, long r14, long r16, int r18, java.lang.Object r19) {
            r0 = r9
            r1 = r18 & 1
            if (r1 == 0) goto L8
            long r1 = r0.containerColor
            goto L9
        L8:
            r1 = r10
        L9:
            r3 = r18 & 2
            if (r3 == 0) goto L10
            long r3 = r0.contentColor
            goto L11
        L10:
            r3 = r12
        L11:
            r5 = r18 & 4
            if (r5 == 0) goto L18
            long r5 = r0.titleContentColor
            goto L19
        L18:
            r5 = r14
        L19:
            r7 = r18 & 8
            if (r7 == 0) goto L20
            long r7 = r0.actionContentColor
            goto L22
        L20:
            r7 = r16
        L22:
            r10 = r1
            r12 = r3
            r14 = r5
            r16 = r7
            androidx.compose.material3.RichTooltipColors r0 = r9.m2077copyjRlVdoo(r10, r12, r14, r16)
            return r0
    }

    /* renamed from: copy-jRlVdoo  reason: not valid java name */
    public final androidx.compose.material3.RichTooltipColors m2077copyjRlVdoo(long r16, long r18, long r20, long r22) {
            r15 = this;
            r0 = r15
            r1 = 16
            int r3 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r3 == 0) goto La
            r6 = r16
            goto Ld
        La:
            long r3 = r0.containerColor
            r6 = r3
        Ld:
            int r3 = (r18 > r1 ? 1 : (r18 == r1 ? 0 : -1))
            if (r3 == 0) goto L14
            r8 = r18
            goto L17
        L14:
            long r3 = r0.contentColor
            r8 = r3
        L17:
            int r3 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r3 == 0) goto L1e
            r10 = r20
            goto L21
        L1e:
            long r3 = r0.titleContentColor
            r10 = r3
        L21:
            int r1 = (r22 > r1 ? 1 : (r22 == r1 ? 0 : -1))
            if (r1 == 0) goto L28
            r12 = r22
            goto L2b
        L28:
            long r1 = r0.actionContentColor
            r12 = r1
        L2b:
            androidx.compose.material3.RichTooltipColors r1 = new androidx.compose.material3.RichTooltipColors
            r14 = 0
            r5 = r1
            r5.<init>(r6, r8, r10, r12, r14)
            return r1
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.material3.RichTooltipColors
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.containerColor
            androidx.compose.material3.RichTooltipColors r8 = (androidx.compose.material3.RichTooltipColors) r8
            long r5 = r8.containerColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.contentColor
            long r5 = r8.contentColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.titleContentColor
            long r5 = r8.titleContentColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            long r3 = r7.actionContentColor
            long r5 = r8.actionContentColor
            boolean r8 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r8 != 0) goto L38
            return r2
        L38:
            return r0
    }

    /* renamed from: getActionContentColor-0d7_KjU  reason: not valid java name */
    public final long m2078getActionContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.actionContentColor
            return r0
    }

    /* renamed from: getContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2079getContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.containerColor
            return r0
    }

    /* renamed from: getContentColor-0d7_KjU  reason: not valid java name */
    public final long m2080getContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.contentColor
            return r0
    }

    /* renamed from: getTitleContentColor-0d7_KjU  reason: not valid java name */
    public final long m2081getTitleContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.titleContentColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.containerColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.contentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.titleContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.actionContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }
}
