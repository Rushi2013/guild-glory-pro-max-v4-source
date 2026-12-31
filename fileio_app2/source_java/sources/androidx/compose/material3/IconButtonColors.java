package androidx.compose.material3;
/* compiled from: IconButton.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u001d\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011J8\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/material3/IconButtonColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getContainerColor-0d7_KjU", "()J", "J", "getContentColor-0d7_KjU", "getDisabledContainerColor-0d7_KjU", "getDisabledContentColor-0d7_KjU", "enabled", "", "containerColor-vNxB06k$material3_release", "(Z)J", "contentColor-vNxB06k$material3_release", "copy", "copy-jRlVdoo", "(JJJJ)Landroidx/compose/material3/IconButtonColors;", "equals", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IconButtonColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long contentColor;
    private final long disabledContainerColor;
    private final long disabledContentColor;

    static {
            return
    }

    private IconButtonColors(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.containerColor = r1
            r0.contentColor = r3
            r0.disabledContainerColor = r5
            r0.disabledContentColor = r7
            return
    }

    public /* synthetic */ IconButtonColors(long r1, long r3, long r5, long r7, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7)
            return
    }

    /* renamed from: copy-jRlVdoo$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.IconButtonColors m1808copyjRlVdoo$default(androidx.compose.material3.IconButtonColors r9, long r10, long r12, long r14, long r16, int r18, java.lang.Object r19) {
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
            long r5 = r0.disabledContainerColor
            goto L19
        L18:
            r5 = r14
        L19:
            r7 = r18 & 8
            if (r7 == 0) goto L20
            long r7 = r0.disabledContentColor
            goto L22
        L20:
            r7 = r16
        L22:
            r10 = r1
            r12 = r3
            r14 = r5
            r16 = r7
            androidx.compose.material3.IconButtonColors r0 = r9.m1811copyjRlVdoo(r10, r12, r14, r16)
            return r0
    }

    /* renamed from: containerColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1809containerColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.containerColor
            goto L7
        L5:
            long r0 = r2.disabledContainerColor
        L7:
            return r0
    }

    /* renamed from: contentColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1810contentColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.contentColor
            goto L7
        L5:
            long r0 = r2.disabledContentColor
        L7:
            return r0
    }

    /* renamed from: copy-jRlVdoo  reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1811copyjRlVdoo(long r16, long r18, long r20, long r22) {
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
            long r3 = r0.disabledContainerColor
            r10 = r3
        L21:
            int r1 = (r22 > r1 ? 1 : (r22 == r1 ? 0 : -1))
            if (r1 == 0) goto L28
            r12 = r22
            goto L2b
        L28:
            long r1 = r0.disabledContentColor
            r12 = r1
        L2b:
            androidx.compose.material3.IconButtonColors r1 = new androidx.compose.material3.IconButtonColors
            r14 = 0
            r5 = r1
            r5.<init>(r6, r8, r10, r12, r14)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3b
            boolean r2 = r7 instanceof androidx.compose.material3.IconButtonColors
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            long r2 = r6.containerColor
            androidx.compose.material3.IconButtonColors r7 = (androidx.compose.material3.IconButtonColors) r7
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
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    /* renamed from: getContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1812getContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.containerColor
            return r0
    }

    /* renamed from: getContentColor-0d7_KjU  reason: not valid java name */
    public final long m1813getContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.contentColor
            return r0
    }

    /* renamed from: getDisabledContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1814getDisabledContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledContainerColor
            return r0
    }

    /* renamed from: getDisabledContentColor-0d7_KjU  reason: not valid java name */
    public final long m1815getDisabledContentColor0d7_KjU() {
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
            return r0
    }
}
