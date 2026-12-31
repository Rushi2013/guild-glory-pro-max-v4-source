package androidx.compose.foundation.layout;
/* compiled from: Padding.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a&\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a:\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a>\u0010\u0010\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a\u0014\u0010\u001b\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0001H\u0007\u001a\u001e\u0010\u001b\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a*\u0010\u001b\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a>\u0010\u001b\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"PaddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "all", "Landroidx/compose/ui/unit/Dp;", "PaddingValues-0680j_4", "(F)Landroidx/compose/foundation/layout/PaddingValues;", "horizontal", "vertical", "PaddingValues-YgX7TsA", "(FF)Landroidx/compose/foundation/layout/PaddingValues;", "start", "top", "end", "bottom", "PaddingValues-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "absolutePadding", "Landroidx/compose/ui/Modifier;", "left", "right", "absolutePadding-qDBjuR0", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "calculateEndPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/unit/LayoutDirection;)F", "calculateStartPadding", "padding", "paddingValues", "padding-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "padding-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "padding-qDBjuR0", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PaddingKt {
    /* renamed from: PaddingValues-0680j_4  reason: not valid java name */
    public static final androidx.compose.foundation.layout.PaddingValues m674PaddingValues0680j_4(float r7) {
            androidx.compose.foundation.layout.PaddingValuesImpl r6 = new androidx.compose.foundation.layout.PaddingValuesImpl
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r7
            r3 = r7
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.foundation.layout.PaddingValues r6 = (androidx.compose.foundation.layout.PaddingValues) r6
            return r6
    }

    /* renamed from: PaddingValues-YgX7TsA  reason: not valid java name */
    public static final androidx.compose.foundation.layout.PaddingValues m675PaddingValuesYgX7TsA(float r7, float r8) {
            androidx.compose.foundation.layout.PaddingValuesImpl r6 = new androidx.compose.foundation.layout.PaddingValuesImpl
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.foundation.layout.PaddingValues r6 = (androidx.compose.foundation.layout.PaddingValues) r6
            return r6
    }

    /* renamed from: PaddingValues-YgX7TsA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.layout.PaddingValues m676PaddingValuesYgX7TsA$default(float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            r0 = 0
            if (r4 == 0) goto La
            float r1 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L13
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        L13:
            androidx.compose.foundation.layout.PaddingValues r1 = m675PaddingValuesYgX7TsA(r1, r2)
            return r1
    }

    /* renamed from: PaddingValues-a9UjIt4  reason: not valid java name */
    public static final androidx.compose.foundation.layout.PaddingValues m677PaddingValuesa9UjIt4(float r7, float r8, float r9, float r10) {
            androidx.compose.foundation.layout.PaddingValuesImpl r6 = new androidx.compose.foundation.layout.PaddingValuesImpl
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.foundation.layout.PaddingValues r6 = (androidx.compose.foundation.layout.PaddingValues) r6
            return r6
    }

    /* renamed from: PaddingValues-a9UjIt4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.layout.PaddingValues m678PaddingValuesa9UjIt4$default(float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto La
            float r1 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
        La:
            r6 = r5 & 2
            if (r6 == 0) goto L13
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        L13:
            r6 = r5 & 4
            if (r6 == 0) goto L1c
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L1c:
            r5 = r5 & 8
            if (r5 == 0) goto L25
            float r4 = (float) r0
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
        L25:
            androidx.compose.foundation.layout.PaddingValues r1 = m677PaddingValuesa9UjIt4(r1, r2, r3, r4)
            return r1
    }

    /* renamed from: absolutePadding-qDBjuR0  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m679absolutePaddingqDBjuR0(androidx.compose.ui.Modifier r9, float r10, float r11, float r12, float r13) {
            androidx.compose.foundation.layout.PaddingElement r8 = new androidx.compose.foundation.layout.PaddingElement
            androidx.compose.foundation.layout.PaddingKt$absolutePadding$1 r0 = new androidx.compose.foundation.layout.PaddingKt$absolutePadding$1
            r0.<init>(r10, r11, r12, r13)
            r6 = r0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 0
            r5 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    /* renamed from: absolutePadding-qDBjuR0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m680absolutePaddingqDBjuR0$default(androidx.compose.ui.Modifier r1, float r2, float r3, float r4, float r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto La
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        La:
            r7 = r6 & 2
            if (r7 == 0) goto L13
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L13:
            r7 = r6 & 4
            if (r7 == 0) goto L1c
            float r4 = (float) r0
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
        L1c:
            r6 = r6 & 8
            if (r6 == 0) goto L25
            float r5 = (float) r0
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
        L25:
            androidx.compose.ui.Modifier r1 = m679absolutePaddingqDBjuR0(r1, r2, r3, r4, r5)
            return r1
    }

    public static final float calculateEndPadding(androidx.compose.foundation.layout.PaddingValues r1, androidx.compose.ui.unit.LayoutDirection r2) {
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r2 != r0) goto L9
            float r1 = r1.mo633calculateRightPaddingu2uoSUM(r2)
            goto Ld
        L9:
            float r1 = r1.mo632calculateLeftPaddingu2uoSUM(r2)
        Ld:
            return r1
    }

    public static final float calculateStartPadding(androidx.compose.foundation.layout.PaddingValues r1, androidx.compose.ui.unit.LayoutDirection r2) {
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r2 != r0) goto L9
            float r1 = r1.mo632calculateLeftPaddingu2uoSUM(r2)
            goto Ld
        L9:
            float r1 = r1.mo633calculateRightPaddingu2uoSUM(r2)
        Ld:
            return r1
    }

    public static final androidx.compose.ui.Modifier padding(androidx.compose.ui.Modifier r2, androidx.compose.foundation.layout.PaddingValues r3) {
            androidx.compose.foundation.layout.PaddingValuesElement r0 = new androidx.compose.foundation.layout.PaddingValuesElement
            androidx.compose.foundation.layout.PaddingKt$padding$4 r1 = new androidx.compose.foundation.layout.PaddingKt$padding$4
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.<init>(r3, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    /* renamed from: padding-3ABfNKs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m681padding3ABfNKs(androidx.compose.ui.Modifier r9, float r10) {
            androidx.compose.foundation.layout.PaddingElement r8 = new androidx.compose.foundation.layout.PaddingElement
            androidx.compose.foundation.layout.PaddingKt$padding$3 r0 = new androidx.compose.foundation.layout.PaddingKt$padding$3
            r0.<init>(r10)
            r6 = r0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 0
            r5 = 1
            r0 = r8
            r1 = r10
            r2 = r10
            r3 = r10
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    /* renamed from: padding-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m682paddingVpY3zN4(androidx.compose.ui.Modifier r9, float r10, float r11) {
            androidx.compose.foundation.layout.PaddingElement r8 = new androidx.compose.foundation.layout.PaddingElement
            androidx.compose.foundation.layout.PaddingKt$padding$2 r0 = new androidx.compose.foundation.layout.PaddingKt$padding$2
            r0.<init>(r10, r11)
            r6 = r0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 0
            r5 = 1
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    /* renamed from: padding-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m683paddingVpY3zN4$default(androidx.compose.ui.Modifier r1, float r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto La
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        La:
            r4 = r4 & 2
            if (r4 == 0) goto L13
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L13:
            androidx.compose.ui.Modifier r1 = m682paddingVpY3zN4(r1, r2, r3)
            return r1
    }

    /* renamed from: padding-qDBjuR0  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m684paddingqDBjuR0(androidx.compose.ui.Modifier r9, float r10, float r11, float r12, float r13) {
            androidx.compose.foundation.layout.PaddingElement r8 = new androidx.compose.foundation.layout.PaddingElement
            androidx.compose.foundation.layout.PaddingKt$padding$1 r0 = new androidx.compose.foundation.layout.PaddingKt$padding$1
            r0.<init>(r10, r11, r12, r13)
            r6 = r0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 0
            r5 = 1
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    /* renamed from: padding-qDBjuR0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m685paddingqDBjuR0$default(androidx.compose.ui.Modifier r1, float r2, float r3, float r4, float r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto La
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        La:
            r7 = r6 & 2
            if (r7 == 0) goto L13
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L13:
            r7 = r6 & 4
            if (r7 == 0) goto L1c
            float r4 = (float) r0
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
        L1c:
            r6 = r6 & 8
            if (r6 == 0) goto L25
            float r5 = (float) r0
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
        L25:
            androidx.compose.ui.Modifier r1 = m684paddingqDBjuR0(r1, r2, r3, r4, r5)
            return r1
    }
}
