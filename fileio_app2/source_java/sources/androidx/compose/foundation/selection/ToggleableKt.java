package androidx.compose.foundation.selection;
/* compiled from: Toggleable.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0002\b\u000e\u001aD\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0002\b\u000f\u001aR\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014ø\u0001\u0000¢\u0006\u0002\b\u0015\u001a>\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014ø\u0001\u0000¢\u0006\u0002\b\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"toggleable", "Landroidx/compose/ui/Modifier;", "value", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indication", "Landroidx/compose/foundation/Indication;", "enabled", "role", "Landroidx/compose/ui/semantics/Role;", "onValueChange", "Lkotlin/Function1;", "", "toggleable-O2vRcR0", "toggleable-XHw0xAI", "triStateToggleable", "state", "Landroidx/compose/ui/state/ToggleableState;", "onClick", "Lkotlin/Function0;", "triStateToggleable-O2vRcR0", "triStateToggleable-XHw0xAI", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ToggleableKt {
    /* renamed from: toggleable-O2vRcR0  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m937toggleableO2vRcR0(androidx.compose.ui.Modifier r9, boolean r10, androidx.compose.foundation.interaction.MutableInteractionSource r11, androidx.compose.foundation.Indication r12, boolean r13, androidx.compose.ui.semantics.Role r14, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r15) {
            boolean r0 = r12 instanceof androidx.compose.foundation.IndicationNodeFactory
            if (r0 == 0) goto L16
            r4 = r12
            androidx.compose.foundation.IndicationNodeFactory r4 = (androidx.compose.foundation.IndicationNodeFactory) r4
            androidx.compose.foundation.selection.ToggleableElement r12 = new androidx.compose.foundation.selection.ToggleableElement
            r8 = 0
            r1 = r12
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
        L13:
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            goto L5e
        L16:
            if (r12 != 0) goto L26
            androidx.compose.foundation.selection.ToggleableElement r12 = new androidx.compose.foundation.selection.ToggleableElement
            r7 = 0
            r3 = 0
            r0 = r12
            r1 = r10
            r2 = r11
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L13
        L26:
            if (r11 == 0) goto L47
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = r11
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
            androidx.compose.ui.Modifier r12 = androidx.compose.foundation.IndicationKt.indication(r0, r1, r12)
            androidx.compose.foundation.selection.ToggleableElement r8 = new androidx.compose.foundation.selection.ToggleableElement
            r7 = 0
            r3 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r12 = r12.then(r8)
            goto L5e
        L47:
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            androidx.compose.foundation.selection.ToggleableKt$toggleable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 r6 = new androidx.compose.foundation.selection.ToggleableKt$toggleable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1
            r0 = r6
            r1 = r12
            r2 = r10
            r3 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            r10 = 1
            r12 = 0
            androidx.compose.ui.Modifier r12 = androidx.compose.ui.ComposedModifierKt.composed$default(r11, r12, r6, r10, r12)
        L5e:
            androidx.compose.ui.Modifier r9 = r9.then(r12)
            return r9
    }

    /* renamed from: toggleable-O2vRcR0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m938toggleableO2vRcR0$default(androidx.compose.ui.Modifier r7, boolean r8, androidx.compose.foundation.interaction.MutableInteractionSource r9, androidx.compose.foundation.Indication r10, boolean r11, androidx.compose.ui.semantics.Role r12, kotlin.jvm.functions.Function1 r13, int r14, java.lang.Object r15) {
            r15 = r14 & 8
            if (r15 == 0) goto L5
            r11 = 1
        L5:
            r4 = r11
            r11 = r14 & 16
            if (r11 == 0) goto Lb
            r12 = 0
        Lb:
            r5 = r12
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r13
            androidx.compose.ui.Modifier r7 = m937toggleableO2vRcR0(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    /* renamed from: toggleable-XHw0xAI  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m939toggleableXHw0xAI(androidx.compose.ui.Modifier r2, boolean r3, boolean r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r6) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.selection.ToggleableKt$toggleable-XHw0xAI$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.selection.ToggleableKt$toggleable-XHw0xAI$$inlined$debugInspectorInfo$1
            r0.<init>(r3, r4, r5, r6)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.foundation.selection.ToggleableKt$toggleable$2 r1 = new androidx.compose.foundation.selection.ToggleableKt$toggleable$2
            r1.<init>(r3, r4, r5, r6)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    /* renamed from: toggleable-XHw0xAI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m940toggleableXHw0xAI$default(androidx.compose.ui.Modifier r0, boolean r1, boolean r2, androidx.compose.ui.semantics.Role r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r2 = 1
        L5:
            r5 = r5 & 4
            if (r5 == 0) goto La
            r3 = 0
        La:
            androidx.compose.ui.Modifier r0 = m939toggleableXHw0xAI(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: triStateToggleable-O2vRcR0  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m941triStateToggleableO2vRcR0(androidx.compose.ui.Modifier r9, androidx.compose.ui.state.ToggleableState r10, androidx.compose.foundation.interaction.MutableInteractionSource r11, androidx.compose.foundation.Indication r12, boolean r13, androidx.compose.ui.semantics.Role r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15) {
            boolean r0 = r12 instanceof androidx.compose.foundation.IndicationNodeFactory
            if (r0 == 0) goto L16
            r4 = r12
            androidx.compose.foundation.IndicationNodeFactory r4 = (androidx.compose.foundation.IndicationNodeFactory) r4
            androidx.compose.foundation.selection.TriStateToggleableElement r12 = new androidx.compose.foundation.selection.TriStateToggleableElement
            r8 = 0
            r1 = r12
            r2 = r10
            r3 = r11
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
        L13:
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            goto L5e
        L16:
            if (r12 != 0) goto L26
            androidx.compose.foundation.selection.TriStateToggleableElement r12 = new androidx.compose.foundation.selection.TriStateToggleableElement
            r7 = 0
            r3 = 0
            r0 = r12
            r1 = r10
            r2 = r11
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            goto L13
        L26:
            if (r11 == 0) goto L47
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = r11
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
            androidx.compose.ui.Modifier r12 = androidx.compose.foundation.IndicationKt.indication(r0, r1, r12)
            androidx.compose.foundation.selection.TriStateToggleableElement r8 = new androidx.compose.foundation.selection.TriStateToggleableElement
            r7 = 0
            r3 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r4 = r13
            r5 = r14
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r12 = r12.then(r8)
            goto L5e
        L47:
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            androidx.compose.foundation.selection.ToggleableKt$triStateToggleable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1 r6 = new androidx.compose.foundation.selection.ToggleableKt$triStateToggleable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$1
            r0 = r6
            r1 = r12
            r2 = r10
            r3 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            r10 = 1
            r12 = 0
            androidx.compose.ui.Modifier r12 = androidx.compose.ui.ComposedModifierKt.composed$default(r11, r12, r6, r10, r12)
        L5e:
            androidx.compose.ui.Modifier r9 = r9.then(r12)
            return r9
    }

    /* renamed from: triStateToggleable-O2vRcR0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m942triStateToggleableO2vRcR0$default(androidx.compose.ui.Modifier r7, androidx.compose.ui.state.ToggleableState r8, androidx.compose.foundation.interaction.MutableInteractionSource r9, androidx.compose.foundation.Indication r10, boolean r11, androidx.compose.ui.semantics.Role r12, kotlin.jvm.functions.Function0 r13, int r14, java.lang.Object r15) {
            r15 = r14 & 8
            if (r15 == 0) goto L5
            r11 = 1
        L5:
            r4 = r11
            r11 = r14 & 16
            if (r11 == 0) goto Lb
            r12 = 0
        Lb:
            r5 = r12
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r13
            androidx.compose.ui.Modifier r7 = m941triStateToggleableO2vRcR0(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    /* renamed from: triStateToggleable-XHw0xAI  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m943triStateToggleableXHw0xAI(androidx.compose.ui.Modifier r2, androidx.compose.ui.state.ToggleableState r3, boolean r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.selection.ToggleableKt$triStateToggleable-XHw0xAI$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.selection.ToggleableKt$triStateToggleable-XHw0xAI$$inlined$debugInspectorInfo$1
            r0.<init>(r3, r4, r5, r6)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.foundation.selection.ToggleableKt$triStateToggleable$2 r1 = new androidx.compose.foundation.selection.ToggleableKt$triStateToggleable$2
            r1.<init>(r3, r4, r5, r6)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    /* renamed from: triStateToggleable-XHw0xAI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m944triStateToggleableXHw0xAI$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.state.ToggleableState r1, boolean r2, androidx.compose.ui.semantics.Role r3, kotlin.jvm.functions.Function0 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r2 = 1
        L5:
            r5 = r5 & 4
            if (r5 == 0) goto La
            r3 = 0
        La:
            androidx.compose.ui.Modifier r0 = m943triStateToggleableXHw0xAI(r0, r1, r2, r3, r4)
            return r0
    }
}
