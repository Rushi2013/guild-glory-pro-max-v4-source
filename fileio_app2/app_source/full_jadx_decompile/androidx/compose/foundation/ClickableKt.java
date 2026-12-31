package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001ax\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007ø\u0001\u0000¢\u0006\u0002\b\u0012\u001aV\u0010\u0013\u001a\u00020\u0014*\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003ø\u0001\u0000¢\u0006\u0002\b\u0017\u001aB\u0010\u0013\u001a\u00020\u0014*\u00020\u00142\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003ø\u0001\u0000¢\u0006\u0002\b\u0018\u001aA\u0010\u0019\u001a\u00020\u0014*\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u001e\b\u0004\u0010\u001a\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00140\u001bH\u0080\b\u001a\u0088\u0001\u0010\u001c\u001a\u00020\u0014*\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007ø\u0001\u0000¢\u0006\u0002\b\u001d\u001at\u0010\u001c\u001a\u00020\u0014*\u00020\u00142\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007ø\u0001\u0000¢\u0006\u0002\b\u001e\u001a\u009e\u0001\u0010\u001f\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010 \u001a\u00020!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000ø\u0001\u0000¢\u0006\u0002\b)\u001a\f\u0010*\u001a\u00020\u000e*\u00020+H\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,"}, d2 = {"CombinedClickableNode", "Landroidx/compose/foundation/CombinedClickableNode;", "onClick", "Lkotlin/Function0;", "", "onLongClickLabel", "", "onLongClick", "onDoubleClick", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "", "onClickLabel", "role", "Landroidx/compose/ui/semantics/Role;", "CombinedClickableNode-nSzSaCc", "clickable", "Landroidx/compose/ui/Modifier;", "indication", "Landroidx/compose/foundation/Indication;", "clickable-O2vRcR0", "clickable-XHw0xAI", "clickableWithIndicationIfNeeded", "createClickable", "Lkotlin/Function2;", "combinedClickable", "combinedClickable-XVZzFYc", "combinedClickable-cJG_KMw", "genericClickableWithoutGesture", "indicationScope", "Lkotlinx/coroutines/CoroutineScope;", "currentKeyPressInteractions", "", "Landroidx/compose/ui/input/key/Key;", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "keyClickOffset", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/geometry/Offset;", "genericClickableWithoutGesture-Kqv-Bsg", "hasScrollableContainer", "Landroidx/compose/ui/node/TraversableNode;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ClickableKt {
    /* renamed from: CombinedClickableNode-nSzSaCc  reason: not valid java name */
    public static final androidx.compose.foundation.CombinedClickableNode m265CombinedClickableNodenSzSaCc(kotlin.jvm.functions.Function0<kotlin.Unit> r12, java.lang.String r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, androidx.compose.foundation.interaction.MutableInteractionSource r16, androidx.compose.foundation.IndicationNodeFactory r17, boolean r18, java.lang.String r19, androidx.compose.ui.semantics.Role r20) {
            androidx.compose.foundation.CombinedClickableNodeImpl r11 = new androidx.compose.foundation.CombinedClickableNodeImpl
            r10 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.CombinedClickableNode r11 = (androidx.compose.foundation.CombinedClickableNode) r11
            return r11
    }

    /* renamed from: clickable-O2vRcR0  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m266clickableO2vRcR0(androidx.compose.ui.Modifier r9, androidx.compose.foundation.interaction.MutableInteractionSource r10, androidx.compose.foundation.Indication r11, boolean r12, java.lang.String r13, androidx.compose.ui.semantics.Role r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15) {
            boolean r0 = r11 instanceof androidx.compose.foundation.IndicationNodeFactory
            if (r0 == 0) goto L16
            r3 = r11
            androidx.compose.foundation.IndicationNodeFactory r3 = (androidx.compose.foundation.IndicationNodeFactory) r3
            androidx.compose.foundation.ClickableElement r11 = new androidx.compose.foundation.ClickableElement
            r8 = 0
            r1 = r11
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
        L13:
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            goto L5e
        L16:
            if (r11 != 0) goto L26
            androidx.compose.foundation.ClickableElement r11 = new androidx.compose.foundation.ClickableElement
            r7 = 0
            r2 = 0
            r0 = r11
            r1 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L13
        L26:
            if (r10 == 0) goto L47
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = r10
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.IndicationKt.indication(r0, r1, r11)
            androidx.compose.foundation.ClickableElement r8 = new androidx.compose.foundation.ClickableElement
            r7 = 0
            r2 = 0
            r0 = r8
            r1 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r11 = r11.then(r8)
            goto L5e
        L47:
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
            androidx.compose.foundation.ClickableKt$clickable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 r6 = new androidx.compose.foundation.ClickableKt$clickable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1
            r0 = r6
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            r11 = 1
            r12 = 0
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.ComposedModifierKt.composed$default(r10, r12, r6, r11, r12)
        L5e:
            androidx.compose.ui.Modifier r9 = r9.then(r11)
            return r9
    }

    /* renamed from: clickable-O2vRcR0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m267clickableO2vRcR0$default(androidx.compose.ui.Modifier r7, androidx.compose.foundation.interaction.MutableInteractionSource r8, androidx.compose.foundation.Indication r9, boolean r10, java.lang.String r11, androidx.compose.ui.semantics.Role r12, kotlin.jvm.functions.Function0 r13, int r14, java.lang.Object r15) {
            r15 = r14 & 4
            if (r15 == 0) goto L5
            r10 = 1
        L5:
            r3 = r10
            r10 = r14 & 8
            r15 = 0
            if (r10 == 0) goto Ld
            r4 = r15
            goto Le
        Ld:
            r4 = r11
        Le:
            r10 = r14 & 16
            if (r10 == 0) goto L14
            r5 = r15
            goto L15
        L14:
            r5 = r12
        L15:
            r0 = r7
            r1 = r8
            r2 = r9
            r6 = r13
            androidx.compose.ui.Modifier r7 = m266clickableO2vRcR0(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    /* renamed from: clickable-XHw0xAI  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m268clickableXHw0xAI(androidx.compose.ui.Modifier r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.ClickableKt$clickable-XHw0xAI$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.ClickableKt$clickable-XHw0xAI$$inlined$debugInspectorInfo$1
            r0.<init>(r3, r4, r5, r6)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.foundation.ClickableKt$clickable$2 r1 = new androidx.compose.foundation.ClickableKt$clickable$2
            r1.<init>(r3, r4, r5, r6)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    /* renamed from: clickable-XHw0xAI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m269clickableXHw0xAI$default(androidx.compose.ui.Modifier r1, boolean r2, java.lang.String r3, androidx.compose.ui.semantics.Role r4, kotlin.jvm.functions.Function0 r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            if (r7 == 0) goto L5
            r2 = 1
        L5:
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r6 = r6 & 4
            if (r6 == 0) goto L10
            r4 = r0
        L10:
            androidx.compose.ui.Modifier r1 = m268clickableXHw0xAI(r1, r2, r3, r4, r5)
            return r1
    }

    public static final androidx.compose.ui.Modifier clickableWithIndicationIfNeeded(androidx.compose.ui.Modifier r3, androidx.compose.foundation.interaction.MutableInteractionSource r4, androidx.compose.foundation.Indication r5, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.interaction.MutableInteractionSource, ? super androidx.compose.foundation.IndicationNodeFactory, ? extends androidx.compose.ui.Modifier> r6) {
            boolean r0 = r5 instanceof androidx.compose.foundation.IndicationNodeFactory
            if (r0 == 0) goto Lb
            java.lang.Object r4 = r6.invoke(r4, r5)
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L3d
        Lb:
            r0 = 0
            if (r5 != 0) goto L15
            java.lang.Object r4 = r6.invoke(r4, r0)
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L3d
        L15:
            if (r4 == 0) goto L2d
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = r4
            androidx.compose.foundation.interaction.InteractionSource r2 = (androidx.compose.foundation.interaction.InteractionSource) r2
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.IndicationKt.indication(r1, r2, r5)
            java.lang.Object r4 = r6.invoke(r4, r0)
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            androidx.compose.ui.Modifier r4 = r5.then(r4)
            goto L3d
        L2d:
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            androidx.compose.foundation.ClickableKt$clickableWithIndicationIfNeeded$1 r1 = new androidx.compose.foundation.ClickableKt$clickableWithIndicationIfNeeded$1
            r1.<init>(r5, r6)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            r5 = 1
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.composed$default(r4, r0, r1, r5, r0)
        L3d:
            androidx.compose.ui.Modifier r3 = r3.then(r4)
            return r3
    }

    /* renamed from: combinedClickable-XVZzFYc  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m270combinedClickableXVZzFYc(androidx.compose.ui.Modifier r13, androidx.compose.foundation.interaction.MutableInteractionSource r14, androidx.compose.foundation.Indication r15, boolean r16, java.lang.String r17, androidx.compose.ui.semantics.Role r18, java.lang.String r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22) {
            r1 = r15
            boolean r0 = r1 instanceof androidx.compose.foundation.IndicationNodeFactory
            if (r0 == 0) goto L23
            r2 = r1
            androidx.compose.foundation.IndicationNodeFactory r2 = (androidx.compose.foundation.IndicationNodeFactory) r2
            androidx.compose.foundation.CombinedClickableElement r11 = new androidx.compose.foundation.CombinedClickableElement
            r10 = 0
            r0 = r11
            r1 = r14
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r22
            r7 = r19
            r8 = r20
            r9 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L1e:
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
        L20:
            r0 = r13
            goto L8b
        L23:
            if (r1 != 0) goto L3d
            androidx.compose.foundation.CombinedClickableElement r11 = new androidx.compose.foundation.CombinedClickableElement
            r10 = 0
            r2 = 0
            r0 = r11
            r1 = r14
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r22
            r7 = r19
            r8 = r20
            r9 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L1e
        L3d:
            if (r14 == 0) goto L68
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r2 = r14
            androidx.compose.foundation.interaction.InteractionSource r2 = (androidx.compose.foundation.interaction.InteractionSource) r2
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.IndicationKt.indication(r0, r2, r15)
            androidx.compose.foundation.CombinedClickableElement r12 = new androidx.compose.foundation.CombinedClickableElement
            r10 = 0
            r2 = 0
            r0 = r12
            r1 = r14
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r22
            r7 = r19
            r8 = r20
            r9 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            androidx.compose.ui.Modifier r11 = r11.then(r12)
            goto L20
        L68:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            r9 = r0
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$clickableWithIndicationIfNeeded$1 r10 = new androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$clickableWithIndicationIfNeeded$1
            r0 = r10
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r22
            r6 = r19
            r7 = r20
            r8 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function3 r10 = (kotlin.jvm.functions.Function3) r10
            r0 = 1
            r1 = 0
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.ComposedModifierKt.composed$default(r9, r1, r10, r0, r1)
            goto L20
        L8b:
            androidx.compose.ui.Modifier r0 = r13.then(r11)
            return r0
    }

    /* renamed from: combinedClickable-XVZzFYc$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m271combinedClickableXVZzFYc$default(androidx.compose.ui.Modifier r12, androidx.compose.foundation.interaction.MutableInteractionSource r13, androidx.compose.foundation.Indication r14, boolean r15, java.lang.String r16, androidx.compose.ui.semantics.Role r17, java.lang.String r18, kotlin.jvm.functions.Function0 r19, kotlin.jvm.functions.Function0 r20, kotlin.jvm.functions.Function0 r21, int r22, java.lang.Object r23) {
            r0 = r22
            r1 = r0 & 4
            if (r1 == 0) goto L9
            r1 = 1
            r5 = r1
            goto La
        L9:
            r5 = r15
        La:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L11
            r6 = r2
            goto L13
        L11:
            r6 = r16
        L13:
            r1 = r0 & 16
            if (r1 == 0) goto L19
            r7 = r2
            goto L1b
        L19:
            r7 = r17
        L1b:
            r1 = r0 & 32
            if (r1 == 0) goto L21
            r8 = r2
            goto L23
        L21:
            r8 = r18
        L23:
            r1 = r0 & 64
            if (r1 == 0) goto L29
            r9 = r2
            goto L2b
        L29:
            r9 = r19
        L2b:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L31
            r10 = r2
            goto L33
        L31:
            r10 = r20
        L33:
            r2 = r12
            r3 = r13
            r4 = r14
            r11 = r21
            androidx.compose.ui.Modifier r0 = m270combinedClickableXVZzFYc(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    /* renamed from: combinedClickable-cJG_KMw  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m272combinedClickablecJG_KMw(androidx.compose.ui.Modifier r10, boolean r11, java.lang.String r12, androidx.compose.ui.semantics.Role r13, java.lang.String r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L18
            androidx.compose.foundation.ClickableKt$combinedClickable-cJG_KMw$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.ClickableKt$combinedClickable-cJG_KMw$$inlined$debugInspectorInfo$1
            r1 = r0
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r17
            r6 = r16
            r7 = r15
            r8 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L1c
        L18:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L1c:
            androidx.compose.foundation.ClickableKt$combinedClickable$2 r9 = new androidx.compose.foundation.ClickableKt$combinedClickable$2
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            r1 = r10
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.composed(r10, r0, r9)
            return r0
    }

    /* renamed from: combinedClickable-cJG_KMw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m273combinedClickablecJG_KMw$default(androidx.compose.ui.Modifier r9, boolean r10, java.lang.String r11, androidx.compose.ui.semantics.Role r12, java.lang.String r13, kotlin.jvm.functions.Function0 r14, kotlin.jvm.functions.Function0 r15, kotlin.jvm.functions.Function0 r16, int r17, java.lang.Object r18) {
            r0 = r17 & 1
            if (r0 == 0) goto L7
            r0 = 1
            r2 = r0
            goto L8
        L7:
            r2 = r10
        L8:
            r0 = r17 & 2
            r1 = 0
            if (r0 == 0) goto Lf
            r3 = r1
            goto L10
        Lf:
            r3 = r11
        L10:
            r0 = r17 & 4
            if (r0 == 0) goto L16
            r4 = r1
            goto L17
        L16:
            r4 = r12
        L17:
            r0 = r17 & 8
            if (r0 == 0) goto L1d
            r5 = r1
            goto L1e
        L1d:
            r5 = r13
        L1e:
            r0 = r17 & 16
            if (r0 == 0) goto L24
            r6 = r1
            goto L25
        L24:
            r6 = r14
        L25:
            r0 = r17 & 32
            if (r0 == 0) goto L2b
            r7 = r1
            goto L2c
        L2b:
            r7 = r15
        L2c:
            r1 = r9
            r8 = r16
            androidx.compose.ui.Modifier r0 = m272combinedClickablecJG_KMw(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    /* renamed from: genericClickableWithoutGesture-Kqv-Bsg  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m274genericClickableWithoutGestureKqvBsg(androidx.compose.ui.Modifier r16, androidx.compose.foundation.interaction.MutableInteractionSource r17, androidx.compose.foundation.Indication r18, kotlinx.coroutines.CoroutineScope r19, java.util.Map<androidx.compose.ui.input.key.Key, androidx.compose.foundation.interaction.PressInteraction.Press> r20, androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> r21, boolean r22, java.lang.String r23, androidx.compose.ui.semantics.Role r24, java.lang.String r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27) {
            r7 = r17
            r6 = r22
            androidx.compose.foundation.ClickableSemanticsElement r0 = new androidx.compose.foundation.ClickableSemanticsElement
            r15 = 0
            r8 = r0
            r9 = r22
            r10 = r24
            r11 = r25
            r12 = r26
            r13 = r23
            r14 = r27
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = r22
            r2 = r20
            r3 = r21
            r4 = r19
            r5 = r27
            r8 = r6
            r6 = r17
            androidx.compose.ui.Modifier r0 = genericClickableWithoutGesture_Kqv_Bsg$detectPressAndClickFromKey(r0, r1, r2, r3, r4, r5, r6)
            r1 = r7
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
            r2 = r18
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.IndicationKt.indication(r0, r1, r2)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.HoverableKt.hoverable(r0, r7, r8)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.FocusableKt.focusableInNonTouchMode(r0, r8, r7)
            r1 = r16
            androidx.compose.ui.Modifier r0 = r1.then(r0)
            return r0
    }

    /* renamed from: genericClickableWithoutGesture-Kqv-Bsg$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m275genericClickableWithoutGestureKqvBsg$default(androidx.compose.ui.Modifier r14, androidx.compose.foundation.interaction.MutableInteractionSource r15, androidx.compose.foundation.Indication r16, kotlinx.coroutines.CoroutineScope r17, java.util.Map r18, androidx.compose.runtime.State r19, boolean r20, java.lang.String r21, androidx.compose.ui.semantics.Role r22, java.lang.String r23, kotlin.jvm.functions.Function0 r24, kotlin.jvm.functions.Function0 r25, int r26, java.lang.Object r27) {
            r0 = r26
            r1 = r0 & 32
            if (r1 == 0) goto L9
            r1 = 1
            r8 = r1
            goto Lb
        L9:
            r8 = r20
        Lb:
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L12
            r9 = r2
            goto L14
        L12:
            r9 = r21
        L14:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1a
            r10 = r2
            goto L1c
        L1a:
            r10 = r22
        L1c:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L22
            r11 = r2
            goto L24
        L22:
            r11 = r23
        L24:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L2a
            r12 = r2
            goto L2c
        L2a:
            r12 = r24
        L2c:
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r13 = r25
            androidx.compose.ui.Modifier r0 = m274genericClickableWithoutGestureKqvBsg(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    private static final androidx.compose.ui.Modifier genericClickableWithoutGesture_Kqv_Bsg$detectPressAndClickFromKey(androidx.compose.ui.Modifier r8, boolean r9, java.util.Map<androidx.compose.ui.input.key.Key, androidx.compose.foundation.interaction.PressInteraction.Press> r10, androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> r11, kotlinx.coroutines.CoroutineScope r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13, androidx.compose.foundation.interaction.MutableInteractionSource r14) {
            androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1 r7 = new androidx.compose.foundation.ClickableKt$genericClickableWithoutGesture$detectPressAndClickFromKey$1
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.input.key.KeyInputModifierKt.onKeyEvent(r8, r7)
            return r8
    }

    public static final boolean hasScrollableContainer(androidx.compose.ui.node.TraversableNode r3) {
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            androidx.compose.ui.node.DelegatableNode r3 = (androidx.compose.ui.node.DelegatableNode) r3
            androidx.compose.foundation.gestures.ScrollableContainerNode$TraverseKey r1 = androidx.compose.foundation.gestures.ScrollableContainerNode.TraverseKey
            androidx.compose.foundation.ClickableKt$hasScrollableContainer$1 r2 = new androidx.compose.foundation.ClickableKt$hasScrollableContainer$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.node.TraversableNodeKt.traverseAncestors(r3, r1, r2)
            boolean r3 = r0.element
            return r3
    }
}
