package androidx.compose.foundation.text;
/* compiled from: AndroidCursorHandle.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a,\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u0014\u001a\f\u0010\u0015\u001a\u00020\u000e*\u00020\u000eH\u0002\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"CursorHandleHeight", "Landroidx/compose/ui/unit/Dp;", "getCursorHandleHeight", "()F", "F", "CursorHandleWidth", "getCursorHandleWidth", "Sqrt2", "", "CursorHandle", "", "offsetProvider", "Landroidx/compose/foundation/text/selection/OffsetProvider;", "modifier", "Landroidx/compose/ui/Modifier;", "minTouchTargetSize", "Landroidx/compose/ui/unit/DpSize;", "CursorHandle-USBMPiE", "(Landroidx/compose/foundation/text/selection/OffsetProvider;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "DefaultCursorHandle", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "drawCursorHandle", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidCursorHandle_androidKt {
    private static final float CursorHandleHeight = 0.0f;
    private static final float CursorHandleWidth = 0.0f;
    private static final float Sqrt2 = 1.4142135f;

    static {
            r0 = 25
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt.CursorHandleHeight = r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 * r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r1 = 1075479162(0x401a827a, float:2.4142137)
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt.CursorHandleWidth = r0
            return
    }

    /* renamed from: CursorHandle-USBMPiE  reason: not valid java name */
    public static final void m967CursorHandleUSBMPiE(androidx.compose.foundation.text.selection.OffsetProvider r8, androidx.compose.ui.Modifier r9, long r10, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 1776202187(0x69deb1cb, float:3.3652642E25)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(CursorHandle)P(2,1,0:c#ui.unit.DpSize)52@2192L241,63@2551L458,60@2438L571:AndroidCursorHandle.android.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            r2 = 4
            if (r1 == 0) goto L14
            r1 = r13 | 6
            goto L2d
        L14:
            r1 = r13 & 6
            if (r1 != 0) goto L2c
            r1 = r13 & 8
            if (r1 != 0) goto L21
            boolean r1 = r12.changed(r8)
            goto L25
        L21:
            boolean r1 = r12.changedInstance(r8)
        L25:
            if (r1 == 0) goto L29
            r1 = r2
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r13
            goto L2d
        L2c:
            r1 = r13
        L2d:
            r3 = r14 & 2
            if (r3 == 0) goto L34
            r1 = r1 | 48
            goto L44
        L34:
            r3 = r13 & 48
            if (r3 != 0) goto L44
            boolean r3 = r12.changed(r9)
            if (r3 == 0) goto L41
            r3 = 32
            goto L43
        L41:
            r3 = 16
        L43:
            r1 = r1 | r3
        L44:
            r3 = r13 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L58
            r3 = r14 & 4
            if (r3 != 0) goto L55
            boolean r3 = r12.changed(r10)
            if (r3 == 0) goto L55
            r3 = 256(0x100, float:3.59E-43)
            goto L57
        L55:
            r3 = 128(0x80, float:1.8E-43)
        L57:
            r1 = r1 | r3
        L58:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L6b
            boolean r3 = r12.getSkipping()
            if (r3 != 0) goto L65
            goto L6b
        L65:
            r12.skipToGroupEnd()
        L68:
            r4 = r10
            goto L101
        L6b:
            r12.startDefaults()
            r3 = r13 & 1
            if (r3 == 0) goto L81
            boolean r3 = r12.getDefaultsInvalid()
            if (r3 == 0) goto L79
            goto L81
        L79:
            r12.skipToGroupEnd()
            r3 = r14 & 4
            if (r3 == 0) goto L8d
            goto L8b
        L81:
            r3 = r14 & 4
            if (r3 == 0) goto L8d
            androidx.compose.ui.unit.DpSize$Companion r10 = androidx.compose.ui.unit.DpSize.Companion
            long r10 = r10.m6406getUnspecifiedMYxV2XQ()
        L8b:
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L8d:
            r12.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L9c
            r3 = -1
            java.lang.String r4 = "androidx.compose.foundation.text.CursorHandle (AndroidCursorHandle.android.kt:51)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L9c:
            r0 = -533359786(0xffffffffe0359356, float:-5.2335584E19)
            java.lang.String r3 = "CC(remember):AndroidCursorHandle.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r3)
            r0 = r1 & 14
            r3 = 0
            r4 = 1
            if (r0 == r2) goto Lb7
            r1 = r1 & 8
            if (r1 == 0) goto Lb5
            boolean r1 = r12.changedInstance(r8)
            if (r1 == 0) goto Lb5
            goto Lb7
        Lb5:
            r1 = r3
            goto Lb8
        Lb7:
            r1 = r4
        Lb8:
            java.lang.Object r2 = r12.rememberedValue()
            if (r1 != 0) goto Lc6
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Ld1
        Lc6:
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$finalModifier$1$1 r1 = new androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$finalModifier$1$1
            r1.<init>(r8)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r12.updateRememberedValue(r2)
        Ld1:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r1 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r9, r3, r2, r4, r1)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopCenter()
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$1 r3 = new androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$1
            r3.<init>(r10, r1)
            r1 = 54
            r5 = -1653527038(0xffffffff9d712e02, float:-3.191987E-21)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r4, r3, r12, r1)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0 = r0 | 432(0x1b0, float:6.05E-43)
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.HandlePopup(r8, r2, r1, r12, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L68
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L68
        L101:
            androidx.compose.runtime.ScopeUpdateScope r10 = r12.endRestartGroup()
            if (r10 == 0) goto L116
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$2 r11 = new androidx.compose.foundation.text.AndroidCursorHandle_androidKt$CursorHandle$2
            r1 = r11
            r2 = r8
            r3 = r9
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r6, r7)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L116:
            return
    }

    private static final void DefaultCursorHandle(androidx.compose.ui.Modifier r5, androidx.compose.runtime.Composer r6, int r7, int r8) {
            r0 = 694251107(0x29616e63, float:5.005578E-14)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            java.lang.String r1 = "C(DefaultCursorHandle)83@3117L79:AndroidCursorHandle.android.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r8 & 1
            r2 = 2
            if (r1 == 0) goto L14
            r3 = r7 | 6
            goto L24
        L14:
            r3 = r7 & 6
            if (r3 != 0) goto L23
            boolean r3 = r6.changed(r5)
            if (r3 == 0) goto L20
            r3 = 4
            goto L21
        L20:
            r3 = r2
        L21:
            r3 = r3 | r7
            goto L24
        L23:
            r3 = r7
        L24:
            r4 = r3 & 3
            if (r4 != r2) goto L33
            boolean r2 = r6.getSkipping()
            if (r2 != 0) goto L2f
            goto L33
        L2f:
            r6.skipToGroupEnd()
            goto L5e
        L33:
            if (r1 == 0) goto L39
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
        L39:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L45
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r1, r2)
        L45:
            float r0 = androidx.compose.foundation.text.AndroidCursorHandle_androidKt.CursorHandleWidth
            float r1 = androidx.compose.foundation.text.AndroidCursorHandle_androidKt.CursorHandleHeight
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r5, r0, r1)
            androidx.compose.ui.Modifier r0 = drawCursorHandle(r0)
            r1 = 0
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r6, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5e:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto L6e
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt$DefaultCursorHandle$1 r0 = new androidx.compose.foundation.text.AndroidCursorHandle_androidKt$DefaultCursorHandle$1
            r0.<init>(r5, r7, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r6.updateScope(r0)
        L6e:
            return
    }

    public static final /* synthetic */ void access$DefaultCursorHandle(androidx.compose.ui.Modifier r0, androidx.compose.runtime.Composer r1, int r2, int r3) {
            DefaultCursorHandle(r0, r1, r2, r3)
            return
    }

    private static final androidx.compose.ui.Modifier drawCursorHandle(androidx.compose.ui.Modifier r3) {
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1 r0 = androidx.compose.foundation.text.AndroidCursorHandle_androidKt$drawCursorHandle$1.INSTANCE
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r1 = 1
            r2 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.composed$default(r3, r2, r0, r1, r2)
            return r3
    }

    public static final float getCursorHandleHeight() {
            float r0 = androidx.compose.foundation.text.AndroidCursorHandle_androidKt.CursorHandleHeight
            return r0
    }

    public static final float getCursorHandleWidth() {
            float r0 = androidx.compose.foundation.text.AndroidCursorHandle_androidKt.CursorHandleWidth
            return r0
    }
}
