package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001d\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/TopAppBarColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "(JJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getActionIconContentColor-0d7_KjU", "()J", "J", "getContainerColor-0d7_KjU", "getNavigationIconContentColor-0d7_KjU", "getScrolledContainerColor-0d7_KjU", "getTitleContentColor-0d7_KjU", "colorTransitionFraction", "", "containerColor-vNxB06k$material3_release", "(F)J", "copy", "copy-t635Npw", "(JJJJJ)Landroidx/compose/material3/TopAppBarColors;", "equals", "", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TopAppBarColors {
    public static final int $stable = 0;
    private final long actionIconContentColor;
    private final long containerColor;
    private final long navigationIconContentColor;
    private final long scrolledContainerColor;
    private final long titleContentColor;

    static {
            return
    }

    private TopAppBarColors(long r1, long r3, long r5, long r7, long r9) {
            r0 = this;
            r0.<init>()
            r0.containerColor = r1
            r0.scrolledContainerColor = r3
            r0.navigationIconContentColor = r5
            r0.titleContentColor = r7
            r0.actionIconContentColor = r9
            return
    }

    public /* synthetic */ TopAppBarColors(long r1, long r3, long r5, long r7, long r9, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9)
            return
    }

    /* renamed from: copy-t635Npw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.TopAppBarColors m2528copyt635Npw$default(androidx.compose.material3.TopAppBarColors r11, long r12, long r14, long r16, long r18, long r20, int r22, java.lang.Object r23) {
            r0 = r11
            r1 = r22 & 1
            if (r1 == 0) goto L8
            long r1 = r0.containerColor
            goto L9
        L8:
            r1 = r12
        L9:
            r3 = r22 & 2
            if (r3 == 0) goto L10
            long r3 = r0.scrolledContainerColor
            goto L11
        L10:
            r3 = r14
        L11:
            r5 = r22 & 4
            if (r5 == 0) goto L18
            long r5 = r0.navigationIconContentColor
            goto L1a
        L18:
            r5 = r16
        L1a:
            r7 = r22 & 8
            if (r7 == 0) goto L21
            long r7 = r0.titleContentColor
            goto L23
        L21:
            r7 = r18
        L23:
            r9 = r22 & 16
            if (r9 == 0) goto L2a
            long r9 = r0.actionIconContentColor
            goto L2c
        L2a:
            r9 = r20
        L2c:
            r12 = r1
            r14 = r3
            r16 = r5
            r18 = r7
            r20 = r9
            androidx.compose.material3.TopAppBarColors r0 = r11.m2530copyt635Npw(r12, r14, r16, r18, r20)
            return r0
    }

    /* renamed from: containerColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m2529containerColorvNxB06k$material3_release(float r6) {
            r5 = this;
            long r0 = r5.containerColor
            long r2 = r5.scrolledContainerColor
            androidx.compose.animation.core.Easing r4 = androidx.compose.animation.core.EasingKt.getFastOutLinearInEasing()
            float r6 = r4.transform(r6)
            long r0 = androidx.compose.ui.graphics.ColorKt.m3891lerpjxsXWHM(r0, r2, r6)
            return r0
    }

    /* renamed from: copy-t635Npw  reason: not valid java name */
    public final androidx.compose.material3.TopAppBarColors m2530copyt635Npw(long r18, long r20, long r22, long r24, long r26) {
            r17 = this;
            r0 = r17
            r1 = 16
            int r3 = (r18 > r1 ? 1 : (r18 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r18
            goto Le
        Lb:
            long r3 = r0.containerColor
            r6 = r3
        Le:
            int r3 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r20
            goto L18
        L15:
            long r3 = r0.scrolledContainerColor
            r8 = r3
        L18:
            int r3 = (r22 > r1 ? 1 : (r22 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r22
            goto L22
        L1f:
            long r3 = r0.navigationIconContentColor
            r10 = r3
        L22:
            int r3 = (r24 > r1 ? 1 : (r24 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r24
            goto L2c
        L29:
            long r3 = r0.titleContentColor
            r12 = r3
        L2c:
            int r1 = (r26 > r1 ? 1 : (r26 == r1 ? 0 : -1))
            if (r1 == 0) goto L33
            r14 = r26
            goto L36
        L33:
            long r1 = r0.actionIconContentColor
            r14 = r1
        L36:
            androidx.compose.material3.TopAppBarColors r1 = new androidx.compose.material3.TopAppBarColors
            r16 = 0
            r5 = r1
            r5.<init>(r6, r8, r10, r12, r14, r16)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L46
            boolean r2 = r7 instanceof androidx.compose.material3.TopAppBarColors
            if (r2 != 0) goto Lc
            goto L46
        Lc:
            long r2 = r6.containerColor
            androidx.compose.material3.TopAppBarColors r7 = (androidx.compose.material3.TopAppBarColors) r7
            long r4 = r7.containerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.scrolledContainerColor
            long r4 = r7.scrolledContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.navigationIconContentColor
            long r4 = r7.navigationIconContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.titleContentColor
            long r4 = r7.titleContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.actionIconContentColor
            long r4 = r7.actionIconContentColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L45
            return r1
        L45:
            return r0
        L46:
            return r1
    }

    /* renamed from: getActionIconContentColor-0d7_KjU  reason: not valid java name */
    public final long m2531getActionIconContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.actionIconContentColor
            return r0
    }

    /* renamed from: getContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2532getContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.containerColor
            return r0
    }

    /* renamed from: getNavigationIconContentColor-0d7_KjU  reason: not valid java name */
    public final long m2533getNavigationIconContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.navigationIconContentColor
            return r0
    }

    /* renamed from: getScrolledContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2534getScrolledContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.scrolledContainerColor
            return r0
    }

    /* renamed from: getTitleContentColor-0d7_KjU  reason: not valid java name */
    public final long m2535getTitleContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.titleContentColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.containerColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.scrolledContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.navigationIconContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.titleContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.actionIconContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }
}
