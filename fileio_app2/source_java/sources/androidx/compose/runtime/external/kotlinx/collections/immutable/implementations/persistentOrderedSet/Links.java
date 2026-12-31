package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet;
/* compiled from: PersistentOrderedSet.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/Links;", "", "()V", "previous", "(Ljava/lang/Object;)V", "next", "(Ljava/lang/Object;Ljava/lang/Object;)V", "hasNext", "", "getHasNext", "()Z", "hasPrevious", "getHasPrevious", "getNext", "()Ljava/lang/Object;", "getPrevious", "withNext", "newNext", "withPrevious", "newPrevious", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Links {
    public static final int $stable = 8;
    private final java.lang.Object next;
    private final java.lang.Object previous;

    static {
            return
    }

    public Links() {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain.INSTANCE
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain.INSTANCE
            r2.<init>(r0, r1)
            return
    }

    public Links(java.lang.Object r2) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain.INSTANCE
            r1.<init>(r2, r0)
            return
    }

    public Links(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.previous = r1
            r0.next = r2
            return
    }

    public final boolean getHasNext() {
            r2 = this;
            java.lang.Object r0 = r2.next
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain.INSTANCE
            if (r0 == r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean getHasPrevious() {
            r2 = this;
            java.lang.Object r0 = r2.previous
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain.INSTANCE
            if (r0 == r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final java.lang.Object getNext() {
            r1 = this;
            java.lang.Object r0 = r1.next
            return r0
    }

    public final java.lang.Object getPrevious() {
            r1 = this;
            java.lang.Object r0 = r1.previous
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links withNext(java.lang.Object r3) {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links
            java.lang.Object r1 = r2.previous
            r0.<init>(r1, r3)
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links withPrevious(java.lang.Object r3) {
            r2 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.Links
            java.lang.Object r1 = r2.next
            r0.<init>(r3, r1)
            return r0
    }
}
