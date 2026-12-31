package androidx.compose.material3;
/* compiled from: Badge.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aR\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102 \b\u0002\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f\u0018\u00010\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aS\u0010\u0019\u001a\u00020\f2\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010\r\u001a\u00020\u000e2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007¢\u0006\u0002\u0010\u001c\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0016\u0010\t\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u001fX\u008a\u008e\u0002"}, d2 = {"BadgeOffset", "Landroidx/compose/ui/unit/Dp;", "getBadgeOffset", "()F", "F", "BadgeWithContentHorizontalOffset", "getBadgeWithContentHorizontalOffset", "BadgeWithContentHorizontalPadding", "getBadgeWithContentHorizontalPadding", "BadgeWithContentVerticalOffset", "getBadgeWithContentVerticalOffset", "Badge", "", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "Badge-eopBjH0", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BadgedBox", "badge", "Landroidx/compose/foundation/layout/BoxScope;", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "material3_release", "layoutAbsoluteLeft", "", "layoutAbsoluteTop", "greatGrandParentAbsoluteRight", "greatGrandParentAbsoluteTop"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BadgeKt {
    private static final float BadgeOffset = 0.0f;
    private static final float BadgeWithContentHorizontalOffset = 0.0f;
    private static final float BadgeWithContentHorizontalPadding = 0.0f;
    private static final float BadgeWithContentVerticalOffset = 0.0f;

    static {
            r0 = 4
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.BadgeKt.BadgeWithContentHorizontalPadding = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.BadgeKt.BadgeWithContentHorizontalOffset = r0
            r0 = 14
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.BadgeKt.BadgeWithContentVerticalOffset = r0
            r0 = 6
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.BadgeKt.BadgeOffset = r0
            return
    }

    /* renamed from: Badge-eopBjH0  reason: not valid java name */
    public static final void m1468BadgeeopBjH0(androidx.compose.ui.Modifier r16, long r17, long r19, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            r7 = r23
            r0 = 1298144073(0x4d601b49, float:2.3499278E8)
            r1 = r22
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Badge)P(3,0:c#ui.graphics.Color,2:c#ui.graphics.Color)180@8028L14,181@8070L31,193@8428L874:Badge.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r24 & 1
            r3 = 2
            if (r2 == 0) goto L1b
            r4 = r7 | 6
            r5 = r4
            r4 = r16
            goto L2f
        L1b:
            r4 = r7 & 6
            if (r4 != 0) goto L2c
            r4 = r16
            boolean r5 = r1.changed(r4)
            if (r5 == 0) goto L29
            r5 = 4
            goto L2a
        L29:
            r5 = r3
        L2a:
            r5 = r5 | r7
            goto L2f
        L2c:
            r4 = r16
            r5 = r7
        L2f:
            r6 = r7 & 48
            if (r6 != 0) goto L46
            r6 = r24 & 2
            r8 = r17
            if (r6 != 0) goto L42
            boolean r6 = r1.changed(r8)
            if (r6 == 0) goto L42
            r6 = 32
            goto L44
        L42:
            r6 = 16
        L44:
            r5 = r5 | r6
            goto L48
        L46:
            r8 = r17
        L48:
            r6 = r7 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L5f
            r6 = r24 & 4
            r10 = r19
            if (r6 != 0) goto L5b
            boolean r6 = r1.changed(r10)
            if (r6 == 0) goto L5b
            r6 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r6 = 128(0x80, float:1.8E-43)
        L5d:
            r5 = r5 | r6
            goto L61
        L5f:
            r10 = r19
        L61:
            r6 = r24 & 8
            if (r6 == 0) goto L68
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L68:
            r12 = r7 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L7b
            r12 = r21
            boolean r13 = r1.changedInstance(r12)
            if (r13 == 0) goto L77
            r13 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r13 = 1024(0x400, float:1.435E-42)
        L79:
            r5 = r5 | r13
            goto L7d
        L7b:
            r12 = r21
        L7d:
            r13 = r5 & 1171(0x493, float:1.641E-42)
            r14 = 1170(0x492, float:1.64E-42)
            if (r13 != r14) goto L92
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto L8a
            goto L92
        L8a:
            r1.skipToGroupEnd()
            r2 = r4
        L8e:
            r4 = r10
            r6 = r12
            goto L257
        L92:
            r1.startDefaults()
            r13 = r7 & 1
            r14 = 0
            r15 = 6
            if (r13 == 0) goto Lb3
            boolean r13 = r1.getDefaultsInvalid()
            if (r13 == 0) goto La2
            goto Lb3
        La2:
            r1.skipToGroupEnd()
            r2 = r24 & 2
            if (r2 == 0) goto Lab
            r5 = r5 & (-113(0xffffffffffffff8f, float:NaN))
        Lab:
            r2 = r24 & 4
            if (r2 == 0) goto Lb1
            r5 = r5 & (-897(0xfffffffffffffc7f, float:NaN))
        Lb1:
            r2 = r4
            goto Ld9
        Lb3:
            if (r2 == 0) goto Lba
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Lbb
        Lba:
            r2 = r4
        Lbb:
            r4 = r24 & 2
            if (r4 == 0) goto Lc7
            androidx.compose.material3.BadgeDefaults r4 = androidx.compose.material3.BadgeDefaults.INSTANCE
            long r8 = r4.getContainerColor(r1, r15)
            r5 = r5 & (-113(0xffffffffffffff8f, float:NaN))
        Lc7:
            r4 = r24 & 4
            if (r4 == 0) goto Ld6
            int r4 = r5 >> 3
            r4 = r4 & 14
            long r10 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r1, r4)
            r4 = r5 & (-897(0xfffffffffffffc7f, float:NaN))
            r5 = r4
        Ld6:
            if (r6 == 0) goto Ld9
            r12 = r14
        Ld9:
            r1.endDefaults()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto Le8
            r4 = -1
            java.lang.String r6 = "androidx.compose.material3.Badge (Badge.kt:183)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r4, r6)
        Le8:
            androidx.compose.material3.tokens.BadgeTokens r0 = androidx.compose.material3.tokens.BadgeTokens.INSTANCE
            if (r12 == 0) goto Lf1
            float r0 = r0.m2694getLargeSizeD9Ej5fM()
            goto Lf5
        Lf1:
            float r0 = r0.m2695getSizeD9Ej5fM()
        Lf5:
            if (r12 == 0) goto L110
            r4 = -1271801170(0xffffffffb431daae, float:-1.6563965E-7)
            r1.startReplaceGroup(r4)
            java.lang.String r4 = "187@8325L5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r4)
            androidx.compose.material3.tokens.BadgeTokens r4 = androidx.compose.material3.tokens.BadgeTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r4 = r4.getLargeShape()
            androidx.compose.ui.graphics.Shape r4 = androidx.compose.material3.ShapesKt.getValue(r4, r1, r15)
            r1.endReplaceGroup()
            goto L128
        L110:
            r4 = -1271743789(0xffffffffb432bad3, float:-1.6645508E-7)
            r1.startReplaceGroup(r4)
            java.lang.String r4 = "189@8378L5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r4)
            androidx.compose.material3.tokens.BadgeTokens r4 = androidx.compose.material3.tokens.BadgeTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r4 = r4.getShape()
            androidx.compose.ui.graphics.Shape r4 = androidx.compose.material3.ShapesKt.getValue(r4, r1, r15)
            r1.endReplaceGroup()
        L128:
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m710defaultMinSizeVpY3zN4(r2, r0, r0)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r0, r8, r4)
            if (r12 == 0) goto L13e
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            float r6 = androidx.compose.material3.BadgeKt.BadgeWithContentHorizontalPadding
            r13 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r4, r6, r13, r3, r14)
            goto L142
        L13e:
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
        L142:
            androidx.compose.ui.Modifier r0 = r0.then(r3)
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r3 = r3.getCenterVertically()
            androidx.compose.foundation.layout.Arrangement r4 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r4 = r4.getCenter()
            r6 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r13 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r13)
            androidx.compose.foundation.layout.Arrangement$Horizontal r4 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r4
            r6 = 54
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r4, r3, r1, r6)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r13 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r13)
            r4 = 0
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r4)
            androidx.compose.runtime.CompositionLocalMap r13 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r14 = r14.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r15)
            androidx.compose.runtime.Applier r6 = r1.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L190
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L190:
            r1.startReusableNode()
            boolean r6 = r1.getInserting()
            if (r6 == 0) goto L19d
            r1.createNode(r14)
            goto L1a0
        L19d:
            r1.useNode()
        L1a0:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r3, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r13, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r13 = r6.getInserting()
            if (r13 != 0) goto L1d0
            java.lang.Object r13 = r6.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r4)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 != 0) goto L1de
        L1d0:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r4)
            r6.updateRememberedValue(r13)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r6.apply(r4, r3)
        L1de:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r0, r3)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r3 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r3)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r3 = -1324532516(0xffffffffb10d3cdc, float:-2.0552795E-9)
            java.lang.String r4 = "C:Badge.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r4)
            r3 = -1705294841(0xffffffff9a5b4407, float:-4.534309E-23)
            r1.startReplaceGroup(r3)
            java.lang.String r3 = "208@9105L5,212@9259L13,209@9123L163"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            if (r12 == 0) goto L237
            androidx.compose.material3.tokens.BadgeTokens r3 = androidx.compose.material3.tokens.BadgeTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r3 = r3.getLargeLabelTextFont()
            r4 = 6
            androidx.compose.ui.text.TextStyle r3 = androidx.compose.material3.TypographyKt.getValue(r3, r1, r4)
            androidx.compose.material3.BadgeKt$Badge$1$1 r6 = new androidx.compose.material3.BadgeKt$Badge$1$1
            r6.<init>(r12, r0)
            r0 = 719214594(0x2ade5802, float:3.949619E-13)
            r13 = 1
            r14 = 54
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r13, r6, r1, r14)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r4 = r5 >> 6
            r4 = r4 & 14
            r4 = r4 | 384(0x180, float:5.38E-43)
            r16 = r10
            r18 = r3
            r19 = r0
            r20 = r1
            r21 = r4
            androidx.compose.material3.internal.ProvideContentColorTextStyleKt.m2583ProvideContentColorTextStyle3JVO9M(r16, r18, r19, r20, r21)
        L237:
            r1.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8e
        L257:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L26e
            androidx.compose.material3.BadgeKt$Badge$2 r11 = new androidx.compose.material3.BadgeKt$Badge$2
            r0 = r11
            r1 = r2
            r2 = r8
            r7 = r23
            r8 = r24
            r0.<init>(r1, r2, r4, r6, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L26e:
            return
    }

    public static final void BadgedBox(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.ui.Modifier r18, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
            r1 = r17
            r3 = r19
            r4 = r21
            r0 = 1404022535(0x53afaf07, float:1.5091115E12)
            r2 = r20
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r5 = "C(BadgedBox)P(!1,2)73@2898L36,74@2964L36,77@3183L57,78@3280L57,90@3679L680,102@4366L2713,80@3343L3736:Badge.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r5)
            r5 = r22 & 1
            if (r5 == 0) goto L1b
            r5 = r4 | 6
            goto L2b
        L1b:
            r5 = r4 & 6
            if (r5 != 0) goto L2a
            boolean r5 = r2.changedInstance(r1)
            if (r5 == 0) goto L27
            r5 = 4
            goto L28
        L27:
            r5 = 2
        L28:
            r5 = r5 | r4
            goto L2b
        L2a:
            r5 = r4
        L2b:
            r6 = r22 & 2
            if (r6 == 0) goto L32
            r5 = r5 | 48
            goto L45
        L32:
            r7 = r4 & 48
            if (r7 != 0) goto L45
            r7 = r18
            boolean r8 = r2.changed(r7)
            if (r8 == 0) goto L41
            r8 = 32
            goto L43
        L41:
            r8 = 16
        L43:
            r5 = r5 | r8
            goto L47
        L45:
            r7 = r18
        L47:
            r8 = r22 & 4
            if (r8 == 0) goto L4e
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L5e
        L4e:
            r8 = r4 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L5e
            boolean r8 = r2.changedInstance(r3)
            if (r8 == 0) goto L5b
            r8 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r8 = 128(0x80, float:1.8E-43)
        L5d:
            r5 = r5 | r8
        L5e:
            r8 = r5 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L71
            boolean r8 = r2.getSkipping()
            if (r8 != 0) goto L6b
            goto L71
        L6b:
            r2.skipToGroupEnd()
            r6 = r7
            goto L373
        L71:
            if (r6 == 0) goto L78
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L79
        L78:
            r6 = r7
        L79:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L85
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.BadgedBox (Badge.kt:72)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r7, r8)
        L85:
            r0 = 437752587(0x1a17930b, float:3.134485E-23)
            java.lang.String r7 = "CC(remember):Badge.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            java.lang.Object r0 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            r9 = 0
            if (r0 != r8) goto La1
            androidx.compose.runtime.MutableFloatState r0 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r9)
            r2.updateRememberedValue(r0)
        La1:
            androidx.compose.runtime.MutableFloatState r0 = (androidx.compose.runtime.MutableFloatState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r8 = 437754699(0x1a179b4b, float:3.1351513E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r7)
            java.lang.Object r8 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r8 != r10) goto Lbf
            androidx.compose.runtime.MutableFloatState r8 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r9)
            r2.updateRememberedValue(r8)
        Lbf:
            androidx.compose.runtime.MutableFloatState r8 = (androidx.compose.runtime.MutableFloatState) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r9 = 437761728(0x1a17b6c0, float:3.1373692E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r7)
            java.lang.Object r9 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto Ldf
            r9 = 2139095040(0x7f800000, float:Infinity)
            androidx.compose.runtime.MutableFloatState r9 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r9)
            r2.updateRememberedValue(r9)
        Ldf:
            androidx.compose.runtime.MutableFloatState r9 = (androidx.compose.runtime.MutableFloatState) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r10 = 437764832(0x1a17c2e0, float:3.1383487E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r7)
            java.lang.Object r10 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r10 != r11) goto Lff
            r10 = -8388608(0xffffffffff800000, float:-Infinity)
            androidx.compose.runtime.MutableFloatState r10 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r10)
            r2.updateRememberedValue(r10)
        Lff:
            androidx.compose.runtime.MutableFloatState r10 = (androidx.compose.runtime.MutableFloatState) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r11 = 437778223(0x1a17f72f, float:3.142574E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r11, r7)
            java.lang.Object r11 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r11 != r12) goto L120
            androidx.compose.material3.BadgeKt$BadgedBox$2$1 r11 = new androidx.compose.material3.BadgeKt$BadgedBox$2$1
            r11.<init>(r0, r8, r9, r10)
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r2.updateRememberedValue(r11)
        L120:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r6, r11)
            r12 = 437802240(0x1a185500, float:3.1501526E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r7)
            java.lang.Object r7 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r7 != r12) goto L145
            androidx.compose.material3.BadgeKt$BadgedBox$3$1 r7 = new androidx.compose.material3.BadgeKt$BadgedBox$3$1
            r7.<init>(r8, r0, r9, r10)
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
            r2.updateRememberedValue(r7)
        L145:
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r0 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r8 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r8)
            r9 = 0
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r9)
            androidx.compose.runtime.CompositionLocalMap r12 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r13.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r14, r15)
            androidx.compose.runtime.Applier r14 = r2.getApplier()
            boolean r14 = r14 instanceof androidx.compose.runtime.Applier
            if (r14 != 0) goto L178
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L178:
            r2.startReusableNode()
            boolean r14 = r2.getInserting()
            if (r14 == 0) goto L185
            r2.createNode(r13)
            goto L188
        L185:
            r2.useNode()
        L188:
            androidx.compose.runtime.Composer r13 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r7, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r12, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r12 = r13.getInserting()
            if (r12 != 0) goto L1b8
            java.lang.Object r12 = r13.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r14)
            if (r12 != 0) goto L1c6
        L1b8:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            r13.updateRememberedValue(r12)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r13.apply(r10, r7)
        L1c6:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r11, r7)
            r7 = -800356556(0xffffffffd04b8734, float:-1.3658542E10)
            java.lang.String r10 = "C82@3373L161,87@3547L59:Badge.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r7, r10)
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            java.lang.String r10 = "anchor"
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r7, r10)
            androidx.compose.ui.Alignment$Companion r10 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r10 = r10.getCenter()
            int r11 = r5 << 3
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | 54
            r12 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r13 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r13)
            androidx.compose.ui.layout.MeasurePolicy r10 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r10, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r8)
            int r14 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r9)
            androidx.compose.runtime.CompositionLocalMap r0 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r16.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r15)
            androidx.compose.runtime.Applier r12 = r2.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L21f
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L21f:
            r2.startReusableNode()
            boolean r12 = r2.getInserting()
            if (r12 == 0) goto L22c
            r2.createNode(r9)
            goto L22f
        L22c:
            r2.useNode()
        L22f:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r10, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r0, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetCompositeKeyHash()
            boolean r10 = r9.getInserting()
            if (r10 != 0) goto L25f
            java.lang.Object r10 = r9.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L26d
        L25f:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r14)
            r9.updateRememberedValue(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r14)
            r9.apply(r10, r0)
        L26d:
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r7, r0)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r7 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            androidx.compose.foundation.layout.BoxScopeInstance r9 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            int r10 = r11 >> 6
            r10 = r10 & 112(0x70, float:1.57E-43)
            r10 = r10 | 6
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r3.invoke(r9, r2, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            java.lang.String r10 = "badge"
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r9, r10)
            int r5 = r5 << 9
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 | 6
            r10 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r13)
            androidx.compose.ui.Alignment$Companion r10 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r10 = r10.getTopStart()
            r11 = 0
            androidx.compose.ui.layout.MeasurePolicy r10 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r10, r11)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r8)
            int r8 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r11)
            androidx.compose.runtime.CompositionLocalMap r11 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r15)
            androidx.compose.runtime.Applier r13 = r2.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L2e6
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2e6:
            r2.startReusableNode()
            boolean r13 = r2.getInserting()
            if (r13 == 0) goto L2f3
            r2.createNode(r12)
            goto L2f6
        L2f3:
            r2.useNode()
        L2f6:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r10, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetCompositeKeyHash()
            boolean r11 = r12.getInserting()
            if (r11 != 0) goto L326
            java.lang.Object r11 = r12.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r8)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 != 0) goto L334
        L326:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            r12.updateRememberedValue(r11)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r12.apply(r8, r10)
        L334:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r9, r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r7)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            int r5 = r5 >> 6
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r5 | 6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.invoke(r0, r2, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L373
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L373:
            androidx.compose.runtime.ScopeUpdateScope r7 = r2.endRestartGroup()
            if (r7 == 0) goto L38d
            androidx.compose.material3.BadgeKt$BadgedBox$4 r8 = new androidx.compose.material3.BadgeKt$BadgedBox$4
            r0 = r8
            r1 = r17
            r2 = r6
            r3 = r19
            r4 = r21
            r5 = r22
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L38d:
            return
    }

    private static final float BadgedBox$lambda$1(androidx.compose.runtime.MutableFloatState r0) {
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private static final float BadgedBox$lambda$10(androidx.compose.runtime.MutableFloatState r0) {
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private static final void BadgedBox$lambda$11(androidx.compose.runtime.MutableFloatState r0, float r1) {
            r0.setFloatValue(r1)
            return
    }

    private static final void BadgedBox$lambda$2(androidx.compose.runtime.MutableFloatState r0, float r1) {
            r0.setFloatValue(r1)
            return
    }

    private static final float BadgedBox$lambda$4(androidx.compose.runtime.MutableFloatState r0) {
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private static final void BadgedBox$lambda$5(androidx.compose.runtime.MutableFloatState r0, float r1) {
            r0.setFloatValue(r1)
            return
    }

    private static final float BadgedBox$lambda$7(androidx.compose.runtime.MutableFloatState r0) {
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private static final void BadgedBox$lambda$8(androidx.compose.runtime.MutableFloatState r0, float r1) {
            r0.setFloatValue(r1)
            return
    }

    public static final /* synthetic */ float access$BadgedBox$lambda$1(androidx.compose.runtime.MutableFloatState r0) {
            float r0 = BadgedBox$lambda$1(r0)
            return r0
    }

    public static final /* synthetic */ float access$BadgedBox$lambda$10(androidx.compose.runtime.MutableFloatState r0) {
            float r0 = BadgedBox$lambda$10(r0)
            return r0
    }

    public static final /* synthetic */ void access$BadgedBox$lambda$11(androidx.compose.runtime.MutableFloatState r0, float r1) {
            BadgedBox$lambda$11(r0, r1)
            return
    }

    public static final /* synthetic */ void access$BadgedBox$lambda$2(androidx.compose.runtime.MutableFloatState r0, float r1) {
            BadgedBox$lambda$2(r0, r1)
            return
    }

    public static final /* synthetic */ float access$BadgedBox$lambda$4(androidx.compose.runtime.MutableFloatState r0) {
            float r0 = BadgedBox$lambda$4(r0)
            return r0
    }

    public static final /* synthetic */ void access$BadgedBox$lambda$5(androidx.compose.runtime.MutableFloatState r0, float r1) {
            BadgedBox$lambda$5(r0, r1)
            return
    }

    public static final /* synthetic */ float access$BadgedBox$lambda$7(androidx.compose.runtime.MutableFloatState r0) {
            float r0 = BadgedBox$lambda$7(r0)
            return r0
    }

    public static final /* synthetic */ void access$BadgedBox$lambda$8(androidx.compose.runtime.MutableFloatState r0, float r1) {
            BadgedBox$lambda$8(r0, r1)
            return
    }

    public static final float getBadgeOffset() {
            float r0 = androidx.compose.material3.BadgeKt.BadgeOffset
            return r0
    }

    public static final float getBadgeWithContentHorizontalOffset() {
            float r0 = androidx.compose.material3.BadgeKt.BadgeWithContentHorizontalOffset
            return r0
    }

    public static final float getBadgeWithContentHorizontalPadding() {
            float r0 = androidx.compose.material3.BadgeKt.BadgeWithContentHorizontalPadding
            return r0
    }

    public static final float getBadgeWithContentVerticalOffset() {
            float r0 = androidx.compose.material3.BadgeKt.BadgeWithContentVerticalOffset
            return r0
    }
}
