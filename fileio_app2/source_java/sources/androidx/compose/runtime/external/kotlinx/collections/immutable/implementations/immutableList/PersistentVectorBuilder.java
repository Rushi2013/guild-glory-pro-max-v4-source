package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;
/* compiled from: PersistentVectorBuilder.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010)\n\u0000\n\u0002\u0010*\n\u0000\n\u0002\u0010+\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0018\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0015\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001fJ\u001d\u0010\u001c\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\u0016\u0010#\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\u001d\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016J=\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010+\u001a\u00020\u000b2\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0-H\u0002¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0002\u00100J\r\u00101\u001a\u00020\u000bH\u0000¢\u0006\u0002\b2JG\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u00104\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u00105\u001a\u000206H\u0002¢\u0006\u0002\u00107J[\u00103\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010!\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0016\u00109\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00070\u00072\u0006\u0010:\u001a\u00020\u000b2\u000e\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0002\u0010<J/\u0010=\u001a\u00020 2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010>J\u001d\u0010?\u001a\u00020\u001d2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0002\u0010@J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000BH\u0096\u0002J\u001e\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070D2\u0006\u0010!\u001a\u00020\u000bH\u0002J\u000e\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000FH\u0016J\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000F2\u0006\u0010!\u001a\u00020\u000bH\u0016J'\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010HJ-\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010J\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010KJ\u0015\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0002\u0010\u0012J\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010NJ5\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010PJ?\u0010Q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u00104\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u000b2\u0006\u0010S\u001a\u000206H\u0002¢\u0006\u0002\u0010TJ/\u0010U\u001a\u00020 2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010R\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010VJM\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010R\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000b2\u0014\u0010X\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070-H\u0002¢\u0006\u0002\u0010YJE\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010R\u001a\u00020\u000b2\u0014\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0007H\u0002¢\u0006\u0002\u0010[J?\u0010\\\u001a\u00020 2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u000e\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0002\u0010_J?\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010aJu\u0010b\u001a\u00020\u000b2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0d2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010e\u001a\u00020\u000b2\u0006\u0010f\u001a\u00020\u000b2\u0006\u0010g\u001a\u0002062\u0014\u0010h\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070i2\u0014\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070iH\u0002¢\u0006\u0002\u0010jJ\u001c\u0010k\u001a\u00020\u001d2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0dH\u0002JA\u0010k\u001a\u00020\u000b2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0d2\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010e\u001a\u00020\u000b2\u0006\u0010g\u001a\u000206H\u0002¢\u0006\u0002\u0010lJ\u0016\u0010k\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016J,\u0010m\u001a\u00020\u000b2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0d2\u0006\u0010n\u001a\u00020\u000b2\u0006\u0010g\u001a\u000206H\u0002J\u001a\u0010o\u001a\u00020\u001d2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001d0dJ\u0015\u0010p\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0002\u00100J=\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u00104\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010S\u001a\u000206H\u0002¢\u0006\u0002\u0010TJ9\u0010r\u001a\u0004\u0018\u00010\b2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0006\u0010R\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010sJ/\u0010t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010KJ\b\u0010R\u001a\u00020\u000bH\u0002J\u001e\u0010u\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010vJE\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u00104\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010x\u001a\u00028\u00002\u0006\u0010y\u001a\u000206H\u0002¢\u0006\u0002\u00107JU\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010{\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0016\u00109\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00070\u00072\u0006\u0010:\u001a\u00020\u000b2\u000e\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0002\u0010|Jl\u0010}\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010!\u001a\u00020\u000b2\u000e\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u007f\u001a\u00020\u000b2\u0016\u00109\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00070\u00072\u0006\u0010:\u001a\u00020\u000b2\u000e\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0003\u0010\u0080\u0001J\b\u0010n\u001a\u00020\u000bH\u0002J\u0010\u0010n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R4\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\u0010\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007@BX\u0080\u000e¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R0\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007@BX\u0080\u000e¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001b\u0010\u0012R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006\u0081\u0001"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "E", "Lkotlin/collections/AbstractMutableList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList$Builder;", "vector", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "vectorRoot", "", "", "vectorTail", "rootShift", "", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;[Ljava/lang/Object;[Ljava/lang/Object;I)V", "ownership", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "<set-?>", "root", "getRoot$runtime_release", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "getRootShift$runtime_release", "()I", "setRootShift$runtime_release", "(I)V", "size", "getSize", "tail", "getTail$runtime_release", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "bufferFor", "(I)[Ljava/lang/Object;", "build", "copyToBuffer", "buffer", "bufferIndex", "sourceIterator", "", "([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;", "get", "(I)Ljava/lang/Object;", "getModCount", "getModCount$runtime_release", "insertIntoRoot", "shift", "elementCarry", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;", "([Ljava/lang/Object;IILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "rightShift", "buffers", "nullBuffers", "nextBuffer", "(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "insertIntoTail", "([Ljava/lang/Object;ILjava/lang/Object;)V", "isMutable", "([Ljava/lang/Object;)Z", "iterator", "", "leafBufferIterator", "", "listIterator", "", "makeMutable", "([Ljava/lang/Object;)[Ljava/lang/Object;", "makeMutableShiftingRight", "distance", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "mutableBuffer", "mutableBufferWith", "(Ljava/lang/Object;)[Ljava/lang/Object;", "nullifyAfter", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "pullLastBuffer", "rootSize", "tailCarry", "([Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "pullLastBufferFromRoot", "([Ljava/lang/Object;II)V", "pushBuffers", "buffersIterator", "([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;", "pushBuffersIncreasingHeightIfNeeded", "([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;", "pushFilledTail", "filledTail", "newTail", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V", "pushTail", "([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;", "recyclableRemoveAll", "predicate", "Lkotlin/Function1;", "bufferSize", "toBufferSize", "bufferRef", "recyclableBuffers", "", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;Ljava/util/List;Ljava/util/List;)I", "removeAll", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)I", "removeAllFromTail", "tailSize", "removeAllWithPredicate", "removeAt", "removeFromRootAt", "removeFromTailAt", "([Ljava/lang/Object;III)Ljava/lang/Object;", "retainFirst", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "setInRoot", "e", "oldElementCarry", "shiftLeafBuffers", "startLeafIndex", "(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "splitToBuffers", "startBuffer", "startBufferSize", "(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentVectorBuilder<E> extends kotlin.collections.AbstractMutableList<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder<E> {
    public static final int $stable = 8;
    private androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership ownership;
    private java.lang.Object[] root;
    private int rootShift;
    private int size;
    private java.lang.Object[] tail;
    private androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> vector;
    private java.lang.Object[] vectorRoot;
    private java.lang.Object[] vectorTail;

    static {
            return
    }

    public PersistentVectorBuilder(androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r1, java.lang.Object[] r2, java.lang.Object[] r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.vector = r1
            r0.vectorRoot = r2
            r0.vectorTail = r3
            r0.rootShift = r4
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership
            r1.<init>()
            r0.ownership = r1
            java.lang.Object[] r1 = r0.vectorRoot
            r0.root = r1
            java.lang.Object[] r1 = r0.vectorTail
            r0.tail = r1
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r1 = r0.vector
            int r1 = r1.size()
            r0.size = r1
            return
    }

    private final java.lang.Object[] bufferFor(int r4) {
            r3 = this;
            int r0 = r3.rootSize()
            if (r0 > r4) goto L9
            java.lang.Object[] r4 = r3.tail
            return r4
        L9:
            java.lang.Object[] r0 = r3.root
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r3.rootShift
        L10:
            if (r1 <= 0) goto L22
            int r2 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r4, r1)
            r0 = r0[r2]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r1 = r1 + (-5)
            goto L10
        L22:
            return r0
    }

    private final java.lang.Object[] copyToBuffer(java.lang.Object[] r3, int r4, java.util.Iterator<? extends java.lang.Object> r5) {
            r2 = this;
        L0:
            r0 = 32
            if (r4 >= r0) goto L14
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L14
            int r0 = r4 + 1
            java.lang.Object r1 = r5.next()
            r3[r4] = r1
            r4 = r0
            goto L0
        L14:
            return r3
    }

    private final void insertIntoRoot(java.util.Collection<? extends E> r10, int r11, int r12, java.lang.Object[][] r13, int r14, java.lang.Object[] r15) {
            r9 = this;
            java.lang.Object[] r0 = r9.root
            if (r0 == 0) goto L2d
            int r0 = r11 >> 5
            r1 = r9
            r2 = r0
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            java.lang.Object[] r4 = r1.shiftLeafBuffers(r2, r3, r4, r5, r6)
            int r12 = r9.rootSize()
            int r12 = r12 >> 5
            int r12 = r12 + (-1)
            int r12 = r12 - r0
            int r7 = r14 - r12
            if (r7 >= r14) goto L22
            r15 = r13[r7]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r15)
        L22:
            r8 = r15
            r5 = 32
            r1 = r9
            r2 = r10
            r3 = r11
            r6 = r13
            r1.splitToBuffers(r2, r3, r4, r5, r6, r7, r8)
            return
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "root is null"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
    }

    private final java.lang.Object[] insertIntoRoot(java.lang.Object[] r9, int r10, int r11, java.lang.Object r12, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r13) {
            r8 = this;
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r11, r10)
            if (r10 != 0) goto L1a
            r10 = 31
            r11 = r9[r10]
            r13.setValue(r11)
            java.lang.Object[] r11 = r8.makeMutable(r9)
            int r13 = r0 + 1
            java.lang.Object[] r9 = kotlin.collections.ArraysKt.copyInto(r9, r11, r13, r0, r10)
            r9[r0] = r12
            return r9
        L1a:
            java.lang.Object[] r9 = r8.makeMutable(r9)
            int r10 = r10 + (-5)
            r1 = r9[r0]
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r7)
            r2 = r1
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r1 = r8
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.lang.Object[] r11 = r1.insertIntoRoot(r2, r3, r4, r5, r6)
            r9[r0] = r11
        L35:
            int r0 = r0 + 1
            r11 = 32
            if (r0 >= r11) goto L54
            r11 = r9[r0]
            if (r11 == 0) goto L54
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r7)
            r2 = r11
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r4 = 0
            java.lang.Object r5 = r13.getValue()
            r1 = r8
            r3 = r10
            r6 = r13
            java.lang.Object[] r11 = r1.insertIntoRoot(r2, r3, r4, r5, r6)
            r9[r0] = r11
            goto L35
        L54:
            return r9
    }

    private final void insertIntoTail(java.lang.Object[] r6, int r7, E r8) {
            r5 = this;
            int r0 = r5.tailSize()
            java.lang.Object[] r1 = r5.tail
            java.lang.Object[] r1 = r5.makeMutable(r1)
            r2 = 32
            if (r0 >= r2) goto L24
            java.lang.Object[] r2 = r5.tail
            int r3 = r7 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r1, r3, r7, r0)
            r1[r7] = r8
            r5.root = r6
            r5.tail = r1
            int r6 = r5.size()
            int r6 = r6 + 1
            r5.size = r6
            goto L38
        L24:
            java.lang.Object[] r0 = r5.tail
            r2 = 31
            r3 = r0[r2]
            int r4 = r7 + 1
            kotlin.collections.ArraysKt.copyInto(r0, r1, r4, r7, r2)
            r1[r7] = r8
            java.lang.Object[] r7 = r5.mutableBufferWith(r3)
            r5.pushFilledTail(r6, r1, r7)
        L38:
            return
    }

    private final boolean isMutable(java.lang.Object[] r3) {
            r2 = this;
            int r0 = r3.length
            r1 = 33
            if (r0 != r1) goto Lf
            r0 = 32
            r3 = r3[r0]
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = r2.ownership
            if (r3 != r0) goto Lf
            r3 = 1
            goto L10
        Lf:
            r3 = 0
        L10:
            return r3
    }

    private final java.util.ListIterator<java.lang.Object[]> leafBufferIterator(int r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.root
            if (r0 == 0) goto L23
            int r1 = r4.rootSize()
            int r1 = r1 >> 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r5, r1)
            int r2 = r4.rootShift
            if (r2 != 0) goto L19
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SingleElementListIterator r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SingleElementListIterator
            r1.<init>(r0, r5)
            java.util.ListIterator r1 = (java.util.ListIterator) r1
            return r1
        L19:
            int r2 = r2 / 5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator r3 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator
            r3.<init>(r0, r5, r1, r2)
            java.util.ListIterator r3 = (java.util.ListIterator) r3
            return r3
        L23:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid root"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
    }

    private final java.lang.Object[] makeMutable(java.lang.Object[] r9) {
            r8 = this;
            if (r9 != 0) goto L7
            java.lang.Object[] r9 = r8.mutableBuffer()
            return r9
        L7:
            boolean r0 = r8.isMutable(r9)
            if (r0 == 0) goto Le
            return r9
        Le:
            java.lang.Object[] r2 = r8.mutableBuffer()
            int r0 = r9.length
            r1 = 32
            int r5 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r9
            java.lang.Object[] r9 = kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            return r9
    }

    private final java.lang.Object[] makeMutableShiftingRight(java.lang.Object[] r4, int r5) {
            r3 = this;
            boolean r0 = r3.isMutable(r4)
            r1 = 0
            if (r0 == 0) goto Le
            int r0 = 32 - r5
            java.lang.Object[] r4 = kotlin.collections.ArraysKt.copyInto(r4, r4, r5, r1, r0)
            return r4
        Le:
            java.lang.Object[] r0 = r3.mutableBuffer()
            int r2 = 32 - r5
            java.lang.Object[] r4 = kotlin.collections.ArraysKt.copyInto(r4, r0, r5, r1, r2)
            return r4
    }

    private final java.lang.Object[] mutableBuffer() {
            r3 = this;
            r0 = 33
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 32
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r2 = r3.ownership
            r0[r1] = r2
            return r0
    }

    private final java.lang.Object[] mutableBufferWith(java.lang.Object r3) {
            r2 = this;
            r0 = 33
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 32
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r1 = r2.ownership
            r0[r3] = r1
            return r0
    }

    private final java.lang.Object[] nullifyAfter(java.lang.Object[] r5, int r6, int r7) {
            r4 = this;
            r0 = 0
            if (r7 < 0) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            if (r1 != 0) goto Le
            java.lang.String r1 = "shift should be positive"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r1)
        Le:
            if (r7 != 0) goto L11
            return r5
        L11:
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r6, r7)
            r2 = r5[r1]
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r7 = r7 + (-5)
            java.lang.Object[] r6 = r4.nullifyAfter(r2, r6, r7)
            r7 = 31
            if (r1 >= r7) goto L42
            int r7 = r1 + 1
            r2 = r5[r7]
            if (r2 == 0) goto L42
            boolean r2 = r4.isMutable(r5)
            if (r2 == 0) goto L3a
            r2 = 0
            r3 = 32
            kotlin.collections.ArraysKt.fill(r5, r2, r7, r3)
        L3a:
            java.lang.Object[] r2 = r4.mutableBuffer()
            java.lang.Object[] r5 = kotlin.collections.ArraysKt.copyInto(r5, r2, r0, r0, r7)
        L42:
            r7 = r5[r1]
            if (r6 == r7) goto L4c
            java.lang.Object[] r5 = r4.makeMutable(r5)
            r5[r1] = r6
        L4c:
            return r5
    }

    private final java.lang.Object[] pullLastBuffer(java.lang.Object[] r6, int r7, int r8, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r9) {
            r5 = this;
            int r0 = r8 + (-1)
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r0, r7)
            r1 = 0
            r2 = 5
            if (r7 != r2) goto L11
            r7 = r6[r0]
            r9.setValue(r7)
            r7 = r1
            goto L1f
        L11:
            r3 = r6[r0]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r7 = r7 - r2
            java.lang.Object[] r7 = r5.pullLastBuffer(r3, r7, r8, r9)
        L1f:
            if (r7 != 0) goto L24
            if (r0 != 0) goto L24
            return r1
        L24:
            java.lang.Object[] r6 = r5.makeMutable(r6)
            r6[r0] = r7
            return r6
    }

    private final void pullLastBufferFromRoot(java.lang.Object[] r4, int r5, int r6) {
            r3 = this;
            r0 = 0
            r1 = 0
            if (r6 != 0) goto L11
            r3.root = r1
            if (r4 != 0) goto La
            java.lang.Object[] r4 = new java.lang.Object[r0]
        La:
            r3.tail = r4
            r3.size = r5
            r3.rootShift = r6
            return
        L11:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r2 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef
            r2.<init>(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.Object[] r4 = r3.pullLastBuffer(r4, r6, r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.Object r1 = r2.getValue()
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r3.tail = r1
            r3.size = r5
            r5 = 1
            r5 = r4[r5]
            if (r5 != 0) goto L3f
            r4 = r4[r0]
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r3.root = r4
            int r6 = r6 + (-5)
            r3.rootShift = r6
            goto L43
        L3f:
            r3.root = r4
            r3.rootShift = r6
        L43:
            return
    }

    private final java.lang.Object[] pushBuffers(java.lang.Object[] r5, int r6, int r7, java.util.Iterator<java.lang.Object[]> r8) {
            r4 = this;
            boolean r0 = r8.hasNext()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "invalid buffersIterator"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        Lb:
            r0 = 1
            r1 = 0
            if (r7 < 0) goto L11
            r2 = r0
            goto L12
        L11:
            r2 = r1
        L12:
            if (r2 != 0) goto L19
            java.lang.String r2 = "negative shift"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r2)
        L19:
            if (r7 != 0) goto L22
            java.lang.Object r5 = r8.next()
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            return r5
        L22:
            java.lang.Object[] r5 = r4.makeMutable(r5)
            int r2 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r6, r7)
            r3 = r5[r2]
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r7 = r7 + (-5)
            java.lang.Object[] r6 = r4.pushBuffers(r3, r6, r7, r8)
            r5[r2] = r6
        L36:
            int r2 = r2 + r0
            r6 = 32
            if (r2 >= r6) goto L4c
            boolean r6 = r8.hasNext()
            if (r6 == 0) goto L4c
            r6 = r5[r2]
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            java.lang.Object[] r6 = r4.pushBuffers(r6, r1, r7, r8)
            r5[r2] = r6
            goto L36
        L4c:
            return r5
    }

    private final java.lang.Object[] pushBuffersIncreasingHeightIfNeeded(java.lang.Object[] r5, int r6, java.lang.Object[][] r7) {
            r4 = this;
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            java.util.Iterator r7 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r7)
            int r0 = r6 >> 5
            int r1 = r4.rootShift
            r2 = 1
            int r3 = r2 << r1
            if (r0 >= r3) goto L14
            java.lang.Object[] r5 = r4.pushBuffers(r5, r6, r1, r7)
            goto L18
        L14:
            java.lang.Object[] r5 = r4.makeMutable(r5)
        L18:
            boolean r6 = r7.hasNext()
            if (r6 == 0) goto L30
            int r6 = r4.rootShift
            int r6 = r6 + 5
            r4.rootShift = r6
            java.lang.Object[] r5 = r4.mutableBufferWith(r5)
            int r6 = r4.rootShift
            int r0 = r2 << r6
            r4.pushBuffers(r5, r0, r6, r7)
            goto L18
        L30:
            return r5
    }

    private final void pushFilledTail(java.lang.Object[] r5, java.lang.Object[] r6, java.lang.Object[] r7) {
            r4 = this;
            int r0 = r4.size()
            int r0 = r0 >> 5
            int r1 = r4.rootShift
            r2 = 1
            int r3 = r2 << r1
            if (r0 <= r3) goto L2b
            java.lang.Object[] r5 = r4.mutableBufferWith(r5)
            int r0 = r4.rootShift
            int r0 = r0 + 5
            java.lang.Object[] r5 = r4.pushTail(r5, r6, r0)
            r4.root = r5
            r4.tail = r7
            int r5 = r4.rootShift
            int r5 = r5 + 5
            r4.rootShift = r5
            int r5 = r4.size()
            int r5 = r5 + r2
            r4.size = r5
            goto L48
        L2b:
            if (r5 != 0) goto L39
            r4.root = r6
            r4.tail = r7
            int r5 = r4.size()
            int r5 = r5 + r2
            r4.size = r5
            goto L48
        L39:
            java.lang.Object[] r5 = r4.pushTail(r5, r6, r1)
            r4.root = r5
            r4.tail = r7
            int r5 = r4.size()
            int r5 = r5 + r2
            r4.size = r5
        L48:
            return
    }

    private final java.lang.Object[] pushTail(java.lang.Object[] r4, java.lang.Object[] r5, int r6) {
            r3 = this;
            int r0 = r3.size()
            int r0 = r0 + (-1)
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r0, r6)
            java.lang.Object[] r4 = r3.makeMutable(r4)
            r1 = 5
            if (r6 != r1) goto L14
            r4[r0] = r5
            goto L1f
        L14:
            r2 = r4[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r6 = r6 - r1
            java.lang.Object[] r5 = r3.pushTail(r2, r5, r6)
            r4[r0] = r5
        L1f:
            return r4
    }

    private final int recyclableRemoveAll(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r7, java.lang.Object[] r8, int r9, int r10, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r11, java.util.List<java.lang.Object[]> r12, java.util.List<java.lang.Object[]> r13) {
            r6 = this;
            boolean r0 = r6.isMutable(r8)
            if (r0 == 0) goto L9
            r12.add(r8)
        L9:
            java.lang.Object r0 = r11.getValue()
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 0
            r3 = r0
            r2 = r1
        L17:
            if (r2 >= r9) goto L4f
            r4 = r8[r2]
            java.lang.Object r5 = r7.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L4c
            r5 = 32
            if (r10 != r5) goto L47
            r10 = r12
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L41
            int r10 = r12.size()
            int r10 = r10 + (-1)
            java.lang.Object r10 = r12.remove(r10)
            java.lang.Object[] r10 = (java.lang.Object[]) r10
            goto L45
        L41:
            java.lang.Object[] r10 = r6.mutableBuffer()
        L45:
            r3 = r10
            r10 = r1
        L47:
            int r5 = r10 + 1
            r3[r10] = r4
            r10 = r5
        L4c:
            int r2 = r2 + 1
            goto L17
        L4f:
            r11.setValue(r3)
            java.lang.Object r7 = r11.getValue()
            if (r0 == r7) goto L5b
            r13.add(r0)
        L5b:
            return r10
    }

    private final int removeAll(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r7, java.lang.Object[] r8, int r9, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r10) {
            r6 = this;
            r0 = 0
            r2 = r8
            r3 = r9
            r1 = r0
        L4:
            if (r0 >= r9) goto L27
            r4 = r8[r0]
            java.lang.Object r5 = r7.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L1d
            if (r1 != 0) goto L24
            java.lang.Object[] r2 = r6.makeMutable(r8)
            r1 = 1
            r3 = r0
            goto L24
        L1d:
            if (r1 == 0) goto L24
            int r5 = r3 + 1
            r2[r3] = r4
            r3 = r5
        L24:
            int r0 = r0 + 1
            goto L4
        L27:
            r10.setValue(r2)
            return r3
    }

    private final boolean removeAll(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r19) {
            r18 = this;
            r8 = r18
            r9 = r19
            int r10 = r18.tailSize()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r11 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef
            r12 = 0
            r11.<init>(r12)
            java.lang.Object[] r0 = r8.root
            r1 = 0
            r13 = 1
            if (r0 != 0) goto L1c
            int r0 = r8.removeAllFromTail(r9, r10, r11)
            if (r0 == r10) goto L1b
            r1 = r13
        L1b:
            return r1
        L1c:
            java.util.ListIterator r14 = r8.leafBufferIterator(r1)
            r15 = 32
            r0 = r15
        L23:
            if (r0 != r15) goto L36
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto L36
            java.lang.Object r0 = r14.next()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r0 = r8.removeAll(r9, r0, r15, r11)
            goto L23
        L36:
            if (r0 != r15) goto L55
            boolean r0 = r14.hasNext()
            r0 = r0 ^ r13
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r0)
            int r0 = r8.removeAllFromTail(r9, r10, r11)
            if (r0 != 0) goto L51
            java.lang.Object[] r2 = r8.root
            int r3 = r18.size()
            int r4 = r8.rootShift
            r8.pullLastBufferFromRoot(r2, r3, r4)
        L51:
            if (r0 == r10) goto L54
            r1 = r13
        L54:
            return r1
        L55:
            int r1 = r14.previousIndex()
            int r7 = r1 << 5
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r16 = r1
            java.util.List r16 = (java.util.List) r16
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r17 = r1
            java.util.List r17 = (java.util.List) r17
            r4 = r0
        L6e:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r14.next()
            r2 = r0
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r3 = 32
            r0 = r18
            r1 = r19
            r5 = r11
            r6 = r17
            r13 = r7
            r7 = r16
            int r4 = r0.recyclableRemoveAll(r1, r2, r3, r4, r5, r6, r7)
            r7 = r13
            r13 = 1
            goto L6e
        L8e:
            r13 = r7
            java.lang.Object[] r2 = r8.tail
            r0 = r18
            r1 = r19
            r3 = r10
            r5 = r11
            r6 = r17
            r7 = r16
            int r0 = r0.recyclableRemoveAll(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r1 = r11.getValue()
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            kotlin.collections.ArraysKt.fill(r1, r12, r0, r15)
            boolean r2 = r16.isEmpty()
            if (r2 == 0) goto Lb9
            java.lang.Object[] r2 = r8.root
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            goto Lc5
        Lb9:
            java.lang.Object[] r2 = r8.root
            int r3 = r8.rootShift
            java.util.Iterator r4 = r16.iterator()
            java.lang.Object[] r2 = r8.pushBuffers(r2, r13, r3, r4)
        Lc5:
            int r3 = r16.size()
            int r3 = r3 << 5
            int r7 = r13 + r3
            java.lang.Object[] r2 = r8.retainFirst(r2, r7)
            r8.root = r2
            r8.tail = r1
            int r7 = r7 + r0
            r8.size = r7
            r0 = 1
            return r0
    }

    private final int removeAllFromTail(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r2, int r3, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r4) {
            r1 = this;
            java.lang.Object[] r0 = r1.tail
            int r2 = r1.removeAll(r2, r0, r3, r4)
            if (r2 != r3) goto L17
            java.lang.Object r2 = r4.getValue()
            java.lang.Object[] r4 = r1.tail
            if (r2 != r4) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r2)
            return r3
        L17:
            java.lang.Object r4 = r4.getValue()
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r0 = 0
            kotlin.collections.ArraysKt.fill(r4, r0, r2, r3)
            r1.tail = r4
            int r4 = r1.size()
            int r3 = r3 - r2
            int r4 = r4 - r3
            r1.size = r4
            return r2
    }

    private final java.lang.Object[] removeFromRootAt(java.lang.Object[] r7, int r8, int r9, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r10) {
            r6 = this;
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r9, r8)
            r1 = 31
            if (r8 != 0) goto L20
            r8 = r7[r0]
            java.lang.Object[] r9 = r6.makeMutable(r7)
            int r2 = r0 + 1
            r3 = 32
            java.lang.Object[] r7 = kotlin.collections.ArraysKt.copyInto(r7, r9, r0, r2, r3)
            java.lang.Object r9 = r10.getValue()
            r7[r1] = r9
            r10.setValue(r8)
            return r7
        L20:
            r2 = r7[r1]
            if (r2 != 0) goto L2e
            int r1 = r6.rootSize()
            int r1 = r1 + (-1)
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r1, r8)
        L2e:
            java.lang.Object[] r7 = r6.makeMutable(r7)
            int r8 = r8 + (-5)
            int r2 = r0 + 1
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            if (r2 > r1) goto L4d
        L3a:
            r4 = r7[r1]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r5 = 0
            java.lang.Object[] r4 = r6.removeFromRootAt(r4, r8, r5, r10)
            r7[r1] = r4
            if (r1 == r2) goto L4d
            int r1 = r1 + (-1)
            goto L3a
        L4d:
            r1 = r7[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r8 = r6.removeFromRootAt(r1, r8, r9, r10)
            r7[r0] = r8
            return r7
    }

    private final java.lang.Object removeFromTailAt(java.lang.Object[] r7, int r8, int r9, int r10) {
            r6 = this;
            int r0 = r6.size()
            int r0 = r0 - r8
            r1 = 0
            r2 = 1
            if (r10 >= r0) goto Lb
            r3 = r2
            goto Lc
        Lb:
            r3 = r1
        Lc:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r3)
            if (r0 != r2) goto L19
            java.lang.Object[] r10 = r6.tail
            r10 = r10[r1]
            r6.pullLastBufferFromRoot(r7, r8, r9)
            goto L37
        L19:
            java.lang.Object[] r1 = r6.tail
            r3 = r1[r10]
            java.lang.Object[] r4 = r6.makeMutable(r1)
            int r5 = r10 + 1
            java.lang.Object[] r10 = kotlin.collections.ArraysKt.copyInto(r1, r4, r10, r5, r0)
            int r1 = r0 + (-1)
            r4 = 0
            r10[r1] = r4
            r6.root = r7
            r6.tail = r10
            int r8 = r8 + r0
            int r8 = r8 - r2
            r6.size = r8
            r6.rootShift = r9
            r10 = r3
        L37:
            return r10
    }

    private final java.lang.Object[] retainFirst(java.lang.Object[] r4, int r5) {
            r3 = this;
            r0 = r5 & 31
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "invalid size"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L10:
            if (r5 != 0) goto L16
            r3.rootShift = r2
            r4 = 0
            return r4
        L16:
            int r5 = r5 - r1
        L17:
            int r0 = r3.rootShift
            int r1 = r5 >> r0
            if (r1 != 0) goto L2b
            int r0 = r0 + (-5)
            r3.rootShift = r0
            r4 = r4[r2]
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            goto L17
        L2b:
            java.lang.Object[] r4 = r3.nullifyAfter(r4, r5, r0)
            return r4
    }

    private final int rootSize() {
            r2 = this;
            int r0 = r2.size()
            r1 = 32
            if (r0 > r1) goto La
            r0 = 0
            return r0
        La:
            int r0 = r2.size()
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.rootSize(r0)
            return r0
    }

    private final java.lang.Object[] setInRoot(java.lang.Object[] r10, int r11, int r12, E r13, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r14) {
            r9 = this;
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r12, r11)
            java.lang.Object[] r1 = r9.makeMutable(r10)
            if (r11 != 0) goto L1a
            if (r1 == r10) goto L12
            int r10 = r9.modCount
            int r10 = r10 + 1
            r9.modCount = r10
        L12:
            r10 = r1[r0]
            r14.setValue(r10)
            r1[r0] = r13
            return r1
        L1a:
            r10 = r1[r0]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r2)
            r4 = r10
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r5 = r11 + (-5)
            r3 = r9
            r6 = r12
            r7 = r13
            r8 = r14
            java.lang.Object[] r10 = r3.setInRoot(r4, r5, r6, r7, r8)
            r1[r0] = r10
            return r1
    }

    private final java.lang.Object[] shiftLeafBuffers(int r6, int r7, java.lang.Object[][] r8, int r9, java.lang.Object[] r10) {
            r5 = this;
            java.lang.Object[] r0 = r5.root
            if (r0 == 0) goto L32
            int r0 = r5.rootSize()
            int r0 = r0 >> 5
            java.util.ListIterator r0 = r5.leafBufferIterator(r0)
        Le:
            int r1 = r0.previousIndex()
            if (r1 == r6) goto L2b
            java.lang.Object r1 = r0.previous()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r2 = 32 - r7
            r3 = 0
            r4 = 32
            kotlin.collections.ArraysKt.copyInto(r1, r10, r3, r2, r4)
            java.lang.Object[] r10 = r5.makeMutableShiftingRight(r1, r7)
            int r9 = r9 + (-1)
            r8[r9] = r10
            goto Le
        L2b:
            java.lang.Object r6 = r0.previous()
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            return r6
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "root is null"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    private final void splitToBuffers(java.util.Collection<? extends E> r6, int r7, java.lang.Object[] r8, int r9, java.lang.Object[][] r10, int r11, java.lang.Object[] r12) {
            r5 = this;
            r0 = 0
            r1 = 1
            if (r11 < r1) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            if (r2 != 0) goto Le
            java.lang.String r2 = "requires at least one nullBuffer"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r2)
        Le:
            java.lang.Object[] r8 = r5.makeMutable(r8)
            r10[r0] = r8
            r2 = r7 & 31
            int r3 = r6.size()
            int r7 = r7 + r3
            int r7 = r7 - r1
            r7 = r7 & 31
            int r3 = r9 - r2
            int r3 = r3 + r7
            r4 = 32
            if (r3 >= r4) goto L2a
            int r7 = r7 + r1
            kotlin.collections.ArraysKt.copyInto(r8, r12, r7, r2, r9)
            goto L42
        L2a:
            int r3 = r3 + (-31)
            if (r11 != r1) goto L30
            r4 = r8
            goto L38
        L30:
            java.lang.Object[] r4 = r5.mutableBuffer()
            int r11 = r11 + (-1)
            r10[r11] = r4
        L38:
            int r3 = r9 - r3
            kotlin.collections.ArraysKt.copyInto(r8, r12, r0, r3, r9)
            int r7 = r7 + r1
            kotlin.collections.ArraysKt.copyInto(r8, r4, r7, r2, r3)
            r12 = r4
        L42:
            java.util.Iterator r6 = r6.iterator()
            r5.copyToBuffer(r8, r2, r6)
        L49:
            if (r1 >= r11) goto L58
            java.lang.Object[] r7 = r5.mutableBuffer()
            java.lang.Object[] r7 = r5.copyToBuffer(r7, r0, r6)
            r10[r1] = r7
            int r1 = r1 + 1
            goto L49
        L58:
            r5.copyToBuffer(r12, r0, r6)
            return
    }

    private final int tailSize() {
            r1 = this;
            int r0 = r1.size()
            int r0 = r1.tailSize(r0)
            return r0
    }

    private final int tailSize(int r2) {
            r1 = this;
            r0 = 32
            if (r2 > r0) goto L5
            return r2
        L5:
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.rootSize(r2)
            int r2 = r2 - r0
            return r2
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public void add(int r9, E r10) {
            r8 = this;
            int r0 = r8.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r9, r0)
            int r0 = r8.size()
            if (r9 != r0) goto L11
            r8.add(r10)
            return
        L11:
            int r0 = r8.modCount
            int r0 = r0 + 1
            r8.modCount = r0
            int r0 = r8.rootSize()
            if (r9 < r0) goto L24
            java.lang.Object[] r1 = r8.root
            int r9 = r9 - r0
            r8.insertIntoTail(r1, r9, r10)
            return
        L24:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef
            r1 = 0
            r0.<init>(r1)
            java.lang.Object[] r3 = r8.root
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r4 = r8.rootShift
            r2 = r8
            r5 = r9
            r6 = r10
            r7 = r0
            java.lang.Object[] r9 = r2.insertIntoRoot(r3, r4, r5, r6, r7)
            r10 = 0
            java.lang.Object r0 = r0.getValue()
            r8.insertIntoTail(r9, r10, r0)
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E r4) {
            r3 = this;
            int r0 = r3.modCount
            r1 = 1
            int r0 = r0 + r1
            r3.modCount = r0
            int r0 = r3.tailSize()
            r2 = 32
            if (r0 >= r2) goto L20
            java.lang.Object[] r2 = r3.tail
            java.lang.Object[] r2 = r3.makeMutable(r2)
            r2[r0] = r4
            r3.tail = r2
            int r4 = r3.size()
            int r4 = r4 + r1
            r3.size = r4
            goto L2b
        L20:
            java.lang.Object[] r4 = r3.mutableBufferWith(r4)
            java.lang.Object[] r0 = r3.root
            java.lang.Object[] r2 = r3.tail
            r3.pushFilledTail(r0, r2, r4)
        L2b:
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int r14, java.util.Collection<? extends E> r15) {
            r13 = this;
            int r0 = r13.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r14, r0)
            int r0 = r13.size()
            if (r14 != r0) goto L12
            boolean r14 = r13.addAll(r15)
            return r14
        L12:
            boolean r0 = r15.isEmpty()
            r1 = 0
            if (r0 == 0) goto L1a
            return r1
        L1a:
            int r0 = r13.modCount
            r2 = 1
            int r0 = r0 + r2
            r13.modCount = r0
            int r0 = r14 >> 5
            int r0 = r0 << 5
            int r3 = r13.size()
            int r3 = r3 - r0
            int r4 = r15.size()
            int r3 = r3 + r4
            int r3 = r3 - r2
            int r3 = r3 / 32
            if (r3 != 0) goto L6b
            int r0 = r13.rootSize()
            if (r14 < r0) goto L3a
            r1 = r2
        L3a:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r1)
            r0 = r14 & 31
            int r1 = r15.size()
            int r14 = r14 + r1
            int r14 = r14 - r2
            r14 = r14 & 31
            java.lang.Object[] r1 = r13.tail
            java.lang.Object[] r3 = r13.makeMutable(r1)
            int r14 = r14 + r2
            int r4 = r13.tailSize()
            java.lang.Object[] r14 = kotlin.collections.ArraysKt.copyInto(r1, r3, r14, r0, r4)
            java.util.Iterator r1 = r15.iterator()
            r13.copyToBuffer(r14, r0, r1)
            r13.tail = r14
            int r14 = r13.size()
            int r15 = r15.size()
            int r14 = r14 + r15
            r13.size = r14
            return r2
        L6b:
            java.lang.Object[][] r12 = new java.lang.Object[r3]
            int r8 = r13.tailSize()
            int r4 = r13.size()
            int r5 = r15.size()
            int r4 = r4 + r5
            int r4 = r13.tailSize(r4)
            int r5 = r13.rootSize()
            if (r14 < r5) goto L94
            java.lang.Object[] r1 = r13.mutableBuffer()
            java.lang.Object[] r7 = r13.tail
            r4 = r13
            r5 = r15
            r6 = r14
            r9 = r12
            r10 = r3
            r11 = r1
            r4.splitToBuffers(r5, r6, r7, r8, r9, r10, r11)
            goto Lc7
        L94:
            if (r4 <= r8) goto La8
            int r7 = r4 - r8
            java.lang.Object[] r1 = r13.tail
            java.lang.Object[] r1 = r13.makeMutableShiftingRight(r1, r7)
            r4 = r13
            r5 = r15
            r6 = r14
            r8 = r12
            r9 = r3
            r10 = r1
            r4.insertIntoRoot(r5, r6, r7, r8, r9, r10)
            goto Lc7
        La8:
            java.lang.Object[] r5 = r13.tail
            java.lang.Object[] r6 = r13.mutableBuffer()
            int r4 = r8 - r4
            java.lang.Object[] r1 = kotlin.collections.ArraysKt.copyInto(r5, r6, r1, r4, r8)
            int r6 = 32 - r4
            java.lang.Object[] r4 = r13.tail
            java.lang.Object[] r9 = r13.makeMutableShiftingRight(r4, r6)
            int r8 = r3 + (-1)
            r12[r8] = r9
            r3 = r13
            r4 = r15
            r5 = r14
            r7 = r12
            r3.insertIntoRoot(r4, r5, r6, r7, r8, r9)
        Lc7:
            java.lang.Object[] r14 = r13.root
            java.lang.Object[] r14 = r13.pushBuffersIncreasingHeightIfNeeded(r14, r0, r12)
            r13.root = r14
            r13.tail = r1
            int r14 = r13.size()
            int r15 = r15.size()
            int r14 = r14 + r15
            r13.size = r14
            return r2
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection<? extends E> r8) {
            r7 = this;
            boolean r0 = r8.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r7.modCount
            r2 = 1
            int r0 = r0 + r2
            r7.modCount = r0
            int r0 = r7.tailSize()
            java.util.Iterator r3 = r8.iterator()
            int r4 = 32 - r0
            int r5 = r8.size()
            if (r4 < r5) goto L36
            java.lang.Object[] r1 = r7.tail
            java.lang.Object[] r1 = r7.makeMutable(r1)
            java.lang.Object[] r0 = r7.copyToBuffer(r1, r0, r3)
            r7.tail = r0
            int r0 = r7.size()
            int r8 = r8.size()
            int r0 = r0 + r8
            r7.size = r0
            goto L7d
        L36:
            int r4 = r8.size()
            int r4 = r4 + r0
            int r4 = r4 - r2
            int r4 = r4 / 32
            java.lang.Object[][] r5 = new java.lang.Object[r4]
            java.lang.Object[] r6 = r7.tail
            java.lang.Object[] r6 = r7.makeMutable(r6)
            java.lang.Object[] r0 = r7.copyToBuffer(r6, r0, r3)
            r5[r1] = r0
            r0 = r2
        L4d:
            if (r0 >= r4) goto L5c
            java.lang.Object[] r6 = r7.mutableBuffer()
            java.lang.Object[] r6 = r7.copyToBuffer(r6, r1, r3)
            r5[r0] = r6
            int r0 = r0 + 1
            goto L4d
        L5c:
            java.lang.Object[] r0 = r7.root
            int r4 = r7.rootSize()
            java.lang.Object[] r0 = r7.pushBuffersIncreasingHeightIfNeeded(r0, r4, r5)
            r7.root = r0
            java.lang.Object[] r0 = r7.mutableBuffer()
            java.lang.Object[] r0 = r7.copyToBuffer(r0, r1, r3)
            r7.tail = r0
            int r0 = r7.size()
            int r8 = r8.size()
            int r0 = r0 + r8
            r7.size = r0
        L7d:
            return r2
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection build() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = r1.build()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> build() {
            r5 = this;
            java.lang.Object[] r0 = r5.root
            java.lang.Object[] r1 = r5.vectorRoot
            if (r0 != r1) goto Lf
            java.lang.Object[] r0 = r5.tail
            java.lang.Object[] r1 = r5.vectorTail
            if (r0 != r1) goto Lf
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<? extends E> r0 = r5.vector
            goto L53
        Lf:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership
            r0.<init>()
            r5.ownership = r0
            java.lang.Object[] r0 = r5.root
            r5.vectorRoot = r0
            java.lang.Object[] r1 = r5.tail
            r5.vectorTail = r1
            if (r0 != 0) goto L3f
            int r0 = r1.length
            if (r0 != 0) goto L28
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.persistentVectorOf()
            goto L53
        L28:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            java.lang.Object[] r1 = r5.tail
            int r2 = r5.size()
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.<init>(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
            goto L53
        L3f:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            java.lang.Object[] r1 = r5.root
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Object[] r2 = r5.tail
            int r3 = r5.size()
            int r4 = r5.rootShift
            r0.<init>(r1, r2, r3, r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r0
        L53:
            r5.vector = r0
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int r2) {
            r1 = this;
            int r0 = r1.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r2, r0)
            java.lang.Object[] r0 = r1.bufferFor(r2)
            r2 = r2 & 31
            r2 = r0[r2]
            return r2
    }

    public final int getModCount$runtime_release() {
            r1 = this;
            int r0 = r1.modCount
            return r0
    }

    public final java.lang.Object[] getRoot$runtime_release() {
            r1 = this;
            java.lang.Object[] r0 = r1.root
            return r0
    }

    public final int getRootShift$runtime_release() {
            r1 = this;
            int r0 = r1.rootShift
            return r0
    }

    @Override // kotlin.collections.AbstractMutableList
    public int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final java.lang.Object[] getTail$runtime_release() {
            r1 = this;
            java.lang.Object[] r0 = r1.tail
            return r0
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public java.util.Iterator<E> iterator() {
            r1 = this;
            java.util.ListIterator r0 = r1.listIterator()
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public java.util.ListIterator<E> listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public java.util.ListIterator<E> listIterator(int r2) {
            r1 = this;
            int r0 = r1.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r2, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorMutableIterator r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorMutableIterator
            r0.<init>(r1, r2)
            java.util.ListIterator r0 = (java.util.ListIterator) r0
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder$removeAll$1 r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder$removeAll$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            boolean r2 = r1.removeAllWithPredicate(r0)
            return r2
    }

    public final boolean removeAllWithPredicate(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r2) {
            r1 = this;
            boolean r2 = r1.removeAll(r2)
            if (r2 == 0) goto Lc
            int r0 = r1.modCount
            int r0 = r0 + 1
            r1.modCount = r0
        Lc:
            return r2
    }

    @Override // kotlin.collections.AbstractMutableList
    public E removeAt(int r6) {
            r5 = this;
            int r0 = r5.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r6, r0)
            int r0 = r5.modCount
            int r0 = r0 + 1
            r5.modCount = r0
            int r0 = r5.rootSize()
            if (r6 < r0) goto L1d
            java.lang.Object[] r1 = r5.root
            int r2 = r5.rootShift
            int r6 = r6 - r0
            java.lang.Object r6 = r5.removeFromTailAt(r1, r0, r2, r6)
            return r6
        L1d:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef
            java.lang.Object[] r2 = r5.tail
            r3 = 0
            r2 = r2[r3]
            r1.<init>(r2)
            java.lang.Object[] r2 = r5.root
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r4 = r5.rootShift
            java.lang.Object[] r6 = r5.removeFromRootAt(r2, r4, r6, r1)
            int r2 = r5.rootShift
            r5.removeFromTailAt(r6, r0, r2, r3)
            java.lang.Object r6 = r1.getValue()
            return r6
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public E set(int r9, E r10) {
            r8 = this;
            int r0 = r8.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r9, r0)
            int r0 = r8.rootSize()
            if (r0 > r9) goto L26
            java.lang.Object[] r0 = r8.tail
            java.lang.Object[] r0 = r8.makeMutable(r0)
            java.lang.Object[] r1 = r8.tail
            if (r0 == r1) goto L1d
            int r1 = r8.modCount
            int r1 = r1 + 1
            r8.modCount = r1
        L1d:
            r9 = r9 & 31
            r1 = r0[r9]
            r0[r9] = r10
            r8.tail = r0
            return r1
        L26:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef
            r1 = 0
            r0.<init>(r1)
            java.lang.Object[] r3 = r8.root
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r4 = r8.rootShift
            r2 = r8
            r5 = r9
            r6 = r10
            r7 = r0
            java.lang.Object[] r9 = r2.setInRoot(r3, r4, r5, r6, r7)
            r8.root = r9
            java.lang.Object r9 = r0.getValue()
            return r9
    }

    public final void setRootShift$runtime_release(int r1) {
            r0 = this;
            r0.rootShift = r1
            return
    }
}
