package androidx.compose.foundation.interaction;
/* compiled from: InteractionSource.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0005H\u0016R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/interaction/MutableInteractionSourceImpl;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "()V", "interactions", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Landroidx/compose/foundation/interaction/Interaction;", "getInteractions", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "emit", "", "interaction", "(Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryEmit", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MutableInteractionSourceImpl implements androidx.compose.foundation.interaction.MutableInteractionSource {
    private final kotlinx.coroutines.flow.MutableSharedFlow<androidx.compose.foundation.interaction.Interaction> interactions;

    public MutableInteractionSourceImpl() {
            r5 = this;
            r5.<init>()
            kotlinx.coroutines.channels.BufferOverflow r0 = kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 16
            kotlinx.coroutines.flow.MutableSharedFlow r0 = kotlinx.coroutines.flow.SharedFlowKt.MutableSharedFlow$default(r3, r4, r0, r1, r2)
            r5.interactions = r0
            return
    }

    @Override // androidx.compose.foundation.interaction.MutableInteractionSource
    public java.lang.Object emit(androidx.compose.foundation.interaction.Interaction r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            kotlinx.coroutines.flow.MutableSharedFlow r0 = r1.getInteractions()
            java.lang.Object r2 = r0.emit(r2, r3)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    public /* bridge */ /* synthetic */ kotlinx.coroutines.flow.Flow getInteractions() {
            r1 = this;
            kotlinx.coroutines.flow.MutableSharedFlow r0 = r1.getInteractions()
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            return r0
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    public kotlinx.coroutines.flow.MutableSharedFlow<androidx.compose.foundation.interaction.Interaction> getInteractions() {
            r1 = this;
            kotlinx.coroutines.flow.MutableSharedFlow<androidx.compose.foundation.interaction.Interaction> r0 = r1.interactions
            return r0
    }

    @Override // androidx.compose.foundation.interaction.MutableInteractionSource
    public boolean tryEmit(androidx.compose.foundation.interaction.Interaction r2) {
            r1 = this;
            kotlinx.coroutines.flow.MutableSharedFlow r0 = r1.getInteractions()
            boolean r2 = r0.tryEmit(r2)
            return r2
    }
}
