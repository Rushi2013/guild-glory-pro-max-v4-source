package androidx.compose.foundation;
/* compiled from: Magnifier.android.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0001\u001a\u0014\u0010\n\u001a\u00020\u0007*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0000\u001a\u0094\u0001\u0010\r\u001a\u00020\u000e*\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0002\b\u00122\u001b\b\u0002\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\u0002\b\u00122\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a¬\u0001\u0010\r\u001a\u00020\u000e*\u00020\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0002\b\u00122\u001b\b\u0002\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\u0002\b\u00122\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010 \u001a\u00020\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"H\u0000ø\u0001\u0000¢\u0006\u0004\b#\u0010$\" \u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, d2 = {"MagnifierPositionInRoot", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Offset;", "getMagnifierPositionInRoot", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "isPlatformMagnifierSupported", "", "sdkVersion", "", "equalsIncludingNaN", "", "other", "magnifier", "Landroidx/compose/ui/Modifier;", "sourceCenter", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/ExtensionFunctionType;", "magnifierCenter", "onSizeChanged", "Landroidx/compose/ui/unit/DpSize;", "", "zoom", "size", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "elevation", "clip", "magnifier-UpNRX3w", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FJFFZ)Landroidx/compose/ui/Modifier;", "useTextDefault", "clippingEnabled", "platformMagnifierFactory", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "magnifier-jPUL71Q", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/PlatformMagnifierFactory;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Magnifier_androidKt {
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>> MagnifierPositionInRoot = null;

    static {
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            r1 = 0
            r2 = 2
            java.lang.String r3 = "MagnifierPositionInRoot"
            r0.<init>(r3, r1, r2, r1)
            androidx.compose.foundation.Magnifier_androidKt.MagnifierPositionInRoot = r0
            return
    }

    public static final boolean equalsIncludingNaN(float r2, float r3) {
            boolean r0 = java.lang.Float.isNaN(r2)
            r1 = 1
            if (r0 == 0) goto Le
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 == 0) goto Le
            return r1
        Le:
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L13
            goto L14
        L13:
            r1 = 0
        L14:
            return r1
    }

    public static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>> getMagnifierPositionInRoot() {
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>> r0 = androidx.compose.foundation.Magnifier_androidKt.MagnifierPositionInRoot
            return r0
    }

    public static final boolean isPlatformMagnifierSupported(int r1) {
            r0 = 28
            if (r1 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            return r1
    }

    public static /* synthetic */ boolean isPlatformMagnifierSupported$default(int r0, int r1, java.lang.Object r2) {
            r1 = r1 & 1
            if (r1 == 0) goto L6
            int r0 = android.os.Build.VERSION.SDK_INT
        L6:
            boolean r0 = isPlatformMagnifierSupported(r0)
            return r0
    }

    /* renamed from: magnifier-UpNRX3w  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m303magnifierUpNRX3w(androidx.compose.ui.Modifier r14, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r15, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r16, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> r17, float r18, long r19, float r21, float r22, boolean r23) {
            r12 = 512(0x200, float:7.17E-43)
            r13 = 0
            r5 = 0
            r11 = 0
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r6 = r19
            r8 = r21
            r9 = r22
            r10 = r23
            androidx.compose.ui.Modifier r0 = m306magnifierjPUL71Q$default(r0, r1, r2, r3, r4, r5, r6, r8, r9, r10, r11, r12, r13)
            return r0
    }

    /* renamed from: magnifier-UpNRX3w$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m304magnifierUpNRX3w$default(androidx.compose.ui.Modifier r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function1 r11, float r12, long r13, float r15, float r16, boolean r17, int r18, java.lang.Object r19) {
            r0 = r18
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L9
            r1 = r2
            goto La
        L9:
            r1 = r10
        La:
            r3 = r0 & 4
            if (r3 == 0) goto Lf
            goto L10
        Lf:
            r2 = r11
        L10:
            r3 = r0 & 8
            if (r3 == 0) goto L17
            r3 = 2143289344(0x7fc00000, float:NaN)
            goto L18
        L17:
            r3 = r12
        L18:
            r4 = r0 & 16
            if (r4 == 0) goto L23
            androidx.compose.ui.unit.DpSize$Companion r4 = androidx.compose.ui.unit.DpSize.Companion
            long r4 = r4.m6406getUnspecifiedMYxV2XQ()
            goto L24
        L23:
            r4 = r13
        L24:
            r6 = r0 & 32
            if (r6 == 0) goto L2f
            androidx.compose.ui.unit.Dp$Companion r6 = androidx.compose.ui.unit.Dp.Companion
            float r6 = r6.m6319getUnspecifiedD9Ej5fM()
            goto L30
        L2f:
            r6 = r15
        L30:
            r7 = r0 & 64
            if (r7 == 0) goto L3b
            androidx.compose.ui.unit.Dp$Companion r7 = androidx.compose.ui.unit.Dp.Companion
            float r7 = r7.m6319getUnspecifiedD9Ej5fM()
            goto L3d
        L3b:
            r7 = r16
        L3d:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L43
            r0 = 1
            goto L45
        L43:
            r0 = r17
        L45:
            r10 = r8
            r11 = r9
            r12 = r1
            r13 = r2
            r14 = r3
            r15 = r4
            r17 = r6
            r18 = r7
            r19 = r0
            androidx.compose.ui.Modifier r0 = m303magnifierUpNRX3w(r10, r11, r12, r13, r14, r15, r17, r18, r19)
            return r0
    }

    /* renamed from: magnifier-jPUL71Q  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m305magnifierjPUL71Q(androidx.compose.ui.Modifier r14, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r15, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r16, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> r17, float r18, boolean r19, long r20, float r22, float r23, boolean r24, androidx.compose.foundation.PlatformMagnifierFactory r25) {
            r0 = 1
            r1 = 0
            r2 = 0
            boolean r0 = isPlatformMagnifierSupported$default(r2, r0, r1)
            if (r0 == 0) goto L35
            if (r25 != 0) goto L13
            androidx.compose.foundation.PlatformMagnifierFactory$Companion r0 = androidx.compose.foundation.PlatformMagnifierFactory.Companion
            androidx.compose.foundation.PlatformMagnifierFactory r0 = r0.getForCurrentPlatform()
            r12 = r0
            goto L15
        L13:
            r12 = r25
        L15:
            androidx.compose.foundation.MagnifierElement r0 = new androidx.compose.foundation.MagnifierElement
            r13 = 0
            r1 = r0
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r9 = r22
            r10 = r23
            r11 = r24
            r1.<init>(r2, r3, r4, r5, r6, r7, r9, r10, r11, r12, r13)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = r14
            androidx.compose.ui.Modifier r0 = r14.then(r0)
            goto L37
        L35:
            r1 = r14
            r0 = r1
        L37:
            return r0
    }

    /* renamed from: magnifier-jPUL71Q$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m306magnifierjPUL71Q$default(androidx.compose.ui.Modifier r11, kotlin.jvm.functions.Function1 r12, kotlin.jvm.functions.Function1 r13, kotlin.jvm.functions.Function1 r14, float r15, boolean r16, long r17, float r19, float r20, boolean r21, androidx.compose.foundation.PlatformMagnifierFactory r22, int r23, java.lang.Object r24) {
            r0 = r23
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L9
            r1 = r2
            goto La
        L9:
            r1 = r13
        La:
            r3 = r0 & 4
            if (r3 == 0) goto L10
            r3 = r2
            goto L11
        L10:
            r3 = r14
        L11:
            r4 = r0 & 8
            if (r4 == 0) goto L18
            r4 = 2143289344(0x7fc00000, float:NaN)
            goto L19
        L18:
            r4 = r15
        L19:
            r5 = r0 & 16
            if (r5 == 0) goto L1f
            r5 = 0
            goto L21
        L1f:
            r5 = r16
        L21:
            r6 = r0 & 32
            if (r6 == 0) goto L2c
            androidx.compose.ui.unit.DpSize$Companion r6 = androidx.compose.ui.unit.DpSize.Companion
            long r6 = r6.m6406getUnspecifiedMYxV2XQ()
            goto L2e
        L2c:
            r6 = r17
        L2e:
            r8 = r0 & 64
            if (r8 == 0) goto L39
            androidx.compose.ui.unit.Dp$Companion r8 = androidx.compose.ui.unit.Dp.Companion
            float r8 = r8.m6319getUnspecifiedD9Ej5fM()
            goto L3b
        L39:
            r8 = r19
        L3b:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L46
            androidx.compose.ui.unit.Dp$Companion r9 = androidx.compose.ui.unit.Dp.Companion
            float r9 = r9.m6319getUnspecifiedD9Ej5fM()
            goto L48
        L46:
            r9 = r20
        L48:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L4e
            r10 = 1
            goto L50
        L4e:
            r10 = r21
        L50:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L55
            goto L57
        L55:
            r2 = r22
        L57:
            r13 = r11
            r14 = r12
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r2
            androidx.compose.ui.Modifier r0 = m305magnifierjPUL71Q(r13, r14, r15, r16, r17, r18, r19, r21, r22, r23, r24)
            return r0
    }
}
