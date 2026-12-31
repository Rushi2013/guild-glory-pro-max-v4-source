package androidx.compose.material3;
/* compiled from: Menu.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u001d\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0016H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0016H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\u001d\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0016H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/MenuItemColors;", "", "textColor", "Landroidx/compose/ui/graphics/Color;", "leadingIconColor", "trailingIconColor", "disabledTextColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDisabledLeadingIconColor-0d7_KjU", "()J", "J", "getDisabledTextColor-0d7_KjU", "getDisabledTrailingIconColor-0d7_KjU", "getLeadingIconColor-0d7_KjU", "getTextColor-0d7_KjU", "getTrailingIconColor-0d7_KjU", "copy", "copy-tNS2XkQ", "(JJJJJJ)Landroidx/compose/material3/MenuItemColors;", "equals", "", "other", "hashCode", "", "enabled", "leadingIconColor-vNxB06k$material3_release", "(Z)J", "textColor-vNxB06k$material3_release", "trailingIconColor-vNxB06k$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MenuItemColors {
    public static final int $stable = 0;
    private final long disabledLeadingIconColor;
    private final long disabledTextColor;
    private final long disabledTrailingIconColor;
    private final long leadingIconColor;
    private final long textColor;
    private final long trailingIconColor;

    static {
            return
    }

    private MenuItemColors(long r1, long r3, long r5, long r7, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.textColor = r1
            r0.leadingIconColor = r3
            r0.trailingIconColor = r5
            r0.disabledTextColor = r7
            r0.disabledLeadingIconColor = r9
            r0.disabledTrailingIconColor = r11
            return
    }

    public /* synthetic */ MenuItemColors(long r1, long r3, long r5, long r7, long r9, long r11, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11)
            return
    }

    /* renamed from: copy-tNS2XkQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.MenuItemColors m1910copytNS2XkQ$default(androidx.compose.material3.MenuItemColors r13, long r14, long r16, long r18, long r20, long r22, long r24, int r26, java.lang.Object r27) {
            r0 = r13
            r1 = r26 & 1
            if (r1 == 0) goto L8
            long r1 = r0.textColor
            goto L9
        L8:
            r1 = r14
        L9:
            r3 = r26 & 2
            if (r3 == 0) goto L10
            long r3 = r0.leadingIconColor
            goto L12
        L10:
            r3 = r16
        L12:
            r5 = r26 & 4
            if (r5 == 0) goto L19
            long r5 = r0.trailingIconColor
            goto L1b
        L19:
            r5 = r18
        L1b:
            r7 = r26 & 8
            if (r7 == 0) goto L22
            long r7 = r0.disabledTextColor
            goto L24
        L22:
            r7 = r20
        L24:
            r9 = r26 & 16
            if (r9 == 0) goto L2b
            long r9 = r0.disabledLeadingIconColor
            goto L2d
        L2b:
            r9 = r22
        L2d:
            r11 = r26 & 32
            if (r11 == 0) goto L34
            long r11 = r0.disabledTrailingIconColor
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
            androidx.compose.material3.MenuItemColors r0 = r13.m1911copytNS2XkQ(r14, r16, r18, r20, r22, r24)
            return r0
    }

    /* renamed from: copy-tNS2XkQ  reason: not valid java name */
    public final androidx.compose.material3.MenuItemColors m1911copytNS2XkQ(long r20, long r22, long r24, long r26, long r28, long r30) {
            r19 = this;
            r0 = r19
            r1 = 16
            int r3 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r20
            goto Le
        Lb:
            long r3 = r0.textColor
            r6 = r3
        Le:
            int r3 = (r22 > r1 ? 1 : (r22 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r22
            goto L18
        L15:
            long r3 = r0.leadingIconColor
            r8 = r3
        L18:
            int r3 = (r24 > r1 ? 1 : (r24 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r24
            goto L22
        L1f:
            long r3 = r0.trailingIconColor
            r10 = r3
        L22:
            int r3 = (r26 > r1 ? 1 : (r26 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r26
            goto L2c
        L29:
            long r3 = r0.disabledTextColor
            r12 = r3
        L2c:
            int r3 = (r28 > r1 ? 1 : (r28 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r28
            goto L36
        L33:
            long r3 = r0.disabledLeadingIconColor
            r14 = r3
        L36:
            int r1 = (r30 > r1 ? 1 : (r30 == r1 ? 0 : -1))
            if (r1 == 0) goto L3d
            r16 = r30
            goto L41
        L3d:
            long r1 = r0.disabledTrailingIconColor
            r16 = r1
        L41:
            androidx.compose.material3.MenuItemColors r1 = new androidx.compose.material3.MenuItemColors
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
            boolean r2 = r7 instanceof androidx.compose.material3.MenuItemColors
            if (r2 != 0) goto Lc
            goto L51
        Lc:
            long r2 = r6.textColor
            androidx.compose.material3.MenuItemColors r7 = (androidx.compose.material3.MenuItemColors) r7
            long r4 = r7.textColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.leadingIconColor
            long r4 = r7.leadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.trailingIconColor
            long r4 = r7.trailingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.disabledTextColor
            long r4 = r7.disabledTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.disabledLeadingIconColor
            long r4 = r7.disabledLeadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L45
            return r1
        L45:
            long r2 = r6.disabledTrailingIconColor
            long r4 = r7.disabledTrailingIconColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L50
            return r1
        L50:
            return r0
        L51:
            return r1
    }

    /* renamed from: getDisabledLeadingIconColor-0d7_KjU  reason: not valid java name */
    public final long m1912getDisabledLeadingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledLeadingIconColor
            return r0
    }

    /* renamed from: getDisabledTextColor-0d7_KjU  reason: not valid java name */
    public final long m1913getDisabledTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledTextColor
            return r0
    }

    /* renamed from: getDisabledTrailingIconColor-0d7_KjU  reason: not valid java name */
    public final long m1914getDisabledTrailingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledTrailingIconColor
            return r0
    }

    /* renamed from: getLeadingIconColor-0d7_KjU  reason: not valid java name */
    public final long m1915getLeadingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.leadingIconColor
            return r0
    }

    /* renamed from: getTextColor-0d7_KjU  reason: not valid java name */
    public final long m1916getTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.textColor
            return r0
    }

    /* renamed from: getTrailingIconColor-0d7_KjU  reason: not valid java name */
    public final long m1917getTrailingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.trailingIconColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.textColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.leadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.trailingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledLeadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledTrailingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    /* renamed from: leadingIconColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1918leadingIconColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.leadingIconColor
            goto L7
        L5:
            long r0 = r2.disabledLeadingIconColor
        L7:
            return r0
    }

    /* renamed from: textColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1919textColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.textColor
            goto L7
        L5:
            long r0 = r2.disabledTextColor
        L7:
            return r0
    }

    /* renamed from: trailingIconColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m1920trailingIconColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.trailingIconColor
            goto L7
        L5:
            long r0 = r2.disabledTrailingIconColor
        L7:
            return r0
    }
}
