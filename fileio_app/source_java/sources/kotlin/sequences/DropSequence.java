package kotlin.sequences;
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lkotlin/sequences/DropSequence;", "T", "Lkotlin/sequences/Sequence;", "Lkotlin/sequences/DropTakeSequence;", "sequence", "count", "", "(Lkotlin/sequences/Sequence;I)V", "drop", "n", "iterator", "", "take", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class DropSequence<T> implements kotlin.sequences.Sequence<T>, kotlin.sequences.DropTakeSequence<T> {
    private final int count;
    private final kotlin.sequences.Sequence<T> sequence;

    public DropSequence(kotlin.sequences.Sequence<? extends T> r4, int r5) {
            r3 = this;
            java.lang.String r0 = "sequence"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.<init>()
            r3.sequence = r4
            r3.count = r5
            int r0 = r3.count
            if (r0 < 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 == 0) goto L18
        L17:
            return
        L18:
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "count must be non-negative, but was "
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r3.count
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 46
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r0 = r1.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public static final /* synthetic */ int access$getCount$p(kotlin.sequences.DropSequence r1) {
            int r0 = r1.count
            return r0
    }

    public static final /* synthetic */ kotlin.sequences.Sequence access$getSequence$p(kotlin.sequences.DropSequence r1) {
            kotlin.sequences.Sequence<T> r0 = r1.sequence
            return r0
    }

    @Override // kotlin.sequences.DropTakeSequence
    public kotlin.sequences.Sequence<T> drop(int r5) {
            r4 = this;
            int r0 = r4.count
            int r0 = r0 + r5
            r1 = 0
            kotlin.sequences.DropSequence r2 = new kotlin.sequences.DropSequence
            if (r0 >= 0) goto Lf
            r3 = r4
            kotlin.sequences.Sequence r3 = (kotlin.sequences.Sequence) r3
            r2.<init>(r3, r5)
            goto L14
        Lf:
            kotlin.sequences.Sequence<T> r3 = r4.sequence
            r2.<init>(r3, r0)
        L14:
            kotlin.sequences.Sequence r2 = (kotlin.sequences.Sequence) r2
            return r2
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator<T> iterator() {
            r1 = this;
            kotlin.sequences.DropSequence$iterator$1 r0 = new kotlin.sequences.DropSequence$iterator$1
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // kotlin.sequences.DropTakeSequence
    public kotlin.sequences.Sequence<T> take(int r6) {
            r5 = this;
            int r0 = r5.count
            int r0 = r0 + r6
            r1 = 0
            if (r0 >= 0) goto Lf
            kotlin.sequences.TakeSequence r2 = new kotlin.sequences.TakeSequence
            r3 = r5
            kotlin.sequences.Sequence r3 = (kotlin.sequences.Sequence) r3
            r2.<init>(r3, r6)
            goto L18
        Lf:
            kotlin.sequences.SubSequence r2 = new kotlin.sequences.SubSequence
            kotlin.sequences.Sequence<T> r3 = r5.sequence
            int r4 = r5.count
            r2.<init>(r3, r4, r0)
        L18:
            kotlin.sequences.DropTakeSequence r2 = (kotlin.sequences.DropTakeSequence) r2
            kotlin.sequences.Sequence r2 = (kotlin.sequences.Sequence) r2
            return r2
    }
}
