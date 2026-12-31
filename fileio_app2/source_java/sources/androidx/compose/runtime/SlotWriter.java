package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\bK\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 Ë\u00012\u00020\u0001:\u0002Ë\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\rJ\u0010\u0010F\u001a\u00020\u00072\b\b\u0002\u0010G\u001a\u00020\rJ\u000e\u0010H\u001a\u00020\r2\u0006\u0010F\u001a\u00020\u0007J\u0018\u0010I\u001a\u00020D2\u0006\u0010F\u001a\u00020\u00072\b\u0010J\u001a\u0004\u0018\u00010\u0001J\u0006\u0010K\u001a\u00020DJ\u0006\u0010L\u001a\u00020DJ\u0010\u0010M\u001a\u00020\u00112\u0006\u0010N\u001a\u00020\rH\u0002J\b\u0010O\u001a\u00020DH\u0002J\u000e\u0010P\u001a\u00020D2\u0006\u0010Q\u001a\u00020\u0011J\u0010\u0010R\u001a\u00020\u00112\u0006\u0010N\u001a\u00020\rH\u0002J\u0010\u0010S\u001a\u00020\u00112\u0006\u0010N\u001a\u00020\rH\u0002J \u0010T\u001a\u00020\r2\u0006\u0010F\u001a\u00020\r2\u0006\u0010U\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010V\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rH\u0002J\u0010\u0010W\u001a\u00020\r2\u0006\u0010V\u001a\u00020\rH\u0002J(\u0010X\u001a\u00020\r2\u0006\u0010G\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\r2\u0006\u0010U\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010Z\u001a\u00020\rJ\u0006\u0010[\u001a\u00020DJ\u000e\u0010\\\u001a\u00020D2\u0006\u0010F\u001a\u00020\u0007J\u000e\u0010\\\u001a\u00020D2\u0006\u0010G\u001a\u00020\rJ \u0010]\u001a\u00020D2\u0006\u0010.\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\r2\u0006\u0010^\u001a\u00020\rH\u0002JK\u0010_\u001a\u00020D2\u0006\u0010N\u001a\u00020\r28\u0010`\u001a4\u0012\u0013\u0012\u00110\r¢\u0006\f\bb\u0012\b\bc\u0012\u0004\b\b(G\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\bb\u0012\b\bc\u0012\u0004\b\b(d\u0012\u0004\u0012\u00020D0aH\u0086\bJK\u0010e\u001a\u00020D2\u0006\u0010N\u001a\u00020\r28\u0010`\u001a4\u0012\u0013\u0012\u00110\r¢\u0006\f\bb\u0012\b\bc\u0012\u0004\b\b(G\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\bb\u0012\b\bc\u0012\u0004\b\b(d\u0012\u0004\u0012\u00020D0aH\u0086\bJ5\u0010f\u001a\u00020D2\u0006\u0010g\u001a\u00020\r2\u0006\u0010h\u001a\u00020\r2\u001a\u0010`\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020D0aH\u0086\bJ\u0010\u0010i\u001a\u0004\u0018\u00010\u00012\u0006\u0010G\u001a\u00020\rJ\u0010\u0010j\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rH\u0002J\u000e\u0010k\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rJ\u0010\u0010l\u001a\u0004\u0018\u00010\u00012\u0006\u0010G\u001a\u00020\rJ\u000e\u0010m\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rJ\u000e\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010oJ\u001c\u0010p\u001a\u0004\u0018\u00010>2\u0006\u0010.\u001a\u00020\r2\b\u0010q\u001a\u0004\u0018\u00010rH\u0002J\u000e\u0010s\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\rJ\u0016\u0010t\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\r2\u0006\u0010N\u001a\u00020\rJ\u000e\u0010u\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\rJ\u0010\u0010v\u001a\u00020D2\b\u0010J\u001a\u0004\u0018\u00010\u0001J\u0010\u0010w\u001a\u00020D2\u0006\u00102\u001a\u00020\rH\u0002J\u0018\u0010x\u001a\u00020D2\u0006\u00102\u001a\u00020\r2\u0006\u0010N\u001a\u00020\rH\u0002J\u000e\u0010+\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\rJ\u000e\u0010y\u001a\b\u0012\u0004\u0012\u00020\r0zH\u0002J\u0010\u0010{\u001a\u00020D2\b\b\u0002\u0010N\u001a\u00020\rJ \u0010|\u001a\u00020D2\u0006\u0010}\u001a\u00020\r2\u0006\u0010~\u001a\u00020\r2\u0006\u00102\u001a\u00020\rH\u0002J'\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00070z2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\r2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\u0011J\u0010\u0010\u0081\u0001\u001a\u00020D2\u0007\u0010\u0082\u0001\u001a\u00020\rJ\u0011\u0010\u0083\u0001\u001a\u00020D2\u0006\u0010G\u001a\u00020\rH\u0002J&\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070z2\u0007\u0010\u0082\u0001\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\rJ\u0019\u0010\u0085\u0001\u001a\u00020D2\u0006\u0010G\u001a\u00020\r2\u0006\u0010N\u001a\u00020\rH\u0002J'\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070z2\u0006\u0010F\u001a\u00020\u00072\u0007\u0010\u0082\u0001\u001a\u00020\r2\u0007\u0010\u0087\u0001\u001a\u00020\u0000J\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010F\u001a\u00020\u0007J\u0011\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010G\u001a\u00020\rJ\u000e\u0010,\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rJ\u000e\u0010.\u001a\u00020\r2\u0006\u0010F\u001a\u00020\u0007J\u000e\u0010.\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rJ\u0011\u0010\u0089\u0001\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rH\u0002J\u0019\u0010\u008a\u0001\u001a\u00020\r2\u0006\u0010G\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\rH\u0002J\u0015\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00012\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u0002J\t\u0010\u008c\u0001\u001a\u00020DH\u0002J\u000f\u0010\u008d\u0001\u001a\u00020D2\u0006\u0010q\u001a\u00020rJ\u0007\u0010\u008e\u0001\u001a\u00020DJ\u0018\u0010\u008f\u0001\u001a\u00020D2\u0007\u0010\u0090\u0001\u001a\u00020\r2\u0006\u0010J\u001a\u00020rJA\u0010\u0091\u0001\u001a\u00020\u00112\u0006\u0010Y\u001a\u00020\r2\u0006\u00102\u001a\u00020\r2&\u0010<\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>\u0018\u00010=j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>\u0018\u0001`?H\u0002J\u0007\u0010\u0092\u0001\u001a\u00020\u0011J\u001b\u0010\u0093\u0001\u001a\u00020\u00112\u0007\u0010\u0094\u0001\u001a\u00020\r2\u0007\u0010\u0095\u0001\u001a\u00020\rH\u0002J#\u0010\u0096\u0001\u001a\u00020D2\u0007\u0010\u0094\u0001\u001a\u00020\r2\u0007\u0010\u0095\u0001\u001a\u00020\r2\u0006\u0010N\u001a\u00020\rH\u0002J\u0007\u0010\u0097\u0001\u001a\u00020DJ\t\u0010\u0098\u0001\u001a\u00020\rH\u0002J\t\u0010\u0099\u0001\u001a\u00020DH\u0002J\u000f\u0010\u009a\u0001\u001a\u00020D2\u0006\u0010F\u001a\u00020\u0007J\u0011\u0010\u009b\u0001\u001a\u00020D2\b\u0010J\u001a\u0004\u0018\u00010\u0001J\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010G\u001a\u00020\r2\b\u0010J\u001a\u0004\u0018\u00010\u0001J#\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010N\u001a\u00020\r2\u0006\u0010G\u001a\u00020\r2\b\u0010J\u001a\u0004\u0018\u00010\u0001J\t\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0001J\u0007\u0010\u009d\u0001\u001a\u00020\rJ\u0007\u0010\u009e\u0001\u001a\u00020DJ\u0019\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\rJ\u0019\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010g\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rJ\u0017\u0010 \u0001\u001a\u00020\r2\u0006\u0010N\u001a\u00020\r2\u0006\u0010G\u001a\u00020\rJ\u0017\u0010¡\u0001\u001a\u00020\r2\u0006\u0010g\u001a\u00020\rH\u0000¢\u0006\u0003\b¢\u0001J\u0017\u0010£\u0001\u001a\u00020\r2\u0006\u0010g\u001a\u00020\rH\u0000¢\u0006\u0003\b¤\u0001J\u0017\u0010¥\u0001\u001a\u00020\r2\u0006\u0010g\u001a\u00020\rH\u0000¢\u0006\u0003\b¦\u0001J\u0013\u0010§\u0001\u001a\u0004\u0018\u00010>2\u0006\u0010N\u001a\u00020\rH\u0002J\u001b\u0010¨\u0001\u001a\u00020D2\u0007\u0010\u0090\u0001\u001a\u00020\r2\t\u0010©\u0001\u001a\u0004\u0018\u00010\u0001J&\u0010¨\u0001\u001a\u00020D2\u0007\u0010\u0090\u0001\u001a\u00020\r2\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u00012\t\u0010©\u0001\u001a\u0004\u0018\u00010\u0001J\u0007\u0010«\u0001\u001a\u00020DJ\u0010\u0010«\u0001\u001a\u00020D2\u0007\u0010\u0090\u0001\u001a\u00020\rJ\u001b\u0010«\u0001\u001a\u00020D2\u0007\u0010\u0090\u0001\u001a\u00020\r2\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u0001J0\u0010«\u0001\u001a\u00020D2\u0007\u0010\u0090\u0001\u001a\u00020\r2\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010+\u001a\u00020\u00112\t\u0010©\u0001\u001a\u0004\u0018\u00010\u0001H\u0002J\u001b\u0010\u00ad\u0001\u001a\u00020D2\u0007\u0010\u0090\u0001\u001a\u00020\r2\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u0001J&\u0010\u00ad\u0001\u001a\u00020D2\u0007\u0010\u0090\u0001\u001a\u00020\r2\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u00012\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0001J\u0007\u0010®\u0001\u001a\u00020rJ\t\u0010¯\u0001\u001a\u00020rH\u0016J\u000f\u0010°\u0001\u001a\u00020D2\u0006\u0010h\u001a\u00020\rJ\u0019\u0010±\u0001\u001a\u0004\u0018\u00010\u00072\u0006\u0010N\u001a\u00020\rH\u0000¢\u0006\u0003\b²\u0001J\u0013\u0010³\u0001\u001a\u0004\u0018\u00010\u00012\b\u0010J\u001a\u0004\u0018\u00010\u0001J\u001b\u0010´\u0001\u001a\u00020D2\u0007\u0010µ\u0001\u001a\u00020\r2\u0007\u0010¶\u0001\u001a\u00020\rH\u0002J\u0011\u0010·\u0001\u001a\u00020D2\b\u0010J\u001a\u0004\u0018\u00010\u0001J\u0011\u0010¸\u0001\u001a\u00020D2\u0006\u0010N\u001a\u00020\rH\u0002J\u001a\u0010¹\u0001\u001a\u00020D2\u0006\u0010N\u001a\u00020\r2\u0007\u0010\u009b\u0001\u001a\u000201H\u0002J\u0019\u0010º\u0001\u001a\u00020D2\u0006\u0010F\u001a\u00020\u00072\b\u0010J\u001a\u0004\u0018\u00010\u0001J\u0011\u0010º\u0001\u001a\u00020D2\b\u0010J\u001a\u0004\u0018\u00010\u0001J\u001b\u0010»\u0001\u001a\u00020D2\u0006\u0010G\u001a\u00020\r2\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u0002J\u0011\u0010¼\u0001\u001a\u00020D2\b\u0010J\u001a\u0004\u0018\u00010\u0001J\u0007\u0010½\u0001\u001a\u00020DJ\u000f\u0010¾\u0001\u001a\u00020DH\u0000¢\u0006\u0003\b¿\u0001J\u000f\u0010À\u0001\u001a\u00020DH\u0000¢\u0006\u0003\bÁ\u0001J\u0016\u0010Â\u0001\u001a\u00020\r*\u00020(2\u0007\u0010Ã\u0001\u001a\u00020\rH\u0002J\u0015\u0010V\u001a\u00020\r*\u00020(2\u0007\u0010Ã\u0001\u001a\u00020\rH\u0002J\u0013\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\r0z*\u00020(H\u0002J\u001b\u0010Å\u0001\u001a\u00020D*\b0Æ\u0001j\u0003`Ç\u00012\u0006\u0010G\u001a\u00020\rH\u0002J\u0016\u0010È\u0001\u001a\u00020\r*\u00020(2\u0007\u0010Ã\u0001\u001a\u00020\rH\u0002J\u0014\u0010.\u001a\u00020\r*\u00020(2\u0006\u0010G\u001a\u00020\rH\u0002J\u0016\u0010É\u0001\u001a\u00020\r*\u00020(2\u0007\u0010Ã\u0001\u001a\u00020\rH\u0002J\u001e\u0010Ê\u0001\u001a\u00020D*\u00020(2\u0007\u0010Ã\u0001\u001a\u00020\r2\u0006\u0010V\u001a\u00020\rH\u0002R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014R\u001e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u001e\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000fR\u0014\u0010\u001d\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000fR\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010*\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b*\u0010\u0014R\u0011\u0010+\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b+\u0010\u0014R\u000e\u0010,\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000fR\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u000fR\u0018\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000105X\u0082\u000e¢\u0006\u0004\n\u0002\u00106R\u000e\u00107\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010:\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b;\u0010\u000fR.\u0010<\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>\u0018\u00010=j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020>\u0018\u0001`?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010B¨\u0006Ì\u0001"}, d2 = {"Landroidx/compose/runtime/SlotWriter;", "", "table", "Landroidx/compose/runtime/SlotTable;", "(Landroidx/compose/runtime/SlotTable;)V", "anchors", "Ljava/util/ArrayList;", "Landroidx/compose/runtime/Anchor;", "Lkotlin/collections/ArrayList;", "calledByMap", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/collection/MutableIntSet;", "capacity", "", "getCapacity", "()I", "<set-?>", "", "closed", "getClosed", "()Z", "collectingCalledInformation", "getCollectingCalledInformation", "collectingSourceInformation", "getCollectingSourceInformation", "currentGroup", "getCurrentGroup", "currentGroupEnd", "getCurrentGroupEnd", "currentGroupSlotIndex", "getCurrentGroupSlotIndex", "currentSlot", "currentSlotEnd", "deferredSlotWrites", "Landroidx/collection/MutableObjectList;", "endStack", "Landroidx/compose/runtime/IntStack;", "groupGapLen", "groupGapStart", "groups", "", "insertCount", "isGroupEnd", "isNode", "nodeCount", "nodeCountStack", "parent", "getParent", "pendingRecalculateMarks", "Landroidx/compose/runtime/PrioritySet;", "size", "getSize$runtime_release", "slots", "", "[Ljava/lang/Object;", "slotsGapLen", "slotsGapOwner", "slotsGapStart", "slotsSize", "getSlotsSize", "sourceInformationMap", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/HashMap;", "startStack", "getTable$runtime_release", "()Landroidx/compose/runtime/SlotTable;", "advanceBy", "", "amount", "anchor", "index", "anchorIndex", "appendSlot", "value", "bashCurrentGroup", "beginInsert", "childContainsAnyMarks", "group", "clearSlotGap", "close", "normalClose", "containsAnyGroupMarks", "containsGroupMark", "dataAnchorToDataIndex", "gapLen", "dataIndex", "dataIndexToDataAddress", "dataIndexToDataAnchor", "gapStart", "endGroup", "endInsert", "ensureStarted", "fixParentAnchorsFor", "firstChild", "forAllData", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "data", "forEachData", "forEachTailSlot", "groupIndex", "count", "groupAux", "groupIndexToAddress", "groupKey", "groupObjectKey", "groupSize", "groupSlots", "", "groupSourceInformationFor", "sourceInformation", "", "indexInCurrentGroup", "indexInGroup", "indexInParent", "insertAux", "insertGroups", "insertSlots", "keys", "", "markGroup", "moveAnchors", "originalLocation", "newLocation", "moveFrom", "removeSourceGroup", "moveGroup", "offset", "moveGroupGapTo", "moveIntoGroupFrom", "moveSlotGapTo", "moveTo", "writer", "node", "parentAnchorToIndex", "parentIndexToAnchor", "rawUpdate", "recalculateMarks", "recordGroupSourceInformation", "recordGrouplessCallSourceInformationEnd", "recordGrouplessCallSourceInformationStart", "key", "removeAnchors", "removeGroup", "removeGroups", "start", "len", "removeSlots", "reset", "restoreCurrentGroupEnd", "saveCurrentGroupEnd", "seek", "set", "skip", "skipGroup", "skipToGroupEnd", "slot", "slotIndexOfGroupSlotIndex", "slotsEndAllIndex", "slotsEndAllIndex$runtime_release", "slotsEndIndex", "slotsEndIndex$runtime_release", "slotsStartIndex", "slotsStartIndex$runtime_release", "sourceInformationOf", "startData", "aux", "objectKey", "startGroup", "dataKey", "startNode", "toDebugString", "toString", "trimTailSlots", "tryAnchor", "tryAnchor$runtime_release", "update", "updateAnchors", "previousGapStart", "newGapStart", "updateAux", "updateContainsMark", "updateContainsMarkNow", "updateNode", "updateNodeOfGroup", "updateParentNode", "updateToTableMaps", "verifyDataAnchors", "verifyDataAnchors$runtime_release", "verifyParentAnchors", "verifyParentAnchors$runtime_release", "auxIndex", "address", "dataIndexes", "groupAsString", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "nodeIndex", "slotIndex", "updateDataIndex", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SlotWriter {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.SlotWriter.Companion Companion = null;
    private java.util.ArrayList<androidx.compose.runtime.Anchor> anchors;
    private androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> calledByMap;
    private boolean closed;
    private int currentGroup;
    private int currentGroupEnd;
    private int currentSlot;
    private int currentSlotEnd;
    private androidx.collection.MutableIntObjectMap<androidx.collection.MutableObjectList<java.lang.Object>> deferredSlotWrites;
    private final androidx.compose.runtime.IntStack endStack;
    private int groupGapLen;
    private int groupGapStart;
    private int[] groups;
    private int insertCount;
    private int nodeCount;
    private final androidx.compose.runtime.IntStack nodeCountStack;
    private int parent;
    private androidx.compose.runtime.PrioritySet pendingRecalculateMarks;
    private java.lang.Object[] slots;
    private int slotsGapLen;
    private int slotsGapOwner;
    private int slotsGapStart;
    private java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> sourceInformationMap;
    private final androidx.compose.runtime.IntStack startStack;
    private final androidx.compose.runtime.SlotTable table;

    /* compiled from: SlotTable.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0002¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/SlotWriter$Companion;", "", "()V", "moveGroup", "", "Landroidx/compose/runtime/Anchor;", "fromWriter", "Landroidx/compose/runtime/SlotWriter;", "fromIndex", "", "toWriter", "updateFromCursor", "", "updateToCursor", "removeSourceGroup", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ java.util.List access$moveGroup(androidx.compose.runtime.SlotWriter.Companion r0, androidx.compose.runtime.SlotWriter r1, int r2, androidx.compose.runtime.SlotWriter r3, boolean r4, boolean r5, boolean r6) {
                java.util.List r0 = r0.moveGroup(r1, r2, r3, r4, r5, r6)
                return r0
        }

        private final java.util.List<androidx.compose.runtime.Anchor> moveGroup(androidx.compose.runtime.SlotWriter r24, int r25, androidx.compose.runtime.SlotWriter r26, boolean r27, boolean r28, boolean r29) {
                r23 = this;
                r0 = r24
                r1 = r25
                r2 = r26
                int r3 = r24.groupSize(r25)
                int r4 = r1 + r3
                int r5 = androidx.compose.runtime.SlotWriter.access$dataIndex(r24, r25)
                int r6 = androidx.compose.runtime.SlotWriter.access$dataIndex(r0, r4)
                int r7 = r6 - r5
                boolean r8 = androidx.compose.runtime.SlotWriter.access$containsAnyGroupMarks(r24, r25)
                androidx.compose.runtime.SlotWriter.access$insertGroups(r2, r3)
                int r9 = r26.getCurrentGroup()
                androidx.compose.runtime.SlotWriter.access$insertSlots(r2, r7, r9)
                int r9 = androidx.compose.runtime.SlotWriter.access$getGroupGapStart$p(r24)
                if (r9 >= r4) goto L2d
                androidx.compose.runtime.SlotWriter.access$moveGroupGapTo(r0, r4)
            L2d:
                int r9 = androidx.compose.runtime.SlotWriter.access$getSlotsGapStart$p(r24)
                if (r9 >= r6) goto L36
                androidx.compose.runtime.SlotWriter.access$moveSlotGapTo(r0, r6, r4)
            L36:
                int[] r9 = androidx.compose.runtime.SlotWriter.access$getGroups$p(r26)
                int r10 = r26.getCurrentGroup()
                int[] r11 = androidx.compose.runtime.SlotWriter.access$getGroups$p(r24)
                int r12 = r10 * 5
                int r13 = r1 * 5
                int r14 = r4 * 5
                kotlin.collections.ArraysKt.copyInto(r11, r9, r12, r13, r14)
                java.lang.Object[] r11 = androidx.compose.runtime.SlotWriter.access$getSlots$p(r26)
                int r12 = androidx.compose.runtime.SlotWriter.access$getCurrentSlot$p(r26)
                java.lang.Object[] r13 = androidx.compose.runtime.SlotWriter.access$getSlots$p(r24)
                kotlin.collections.ArraysKt.copyInto(r13, r11, r12, r5, r6)
                int r6 = r26.getParent()
                androidx.compose.runtime.SlotTableKt.access$updateParentAnchor(r9, r10, r6)
                int r13 = r10 - r1
                int r14 = r10 + r3
                int r15 = androidx.compose.runtime.SlotWriter.access$dataIndex(r2, r9, r10)
                int r15 = r12 - r15
                int r16 = androidx.compose.runtime.SlotWriter.access$getSlotsGapOwner$p(r26)
                r17 = r8
                int r8 = androidx.compose.runtime.SlotWriter.access$getSlotsGapLen$p(r26)
                int r11 = r11.length
                r18 = r12
                r12 = r16
                r16 = r5
                r5 = r10
            L7d:
                r19 = 0
                if (r5 >= r14) goto Lb3
                if (r5 == r10) goto L8f
                int r20 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r9, r5)
                r21 = r14
                int r14 = r20 + r13
                androidx.compose.runtime.SlotTableKt.access$updateParentAnchor(r9, r5, r14)
                goto L91
            L8f:
                r21 = r14
            L91:
                int r14 = androidx.compose.runtime.SlotWriter.access$dataIndex(r2, r9, r5)
                int r14 = r14 + r15
                if (r12 >= r5) goto L99
                goto L9d
            L99:
                int r19 = androidx.compose.runtime.SlotWriter.access$getSlotsGapStart$p(r26)
            L9d:
                r20 = r15
                r15 = r19
                int r14 = androidx.compose.runtime.SlotWriter.access$dataIndexToDataAnchor(r2, r14, r15, r8, r11)
                androidx.compose.runtime.SlotTableKt.access$updateDataAnchor(r9, r5, r14)
                if (r5 != r12) goto Lac
                int r12 = r12 + 1
            Lac:
                int r5 = r5 + 1
                r15 = r20
                r14 = r21
                goto L7d
            Lb3:
                r21 = r14
                androidx.compose.runtime.SlotWriter.access$setSlotsGapOwner$p(r2, r12)
                java.util.ArrayList r5 = androidx.compose.runtime.SlotWriter.access$getAnchors$p(r24)
                int r8 = r24.getSize$runtime_release()
                int r5 = androidx.compose.runtime.SlotTableKt.access$locationOf(r5, r1, r8)
                java.util.ArrayList r8 = androidx.compose.runtime.SlotWriter.access$getAnchors$p(r24)
                int r11 = r24.getSize$runtime_release()
                int r4 = androidx.compose.runtime.SlotTableKt.access$locationOf(r8, r4, r11)
                if (r5 >= r4) goto L118
                java.util.ArrayList r8 = androidx.compose.runtime.SlotWriter.access$getAnchors$p(r24)
                java.util.ArrayList r11 = new java.util.ArrayList
                int r12 = r4 - r5
                r11.<init>(r12)
                r12 = r5
            Lde:
                if (r12 >= r4) goto Lf4
                java.lang.Object r14 = r8.get(r12)
                androidx.compose.runtime.Anchor r14 = (androidx.compose.runtime.Anchor) r14
                int r15 = r14.getLocation$runtime_release()
                int r15 = r15 + r13
                r14.setLocation$runtime_release(r15)
                r11.add(r14)
                int r12 = r12 + 1
                goto Lde
            Lf4:
                java.util.ArrayList r12 = androidx.compose.runtime.SlotWriter.access$getAnchors$p(r26)
                int r13 = r26.getCurrentGroup()
                int r14 = r26.getSize$runtime_release()
                int r12 = androidx.compose.runtime.SlotTableKt.access$locationOf(r12, r13, r14)
                java.util.ArrayList r13 = androidx.compose.runtime.SlotWriter.access$getAnchors$p(r26)
                r14 = r11
                java.util.Collection r14 = (java.util.Collection) r14
                r13.addAll(r12, r14)
                java.util.List r4 = r8.subList(r5, r4)
                r4.clear()
                java.util.List r11 = (java.util.List) r11
                goto L11c
            L118:
                java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
            L11c:
                r4 = r11
                java.util.Collection r4 = (java.util.Collection) r4
                boolean r4 = r4.isEmpty()
                if (r4 != 0) goto L153
                java.util.HashMap r4 = androidx.compose.runtime.SlotWriter.access$getSourceInformationMap$p(r24)
                java.util.HashMap r5 = androidx.compose.runtime.SlotWriter.access$getSourceInformationMap$p(r26)
                if (r4 == 0) goto L153
                if (r5 == 0) goto L153
                int r8 = r11.size()
                r12 = r19
            L137:
                if (r12 >= r8) goto L153
                java.lang.Object r13 = r11.get(r12)
                androidx.compose.runtime.Anchor r13 = (androidx.compose.runtime.Anchor) r13
                java.lang.Object r14 = r4.get(r13)
                androidx.compose.runtime.GroupSourceInformation r14 = (androidx.compose.runtime.GroupSourceInformation) r14
                if (r14 == 0) goto L150
                r4.remove(r13)
                r15 = r5
                java.util.Map r15 = (java.util.Map) r15
                r15.put(r13, r14)
            L150:
                int r12 = r12 + 1
                goto L137
            L153:
                int r4 = r26.getParent()
                androidx.compose.runtime.GroupSourceInformation r5 = androidx.compose.runtime.SlotWriter.access$sourceInformationOf(r2, r6)
                r8 = 1
                if (r5 == 0) goto L178
                int r4 = r4 + r8
                int r12 = r26.getCurrentGroup()
                r13 = -1
            L164:
                if (r4 >= r12) goto L175
                int[] r13 = androidx.compose.runtime.SlotWriter.access$getGroups$p(r26)
                int r13 = androidx.compose.runtime.SlotTableKt.access$groupSize(r13, r4)
                int r13 = r13 + r4
                r22 = r13
                r13 = r4
                r4 = r22
                goto L164
            L175:
                r5.addGroupAfter(r2, r13, r12)
            L178:
                int r4 = r24.parent(r25)
                if (r29 != 0) goto L17f
                goto L1bc
            L17f:
                if (r27 == 0) goto L1b2
                if (r4 < 0) goto L185
                r19 = r8
            L185:
                if (r19 == 0) goto L195
                r24.startGroup()
                int r3 = r24.getCurrentGroup()
                int r4 = r4 - r3
                r0.advanceBy(r4)
                r24.startGroup()
            L195:
                int r3 = r24.getCurrentGroup()
                int r1 = r1 - r3
                r0.advanceBy(r1)
                boolean r1 = r24.removeGroup()
                if (r19 == 0) goto L1af
                r24.skipToGroupEnd()
                r24.endGroup()
                r24.skipToGroupEnd()
                r24.endGroup()
            L1af:
                r19 = r1
                goto L1bc
            L1b2:
                boolean r19 = androidx.compose.runtime.SlotWriter.access$removeGroups(r0, r1, r3)
                int r1 = r1 - r8
                r3 = r16
                androidx.compose.runtime.SlotWriter.access$removeSlots(r0, r3, r7, r1)
            L1bc:
                if (r19 == 0) goto L1c3
                java.lang.String r0 = "Unexpectedly removed anchors"
                androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
            L1c3:
                int r0 = androidx.compose.runtime.SlotWriter.access$getNodeCount$p(r26)
                boolean r1 = androidx.compose.runtime.SlotTableKt.access$isNode(r9, r10)
                if (r1 == 0) goto L1ce
                goto L1d2
            L1ce:
                int r8 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r9, r10)
            L1d2:
                int r0 = r0 + r8
                androidx.compose.runtime.SlotWriter.access$setNodeCount$p(r2, r0)
                if (r28 == 0) goto L1e2
                r10 = r21
                androidx.compose.runtime.SlotWriter.access$setCurrentGroup$p(r2, r10)
                int r12 = r18 + r7
                androidx.compose.runtime.SlotWriter.access$setCurrentSlot$p(r2, r12)
            L1e2:
                if (r17 == 0) goto L1e7
                androidx.compose.runtime.SlotWriter.access$updateContainsMark(r2, r6)
            L1e7:
                return r11
        }

        static /* synthetic */ java.util.List moveGroup$default(androidx.compose.runtime.SlotWriter.Companion r7, androidx.compose.runtime.SlotWriter r8, int r9, androidx.compose.runtime.SlotWriter r10, boolean r11, boolean r12, boolean r13, int r14, java.lang.Object r15) {
                r14 = r14 & 32
                if (r14 == 0) goto L5
                r13 = 1
            L5:
                r6 = r13
                r0 = r7
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r5 = r12
                java.util.List r7 = r0.moveGroup(r1, r2, r3, r4, r5, r6)
                return r7
        }
    }

    static {
            androidx.compose.runtime.SlotWriter$Companion r0 = new androidx.compose.runtime.SlotWriter$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.SlotWriter.Companion = r0
            r0 = 8
            androidx.compose.runtime.SlotWriter.$stable = r0
            return
    }

    public SlotWriter(androidx.compose.runtime.SlotTable r3) {
            r2 = this;
            r2.<init>()
            r2.table = r3
            int[] r0 = r3.getGroups()
            r2.groups = r0
            java.lang.Object[] r0 = r3.getSlots()
            r2.slots = r0
            java.util.ArrayList r0 = r3.getAnchors$runtime_release()
            r2.anchors = r0
            java.util.HashMap r0 = r3.getSourceInformationMap$runtime_release()
            r2.sourceInformationMap = r0
            androidx.collection.MutableIntObjectMap r0 = r3.getCalledByMap$runtime_release()
            r2.calledByMap = r0
            int r0 = r3.getGroupsSize()
            r2.groupGapStart = r0
            int[] r0 = r2.groups
            int r0 = r0.length
            int r0 = r0 / 5
            int r1 = r3.getGroupsSize()
            int r0 = r0 - r1
            r2.groupGapLen = r0
            int r0 = r3.getSlotsSize()
            r2.slotsGapStart = r0
            java.lang.Object[] r0 = r2.slots
            int r0 = r0.length
            int r1 = r3.getSlotsSize()
            int r0 = r0 - r1
            r2.slotsGapLen = r0
            int r0 = r3.getGroupsSize()
            r2.slotsGapOwner = r0
            androidx.compose.runtime.IntStack r0 = new androidx.compose.runtime.IntStack
            r0.<init>()
            r2.startStack = r0
            androidx.compose.runtime.IntStack r0 = new androidx.compose.runtime.IntStack
            r0.<init>()
            r2.endStack = r0
            androidx.compose.runtime.IntStack r0 = new androidx.compose.runtime.IntStack
            r0.<init>()
            r2.nodeCountStack = r0
            int r3 = r3.getGroupsSize()
            r2.currentGroupEnd = r3
            r3 = -1
            r2.parent = r3
            return
    }

    public static final /* synthetic */ boolean access$containsAnyGroupMarks(androidx.compose.runtime.SlotWriter r0, int r1) {
            boolean r0 = r0.containsAnyGroupMarks(r1)
            return r0
    }

    public static final /* synthetic */ int access$dataIndex(androidx.compose.runtime.SlotWriter r0, int r1) {
            int r0 = r0.dataIndex(r1)
            return r0
    }

    public static final /* synthetic */ int access$dataIndex(androidx.compose.runtime.SlotWriter r0, int[] r1, int r2) {
            int r0 = r0.dataIndex(r1, r2)
            return r0
    }

    public static final /* synthetic */ int access$dataIndexToDataAddress(androidx.compose.runtime.SlotWriter r0, int r1) {
            int r0 = r0.dataIndexToDataAddress(r1)
            return r0
    }

    public static final /* synthetic */ int access$dataIndexToDataAnchor(androidx.compose.runtime.SlotWriter r0, int r1, int r2, int r3, int r4) {
            int r0 = r0.dataIndexToDataAnchor(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ java.util.ArrayList access$getAnchors$p(androidx.compose.runtime.SlotWriter r0) {
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r0.anchors
            return r0
    }

    public static final /* synthetic */ int access$getCurrentSlot$p(androidx.compose.runtime.SlotWriter r0) {
            int r0 = r0.currentSlot
            return r0
    }

    public static final /* synthetic */ int access$getGroupGapStart$p(androidx.compose.runtime.SlotWriter r0) {
            int r0 = r0.groupGapStart
            return r0
    }

    public static final /* synthetic */ int[] access$getGroups$p(androidx.compose.runtime.SlotWriter r0) {
            int[] r0 = r0.groups
            return r0
    }

    public static final /* synthetic */ int access$getNodeCount$p(androidx.compose.runtime.SlotWriter r0) {
            int r0 = r0.nodeCount
            return r0
    }

    public static final /* synthetic */ java.lang.Object[] access$getSlots$p(androidx.compose.runtime.SlotWriter r0) {
            java.lang.Object[] r0 = r0.slots
            return r0
    }

    public static final /* synthetic */ int access$getSlotsGapLen$p(androidx.compose.runtime.SlotWriter r0) {
            int r0 = r0.slotsGapLen
            return r0
    }

    public static final /* synthetic */ int access$getSlotsGapOwner$p(androidx.compose.runtime.SlotWriter r0) {
            int r0 = r0.slotsGapOwner
            return r0
    }

    public static final /* synthetic */ int access$getSlotsGapStart$p(androidx.compose.runtime.SlotWriter r0) {
            int r0 = r0.slotsGapStart
            return r0
    }

    public static final /* synthetic */ java.util.HashMap access$getSourceInformationMap$p(androidx.compose.runtime.SlotWriter r0) {
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r0.sourceInformationMap
            return r0
    }

    public static final /* synthetic */ int access$groupIndexToAddress(androidx.compose.runtime.SlotWriter r0, int r1) {
            int r0 = r0.groupIndexToAddress(r1)
            return r0
    }

    public static final /* synthetic */ void access$insertGroups(androidx.compose.runtime.SlotWriter r0, int r1) {
            r0.insertGroups(r1)
            return
    }

    public static final /* synthetic */ void access$insertSlots(androidx.compose.runtime.SlotWriter r0, int r1, int r2) {
            r0.insertSlots(r1, r2)
            return
    }

    public static final /* synthetic */ void access$moveGroupGapTo(androidx.compose.runtime.SlotWriter r0, int r1) {
            r0.moveGroupGapTo(r1)
            return
    }

    public static final /* synthetic */ void access$moveSlotGapTo(androidx.compose.runtime.SlotWriter r0, int r1, int r2) {
            r0.moveSlotGapTo(r1, r2)
            return
    }

    public static final /* synthetic */ boolean access$removeGroups(androidx.compose.runtime.SlotWriter r0, int r1, int r2) {
            boolean r0 = r0.removeGroups(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$removeSlots(androidx.compose.runtime.SlotWriter r0, int r1, int r2, int r3) {
            r0.removeSlots(r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$setCurrentGroup$p(androidx.compose.runtime.SlotWriter r0, int r1) {
            r0.currentGroup = r1
            return
    }

    public static final /* synthetic */ void access$setCurrentSlot$p(androidx.compose.runtime.SlotWriter r0, int r1) {
            r0.currentSlot = r1
            return
    }

    public static final /* synthetic */ void access$setNodeCount$p(androidx.compose.runtime.SlotWriter r0, int r1) {
            r0.nodeCount = r1
            return
    }

    public static final /* synthetic */ void access$setSlotsGapOwner$p(androidx.compose.runtime.SlotWriter r0, int r1) {
            r0.slotsGapOwner = r1
            return
    }

    public static final /* synthetic */ int access$slotIndex(androidx.compose.runtime.SlotWriter r0, int[] r1, int r2) {
            int r0 = r0.slotIndex(r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.GroupSourceInformation access$sourceInformationOf(androidx.compose.runtime.SlotWriter r0, int r1) {
            androidx.compose.runtime.GroupSourceInformation r0 = r0.sourceInformationOf(r1)
            return r0
    }

    public static final /* synthetic */ void access$updateContainsMark(androidx.compose.runtime.SlotWriter r0, int r1) {
            r0.updateContainsMark(r1)
            return
    }

    public static /* synthetic */ androidx.compose.runtime.Anchor anchor$default(androidx.compose.runtime.SlotWriter r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0.currentGroup
        L6:
            androidx.compose.runtime.Anchor r0 = r0.anchor(r1)
            return r0
    }

    private final int auxIndex(int[] r2, int r3) {
            r1 = this;
            int r0 = r1.dataIndex(r2, r3)
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupInfo(r2, r3)
            int r2 = r2 >> 29
            int r2 = androidx.compose.runtime.SlotTableKt.access$countOneBits(r2)
            int r0 = r0 + r2
            return r0
    }

    private final boolean childContainsAnyMarks(int r4) {
            r3 = this;
            int r0 = r4 + 1
            int r1 = r3.groupSize(r4)
            int r4 = r4 + r1
        L7:
            if (r0 >= r4) goto L1d
            int[] r1 = r3.groups
            int r2 = r3.groupIndexToAddress(r0)
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$containsAnyMark(r1, r2)
            if (r1 == 0) goto L17
            r4 = 1
            return r4
        L17:
            int r1 = r3.groupSize(r0)
            int r0 = r0 + r1
            goto L7
        L1d:
            r4 = 0
            return r4
    }

    private final void clearSlotGap() {
            r4 = this;
            int r0 = r4.slotsGapStart
            int r1 = r4.slotsGapLen
            int r1 = r1 + r0
            java.lang.Object[] r2 = r4.slots
            r3 = 0
            kotlin.collections.ArraysKt.fill(r2, r3, r0, r1)
            return
    }

    private final boolean containsAnyGroupMarks(int r2) {
            r1 = this;
            if (r2 < 0) goto L10
            int[] r0 = r1.groups
            int r2 = r1.groupIndexToAddress(r2)
            boolean r2 = androidx.compose.runtime.SlotTableKt.access$containsAnyMark(r0, r2)
            if (r2 == 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    private final boolean containsGroupMark(int r2) {
            r1 = this;
            if (r2 < 0) goto L10
            int[] r0 = r1.groups
            int r2 = r1.groupIndexToAddress(r2)
            boolean r2 = androidx.compose.runtime.SlotTableKt.access$containsMark(r0, r2)
            if (r2 == 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    private final int dataAnchorToDataIndex(int r1, int r2, int r3) {
            r0 = this;
            if (r1 >= 0) goto L6
            int r3 = r3 - r2
            int r3 = r3 + r1
            int r1 = r3 + 1
        L6:
            return r1
    }

    private final int dataIndex(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = r1.groupIndexToAddress(r2)
            int r2 = r1.dataIndex(r0, r2)
            return r2
    }

    private final int dataIndex(int[] r2, int r3) {
            r1 = this;
            int r0 = r1.getCapacity()
            if (r3 < r0) goto Ld
            java.lang.Object[] r2 = r1.slots
            int r2 = r2.length
            int r3 = r1.slotsGapLen
            int r2 = r2 - r3
            goto L1a
        Ld:
            int r2 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r2, r3)
            int r3 = r1.slotsGapLen
            java.lang.Object[] r0 = r1.slots
            int r0 = r0.length
            int r2 = r1.dataAnchorToDataIndex(r2, r3, r0)
        L1a:
            return r2
    }

    private final int dataIndexToDataAddress(int r2) {
            r1 = this;
            int r0 = r1.slotsGapStart
            if (r2 >= r0) goto L5
            goto L8
        L5:
            int r0 = r1.slotsGapLen
            int r2 = r2 + r0
        L8:
            return r2
    }

    private final int dataIndexToDataAnchor(int r1, int r2, int r3, int r4) {
            r0 = this;
            if (r1 <= r2) goto L7
            int r4 = r4 - r3
            int r4 = r4 - r1
            int r4 = r4 + 1
            int r1 = -r4
        L7:
            return r1
    }

    private final java.util.List<java.lang.Integer> dataIndexes(int[] r8) {
            r7 = this;
            int[] r0 = r7.groups
            r1 = 1
            r2 = 0
            r3 = 0
            java.util.List r0 = androidx.compose.runtime.SlotTableKt.dataAnchors$default(r0, r3, r1, r2)
            int r1 = r7.groupGapStart
            kotlin.ranges.IntRange r1 = kotlin.ranges.RangesKt.until(r3, r1)
            java.util.List r1 = kotlin.collections.CollectionsKt.slice(r0, r1)
            java.util.Collection r1 = (java.util.Collection) r1
            int r2 = r7.groupGapStart
            int r4 = r7.groupGapLen
            int r2 = r2 + r4
            int r8 = r8.length
            int r8 = r8 / 5
            kotlin.ranges.IntRange r8 = kotlin.ranges.RangesKt.until(r2, r8)
            java.util.List r8 = kotlin.collections.CollectionsKt.slice(r0, r8)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r8 = kotlin.collections.CollectionsKt.plus(r1, r8)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            int r1 = r8.size()
        L38:
            if (r3 >= r1) goto L5a
            java.lang.Object r2 = r8.get(r3)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r5 = r7.slotsGapLen
            java.lang.Object[] r6 = r7.slots
            int r6 = r6.length
            int r2 = r7.dataAnchorToDataIndex(r2, r5, r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.add(r2)
            int r3 = r3 + 1
            goto L38
        L5a:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private final void fixParentAnchorsFor(int r3, int r4, int r5) {
            r2 = this;
            int r0 = r2.groupGapStart
            int r3 = r2.parentIndexToAnchor(r3, r0)
        L6:
            if (r5 >= r4) goto L23
            int[] r0 = r2.groups
            int r1 = r2.groupIndexToAddress(r5)
            androidx.compose.runtime.SlotTableKt.access$updateParentAnchor(r0, r1, r3)
            int[] r0 = r2.groups
            int r1 = r2.groupIndexToAddress(r5)
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r1)
            int r0 = r0 + r5
            int r1 = r5 + 1
            r2.fixParentAnchorsFor(r5, r0, r1)
            r5 = r0
            goto L6
        L23:
            return
    }

    private final int getCapacity() {
            r1 = this;
            int[] r0 = r1.groups
            int r0 = r0.length
            int r0 = r0 / 5
            return r0
    }

    private final int getCurrentGroupSlotIndex() {
            r3 = this;
            int r0 = r3.currentSlot
            int r1 = r3.parent
            int r1 = r3.slotsStartIndex$runtime_release(r1)
            int r0 = r0 - r1
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableObjectList<java.lang.Object>> r1 = r3.deferredSlotWrites
            if (r1 == 0) goto L1c
            int r2 = r3.parent
            java.lang.Object r1 = r1.get(r2)
            androidx.collection.MutableObjectList r1 = (androidx.collection.MutableObjectList) r1
            if (r1 == 0) goto L1c
            int r1 = r1.getSize()
            goto L1d
        L1c:
            r1 = 0
        L1d:
            int r0 = r0 + r1
            return r0
    }

    private final void groupAsString(java.lang.StringBuilder r7, int r8) {
            r6 = this;
            int r0 = r6.groupIndexToAddress(r8)
            java.lang.String r1 = "Group("
            r7.append(r1)
            r1 = 32
            r2 = 10
            if (r8 >= r2) goto L12
            r7.append(r1)
        L12:
            r3 = 100
            if (r8 >= r3) goto L19
            r7.append(r1)
        L19:
            r3 = 1000(0x3e8, float:1.401E-42)
            if (r8 >= r3) goto L20
            r7.append(r1)
        L20:
            r7.append(r8)
            java.lang.String r1 = ")"
            if (r0 == r8) goto L32
            java.lang.String r3 = "("
            r7.append(r3)
            r7.append(r0)
            r7.append(r1)
        L32:
            r3 = 35
            r7.append(r3)
            int[] r3 = r6.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$groupSize(r3, r0)
            r7.append(r3)
            r3 = 94
            r7.append(r3)
            int[] r3 = r6.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r3, r0)
            int r3 = r6.parentAnchorToIndex(r3)
            r7.append(r3)
            java.lang.String r3 = ": key="
            r7.append(r3)
            int[] r3 = r6.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$key(r3, r0)
            r7.append(r3)
            java.lang.String r3 = ", nodes="
            r7.append(r3)
            int[] r3 = r6.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r3, r0)
            r7.append(r3)
            java.lang.String r3 = ", dataAnchor="
            r7.append(r3)
            int[] r3 = r6.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r3, r0)
            r7.append(r3)
            java.lang.String r3 = ", parentAnchor="
            r7.append(r3)
            int[] r3 = r6.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r3, r0)
            r7.append(r3)
            int[] r3 = r6.groups
            boolean r3 = androidx.compose.runtime.SlotTableKt.access$isNode(r3, r0)
            if (r3 == 0) goto Lba
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = ", node="
            r3.<init>(r4)
            java.lang.Object[] r4 = r6.slots
            int[] r5 = r6.groups
            int r5 = r6.nodeIndex(r5, r0)
            int r5 = r6.dataIndexToDataAddress(r5)
            r4 = r4[r5]
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r4 = androidx.compose.runtime.SlotTableKt.access$summarize(r4, r2)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r7.append(r3)
        Lba:
            int[] r3 = r6.groups
            int r0 = r6.slotIndex(r3, r0)
            int r8 = r8 + 1
            int r8 = r6.groupIndexToAddress(r8)
            int[] r3 = r6.groups
            int r8 = r6.dataIndex(r3, r8)
            if (r8 <= r0) goto Lfc
            java.lang.String r3 = ", ["
            r7.append(r3)
            r3 = r0
        Ld4:
            if (r3 >= r8) goto Lf7
            if (r3 == r0) goto Ldd
            java.lang.String r4 = ", "
            r7.append(r4)
        Ldd:
            int r4 = r6.dataIndexToDataAddress(r3)
            java.lang.Object[] r5 = r6.slots
            r4 = r5[r4]
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r4 = androidx.compose.runtime.SlotTableKt.access$summarize(r4, r2)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r7.append(r4)
            int r3 = r3 + 1
            goto Ld4
        Lf7:
            r8 = 93
            r7.append(r8)
        Lfc:
            r7.append(r1)
            return
    }

    private final int groupIndexToAddress(int r2) {
            r1 = this;
            int r0 = r1.groupGapStart
            if (r2 >= r0) goto L5
            goto L8
        L5:
            int r0 = r1.groupGapLen
            int r2 = r2 + r0
        L8:
            return r2
    }

    private final androidx.compose.runtime.GroupSourceInformation groupSourceInformationFor(int r5, java.lang.String r6) {
            r4 = this;
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r4.sourceInformationMap
            if (r0 == 0) goto L2f
            java.util.Map r0 = (java.util.Map) r0
            androidx.compose.runtime.Anchor r1 = r4.anchor(r5)
            java.lang.Object r2 = r0.get(r1)
            if (r2 != 0) goto L2c
            androidx.compose.runtime.GroupSourceInformation r2 = new androidx.compose.runtime.GroupSourceInformation
            r3 = 0
            r2.<init>(r3, r6, r3)
            if (r6 != 0) goto L29
            int r5 = r5 + 1
            int r6 = r4.currentGroup
        L1c:
            if (r5 >= r6) goto L29
            r2.reportGroup(r4, r5)
            int[] r3 = r4.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$groupSize(r3, r5)
            int r5 = r5 + r3
            goto L1c
        L29:
            r0.put(r1, r2)
        L2c:
            androidx.compose.runtime.GroupSourceInformation r2 = (androidx.compose.runtime.GroupSourceInformation) r2
            goto L30
        L2f:
            r2 = 0
        L30:
            return r2
    }

    private final void insertGroups(int r12) {
            r11 = this;
            if (r12 <= 0) goto L75
            int r0 = r11.currentGroup
            r11.moveGroupGapTo(r0)
            int r1 = r11.groupGapStart
            int r2 = r11.groupGapLen
            int[] r3 = r11.groups
            int r4 = r3.length
            int r4 = r4 / 5
            int r5 = r4 - r2
            r6 = 0
            if (r2 >= r12) goto L3c
            int r7 = r4 * 2
            int r8 = r5 + r12
            int r7 = java.lang.Math.max(r7, r8)
            r8 = 32
            int r7 = java.lang.Math.max(r7, r8)
            int r8 = r7 * 5
            int[] r8 = new int[r8]
            int r7 = r7 - r5
            int r2 = r2 + r1
            int r9 = r1 + r7
            int r10 = r1 * 5
            kotlin.collections.ArraysKt.copyInto(r3, r8, r6, r6, r10)
            int r9 = r9 * 5
            int r2 = r2 * 5
            int r4 = r4 * 5
            kotlin.collections.ArraysKt.copyInto(r3, r8, r9, r2, r4)
            r11.groups = r8
            r2 = r7
        L3c:
            int r3 = r11.currentGroupEnd
            if (r3 < r1) goto L43
            int r3 = r3 + r12
            r11.currentGroupEnd = r3
        L43:
            int r3 = r1 + r12
            r11.groupGapStart = r3
            int r2 = r2 - r12
            r11.groupGapLen = r2
            if (r5 <= 0) goto L52
            int r0 = r0 + r12
            int r0 = r11.dataIndex(r0)
            goto L53
        L52:
            r0 = r6
        L53:
            int r2 = r11.slotsGapOwner
            if (r2 >= r1) goto L58
            goto L5a
        L58:
            int r6 = r11.slotsGapStart
        L5a:
            int r2 = r11.slotsGapLen
            java.lang.Object[] r4 = r11.slots
            int r4 = r4.length
            int r0 = r11.dataIndexToDataAnchor(r0, r6, r2, r4)
            r2 = r1
        L64:
            if (r2 >= r3) goto L6e
            int[] r4 = r11.groups
            androidx.compose.runtime.SlotTableKt.access$updateDataAnchor(r4, r2, r0)
            int r2 = r2 + 1
            goto L64
        L6e:
            int r0 = r11.slotsGapOwner
            if (r0 < r1) goto L75
            int r0 = r0 + r12
            r11.slotsGapOwner = r0
        L75:
            return
    }

    private final void insertSlots(int r10, int r11) {
            r9 = this;
            if (r10 <= 0) goto L46
            int r0 = r9.currentSlot
            r9.moveSlotGapTo(r0, r11)
            int r11 = r9.slotsGapStart
            int r0 = r9.slotsGapLen
            if (r0 >= r10) goto L39
            java.lang.Object[] r1 = r9.slots
            int r2 = r1.length
            int r3 = r2 - r0
            int r4 = r2 * 2
            int r5 = r3 + r10
            int r4 = java.lang.Math.max(r4, r5)
            r5 = 32
            int r4 = java.lang.Math.max(r4, r5)
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r6 = 0
            r7 = r6
        L24:
            if (r7 >= r4) goto L2c
            r8 = 0
            r5[r7] = r8
            int r7 = r7 + 1
            goto L24
        L2c:
            int r4 = r4 - r3
            int r0 = r0 + r11
            int r3 = r11 + r4
            kotlin.collections.ArraysKt.copyInto(r1, r5, r6, r6, r11)
            kotlin.collections.ArraysKt.copyInto(r1, r5, r3, r0, r2)
            r9.slots = r5
            r0 = r4
        L39:
            int r1 = r9.currentSlotEnd
            if (r1 < r11) goto L40
            int r1 = r1 + r10
            r9.currentSlotEnd = r1
        L40:
            int r11 = r11 + r10
            r9.slotsGapStart = r11
            int r0 = r0 - r10
            r9.slotsGapLen = r0
        L46:
            return
    }

    private final java.util.List<java.lang.Integer> keys() {
            r7 = this;
            int[] r0 = r7.groups
            r1 = 1
            r2 = 0
            r3 = 0
            java.util.List r0 = androidx.compose.runtime.SlotTableKt.keys$default(r0, r3, r1, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.size()
            r1.<init>(r2)
            int r2 = r0.size()
        L16:
            if (r3 >= r2) goto L34
            java.lang.Object r4 = r0.get(r3)
            r5 = r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            int r5 = r7.groupGapStart
            if (r3 < r5) goto L2b
            int r6 = r7.groupGapLen
            int r5 = r5 + r6
            if (r3 < r5) goto L31
        L2b:
            r5 = r1
            java.util.Collection r5 = (java.util.Collection) r5
            r5.add(r4)
        L31:
            int r3 = r3 + 1
            goto L16
        L34:
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    public static /* synthetic */ void markGroup$default(androidx.compose.runtime.SlotWriter r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0.parent
        L6:
            r0.markGroup(r1)
            return
    }

    private final void moveAnchors(int r6, int r7, int r8) {
            r5 = this;
            int r8 = r8 + r6
            int r0 = r5.getSize$runtime_release()
            java.util.ArrayList<androidx.compose.runtime.Anchor> r1 = r5.anchors
            int r1 = androidx.compose.runtime.SlotTableKt.access$locationOf(r1, r6, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            if (r1 < 0) goto L35
        L14:
            java.util.ArrayList<androidx.compose.runtime.Anchor> r3 = r5.anchors
            int r3 = r3.size()
            if (r1 >= r3) goto L35
            java.util.ArrayList<androidx.compose.runtime.Anchor> r3 = r5.anchors
            java.lang.Object r3 = r3.get(r1)
            androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3
            int r4 = r5.anchorIndex(r3)
            if (r4 < r6) goto L35
            if (r4 >= r8) goto L35
            r2.add(r3)
            java.util.ArrayList<androidx.compose.runtime.Anchor> r3 = r5.anchors
            r3.remove(r1)
            goto L14
        L35:
            int r7 = r7 - r6
            int r6 = r2.size()
            r8 = 0
        L3b:
            if (r8 >= r6) goto L64
            java.lang.Object r1 = r2.get(r8)
            androidx.compose.runtime.Anchor r1 = (androidx.compose.runtime.Anchor) r1
            int r3 = r5.anchorIndex(r1)
            int r3 = r3 + r7
            int r4 = r5.groupGapStart
            if (r3 < r4) goto L53
            int r4 = r0 - r3
            int r4 = -r4
            r1.setLocation$runtime_release(r4)
            goto L56
        L53:
            r1.setLocation$runtime_release(r3)
        L56:
            java.util.ArrayList<androidx.compose.runtime.Anchor> r4 = r5.anchors
            int r3 = androidx.compose.runtime.SlotTableKt.access$locationOf(r4, r3, r0)
            java.util.ArrayList<androidx.compose.runtime.Anchor> r4 = r5.anchors
            r4.add(r3, r1)
            int r8 = r8 + 1
            goto L3b
        L64:
            return
    }

    public static /* synthetic */ java.util.List moveFrom$default(androidx.compose.runtime.SlotWriter r0, androidx.compose.runtime.SlotTable r1, int r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 1
        L5:
            java.util.List r0 = r0.moveFrom(r1, r2, r3)
            return r0
    }

    private final void moveGroupGapTo(int r8) {
            r7 = this;
            int r0 = r7.groupGapLen
            int r1 = r7.groupGapStart
            if (r1 == r8) goto L57
            java.util.ArrayList<androidx.compose.runtime.Anchor> r2 = r7.anchors
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L13
            r7.updateAnchors(r1, r8)
        L13:
            if (r0 <= 0) goto L2a
            int[] r2 = r7.groups
            int r3 = r8 * 5
            int r4 = r0 * 5
            int r5 = r1 * 5
            if (r8 >= r1) goto L24
            int r4 = r4 + r3
            kotlin.collections.ArraysKt.copyInto(r2, r2, r4, r3, r5)
            goto L2a
        L24:
            int r6 = r5 + r4
            int r3 = r3 + r4
            kotlin.collections.ArraysKt.copyInto(r2, r2, r5, r6, r3)
        L2a:
            if (r8 >= r1) goto L2e
            int r1 = r8 + r0
        L2e:
            int r2 = r7.getCapacity()
            if (r1 >= r2) goto L36
            r3 = 1
            goto L37
        L36:
            r3 = 0
        L37:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r3)
        L3a:
            if (r1 >= r2) goto L57
            int[] r3 = r7.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r3, r1)
            int r4 = r7.parentAnchorToIndex(r3)
            int r4 = r7.parentIndexToAnchor(r4, r8)
            if (r4 == r3) goto L51
            int[] r3 = r7.groups
            androidx.compose.runtime.SlotTableKt.access$updateParentAnchor(r3, r1, r4)
        L51:
            int r1 = r1 + 1
            if (r1 != r8) goto L3a
            int r1 = r1 + r0
            goto L3a
        L57:
            r7.groupGapStart = r8
            return
    }

    private final void moveSlotGapTo(int r9, int r10) {
            r8 = this;
            int r0 = r8.slotsGapLen
            int r1 = r8.slotsGapStart
            int r2 = r8.slotsGapOwner
            if (r1 == r9) goto L19
            java.lang.Object[] r3 = r8.slots
            if (r9 >= r1) goto L12
            int r4 = r9 + r0
            kotlin.collections.ArraysKt.copyInto(r3, r3, r4, r9, r1)
            goto L19
        L12:
            int r4 = r1 + r0
            int r5 = r9 + r0
            kotlin.collections.ArraysKt.copyInto(r3, r3, r1, r4, r5)
        L19:
            r1 = 1
            int r10 = r10 + r1
            int r3 = r8.getSize$runtime_release()
            int r10 = java.lang.Math.min(r10, r3)
            if (r2 == r10) goto L8a
            java.lang.Object[] r3 = r8.slots
            int r3 = r3.length
            int r3 = r3 - r0
            r0 = 0
            if (r10 >= r2) goto L5b
            int r4 = r8.groupIndexToAddress(r10)
            int r2 = r8.groupIndexToAddress(r2)
            int r5 = r8.groupGapStart
        L36:
            if (r4 >= r2) goto L88
            int[] r6 = r8.groups
            int r6 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r6, r4)
            if (r6 < 0) goto L42
            r7 = r1
            goto L43
        L42:
            r7 = r0
        L43:
            if (r7 != 0) goto L4a
            java.lang.String r7 = "Unexpected anchor value, expected a positive anchor"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r7)
        L4a:
            int[] r7 = r8.groups
            int r6 = r3 - r6
            int r6 = r6 + r1
            int r6 = -r6
            androidx.compose.runtime.SlotTableKt.access$updateDataAnchor(r7, r4, r6)
            int r4 = r4 + 1
            if (r4 != r5) goto L36
            int r6 = r8.groupGapLen
            int r4 = r4 + r6
            goto L36
        L5b:
            int r2 = r8.groupIndexToAddress(r2)
            int r4 = r8.groupIndexToAddress(r10)
        L63:
            if (r2 >= r4) goto L88
            int[] r5 = r8.groups
            int r5 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r5, r2)
            if (r5 >= 0) goto L6f
            r6 = r1
            goto L70
        L6f:
            r6 = r0
        L70:
            if (r6 != 0) goto L77
            java.lang.String r6 = "Unexpected anchor value, expected a negative anchor"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r6)
        L77:
            int[] r6 = r8.groups
            int r5 = r5 + r3
            int r5 = r5 + r1
            androidx.compose.runtime.SlotTableKt.access$updateDataAnchor(r6, r2, r5)
            int r2 = r2 + 1
            int r5 = r8.groupGapStart
            if (r2 != r5) goto L63
            int r5 = r8.groupGapLen
            int r2 = r2 + r5
            goto L63
        L88:
            r8.slotsGapOwner = r10
        L8a:
            r8.slotsGapStart = r9
            return
    }

    private final int nodeIndex(int[] r1, int r2) {
            r0 = this;
            int r1 = r0.dataIndex(r1, r2)
            return r1
    }

    private final int parent(int[] r1, int r2) {
            r0 = this;
            int r2 = r0.groupIndexToAddress(r2)
            int r1 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r1, r2)
            int r1 = r0.parentAnchorToIndex(r1)
            return r1
    }

    private final int parentAnchorToIndex(int r3) {
            r2 = this;
            r0 = -2
            if (r3 <= r0) goto L4
            goto Lb
        L4:
            int r1 = r2.getSize$runtime_release()
            int r1 = r1 + r3
            int r3 = r1 + 2
        Lb:
            return r3
    }

    private final int parentIndexToAnchor(int r1, int r2) {
            r0 = this;
            if (r1 >= r2) goto L3
            goto Lb
        L3:
            int r2 = r0.getSize$runtime_release()
            int r2 = r2 - r1
            int r2 = r2 + 2
            int r1 = -r2
        Lb:
            return r1
    }

    private final java.lang.Object rawUpdate(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.skip()
            r1.set(r2)
            return r0
    }

    private final void recalculateMarks() {
            r2 = this;
            androidx.compose.runtime.PrioritySet r0 = r2.pendingRecalculateMarks
            if (r0 == 0) goto L12
        L4:
            boolean r1 = r0.isNotEmpty()
            if (r1 == 0) goto L12
            int r1 = r0.takeMax()
            r2.updateContainsMarkNow(r1, r0)
            goto L4
        L12:
            return
    }

    private final boolean removeAnchors(int r7, int r8, java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r9) {
            r6 = this;
            int r0 = r6.groupGapLen
            int r8 = r8 + r7
            int r1 = r6.getCapacity()
            int r1 = r1 - r0
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r6.anchors
            int r0 = androidx.compose.runtime.SlotTableKt.access$locationOf(r0, r8, r1)
            java.util.ArrayList<androidx.compose.runtime.Anchor> r1 = r6.anchors
            int r1 = r1.size()
            if (r0 < r1) goto L18
            int r0 = r0 + (-1)
        L18:
            int r1 = r0 + 1
            r2 = 0
            r3 = r2
        L1c:
            if (r0 < 0) goto L43
            java.util.ArrayList<androidx.compose.runtime.Anchor> r4 = r6.anchors
            java.lang.Object r4 = r4.get(r0)
            androidx.compose.runtime.Anchor r4 = (androidx.compose.runtime.Anchor) r4
            int r5 = r6.anchorIndex(r4)
            if (r5 < r7) goto L43
            if (r5 >= r8) goto L40
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r4.setLocation$runtime_release(r1)
            if (r9 == 0) goto L3b
            java.lang.Object r1 = r9.remove(r4)
            androidx.compose.runtime.GroupSourceInformation r1 = (androidx.compose.runtime.GroupSourceInformation) r1
        L3b:
            if (r3 != 0) goto L3f
            int r3 = r0 + 1
        L3f:
            r1 = r0
        L40:
            int r0 = r0 + (-1)
            goto L1c
        L43:
            if (r1 >= r3) goto L46
            r2 = 1
        L46:
            if (r2 == 0) goto L51
            java.util.ArrayList<androidx.compose.runtime.Anchor> r7 = r6.anchors
            java.util.List r7 = r7.subList(r1, r3)
            r7.clear()
        L51:
            return r2
    }

    private final boolean removeGroups(int r3, int r4) {
            r2 = this;
            r0 = 0
            if (r4 <= 0) goto L3c
            java.util.ArrayList<androidx.compose.runtime.Anchor> r1 = r2.anchors
            r2.moveGroupGapTo(r3)
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L16
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r2.sourceInformationMap
            boolean r0 = r2.removeAnchors(r3, r4, r0)
        L16:
            r2.groupGapStart = r3
            int r1 = r2.groupGapLen
            int r1 = r1 + r4
            r2.groupGapLen = r1
            int r1 = r2.slotsGapOwner
            if (r1 <= r3) goto L28
            int r1 = r1 - r4
            int r3 = java.lang.Math.max(r3, r1)
            r2.slotsGapOwner = r3
        L28:
            int r3 = r2.currentGroupEnd
            int r1 = r2.groupGapStart
            if (r3 < r1) goto L31
            int r3 = r3 - r4
            r2.currentGroupEnd = r3
        L31:
            int r3 = r2.parent
            boolean r4 = r2.containsGroupMark(r3)
            if (r4 == 0) goto L3c
            r2.updateContainsMark(r3)
        L3c:
            return r0
    }

    private final void removeSlots(int r3, int r4, int r5) {
            r2 = this;
            if (r4 <= 0) goto L1b
            int r0 = r2.slotsGapLen
            int r1 = r3 + r4
            r2.moveSlotGapTo(r1, r5)
            r2.slotsGapStart = r3
            int r0 = r0 + r4
            r2.slotsGapLen = r0
            java.lang.Object[] r5 = r2.slots
            r0 = 0
            kotlin.collections.ArraysKt.fill(r5, r0, r3, r1)
            int r5 = r2.currentSlotEnd
            if (r5 < r3) goto L1b
            int r5 = r5 - r4
            r2.currentSlotEnd = r5
        L1b:
            return
    }

    private final int restoreCurrentGroupEnd() {
            r2 = this;
            int r0 = r2.getCapacity()
            int r1 = r2.groupGapLen
            int r0 = r0 - r1
            androidx.compose.runtime.IntStack r1 = r2.endStack
            int r1 = r1.pop()
            int r0 = r0 - r1
            r2.currentGroupEnd = r0
            return r0
    }

    private final void saveCurrentGroupEnd() {
            r3 = this;
            androidx.compose.runtime.IntStack r0 = r3.endStack
            int r1 = r3.getCapacity()
            int r2 = r3.groupGapLen
            int r1 = r1 - r2
            int r2 = r3.currentGroupEnd
            int r1 = r1 - r2
            r0.push(r1)
            return
    }

    private final int slotIndex(int[] r2, int r3) {
            r1 = this;
            int r0 = r1.getCapacity()
            if (r3 < r0) goto Ld
            java.lang.Object[] r2 = r1.slots
            int r2 = r2.length
            int r3 = r1.slotsGapLen
            int r2 = r2 - r3
            goto L1a
        Ld:
            int r2 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r2, r3)
            int r3 = r1.slotsGapLen
            java.lang.Object[] r0 = r1.slots
            int r0 = r0.length
            int r2 = r1.dataAnchorToDataIndex(r2, r3, r0)
        L1a:
            return r2
    }

    private final androidx.compose.runtime.GroupSourceInformation sourceInformationOf(int r3) {
            r2 = this;
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r2.sourceInformationMap
            r1 = 0
            if (r0 == 0) goto L12
            androidx.compose.runtime.Anchor r3 = r2.tryAnchor$runtime_release(r3)
            if (r3 == 0) goto L12
            java.lang.Object r3 = r0.get(r3)
            androidx.compose.runtime.GroupSourceInformation r3 = (androidx.compose.runtime.GroupSourceInformation) r3
            r1 = r3
        L12:
            return r1
    }

    private final void startGroup(int r17, java.lang.Object r18, boolean r19, java.lang.Object r20) {
            r16 = this;
            r0 = r16
            r1 = r18
            r10 = r20
            int r11 = r0.parent
            int r2 = r0.insertCount
            r12 = 0
            r3 = 1
            if (r2 <= 0) goto L10
            r2 = r3
            goto L11
        L10:
            r2 = r12
        L11:
            androidx.compose.runtime.IntStack r4 = r0.nodeCountStack
            int r5 = r0.nodeCount
            r4.push(r5)
            if (r2 == 0) goto La9
            int r13 = r0.currentGroup
            int[] r2 = r0.groups
            int r4 = r0.groupIndexToAddress(r13)
            int r2 = r0.dataIndex(r2, r4)
            r0.insertGroups(r3)
            r0.currentSlot = r2
            r0.currentSlotEnd = r2
            int r4 = r0.groupIndexToAddress(r13)
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r1 == r5) goto L3b
            r14 = r3
            goto L3c
        L3b:
            r14 = r12
        L3c:
            if (r19 != 0) goto L48
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r10 == r5) goto L48
            r15 = r3
            goto L49
        L48:
            r15 = r12
        L49:
            int r5 = r0.slotsGapLen
            int r6 = r0.slotsGapStart
            java.lang.Object[] r7 = r0.slots
            int r7 = r7.length
            int r2 = r0.dataIndexToDataAnchor(r2, r6, r5, r7)
            if (r2 < 0) goto L63
            int r5 = r0.slotsGapOwner
            if (r5 >= r13) goto L63
            java.lang.Object[] r5 = r0.slots
            int r5 = r5.length
            int r6 = r0.slotsGapLen
            int r5 = r5 - r6
            int r5 = r5 - r2
            int r5 = r5 + r3
            int r2 = -r5
        L63:
            r9 = r2
            int[] r2 = r0.groups
            int r8 = r0.parent
            r3 = r4
            r4 = r17
            r5 = r19
            r6 = r14
            r7 = r15
            androidx.compose.runtime.SlotTableKt.access$initGroup(r2, r3, r4, r5, r6, r7, r8, r9)
            int r2 = r19 + r14
            int r2 = r2 + r15
            if (r2 <= 0) goto L95
            r0.insertSlots(r2, r13)
            java.lang.Object[] r2 = r0.slots
            int r3 = r0.currentSlot
            if (r19 == 0) goto L85
            int r4 = r3 + 1
            r2[r3] = r10
            r3 = r4
        L85:
            if (r14 == 0) goto L8c
            int r4 = r3 + 1
            r2[r3] = r1
            r3 = r4
        L8c:
            if (r15 == 0) goto L93
            int r1 = r3 + 1
            r2[r3] = r10
            r3 = r1
        L93:
            r0.currentSlot = r3
        L95:
            r0.nodeCount = r12
            int r1 = r13 + 1
            r0.parent = r13
            r0.currentGroup = r1
            if (r11 < 0) goto Lf8
            androidx.compose.runtime.GroupSourceInformation r2 = r0.sourceInformationOf(r11)
            if (r2 == 0) goto Lf8
            r2.reportGroup(r0, r13)
            goto Lf8
        La9:
            androidx.compose.runtime.IntStack r1 = r0.startStack
            r1.push(r11)
            r16.saveCurrentGroupEnd()
            int r1 = r0.currentGroup
            int r2 = r0.groupIndexToAddress(r1)
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r4)
            if (r4 != 0) goto Lcc
            if (r19 == 0) goto Lc9
            r0.updateNode(r10)
            goto Lcc
        Lc9:
            r0.updateAux(r10)
        Lcc:
            int[] r4 = r0.groups
            int r4 = r0.slotIndex(r4, r2)
            r0.currentSlot = r4
            int[] r4 = r0.groups
            int r5 = r0.currentGroup
            int r5 = r5 + r3
            int r3 = r0.groupIndexToAddress(r5)
            int r3 = r0.dataIndex(r4, r3)
            r0.currentSlotEnd = r3
            int[] r3 = r0.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r3, r2)
            r0.nodeCount = r3
            r0.parent = r1
            int r3 = r1 + 1
            r0.currentGroup = r3
            int[] r3 = r0.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupSize(r3, r2)
            int r1 = r1 + r2
        Lf8:
            r0.currentGroupEnd = r1
            return
    }

    private final void updateAnchors(int r4, int r5) {
            r3 = this;
            int r0 = r3.groupGapLen
            int r1 = r3.getCapacity()
            int r1 = r1 - r0
            if (r4 >= r5) goto L2e
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r3.anchors
            int r4 = androidx.compose.runtime.SlotTableKt.access$locationOf(r0, r4, r1)
        Lf:
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r3.anchors
            int r0 = r0.size()
            if (r4 >= r0) goto L53
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r3.anchors
            java.lang.Object r0 = r0.get(r4)
            androidx.compose.runtime.Anchor r0 = (androidx.compose.runtime.Anchor) r0
            int r2 = r0.getLocation$runtime_release()
            if (r2 >= 0) goto L53
            int r2 = r2 + r1
            if (r2 >= r5) goto L53
            r0.setLocation$runtime_release(r2)
            int r4 = r4 + 1
            goto Lf
        L2e:
            java.util.ArrayList<androidx.compose.runtime.Anchor> r4 = r3.anchors
            int r4 = androidx.compose.runtime.SlotTableKt.access$locationOf(r4, r5, r1)
        L34:
            java.util.ArrayList<androidx.compose.runtime.Anchor> r5 = r3.anchors
            int r5 = r5.size()
            if (r4 >= r5) goto L53
            java.util.ArrayList<androidx.compose.runtime.Anchor> r5 = r3.anchors
            java.lang.Object r5 = r5.get(r4)
            androidx.compose.runtime.Anchor r5 = (androidx.compose.runtime.Anchor) r5
            int r0 = r5.getLocation$runtime_release()
            if (r0 < 0) goto L53
            int r0 = r1 - r0
            int r0 = -r0
            r5.setLocation$runtime_release(r0)
            int r4 = r4 + 1
            goto L34
        L53:
            return
    }

    private final void updateContainsMark(int r4) {
            r3 = this;
            if (r4 < 0) goto L12
            androidx.compose.runtime.PrioritySet r0 = r3.pendingRecalculateMarks
            if (r0 != 0) goto Lf
            androidx.compose.runtime.PrioritySet r0 = new androidx.compose.runtime.PrioritySet
            r1 = 1
            r2 = 0
            r0.<init>(r2, r1, r2)
            r3.pendingRecalculateMarks = r0
        Lf:
            r0.add(r4)
        L12:
            return
    }

    private final void updateContainsMarkNow(int r4, androidx.compose.runtime.PrioritySet r5) {
            r3 = this;
            int r0 = r3.groupIndexToAddress(r4)
            boolean r1 = r3.childContainsAnyMarks(r4)
            int[] r2 = r3.groups
            boolean r2 = androidx.compose.runtime.SlotTableKt.access$containsMark(r2, r0)
            if (r2 == r1) goto L1e
            int[] r2 = r3.groups
            androidx.compose.runtime.SlotTableKt.access$updateContainsMark(r2, r0, r1)
            int r4 = r3.parent(r4)
            if (r4 < 0) goto L1e
            r5.add(r4)
        L1e:
            return
    }

    private final void updateDataIndex(int[] r4, int r5, int r6) {
            r3 = this;
            int r0 = r3.slotsGapStart
            int r1 = r3.slotsGapLen
            java.lang.Object[] r2 = r3.slots
            int r2 = r2.length
            int r6 = r3.dataIndexToDataAnchor(r6, r0, r1, r2)
            androidx.compose.runtime.SlotTableKt.access$updateDataAnchor(r4, r5, r6)
            return
    }

    private final void updateNodeOfGroup(int r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.groupIndexToAddress(r4)
            int[] r1 = r3.groups
            int r2 = r1.length
            if (r0 >= r2) goto L11
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$isNode(r1, r0)
            if (r1 == 0) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 != 0) goto L2c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Updating the node of a group at "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " that was not created with as a node group"
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r4)
        L2c:
            java.lang.Object[] r4 = r3.slots
            int[] r1 = r3.groups
            int r0 = r3.nodeIndex(r1, r0)
            int r0 = r3.dataIndexToDataAddress(r0)
            r4[r0] = r5
            return
    }

    public final void advanceBy(int r4) {
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 < 0) goto L6
            r2 = r0
            goto L7
        L6:
            r2 = r1
        L7:
            if (r2 != 0) goto Le
            java.lang.String r2 = "Cannot seek backwards"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r2)
        Le:
            int r2 = r3.insertCount
            if (r2 > 0) goto L14
            r2 = r0
            goto L15
        L14:
            r2 = r1
        L15:
            if (r2 != 0) goto L1c
            java.lang.String r2 = "Cannot call seek() while inserting"
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r2)
        L1c:
            if (r4 != 0) goto L1f
            return
        L1f:
            int r2 = r3.currentGroup
            int r2 = r2 + r4
            int r4 = r3.parent
            if (r2 < r4) goto L2b
            int r4 = r3.currentGroupEnd
            if (r2 > r4) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            if (r0 != 0) goto L54
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot seek outside the current group ("
            r4.<init>(r0)
            int r0 = r3.parent
            java.lang.StringBuilder r4 = r4.append(r0)
            r0 = 45
            java.lang.StringBuilder r4 = r4.append(r0)
            int r0 = r3.currentGroupEnd
            java.lang.StringBuilder r4 = r4.append(r0)
            r0 = 41
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r4)
        L54:
            r3.currentGroup = r2
            int[] r4 = r3.groups
            int r0 = r3.groupIndexToAddress(r2)
            int r4 = r3.dataIndex(r4, r0)
            r3.currentSlot = r4
            r3.currentSlotEnd = r4
            return
    }

    public final androidx.compose.runtime.Anchor anchor(int r5) {
            r4 = this;
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r4.anchors
            int r1 = r4.getSize$runtime_release()
            int r1 = androidx.compose.runtime.SlotTableKt.access$search(r0, r5, r1)
            if (r1 >= 0) goto L23
            androidx.compose.runtime.Anchor r2 = new androidx.compose.runtime.Anchor
            int r3 = r4.groupGapStart
            if (r5 > r3) goto L13
            goto L19
        L13:
            int r3 = r4.getSize$runtime_release()
            int r3 = r3 - r5
            int r5 = -r3
        L19:
            r2.<init>(r5)
            int r1 = r1 + 1
            int r5 = -r1
            r0.add(r5, r2)
            goto L2a
        L23:
            java.lang.Object r5 = r0.get(r1)
            r2 = r5
            androidx.compose.runtime.Anchor r2 = (androidx.compose.runtime.Anchor) r2
        L2a:
            return r2
    }

    public final int anchorIndex(androidx.compose.runtime.Anchor r2) {
            r1 = this;
            int r2 = r2.getLocation$runtime_release()
            if (r2 >= 0) goto Lb
            int r0 = r1.getSize$runtime_release()
            int r2 = r2 + r0
        Lb:
            return r2
    }

    public final void appendSlot(androidx.compose.runtime.Anchor r6, java.lang.Object r7) {
            r5 = this;
            int r0 = r5.insertCount
            r1 = 1
            if (r0 != 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Can only append a slot if not current inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Lf:
            int r0 = r5.currentSlot
            int r2 = r5.currentSlotEnd
            int r6 = r5.anchorIndex(r6)
            int[] r3 = r5.groups
            int r4 = r6 + 1
            int r4 = r5.groupIndexToAddress(r4)
            int r3 = r5.dataIndex(r3, r4)
            r5.currentSlot = r3
            r5.currentSlotEnd = r3
            r5.insertSlots(r1, r6)
            if (r0 < r3) goto L30
            int r0 = r0 + 1
            int r2 = r2 + 1
        L30:
            java.lang.Object[] r6 = r5.slots
            r6[r3] = r7
            r5.currentSlot = r0
            r5.currentSlotEnd = r2
            return
    }

    public final void bashCurrentGroup() {
            r3 = this;
            int[] r0 = r3.groups
            int r1 = r3.currentGroup
            r2 = -3
            androidx.compose.runtime.SlotTableKt.access$updateGroupKey(r0, r1, r2)
            return
    }

    public final void beginInsert() {
            r2 = this;
            int r0 = r2.insertCount
            int r1 = r0 + 1
            r2.insertCount = r1
            if (r0 != 0) goto Lb
            r2.saveCurrentGroupEnd()
        Lb:
            return
    }

    public final void close(boolean r11) {
            r10 = this;
            r0 = 1
            r10.closed = r0
            if (r11 == 0) goto L25
            androidx.compose.runtime.IntStack r11 = r10.startStack
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L25
            int r11 = r10.getSize$runtime_release()
            r10.moveGroupGapTo(r11)
            java.lang.Object[] r11 = r10.slots
            int r11 = r11.length
            int r0 = r10.slotsGapLen
            int r11 = r11 - r0
            int r0 = r10.groupGapStart
            r10.moveSlotGapTo(r11, r0)
            r10.clearSlotGap()
            r10.recalculateMarks()
        L25:
            androidx.compose.runtime.SlotTable r1 = r10.table
            int[] r3 = r10.groups
            int r4 = r10.groupGapStart
            java.lang.Object[] r5 = r10.slots
            int r6 = r10.slotsGapStart
            java.util.ArrayList<androidx.compose.runtime.Anchor> r7 = r10.anchors
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r8 = r10.sourceInformationMap
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r9 = r10.calledByMap
            r2 = r10
            r1.close$runtime_release(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public final int endGroup() {
            r12 = this;
            int r0 = r12.insertCount
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            int r3 = r12.currentGroup
            int r4 = r12.currentGroupEnd
            int r5 = r12.parent
            int r6 = r12.groupIndexToAddress(r5)
            int r7 = r12.nodeCount
            int r8 = r3 - r5
            int[] r9 = r12.groups
            boolean r9 = androidx.compose.runtime.SlotTableKt.access$isNode(r9, r6)
            if (r0 == 0) goto L7d
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableObjectList<java.lang.Object>> r0 = r12.deferredSlotWrites
            if (r0 == 0) goto L42
            java.lang.Object r3 = r0.get(r5)
            androidx.collection.MutableObjectList r3 = (androidx.collection.MutableObjectList) r3
            if (r3 == 0) goto L42
            androidx.collection.ObjectList r3 = (androidx.collection.ObjectList) r3
            java.lang.Object[] r4 = r3.content
            int r3 = r3._size
            r10 = r2
        L32:
            if (r10 >= r3) goto L3c
            r11 = r4[r10]
            r12.rawUpdate(r11)
            int r10 = r10 + 1
            goto L32
        L3c:
            java.lang.Object r0 = r0.remove(r5)
            androidx.collection.MutableObjectList r0 = (androidx.collection.MutableObjectList) r0
        L42:
            int[] r0 = r12.groups
            androidx.compose.runtime.SlotTableKt.access$updateGroupSize(r0, r6, r8)
            int[] r0 = r12.groups
            androidx.compose.runtime.SlotTableKt.access$updateNodeCount(r0, r6, r7)
            androidx.compose.runtime.IntStack r0 = r12.nodeCountStack
            int r0 = r0.pop()
            if (r9 == 0) goto L56
            r3 = r1
            goto L57
        L56:
            r3 = r7
        L57:
            int r0 = r0 + r3
            r12.nodeCount = r0
            int[] r0 = r12.groups
            int r0 = r12.parent(r0, r5)
            r12.parent = r0
            if (r0 >= 0) goto L69
            int r0 = r12.getSize$runtime_release()
            goto L6e
        L69:
            int r0 = r0 + r1
            int r0 = r12.groupIndexToAddress(r0)
        L6e:
            if (r0 >= 0) goto L71
            goto L77
        L71:
            int[] r1 = r12.groups
            int r2 = r12.dataIndex(r1, r0)
        L77:
            r12.currentSlot = r2
            r12.currentSlotEnd = r2
            goto L108
        L7d:
            if (r3 != r4) goto L80
            goto L81
        L80:
            r1 = r2
        L81:
            if (r1 != 0) goto L88
            java.lang.String r0 = "Expected to be at the end of a group"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L88:
            int[] r0 = r12.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r6)
            int[] r1 = r12.groups
            int r1 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r1, r6)
            int[] r3 = r12.groups
            androidx.compose.runtime.SlotTableKt.access$updateGroupSize(r3, r6, r8)
            int[] r3 = r12.groups
            androidx.compose.runtime.SlotTableKt.access$updateNodeCount(r3, r6, r7)
            androidx.compose.runtime.IntStack r3 = r12.startStack
            int r3 = r3.pop()
            r12.restoreCurrentGroupEnd()
            r12.parent = r3
            int[] r4 = r12.groups
            int r4 = r12.parent(r4, r5)
            androidx.compose.runtime.IntStack r5 = r12.nodeCountStack
            int r5 = r5.pop()
            r12.nodeCount = r5
            if (r4 != r3) goto Lc2
            if (r9 == 0) goto Lbc
            goto Lbe
        Lbc:
            int r2 = r7 - r1
        Lbe:
            int r5 = r5 + r2
            r12.nodeCount = r5
            goto L108
        Lc2:
            int r8 = r8 - r0
            if (r9 == 0) goto Lc7
            r0 = r2
            goto Lc9
        Lc7:
            int r0 = r7 - r1
        Lc9:
            if (r8 != 0) goto Lcd
            if (r0 == 0) goto L103
        Lcd:
            if (r4 == 0) goto L103
            if (r4 == r3) goto L103
            if (r0 != 0) goto Ld5
            if (r8 == 0) goto L103
        Ld5:
            int r1 = r12.groupIndexToAddress(r4)
            if (r8 == 0) goto Le7
            int[] r5 = r12.groups
            int r5 = androidx.compose.runtime.SlotTableKt.access$groupSize(r5, r1)
            int r5 = r5 + r8
            int[] r6 = r12.groups
            androidx.compose.runtime.SlotTableKt.access$updateGroupSize(r6, r1, r5)
        Le7:
            if (r0 == 0) goto Lf3
            int[] r5 = r12.groups
            int r6 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r5, r1)
            int r6 = r6 + r0
            androidx.compose.runtime.SlotTableKt.access$updateNodeCount(r5, r1, r6)
        Lf3:
            int[] r5 = r12.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$isNode(r5, r1)
            if (r1 == 0) goto Lfc
            r0 = r2
        Lfc:
            int[] r1 = r12.groups
            int r4 = r12.parent(r1, r4)
            goto Lcd
        L103:
            int r1 = r12.nodeCount
            int r1 = r1 + r0
            r12.nodeCount = r1
        L108:
            return r7
    }

    public final void endInsert() {
            r4 = this;
            int r0 = r4.insertCount
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "Unbalanced begin/end insert"
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        L10:
            int r0 = r4.insertCount
            int r0 = r0 + (-1)
            r4.insertCount = r0
            if (r0 != 0) goto L33
            androidx.compose.runtime.IntStack r0 = r4.nodeCountStack
            int r0 = r0.getSize()
            androidx.compose.runtime.IntStack r3 = r4.startStack
            int r3 = r3.getSize()
            if (r0 != r3) goto L27
            goto L28
        L27:
            r1 = r2
        L28:
            if (r1 != 0) goto L30
            java.lang.String r0 = "startGroup/endGroup mismatch while inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L30:
            r4.restoreCurrentGroupEnd()
        L33:
            return
    }

    public final void ensureStarted(int r5) {
            r4 = this;
            int r0 = r4.insertCount
            r1 = 1
            r2 = 0
            if (r0 > 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "Cannot call ensureStarted() while inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L10:
            int r0 = r4.parent
            if (r0 == r5) goto L4b
            if (r5 < r0) goto L1b
            int r3 = r4.currentGroupEnd
            if (r5 >= r3) goto L1b
            goto L1c
        L1b:
            r1 = r2
        L1c:
            if (r1 != 0) goto L3a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Started group at "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r2 = " must be a subgroup of the group at "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L3a:
            int r0 = r4.currentGroup
            int r1 = r4.currentSlot
            int r2 = r4.currentSlotEnd
            r4.currentGroup = r5
            r4.startGroup()
            r4.currentGroup = r0
            r4.currentSlot = r1
            r4.currentSlotEnd = r2
        L4b:
            return
    }

    public final void ensureStarted(androidx.compose.runtime.Anchor r1) {
            r0 = this;
            int r1 = r1.toIndexFor(r0)
            r0.ensureStarted(r1)
            return
    }

    public final void forAllData(int r5, kotlin.jvm.functions.Function2<? super java.lang.Integer, java.lang.Object, kotlin.Unit> r6) {
            r4 = this;
            int r5 = access$groupIndexToAddress(r4, r5)
            int[] r0 = access$getGroups$p(r4)
            int r5 = access$dataIndex(r4, r0, r5)
            int[] r0 = access$getGroups$p(r4)
            int r1 = r4.getCurrentGroup()
            int r2 = r4.getCurrentGroup()
            int r2 = r4.groupSize(r2)
            int r1 = r1 + r2
            int r1 = access$groupIndexToAddress(r4, r1)
            int r0 = access$dataIndex(r4, r0, r1)
        L25:
            if (r5 >= r0) goto L3b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = access$getSlots$p(r4)
            int r3 = access$dataIndexToDataAddress(r4, r5)
            r2 = r2[r3]
            r6.invoke(r1, r2)
            int r5 = r5 + 1
            goto L25
        L3b:
            return
    }

    public final void forEachData(int r6, kotlin.jvm.functions.Function2<? super java.lang.Integer, java.lang.Object, kotlin.Unit> r7) {
            r5 = this;
            int r0 = access$groupIndexToAddress(r5, r6)
            int[] r1 = access$getGroups$p(r5)
            int r0 = access$slotIndex(r5, r1, r0)
            int[] r1 = access$getGroups$p(r5)
            int r6 = r6 + 1
            int r6 = access$groupIndexToAddress(r5, r6)
            int r6 = access$dataIndex(r5, r1, r6)
            r1 = r0
        L1b:
            if (r1 >= r6) goto L33
            int r2 = r1 - r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r3 = access$getSlots$p(r5)
            int r4 = access$dataIndexToDataAddress(r5, r1)
            r3 = r3[r4]
            r7.invoke(r2, r3)
            int r1 = r1 + 1
            goto L1b
        L33:
            return
    }

    public final void forEachTailSlot(int r4, int r5, kotlin.jvm.functions.Function2<? super java.lang.Integer, java.lang.Object, kotlin.Unit> r6) {
            r3 = this;
            int r0 = r3.slotsStartIndex$runtime_release(r4)
            int r4 = r3.slotsEndIndex$runtime_release(r4)
            int r5 = r4 - r5
            int r5 = java.lang.Math.max(r0, r5)
        Le:
            if (r5 >= r4) goto L24
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r1 = access$getSlots$p(r3)
            int r2 = access$dataIndexToDataAddress(r3, r5)
            r1 = r1[r2]
            r6.invoke(r0, r1)
            int r5 = r5 + 1
            goto Le
        L24:
            return
    }

    public final boolean getClosed() {
            r1 = this;
            boolean r0 = r1.closed
            return r0
    }

    public final boolean getCollectingCalledInformation() {
            r1 = this;
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r0 = r1.calledByMap
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean getCollectingSourceInformation() {
            r1 = this;
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r1.sourceInformationMap
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final int getCurrentGroup() {
            r1 = this;
            int r0 = r1.currentGroup
            return r0
    }

    public final int getCurrentGroupEnd() {
            r1 = this;
            int r0 = r1.currentGroupEnd
            return r0
    }

    public final int getParent() {
            r1 = this;
            int r0 = r1.parent
            return r0
    }

    public final int getSize$runtime_release() {
            r2 = this;
            int r0 = r2.getCapacity()
            int r1 = r2.groupGapLen
            int r0 = r0 - r1
            return r0
    }

    public final int getSlotsSize() {
            r2 = this;
            java.lang.Object[] r0 = r2.slots
            int r0 = r0.length
            int r1 = r2.slotsGapLen
            int r0 = r0 - r1
            return r0
    }

    public final androidx.compose.runtime.SlotTable getTable$runtime_release() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.table
            return r0
    }

    public final java.lang.Object groupAux(int r3) {
            r2 = this;
            int r3 = r2.groupIndexToAddress(r3)
            int[] r0 = r2.groups
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$hasAux(r0, r3)
            if (r0 == 0) goto L17
            java.lang.Object[] r0 = r2.slots
            int[] r1 = r2.groups
            int r3 = r2.auxIndex(r1, r3)
            r3 = r0[r3]
            goto L1d
        L17:
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
        L1d:
            return r3
    }

    public final int groupKey(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = r1.groupIndexToAddress(r2)
            int r2 = androidx.compose.runtime.SlotTableKt.access$key(r0, r2)
            return r2
    }

    public final java.lang.Object groupObjectKey(int r3) {
            r2 = this;
            int r3 = r2.groupIndexToAddress(r3)
            int[] r0 = r2.groups
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$hasObjectKey(r0, r3)
            if (r0 == 0) goto L17
            java.lang.Object[] r0 = r2.slots
            int[] r1 = r2.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$objectKeyIndex(r1, r3)
            r3 = r0[r3]
            goto L18
        L17:
            r3 = 0
        L18:
            return r3
    }

    public final int groupSize(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = r1.groupIndexToAddress(r2)
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r2)
            return r2
    }

    public final java.util.Iterator<java.lang.Object> groupSlots() {
            r4 = this;
            int[] r0 = r4.groups
            int r1 = r4.currentGroup
            int r1 = r4.groupIndexToAddress(r1)
            int r0 = r4.dataIndex(r0, r1)
            int[] r1 = r4.groups
            int r2 = r4.currentGroup
            int r3 = r4.groupSize(r2)
            int r2 = r2 + r3
            int r2 = r4.groupIndexToAddress(r2)
            int r1 = r4.dataIndex(r1, r2)
            androidx.compose.runtime.SlotWriter$groupSlots$1 r2 = new androidx.compose.runtime.SlotWriter$groupSlots$1
            r2.<init>(r0, r1, r4)
            java.util.Iterator r2 = (java.util.Iterator) r2
            return r2
    }

    public final boolean indexInCurrentGroup(int r2) {
            r1 = this;
            int r0 = r1.currentGroup
            boolean r2 = r1.indexInGroup(r2, r0)
            return r2
    }

    public final boolean indexInGroup(int r5, int r6) {
            r4 = this;
            int r0 = r4.parent
            r1 = 0
            if (r6 != r0) goto L8
            int r0 = r4.currentGroupEnd
            goto L32
        L8:
            androidx.compose.runtime.IntStack r0 = r4.startStack
            int r0 = r0.peekOr(r1)
            if (r6 <= r0) goto L16
            int r0 = r4.groupSize(r6)
        L14:
            int r0 = r0 + r6
            goto L32
        L16:
            androidx.compose.runtime.IntStack r0 = r4.startStack
            int r0 = r0.indexOf(r6)
            if (r0 >= 0) goto L23
            int r0 = r4.groupSize(r6)
            goto L14
        L23:
            int r2 = r4.getCapacity()
            int r3 = r4.groupGapLen
            int r2 = r2 - r3
            androidx.compose.runtime.IntStack r3 = r4.endStack
            int r0 = r3.peek(r0)
            int r0 = r2 - r0
        L32:
            if (r5 <= r6) goto L37
            if (r5 >= r0) goto L37
            r1 = 1
        L37:
            return r1
    }

    public final boolean indexInParent(int r3) {
            r2 = this;
            int r0 = r2.parent
            if (r3 <= r0) goto L8
            int r1 = r2.currentGroupEnd
            if (r3 < r1) goto Lc
        L8:
            if (r0 != 0) goto Le
            if (r3 != 0) goto Le
        Lc:
            r3 = 1
            goto Lf
        Le:
            r3 = 0
        Lf:
            return r3
    }

    public final void insertAux(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.insertCount
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "Cannot insert auxiliary data when not inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L10:
            int r0 = r6.parent
            int r3 = r6.groupIndexToAddress(r0)
            int[] r4 = r6.groups
            boolean r4 = androidx.compose.runtime.SlotTableKt.access$hasAux(r4, r3)
            if (r4 == 0) goto L23
            java.lang.String r4 = "Group already has auxiliary data"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r4)
        L23:
            r6.insertSlots(r2, r0)
            int[] r0 = r6.groups
            int r0 = r6.auxIndex(r0, r3)
            int r4 = r6.dataIndexToDataAddress(r0)
            int r5 = r6.currentSlot
            if (r5 <= r0) goto L54
            int r5 = r5 - r0
            r0 = 3
            if (r5 >= r0) goto L39
            r1 = r2
        L39:
            if (r1 != 0) goto L40
            java.lang.String r0 = "Moving more than two slot not supported"
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        L40:
            if (r5 <= r2) goto L4c
            java.lang.Object[] r0 = r6.slots
            int r1 = r4 + 2
            int r5 = r4 + 1
            r5 = r0[r5]
            r0[r1] = r5
        L4c:
            java.lang.Object[] r0 = r6.slots
            int r1 = r4 + 1
            r5 = r0[r4]
            r0[r1] = r5
        L54:
            int[] r0 = r6.groups
            androidx.compose.runtime.SlotTableKt.access$addAux(r0, r3)
            java.lang.Object[] r0 = r6.slots
            r0[r4] = r7
            int r7 = r6.currentSlot
            int r7 = r7 + r2
            r6.currentSlot = r7
            return
    }

    public final boolean isGroupEnd() {
            r2 = this;
            int r0 = r2.currentGroup
            int r1 = r2.currentGroupEnd
            if (r0 != r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean isNode() {
            r2 = this;
            int r0 = r2.currentGroup
            int r1 = r2.currentGroupEnd
            if (r0 >= r1) goto L14
            int[] r1 = r2.groups
            int r0 = r2.groupIndexToAddress(r0)
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$isNode(r1, r0)
            if (r0 == 0) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            return r0
    }

    public final boolean isNode(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = r1.groupIndexToAddress(r2)
            boolean r2 = androidx.compose.runtime.SlotTableKt.access$isNode(r0, r2)
            return r2
    }

    public final void markGroup(int r4) {
            r3 = this;
            int r0 = r3.groupIndexToAddress(r4)
            int[] r1 = r3.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$hasMark(r1, r0)
            if (r1 != 0) goto L21
            int[] r1 = r3.groups
            r2 = 1
            androidx.compose.runtime.SlotTableKt.access$updateMark(r1, r0, r2)
            int[] r1 = r3.groups
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$containsMark(r1, r0)
            if (r0 != 0) goto L21
            int r4 = r3.parent(r4)
            r3.updateContainsMark(r4)
        L21:
            return
    }

    public final java.util.List<androidx.compose.runtime.Anchor> moveFrom(androidx.compose.runtime.SlotTable r13, int r14, boolean r15) {
            r12 = this;
            int r0 = r12.insertCount
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            if (r14 != 0) goto L73
            int r0 = r12.currentGroup
            if (r0 != 0) goto L73
            androidx.compose.runtime.SlotTable r0 = r12.table
            int r0 = r0.getGroupsSize()
            if (r0 != 0) goto L73
            int[] r0 = r13.getGroups()
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r14)
            int r3 = r13.getGroupsSize()
            if (r0 != r3) goto L73
            int[] r5 = r12.groups
            java.lang.Object[] r7 = r12.slots
            java.util.ArrayList<androidx.compose.runtime.Anchor> r9 = r12.anchors
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r10 = r12.sourceInformationMap
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r11 = r12.calledByMap
            int[] r14 = r13.getGroups()
            int r15 = r13.getGroupsSize()
            java.lang.Object[] r0 = r13.getSlots()
            int r1 = r13.getSlotsSize()
            java.util.HashMap r2 = r13.getSourceInformationMap$runtime_release()
            androidx.collection.MutableIntObjectMap r3 = r13.getCalledByMap$runtime_release()
            r12.groups = r14
            r12.slots = r0
            java.util.ArrayList r4 = r13.getAnchors$runtime_release()
            r12.anchors = r4
            r12.groupGapStart = r15
            int r14 = r14.length
            int r14 = r14 / 5
            int r14 = r14 - r15
            r12.groupGapLen = r14
            r12.slotsGapStart = r1
            int r14 = r0.length
            int r14 = r14 - r1
            r12.slotsGapLen = r14
            r12.slotsGapOwner = r15
            r12.sourceInformationMap = r2
            r12.calledByMap = r3
            r6 = 0
            r8 = 0
            r4 = r13
            r4.setTo$runtime_release(r5, r6, r7, r8, r9, r10, r11)
            java.util.ArrayList<androidx.compose.runtime.Anchor> r13 = r12.anchors
            java.util.List r13 = (java.util.List) r13
            return r13
        L73:
            androidx.compose.runtime.SlotWriter r13 = r13.openWriter()
            androidx.compose.runtime.SlotWriter$Companion r3 = androidx.compose.runtime.SlotWriter.Companion     // Catch: java.lang.Throwable -> L87
            r7 = 1
            r8 = 1
            r4 = r13
            r5 = r14
            r6 = r12
            r9 = r15
            java.util.List r14 = androidx.compose.runtime.SlotWriter.Companion.access$moveGroup(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L87
            r13.close(r1)
            return r14
        L87:
            r14 = move-exception
            r13.close(r2)
            throw r14
    }

    public final void moveGroup(int r18) {
            r17 = this;
            r0 = r17
            int r1 = r0.insertCount
            r2 = 0
            r3 = 1
            if (r1 != 0) goto La
            r1 = r3
            goto Lb
        La:
            r1 = r2
        Lb:
            if (r1 != 0) goto L12
            java.lang.String r1 = "Cannot move a group while inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r1)
        L12:
            if (r18 < 0) goto L16
            r1 = r3
            goto L17
        L16:
            r1 = r2
        L17:
            java.lang.String r4 = "Parameter offset is out of bounds"
            if (r1 != 0) goto L1e
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r4)
        L1e:
            if (r18 != 0) goto L21
            return
        L21:
            int r1 = r0.currentGroup
            int r5 = r0.parent
            int r6 = r0.currentGroupEnd
            r7 = r18
            r8 = r1
        L2a:
            if (r7 <= 0) goto L44
            int[] r9 = r0.groups
            int r10 = r0.groupIndexToAddress(r8)
            int r9 = androidx.compose.runtime.SlotTableKt.access$groupSize(r9, r10)
            int r8 = r8 + r9
            if (r8 > r6) goto L3b
            r9 = r3
            goto L3c
        L3b:
            r9 = r2
        L3c:
            if (r9 != 0) goto L41
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r4)
        L41:
            int r7 = r7 + (-1)
            goto L2a
        L44:
            int[] r4 = r0.groups
            int r6 = r0.groupIndexToAddress(r8)
            int r4 = androidx.compose.runtime.SlotTableKt.access$groupSize(r4, r6)
            int[] r6 = r0.groups
            int r7 = r0.currentGroup
            int r7 = r0.groupIndexToAddress(r7)
            int r6 = r0.dataIndex(r6, r7)
            int[] r7 = r0.groups
            int r9 = r0.groupIndexToAddress(r8)
            int r7 = r0.dataIndex(r7, r9)
            int[] r9 = r0.groups
            int r8 = r8 + r4
            int r10 = r0.groupIndexToAddress(r8)
            int r9 = r0.dataIndex(r9, r10)
            int r10 = r9 - r7
            int r11 = r0.currentGroup
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r11, r2)
            r0.insertSlots(r10, r11)
            r0.insertGroups(r4)
            int[] r11 = r0.groups
            int r12 = r0.groupIndexToAddress(r8)
            int r12 = r12 * 5
            int r13 = r0.groupIndexToAddress(r1)
            int r13 = r13 * 5
            int r14 = r4 * 5
            int r14 = r14 + r12
            kotlin.collections.ArraysKt.copyInto(r11, r11, r13, r12, r14)
            if (r10 <= 0) goto La4
            java.lang.Object[] r12 = r0.slots
            int r13 = r7 + r10
            int r13 = r0.dataIndexToDataAddress(r13)
            int r9 = r9 + r10
            int r9 = r0.dataIndexToDataAddress(r9)
            kotlin.collections.ArraysKt.copyInto(r12, r12, r6, r13, r9)
        La4:
            int r7 = r7 + r10
            int r6 = r7 - r6
            int r9 = r0.slotsGapStart
            int r12 = r0.slotsGapLen
            java.lang.Object[] r13 = r0.slots
            int r13 = r13.length
            int r14 = r0.slotsGapOwner
            int r15 = r1 + r4
            r2 = r1
        Lb3:
            if (r2 >= r15) goto Ld8
            int r3 = r0.groupIndexToAddress(r2)
            int r16 = r0.dataIndex(r11, r3)
            r18 = r9
            int r9 = r16 - r6
            r16 = r6
            if (r14 >= r3) goto Lc7
            r6 = 0
            goto Lc9
        Lc7:
            r6 = r18
        Lc9:
            int r6 = r0.dataIndexToDataAnchor(r9, r6, r12, r13)
            r0.updateDataIndex(r11, r3, r6)
            int r2 = r2 + 1
            r9 = r18
            r6 = r16
            r3 = 1
            goto Lb3
        Ld8:
            r0.moveAnchors(r8, r1, r4)
            boolean r2 = r0.removeGroups(r8, r4)
            if (r2 == 0) goto Le6
            java.lang.String r2 = "Unexpectedly removed anchors"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r2)
        Le6:
            int r2 = r0.currentGroupEnd
            r0.fixParentAnchorsFor(r5, r2, r1)
            if (r10 <= 0) goto Lf2
            r1 = 1
            int r8 = r8 - r1
            r0.removeSlots(r7, r10, r8)
        Lf2:
            return
    }

    public final java.util.List<androidx.compose.runtime.Anchor> moveIntoGroupFrom(int r17, androidx.compose.runtime.SlotTable r18, int r19) {
            r16 = this;
            r10 = r16
            int r0 = r10.insertCount
            r11 = 0
            r12 = 1
            if (r0 > 0) goto L14
            int r0 = r10.currentGroup
            int r0 = r0 + r17
            int r0 = r10.groupSize(r0)
            if (r0 != r12) goto L14
            r0 = r12
            goto L15
        L14:
            r0 = r11
        L15:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            int r0 = r10.currentGroup
            int r13 = r10.currentSlot
            int r14 = r10.currentSlotEnd
            r16.advanceBy(r17)
            r16.startGroup()
            r16.beginInsert()
            androidx.compose.runtime.SlotWriter r15 = r18.openWriter()
            androidx.compose.runtime.SlotWriter$Companion r1 = androidx.compose.runtime.SlotWriter.Companion     // Catch: java.lang.Throwable -> L4c
            r8 = 32
            r9 = 0
            r5 = 0
            r6 = 1
            r7 = 0
            r2 = r15
            r3 = r19
            r4 = r16
            java.util.List r1 = androidx.compose.runtime.SlotWriter.Companion.moveGroup$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4c
            r15.close(r12)
            r16.endInsert()
            r16.endGroup()
            r10.currentGroup = r0
            r10.currentSlot = r13
            r10.currentSlotEnd = r14
            return r1
        L4c:
            r0 = move-exception
            r15.close(r11)
            throw r0
    }

    public final java.util.List<androidx.compose.runtime.Anchor> moveTo(androidx.compose.runtime.Anchor r17, int r18, androidx.compose.runtime.SlotWriter r19) {
            r16 = this;
            r9 = r16
            r3 = r19
            int r0 = r3.insertCount
            r10 = 1
            r11 = 0
            if (r0 <= 0) goto Lc
            r0 = r10
            goto Ld
        Lc:
            r0 = r11
        Ld:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            int r0 = r9.insertCount
            if (r0 != 0) goto L16
            r0 = r10
            goto L17
        L16:
            r0 = r11
        L17:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            boolean r0 = r17.getValid()
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            int r0 = r16.anchorIndex(r17)
            int r2 = r0 + r18
            int r12 = r9.currentGroup
            if (r12 > r2) goto L31
            int r0 = r9.currentGroupEnd
            if (r2 >= r0) goto L31
            r0 = r10
            goto L32
        L31:
            r0 = r11
        L32:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            int r13 = r9.parent(r2)
            int r14 = r9.groupSize(r2)
            boolean r0 = r9.isNode(r2)
            if (r0 == 0) goto L45
            r15 = r10
            goto L4a
        L45:
            int r0 = r9.nodeCount(r2)
            r15 = r0
        L4a:
            androidx.compose.runtime.SlotWriter$Companion r0 = androidx.compose.runtime.SlotWriter.Companion
            r7 = 32
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r16
            r3 = r19
            java.util.List r0 = androidx.compose.runtime.SlotWriter.Companion.moveGroup$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r9.updateContainsMark(r13)
            if (r15 <= 0) goto L61
            r1 = r10
            goto L62
        L61:
            r1 = r11
        L62:
            if (r13 < r12) goto L8d
            int r2 = r9.groupIndexToAddress(r13)
            int[] r3 = r9.groups
            int r4 = androidx.compose.runtime.SlotTableKt.access$groupSize(r3, r2)
            int r4 = r4 - r14
            androidx.compose.runtime.SlotTableKt.access$updateGroupSize(r3, r2, r4)
            if (r1 == 0) goto L88
            int[] r3 = r9.groups
            boolean r3 = androidx.compose.runtime.SlotTableKt.access$isNode(r3, r2)
            if (r3 == 0) goto L7e
            r1 = r11
            goto L88
        L7e:
            int[] r3 = r9.groups
            int r4 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r3, r2)
            int r4 = r4 - r15
            androidx.compose.runtime.SlotTableKt.access$updateNodeCount(r3, r2, r4)
        L88:
            int r13 = r9.parent(r13)
            goto L62
        L8d:
            if (r1 == 0) goto L9d
            int r1 = r9.nodeCount
            if (r1 < r15) goto L94
            goto L95
        L94:
            r10 = r11
        L95:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r10)
            int r1 = r9.nodeCount
            int r1 = r1 - r15
            r9.nodeCount = r1
        L9d:
            return r0
    }

    public final java.lang.Object node(int r3) {
            r2 = this;
            int r3 = r2.groupIndexToAddress(r3)
            int[] r0 = r2.groups
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$isNode(r0, r3)
            if (r0 == 0) goto L1b
            java.lang.Object[] r0 = r2.slots
            int[] r1 = r2.groups
            int r3 = r2.nodeIndex(r1, r3)
            int r3 = r2.dataIndexToDataAddress(r3)
            r3 = r0[r3]
            goto L1c
        L1b:
            r3 = 0
        L1c:
            return r3
    }

    public final java.lang.Object node(androidx.compose.runtime.Anchor r1) {
            r0 = this;
            int r1 = r1.toIndexFor(r0)
            java.lang.Object r1 = r0.node(r1)
            return r1
    }

    public final int nodeCount(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = r1.groupIndexToAddress(r2)
            int r2 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r0, r2)
            return r2
    }

    public final int parent(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = r1.parent(r0, r2)
            return r2
    }

    public final int parent(androidx.compose.runtime.Anchor r2) {
            r1 = this;
            boolean r0 = r2.getValid()
            if (r0 == 0) goto L11
            int[] r0 = r1.groups
            int r2 = r1.anchorIndex(r2)
            int r2 = r1.parent(r0, r2)
            goto L12
        L11:
            r2 = -1
        L12:
            return r2
    }

    public final void recordGroupSourceInformation(java.lang.String r2) {
            r1 = this;
            int r0 = r1.insertCount
            if (r0 <= 0) goto L9
            int r0 = r1.parent
            r1.groupSourceInformationFor(r0, r2)
        L9:
            return
    }

    public final void recordGrouplessCallSourceInformationEnd() {
            r2 = this;
            int r0 = r2.insertCount
            if (r0 <= 0) goto L14
            int r0 = r2.parent
            r1 = 0
            androidx.compose.runtime.GroupSourceInformation r0 = r2.groupSourceInformationFor(r0, r1)
            if (r0 == 0) goto L14
            int r1 = r2.getCurrentGroupSlotIndex()
            r0.endGrouplessCall(r1)
        L14:
            return
    }

    public final void recordGrouplessCallSourceInformationStart(int r3, java.lang.String r4) {
            r2 = this;
            int r0 = r2.insertCount
            if (r0 <= 0) goto L21
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r0 = r2.calledByMap
            if (r0 == 0) goto L11
            int r1 = r2.parent
            int r1 = r2.groupKey(r1)
            androidx.compose.runtime.SlotTableKt.access$add(r0, r3, r1)
        L11:
            int r0 = r2.parent
            r1 = 0
            androidx.compose.runtime.GroupSourceInformation r0 = r2.groupSourceInformationFor(r0, r1)
            if (r0 == 0) goto L21
            int r1 = r2.getCurrentGroupSlotIndex()
            r0.startGrouplessCall(r3, r4, r1)
        L21:
            return
    }

    public final boolean removeGroup() {
            r7 = this;
            int r0 = r7.insertCount
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 != 0) goto Le
            java.lang.String r0 = "Cannot remove group while inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Le:
            int r0 = r7.currentGroup
            int r1 = r7.currentSlot
            int[] r2 = r7.groups
            int r3 = r7.groupIndexToAddress(r0)
            int r2 = r7.dataIndex(r2, r3)
            int r3 = r7.skipGroup()
            int r4 = r7.parent
            androidx.compose.runtime.GroupSourceInformation r4 = r7.sourceInformationOf(r4)
            if (r4 == 0) goto L31
            androidx.compose.runtime.Anchor r5 = r7.tryAnchor$runtime_release(r0)
            if (r5 == 0) goto L31
            r4.removeAnchor(r5)
        L31:
            androidx.compose.runtime.PrioritySet r4 = r7.pendingRecalculateMarks
            if (r4 == 0) goto L45
        L35:
            boolean r5 = r4.isNotEmpty()
            if (r5 == 0) goto L45
            int r5 = r4.peek()
            if (r5 < r0) goto L45
            r4.takeMax()
            goto L35
        L45:
            int r4 = r7.currentGroup
            int r4 = r4 - r0
            boolean r4 = r7.removeGroups(r0, r4)
            int r5 = r7.currentSlot
            int r5 = r5 - r2
            int r6 = r0 + (-1)
            r7.removeSlots(r2, r5, r6)
            r7.currentGroup = r0
            r7.currentSlot = r1
            int r0 = r7.nodeCount
            int r0 = r0 - r3
            r7.nodeCount = r0
            return r4
    }

    public final void reset() {
            r3 = this;
            int r0 = r3.insertCount
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot reset when inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Lf:
            r3.recalculateMarks()
            r3.currentGroup = r1
            int r0 = r3.getCapacity()
            int r2 = r3.groupGapLen
            int r0 = r0 - r2
            r3.currentGroupEnd = r0
            r3.currentSlot = r1
            r3.currentSlotEnd = r1
            r3.nodeCount = r1
            return
    }

    public final void seek(androidx.compose.runtime.Anchor r2) {
            r1 = this;
            int r2 = r2.toIndexFor(r1)
            int r0 = r1.currentGroup
            int r2 = r2 - r0
            r1.advanceBy(r2)
            return
    }

    public final java.lang.Object set(int r2, int r3, java.lang.Object r4) {
            r1 = this;
            int r2 = r1.slotIndexOfGroupSlotIndex(r2, r3)
            int r2 = r1.dataIndexToDataAddress(r2)
            java.lang.Object[] r3 = r1.slots
            r0 = r3[r2]
            r3[r2] = r4
            return r0
    }

    public final java.lang.Object set(int r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.currentGroup
            java.lang.Object r2 = r1.set(r0, r2, r3)
            return r2
    }

    public final void set(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.currentSlot
            int r1 = r3.currentSlotEnd
            r2 = 1
            if (r0 > r1) goto L9
            r0 = r2
            goto La
        L9:
            r0 = 0
        La:
            if (r0 != 0) goto L11
            java.lang.String r0 = "Writing to an invalid slot"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L11:
            java.lang.Object[] r0 = r3.slots
            int r1 = r3.currentSlot
            int r1 = r1 - r2
            int r1 = r3.dataIndexToDataAddress(r1)
            r0[r1] = r4
            return
    }

    public final java.lang.Object skip() {
            r3 = this;
            int r0 = r3.insertCount
            if (r0 <= 0) goto La
            int r0 = r3.parent
            r1 = 1
            r3.insertSlots(r1, r0)
        La:
            java.lang.Object[] r0 = r3.slots
            int r1 = r3.currentSlot
            int r2 = r1 + 1
            r3.currentSlot = r2
            int r1 = r3.dataIndexToDataAddress(r1)
            r0 = r0[r1]
            return r0
    }

    public final int skipGroup() {
            r3 = this;
            int r0 = r3.currentGroup
            int r0 = r3.groupIndexToAddress(r0)
            int r1 = r3.currentGroup
            int[] r2 = r3.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupSize(r2, r0)
            int r1 = r1 + r2
            r3.currentGroup = r1
            int[] r2 = r3.groups
            int r1 = r3.groupIndexToAddress(r1)
            int r1 = r3.dataIndex(r2, r1)
            r3.currentSlot = r1
            int[] r1 = r3.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$isNode(r1, r0)
            if (r1 == 0) goto L27
            r0 = 1
            goto L2d
        L27:
            int[] r1 = r3.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r1, r0)
        L2d:
            return r0
    }

    public final void skipToGroupEnd() {
            r2 = this;
            int r0 = r2.currentGroupEnd
            r2.currentGroup = r0
            int[] r1 = r2.groups
            int r0 = r2.groupIndexToAddress(r0)
            int r0 = r2.dataIndex(r1, r0)
            r2.currentSlot = r0
            return
    }

    public final java.lang.Object slot(int r3, int r4) {
            r2 = this;
            int r0 = r2.groupIndexToAddress(r3)
            int[] r1 = r2.groups
            int r0 = r2.slotIndex(r1, r0)
            int[] r1 = r2.groups
            int r3 = r3 + 1
            int r3 = r2.groupIndexToAddress(r3)
            int r3 = r2.dataIndex(r1, r3)
            int r4 = r4 + r0
            if (r0 > r4) goto L24
            if (r4 >= r3) goto L24
            int r3 = r2.dataIndexToDataAddress(r4)
            java.lang.Object[] r4 = r2.slots
            r3 = r4[r3]
            return r3
        L24:
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            return r3
    }

    public final java.lang.Object slot(androidx.compose.runtime.Anchor r1, int r2) {
            r0 = this;
            int r1 = r0.anchorIndex(r1)
            java.lang.Object r1 = r0.slot(r1, r2)
            return r1
    }

    public final int slotIndexOfGroupSlotIndex(int r4, int r5) {
            r3 = this;
            int r0 = r3.groupIndexToAddress(r4)
            int[] r1 = r3.groups
            int r0 = r3.slotIndex(r1, r0)
            int[] r1 = r3.groups
            int r2 = r4 + 1
            int r2 = r3.groupIndexToAddress(r2)
            int r1 = r3.dataIndex(r1, r2)
            int r2 = r0 + r5
            if (r2 < r0) goto L1e
            if (r2 >= r1) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 != 0) goto L3d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Write to an invalid slot index "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r0 = " for group "
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r4)
        L3d:
            return r2
    }

    public final int slotsEndAllIndex$runtime_release(int r3) {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.groupSize(r3)
            int r3 = r3 + r1
            int r3 = r2.groupIndexToAddress(r3)
            int r3 = r2.dataIndex(r0, r3)
            return r3
    }

    public final int slotsEndIndex$runtime_release(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = r2 + 1
            int r2 = r1.groupIndexToAddress(r2)
            int r2 = r1.dataIndex(r0, r2)
            return r2
    }

    public final int slotsStartIndex$runtime_release(int r2) {
            r1 = this;
            int[] r0 = r1.groups
            int r2 = r1.groupIndexToAddress(r2)
            int r2 = r1.slotIndex(r0, r2)
            return r2
    }

    public final void startData(int r3, java.lang.Object r4) {
            r2 = this;
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            r1 = 0
            r2.startGroup(r3, r0, r1, r4)
            return
    }

    public final void startData(int r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            r0 = 0
            r1.startGroup(r2, r3, r0, r4)
            return
    }

    public final void startGroup() {
            r3 = this;
            int r0 = r3.insertCount
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Key must be supplied when inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Lf:
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r3.startGroup(r1, r0, r1, r2)
            return
    }

    public final void startGroup(int r4) {
            r3 = this;
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            r2 = 0
            r3.startGroup(r4, r0, r2, r1)
            return
    }

    public final void startGroup(int r3, java.lang.Object r4) {
            r2 = this;
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            r1 = 0
            r2.startGroup(r3, r4, r1, r0)
            return
    }

    public final void startNode(int r3, java.lang.Object r4) {
            r2 = this;
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            r1 = 1
            r2.startGroup(r3, r4, r1, r0)
            return
    }

    public final void startNode(int r2, java.lang.Object r3, java.lang.Object r4) {
            r1 = this;
            r0 = 1
            r1.startGroup(r2, r3, r0, r4)
            return
    }

    public final java.lang.String toDebugString() {
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r9.toString()
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = "append(value)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r3 = 10
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r4 = "append('\\n')"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "  parent:    "
            r1.<init>(r5)
            int r5 = r9.parent
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r1 = r0.append(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "  current:   "
            r1.<init>(r5)
            int r5 = r9.currentGroup
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r1 = r0.append(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "  group gap: "
            r1.<init>(r5)
            int r5 = r9.groupGapStart
            java.lang.StringBuilder r1 = r1.append(r5)
            r5 = 45
            java.lang.StringBuilder r1 = r1.append(r5)
            int r6 = r9.groupGapStart
            int r7 = r9.groupGapLen
            int r6 = r6 + r7
            java.lang.StringBuilder r1 = r1.append(r6)
            r6 = 40
            java.lang.StringBuilder r1 = r1.append(r6)
            int r7 = r9.groupGapLen
            java.lang.StringBuilder r1 = r1.append(r7)
            r7 = 41
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r1 = r0.append(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r8 = "  slots gap: "
            r1.<init>(r8)
            int r8 = r9.slotsGapStart
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.StringBuilder r1 = r1.append(r5)
            int r5 = r9.slotsGapStart
            int r8 = r9.slotsGapLen
            int r5 = r5 + r8
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.StringBuilder r1 = r1.append(r6)
            int r5 = r9.slotsGapLen
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r1 = r0.append(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "  gap owner: "
            r1.<init>(r5)
            int r5 = r9.slotsGapOwner
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r1 = r0.append(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            int r1 = r9.getSize$runtime_release()
            r2 = 0
        Lf9:
            if (r2 >= r1) goto L104
            r9.groupAsString(r0, r2)
            r0.append(r3)
            int r2 = r2 + 1
            goto Lf9
        L104:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SlotWriter(current = "
            r0.<init>(r1)
            int r1 = r3.currentGroup
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " end="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.currentGroupEnd
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " size = "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.getSize$runtime_release()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " gap="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.groupGapStart
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 45
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.groupGapStart
            int r2 = r3.groupGapLen
            int r1 = r1 + r2
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final void trimTailSlots(int r7) {
            r6 = this;
            r0 = 0
            r1 = 1
            if (r7 <= 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r2)
            int r2 = r6.parent
            int[] r3 = r6.groups
            int r4 = r6.groupIndexToAddress(r2)
            int r3 = r6.slotIndex(r3, r4)
            int[] r4 = r6.groups
            int r5 = r2 + 1
            int r5 = r6.groupIndexToAddress(r5)
            int r4 = r6.dataIndex(r4, r5)
            int r4 = r4 - r7
            if (r4 < r3) goto L26
            r0 = r1
        L26:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            r6.removeSlots(r4, r7, r2)
            int r0 = r6.currentSlot
            if (r0 < r3) goto L33
            int r0 = r0 - r7
            r6.currentSlot = r0
        L33:
            return
    }

    public final androidx.compose.runtime.Anchor tryAnchor$runtime_release(int r3) {
            r2 = this;
            if (r3 < 0) goto L13
            int r0 = r2.getSize$runtime_release()
            if (r3 >= r0) goto L13
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r2.anchors
            int r1 = r2.getSize$runtime_release()
            androidx.compose.runtime.Anchor r3 = androidx.compose.runtime.SlotTableKt.access$find(r0, r3, r1)
            goto L14
        L13:
            r3 = 0
        L14:
            return r3
    }

    public final java.lang.Object update(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.insertCount
            if (r0 <= 0) goto L34
            int r0 = r6.currentSlot
            int r1 = r6.slotsGapStart
            if (r0 == r1) goto L34
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableObjectList<java.lang.Object>> r0 = r6.deferredSlotWrites
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L16
            androidx.collection.MutableIntObjectMap r0 = new androidx.collection.MutableIntObjectMap
            r0.<init>(r3, r2, r1)
        L16:
            r6.deferredSlotWrites = r0
            int r4 = r6.parent
            java.lang.Object r5 = r0.get(r4)
            if (r5 != 0) goto L28
            androidx.collection.MutableObjectList r5 = new androidx.collection.MutableObjectList
            r5.<init>(r3, r2, r1)
            r0.set(r4, r5)
        L28:
            androidx.collection.MutableObjectList r5 = (androidx.collection.MutableObjectList) r5
            r5.add(r7)
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            return r7
        L34:
            java.lang.Object r7 = r6.rawUpdate(r7)
            return r7
    }

    public final void updateAux(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.currentGroup
            int r0 = r3.groupIndexToAddress(r0)
            int[] r1 = r3.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$hasAux(r1, r0)
            if (r1 != 0) goto L13
            java.lang.String r1 = "Updating the data of a group that was not created with a data slot"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r1)
        L13:
            java.lang.Object[] r1 = r3.slots
            int[] r2 = r3.groups
            int r0 = r3.auxIndex(r2, r0)
            int r0 = r3.dataIndexToDataAddress(r0)
            r1[r0] = r4
            return
    }

    public final void updateNode(androidx.compose.runtime.Anchor r1, java.lang.Object r2) {
            r0 = this;
            int r1 = r1.toIndexFor(r0)
            r0.updateNodeOfGroup(r1, r2)
            return
    }

    public final void updateNode(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.currentGroup
            r1.updateNodeOfGroup(r0, r2)
            return
    }

    public final void updateParentNode(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.parent
            r1.updateNodeOfGroup(r0, r2)
            return
    }

    public final void updateToTableMaps() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.table
            java.util.HashMap r0 = r0.getSourceInformationMap$runtime_release()
            r1.sourceInformationMap = r0
            androidx.compose.runtime.SlotTable r0 = r1.table
            androidx.collection.MutableIntObjectMap r0 = r0.getCalledByMap$runtime_release()
            r1.calledByMap = r0
            return
    }

    public final void verifyDataAnchors$runtime_release() {
            r12 = this;
            int r0 = r12.slotsGapOwner
            java.lang.Object[] r1 = r12.slots
            int r1 = r1.length
            int r2 = r12.slotsGapLen
            int r1 = r1 - r2
            int r2 = r12.getSize$runtime_release()
            r3 = 0
            r4 = r3
            r5 = r4
            r6 = r5
        L10:
            if (r4 >= r2) goto La0
            int r7 = r12.groupIndexToAddress(r4)
            int[] r8 = r12.groups
            int r8 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r8, r7)
            int[] r9 = r12.groups
            int r7 = r12.dataIndex(r9, r7)
            r9 = 1
            if (r7 < r5) goto L27
            r10 = r9
            goto L28
        L27:
            r10 = r3
        L28:
            if (r10 != 0) goto L50
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Data index out of order at "
            r10.<init>(r11)
            java.lang.StringBuilder r10 = r10.append(r4)
            java.lang.String r11 = ", previous = "
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.StringBuilder r5 = r10.append(r5)
            java.lang.String r10 = ", current = "
            java.lang.StringBuilder r5 = r5.append(r10)
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        L50:
            if (r7 > r1) goto L54
            r5 = r9
            goto L55
        L54:
            r5 = r3
        L55:
            if (r5 != 0) goto L73
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r10 = "Data index, "
            r5.<init>(r10)
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.String r10 = ", out of bound at "
            java.lang.StringBuilder r5 = r5.append(r10)
            java.lang.StringBuilder r5 = r5.append(r4)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        L73:
            if (r8 >= 0) goto L9b
            if (r6 != 0) goto L9b
            if (r0 != r4) goto L7b
            r5 = r9
            goto L7c
        L7b:
            r5 = r3
        L7c:
            if (r5 != 0) goto L9a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Expected the slot gap owner to be "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r6 = " found gap at "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r4)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        L9a:
            r6 = r9
        L9b:
            int r4 = r4 + 1
            r5 = r7
            goto L10
        La0:
            return
    }

    public final void verifyParentAnchors$runtime_release() {
            r9 = this;
            int r0 = r9.groupGapStart
            int r1 = r9.groupGapLen
            int r2 = r9.getCapacity()
            r3 = 0
            r4 = r3
        La:
            java.lang.String r5 = "Expected a start relative anchor at "
            r6 = -2
            r7 = 1
            if (r4 >= r0) goto L2f
            int[] r8 = r9.groups
            int r8 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r8, r4)
            if (r8 <= r6) goto L19
            goto L1a
        L19:
            r7 = r3
        L1a:
            if (r7 != 0) goto L2c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            java.lang.StringBuilder r5 = r6.append(r4)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        L2c:
            int r4 = r4 + 1
            goto La
        L2f:
            int r1 = r1 + r0
        L30:
            if (r1 >= r2) goto L72
            int[] r4 = r9.groups
            int r4 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r4, r1)
            int r8 = r9.parentAnchorToIndex(r4)
            if (r8 >= r0) goto L56
            if (r4 <= r6) goto L42
            r4 = r7
            goto L43
        L42:
            r4 = r3
        L43:
            if (r4 != 0) goto L6f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r4)
            goto L6f
        L56:
            if (r4 > r6) goto L5a
            r4 = r7
            goto L5b
        L5a:
            r4 = r3
        L5b:
            if (r4 != 0) goto L6f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r8 = "Expected an end relative anchor at "
            r4.<init>(r8)
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r4)
        L6f:
            int r1 = r1 + 1
            goto L30
        L72:
            return
    }
}
