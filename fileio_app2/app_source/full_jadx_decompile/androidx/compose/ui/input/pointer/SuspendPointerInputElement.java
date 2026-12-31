package androidx.compose.ui.input.pointer;
/* compiled from: SuspendingPointerInputFilter.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\\\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0007\u0012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u0018\u001a\u00020\u0002H\u0016J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\f\u0010 \u001a\u00020\f*\u00020!H\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001f\u0010\u0006\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R4\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t¢\u0006\u0002\b\r¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;", "key1", "", "key2", "keys", "", "pointerInputHandler", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "getKey1", "()Ljava/lang/Object;", "getKey2", "getKeys", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "getPointerInputHandler", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "create", "equals", "", "other", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SuspendPointerInputElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl> {
    public static final int $stable = 0;
    private final java.lang.Object key1;
    private final java.lang.Object key2;
    private final java.lang.Object[] keys;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> pointerInputHandler;

    static {
            return
    }

    public SuspendPointerInputElement(java.lang.Object r1, java.lang.Object r2, java.lang.Object[] r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4) {
            r0 = this;
            r0.<init>()
            r0.key1 = r1
            r0.key2 = r2
            r0.keys = r3
            r0.pointerInputHandler = r4
            return
    }

    public /* synthetic */ SuspendPointerInputElement(java.lang.Object r2, java.lang.Object r3, java.lang.Object[] r4, kotlin.jvm.functions.Function2 r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r6 = r6 & 4
            if (r6 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl create() {
            r1 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl create2() {
            r5 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl
            java.lang.Object r1 = r5.key1
            java.lang.Object r2 = r5.key2
            java.lang.Object[] r3 = r5.keys
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r4 = r5.pointerInputHandler
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.input.pointer.SuspendPointerInputElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.Object r1 = r4.key1
            androidx.compose.ui.input.pointer.SuspendPointerInputElement r5 = (androidx.compose.ui.input.pointer.SuspendPointerInputElement) r5
            java.lang.Object r3 = r5.key1
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Object r1 = r4.key2
            java.lang.Object r3 = r5.key2
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Object[] r1 = r4.keys
            if (r1 == 0) goto L32
            java.lang.Object[] r3 = r5.keys
            if (r3 != 0) goto L2b
            return r2
        L2b:
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 != 0) goto L37
            return r2
        L32:
            java.lang.Object[] r1 = r5.keys
            if (r1 == 0) goto L37
            return r2
        L37:
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.pointerInputHandler
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r5.pointerInputHandler
            if (r1 != r5) goto L3e
            goto L3f
        L3e:
            r0 = r2
        L3f:
            return r0
    }

    public final java.lang.Object getKey1() {
            r1 = this;
            java.lang.Object r0 = r1.key1
            return r0
    }

    public final java.lang.Object getKey2() {
            r1 = this;
            java.lang.Object r0 = r1.key2
            return r0
    }

    public final java.lang.Object[] getKeys() {
            r1 = this;
            java.lang.Object[] r0 = r1.keys
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> getPointerInputHandler() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r1.pointerInputHandler
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            java.lang.Object r0 = r3.key1
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            int r0 = r0 * 31
            java.lang.Object r2 = r3.key2
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r1
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Object[] r2 = r3.keys
            if (r2 == 0) goto L22
            int r1 = java.util.Arrays.hashCode(r2)
        L22:
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r3.pointerInputHandler
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "pointerInput"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "key1"
            java.lang.Object r2 = r3.key1
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "key2"
            java.lang.Object r2 = r3.key2
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "keys"
            java.lang.Object[] r2 = r3.keys
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "pointerInputHandler"
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r3.pointerInputHandler
            r4.set(r0, r1)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r1) {
            r0 = this;
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r5) {
            r4 = this;
            java.lang.Object r0 = r4.key1
            java.lang.Object r1 = r4.key2
            java.lang.Object[] r2 = r4.keys
            kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r4.pointerInputHandler
            r5.update$ui_release(r0, r1, r2, r3)
            return
    }
}
