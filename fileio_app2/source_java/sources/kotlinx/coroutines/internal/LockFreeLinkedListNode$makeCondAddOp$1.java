package kotlinx.coroutines.internal;
/* compiled from: LockFreeLinkedList.kt */
@kotlin.Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class LockFreeLinkedListNode$makeCondAddOp$1 extends kotlinx.coroutines.internal.LockFreeLinkedListNode.CondAddOp {
    final /* synthetic */ kotlin.jvm.functions.Function0<java.lang.Boolean> $condition;

    public LockFreeLinkedListNode$makeCondAddOp$1(kotlinx.coroutines.internal.LockFreeLinkedListNode r1, kotlin.jvm.functions.Function0<java.lang.Boolean> r2) {
            r0 = this;
            r0.$condition = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlinx.coroutines.internal.AtomicOp
    public /* bridge */ /* synthetic */ java.lang.Object prepare(kotlinx.coroutines.internal.LockFreeLinkedListNode r1) {
            r0 = this;
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            java.lang.Object r1 = r0.prepare2(r1)
            return r1
    }

    /* renamed from: prepare  reason: avoid collision after fix types in other method */
    public java.lang.Object prepare2(kotlinx.coroutines.internal.LockFreeLinkedListNode r1) {
            r0 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r0.$condition
            java.lang.Object r1 = r1.invoke()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L10
            r1 = 0
            goto L14
        L10:
            java.lang.Object r1 = kotlinx.coroutines.internal.LockFreeLinkedListKt.getCONDITION_FALSE()
        L14:
            return r1
    }
}
