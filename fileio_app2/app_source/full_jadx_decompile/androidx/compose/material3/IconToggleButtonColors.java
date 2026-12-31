package androidx.compose.material3;
/* compiled from: IconButton.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ%\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0018\u0010\u0017JL\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/material3/IconToggleButtonColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "checkedContainerColor", "checkedContentColor", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCheckedContainerColor-0d7_KjU", "()J", "J", "getCheckedContentColor-0d7_KjU", "getContainerColor-0d7_KjU", "getContentColor-0d7_KjU", "getDisabledContainerColor-0d7_KjU", "getDisabledContentColor-0d7_KjU", "Landroidx/compose/runtime/State;", "enabled", "", "checked", "containerColor$material3_release", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "contentColor$material3_release", "copy", "copy-tNS2XkQ", "(JJJJJJ)Landroidx/compose/material3/IconToggleButtonColors;", "equals", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IconToggleButtonColors {
    public static final int $stable = 0;
    private final long checkedContainerColor;
    private final long checkedContentColor;
    private final long containerColor;
    private final long contentColor;
    private final long disabledContainerColor;
    private final long disabledContentColor;

    static {
            return
    }

    private IconToggleButtonColors(long r1, long r3, long r5, long r7, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.containerColor = r1
            r0.contentColor = r3
            r0.disabledContainerColor = r5
            r0.disabledContentColor = r7
            r0.checkedContainerColor = r9
            r0.checkedContentColor = r11
            return
    }

    public /* synthetic */ IconToggleButtonColors(long r1, long r3, long r5, long r7, long r9, long r11, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11)
            return
    }

    /* renamed from: copy-tNS2XkQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.IconToggleButtonColors m1833copytNS2XkQ$default(androidx.compose.material3.IconToggleButtonColors r13, long r14, long r16, long r18, long r20, long r22, long r24, int r26, java.lang.Object r27) {
            r0 = r13
            r1 = r26 & 1
            if (r1 == 0) goto L8
            long r1 = r0.containerColor
            goto L9
        L8:
            r1 = r14
        L9:
            r3 = r26 & 2
            if (r3 == 0) goto L10
            long r3 = r0.contentColor
            goto L12
        L10:
            r3 = r16
        L12:
            r5 = r26 & 4
            if (r5 == 0) goto L19
            long r5 = r0.disabledContainerColor
            goto L1b
        L19:
            r5 = r18
        L1b:
            r7 = r26 & 8
            if (r7 == 0) goto L22
            long r7 = r0.disabledContentColor
            goto L24
        L22:
            r7 = r20
        L24:
            r9 = r26 & 16
            if (r9 == 0) goto L2b
            long r9 = r0.checkedContainerColor
            goto L2d
        L2b:
            r9 = r22
        L2d:
            r11 = r26 & 32
            if (r11 == 0) goto L34
            long r11 = r0.checkedContentColor
            goto L36
        L34:
            r11 = r24
        L36:
            r14 = r1
            r16 = r3
            r18 = r5
            r20 = r7
            r22 = r9
            r24 = r11
            androidx.compose.material3.IconToggleButtonColors r0 = r13.m1834copytNS2XkQ(r14, r16, r18, r20, r22, r24)
            return r0
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> containerColor$material3_release(boolean r4, boolean r5, androidx.compose.runtime.Composer r6, int r7) {
            r3 = this;
            java.lang.String r0 = "C(containerColor)P(1)1246@57659L28:IconButton.kt#uh7d8r"
            r1 = 1175394478(0x460f18ae, float:9158.17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconToggleButtonColors.containerColor (IconButton.kt:1239)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            if (r4 != 0) goto L19
            long r4 = r3.disabledContainerColor
            goto L20
        L19:
            if (r5 != 0) goto L1e
            long r4 = r3.containerColor
            goto L20
        L1e:
            long r4 = r3.checkedContainerColor
        L20:
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            r5 = 0
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r6, r5)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L32
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L32:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return r4
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> contentColor$material3_release(boolean r4, boolean r5, androidx.compose.runtime.Composer r6, int r7) {
            r3 = this;
            java.lang.String r0 = "C(contentColor)P(1)1263@58229L28:IconButton.kt#uh7d8r"
            r1 = 1340854054(0x4febcf26, float:7.912443E9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.IconToggleButtonColors.contentColor (IconButton.kt:1256)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            if (r4 != 0) goto L19
            long r4 = r3.disabledContentColor
            goto L20
        L19:
            if (r5 != 0) goto L1e
            long r4 = r3.contentColor
            goto L20
        L1e:
            long r4 = r3.checkedContentColor
        L20:
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            r5 = 0
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r6, r5)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L32
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L32:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return r4
    }

    /* renamed from: copy-tNS2XkQ  reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1834copytNS2XkQ(long r20, long r22, long r24, long r26, long r28, long r30) {
            r19 = this;
            r0 = r19
            r1 = 16
            int r3 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r20
            goto Le
        Lb:
            long r3 = r0.containerColor
            r6 = r3
        Le:
            int r3 = (r22 > r1 ? 1 : (r22 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r22
            goto L18
        L15:
            long r3 = r0.contentColor
            r8 = r3
        L18:
            int r3 = (r24 > r1 ? 1 : (r24 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r24
            goto L22
        L1f:
            long r3 = r0.disabledContainerColor
            r10 = r3
        L22:
            int r3 = (r26 > r1 ? 1 : (r26 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r26
            goto L2c
        L29:
            long r3 = r0.disabledContentColor
            r12 = r3
        L2c:
            int r3 = (r28 > r1 ? 1 : (r28 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r28
            goto L36
        L33:
            long r3 = r0.checkedContainerColor
            r14 = r3
        L36:
            int r1 = (r30 > r1 ? 1 : (r30 == r1 ? 0 : -1))
            if (r1 == 0) goto L3d
            r16 = r30
            goto L41
        L3d:
            long r1 = r0.checkedContentColor
            r16 = r1
        L41:
            androidx.compose.material3.IconToggleButtonColors r1 = new androidx.compose.material3.IconToggleButtonColors
            r18 = 0
            r5 = r1
            r5.<init>(r6, r8, r10, r12, r14, r16, r18)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L51
            boolean r2 = r7 instanceof androidx.compose.material3.IconToggleButtonColors
            if (r2 != 0) goto Lc
            goto L51
        Lc:
            long r2 = r6.containerColor
            androidx.compose.material3.IconToggleButtonColors r7 = (androidx.compose.material3.IconToggleButtonColors) r7
            long r4 = r7.containerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.contentColor
            long r4 = r7.contentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.disabledContainerColor
            long r4 = r7.disabledContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.disabledContentColor
            long r4 = r7.disabledContentColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.checkedContainerColor
            long r4 = r7.checkedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L45
            return r1
        L45:
            long r2 = r6.checkedContentColor
            long r4 = r7.checkedContentColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L50
            return r1
        L50:
            return r0
        L51:
            return r1
    }

    /* renamed from: getCheckedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1835getCheckedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedContainerColor
            return r0
    }

    /* renamed from: getCheckedContentColor-0d7_KjU  reason: not valid java name */
    public final long m1836getCheckedContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedContentColor
            return r0
    }

    /* renamed from: getContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1837getContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.containerColor
            return r0
    }

    /* renamed from: getContentColor-0d7_KjU  reason: not valid java name */
    public final long m1838getContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.contentColor
            return r0
    }

    /* renamed from: getDisabledContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1839getDisabledContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledContainerColor
            return r0
    }

    /* renamed from: getDisabledContentColor-0d7_KjU  reason: not valid java name */
    public final long m1840getDisabledContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledContentColor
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
            long r1 = r3.disabledContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.checkedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.checkedContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }
}
