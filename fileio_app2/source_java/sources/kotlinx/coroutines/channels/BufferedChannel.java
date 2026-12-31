package kotlinx.coroutines.channels;
/* compiled from: BufferedChannel.kt */
@kotlin.Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\"\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0004Þ\u0001ß\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\"\b\u0002\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b¢\u0006\u0002\u0010\tJ\u0010\u0010P\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u0010H\u0002J\u0006\u0010R\u001a\u00020\u0007J\u0010\u0010R\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016J\u0016\u0010R\u001a\u00020\u00072\u000e\u0010S\u001a\n\u0018\u00010Tj\u0004\u0018\u0001`UJ\u0017\u0010V\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016H\u0010¢\u0006\u0002\bWJ\u001e\u0010X\u001a\u00020\u00072\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010K\u001a\u00020\u0010H\u0002J\u0006\u0010Z\u001a\u00020\u0007J\u0012\u0010[\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\u001a\u0010]\u001a\u00020\u001c2\b\u0010S\u001a\u0004\u0018\u00010\u00162\u0006\u0010R\u001a\u00020\u001cH\u0014J\u0010\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u0010H\u0002J\u0016\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010_\u001a\u00020\u0010H\u0002J\b\u0010a\u001a\u00020\u0007H\u0002J\u0010\u0010b\u001a\u00020\u00072\u0006\u0010c\u001a\u00020\u0010H\u0004J\b\u0010d\u001a\u00020\u0007H\u0002J.\u0010e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010h\u001a\u00020\u0010H\u0002J&\u0010i\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J&\u0010j\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\r\u0010k\u001a\u00020\u001cH\u0000¢\u0006\u0002\blJ\u0012\u0010m\u001a\u00020\u00072\b\b\u0002\u0010n\u001a\u00020\u0010H\u0002J\b\u0010o\u001a\u00020\u0007H\u0002J-\u0010p\u001a\u00020\u00072#\u0010q\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J&\u0010r\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0006\u0010u\u001a\u00020\u0010H\u0002J\u0018\u0010v\u001a\u00020\u001c2\u0006\u0010w\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u000f\u0010x\u001a\b\u0012\u0004\u0012\u00028\u00000yH\u0096\u0002J\u0016\u0010z\u001a\u00020\u00102\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\b\u0010{\u001a\u00020\u0007H\u0002J\b\u0010|\u001a\u00020\u0007H\u0002J\b\u0010}\u001a\u00020\u0007H\u0002J\u001e\u0010~\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u00102\f\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\b\u0010\u007f\u001a\u00020\u0007H\u0014J\"\u0010\u0080\u0001\u001a\u00020\u00072\u0014\u0010\u0081\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,0\u0082\u0001H\u0002ø\u0001\u0000J\u0019\u0010\u0083\u0001\u001a\u00020\u00072\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001H\u0002J\u0015\u0010\u0084\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u000309H\u0002J$\u0010\u0085\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u00002\n\u0010<\u001a\u0006\u0012\u0002\b\u000309H\u0002¢\u0006\u0003\u0010\u0087\u0001J\u001c\u0010\u0088\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0003\u0010\u0089\u0001J(\u0010\u008a\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0082\u0001H\u0002¢\u0006\u0003\u0010\u008b\u0001J\t\u0010\u008c\u0001\u001a\u00020\u0007H\u0014J\t\u0010\u008d\u0001\u001a\u00020\u0007H\u0014J!\u0010\u008e\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0091\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0092\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J!\u0010\u0093\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\f2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\fH\u0002J\u0013\u0010\u0094\u0001\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0003\u0010\u0095\u0001J%\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0096@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0095\u0001JD\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u0010H\u0082@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u008c\u0002\u0010\u009c\u0001\u001a\u0003H\u009d\u0001\"\u0005\b\u0001\u0010\u009d\u00012\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2$\u0010\u009f\u0001\u001a\u001f\u0012\u0014\u0012\u00128\u0000¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0005\u0012\u0003H\u009d\u00010\u00062V\u0010 \u0001\u001aQ\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¢\u0001\u0012\u0014\u0012\u00120\u0010¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0099\u0001\u0012\u0005\u0012\u0003H\u009d\u0001082\u000f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010¤\u00012X\b\u0002\u0010¥\u0001\u001aQ\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¢\u0001\u0012\u0014\u0012\u00120\u0010¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0099\u0001\u0012\u0005\u0012\u0003H\u009d\u000108H\u0082\b¢\u0006\u0003\u0010¦\u0001Jh\u0010§\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\b\u0010\u009e\u0001\u001a\u00030¨\u00012#\u0010\u009f\u0001\u001a\u001e\u0012\u0014\u0012\u00128\u0000¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¤\u0001H\u0082\bJ2\u0010©\u0001\u001a\u00028\u00002\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0003\u0010\u009b\u0001J \u0010ª\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u0003092\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\fH\u0002J \u0010«\u0001\u001a\u00020\u00072\n\u0010<\u001a\u0006\u0012\u0002\b\u0003092\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\fH\u0014J\u0017\u0010¬\u0001\u001a\u00020\u00072\f\u0010Y\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002J\u001c\u0010\u00ad\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0003\u0010\u0089\u0001J\u001f\u0010®\u0001\u001a\u00020\u001c2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0090@ø\u0001\u0000¢\u0006\u0006\b¯\u0001\u0010\u0089\u0001J\u0082\u0002\u0010°\u0001\u001a\u0003H\u009d\u0001\"\u0005\b\u0001\u0010\u009d\u00012\u0007\u0010\u0086\u0001\u001a\u00028\u00002\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u000f\u0010±\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010¤\u00012A\u0010 \u0001\u001a<\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¢\u0001\u0012\u0005\u0012\u0003H\u009d\u00010²\u00012\u000f\u0010£\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009d\u00010¤\u00012o\b\u0002\u0010¥\u0001\u001ah\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¡\u0001\u0012\u0014\u0012\u00120\u0004¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(¢\u0001\u0012\u0014\u0012\u00128\u0000¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(\u0086\u0001\u0012\u0014\u0012\u00120\u0010¢\u0006\r\b:\u0012\t\b;\u0012\u0005\b\b(´\u0001\u0012\u0005\u0012\u0003H\u009d\u00010³\u0001H\u0084\b¢\u0006\u0003\u0010µ\u0001Jb\u0010¶\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010´\u0001\u001a\u00020\u00102\b\u0010\u009e\u0001\u001a\u00030¨\u00012\u000e\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¤\u00012\u000e\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070¤\u0001H\u0082\b¢\u0006\u0003\u0010·\u0001J;\u0010¸\u0001\u001a\u00020\u00072\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010´\u0001\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0003\u0010¹\u0001J\u000f\u0010º\u0001\u001a\u00020\u001cH\u0010¢\u0006\u0003\b»\u0001J\u0012\u0010º\u0001\u001a\u00020\u001c2\u0007\u0010¼\u0001\u001a\u00020\u0010H\u0003J\n\u0010½\u0001\u001a\u00030¾\u0001H\u0016J\u0010\u0010¿\u0001\u001a\u00030¾\u0001H\u0000¢\u0006\u0003\bÀ\u0001J!\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J*\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070,2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0016ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J(\u0010Ç\u0001\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010È\u0001\u001a\u00020\u0010H\u0002J(\u0010É\u0001\u001a\u00020\u001c2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010È\u0001\u001a\u00020\u0010H\u0002J5\u0010Ê\u0001\u001a\u0004\u0018\u00010\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\fH\u0002J5\u0010Ë\u0001\u001a\u0004\u0018\u00010\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0099\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\fH\u0002JK\u0010Ì\u0001\u001a\u00020\u00042\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010´\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010Í\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0003\u0010Î\u0001JK\u0010Ï\u0001\u001a\u00020\u00042\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u00042\u0007\u0010\u0086\u0001\u001a\u00028\u00002\u0007\u0010´\u0001\u001a\u00020\u00102\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010Í\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0003\u0010Î\u0001J\u0012\u0010Ð\u0001\u001a\u00020\u00072\u0007\u0010Ñ\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010Ò\u0001\u001a\u00020\u00072\u0007\u0010Ñ\u0001\u001a\u00020\u0010H\u0002J\u0017\u0010Ó\u0001\u001a\u00020\u00072\u0006\u0010u\u001a\u00020\u0010H\u0000¢\u0006\u0003\bÔ\u0001J$\u0010Õ\u0001\u001a\u00020\u0007*\u00030¨\u00012\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002J$\u0010Ö\u0001\u001a\u00020\u0007*\u00030¨\u00012\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002J\u000e\u0010×\u0001\u001a\u00020\u0007*\u00030¨\u0001H\u0002J\u000e\u0010Ø\u0001\u001a\u00020\u0007*\u00030¨\u0001H\u0002J\u0017\u0010Ù\u0001\u001a\u00020\u0007*\u00030¨\u00012\u0007\u0010Ú\u0001\u001a\u00020\u001cH\u0002J\u001c\u0010Û\u0001\u001a\u00020\u001c*\u00020\f2\u0007\u0010\u0086\u0001\u001a\u00028\u0000H\u0002¢\u0006\u0003\u0010Ü\u0001J#\u0010Ý\u0001\u001a\u00020\u001c*\u00020\f2\f\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010t\u001a\u00020\u0004H\u0002R\u0011\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004R\t\u0010\r\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00168DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004R\t\u0010\u001a\u001a\u00020\u000eX\u0082\u0004R\u001a\u0010\u001b\u001a\u00020\u001c8VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u001a\u0010 \u001a\u00020\u001c8VX\u0097\u0004¢\u0006\f\u0012\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001fR\u0014\u0010\"\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001fR\u001a\u0010#\u001a\u00020\u001c8VX\u0097\u0004¢\u0006\f\u0012\u0004\b$\u0010\u001e\u001a\u0004\b#\u0010\u001fR\u0014\u0010%\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001fR \u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000'8VX\u0096\u0004¢\u0006\f\u0012\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R)\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,0'8VX\u0096\u0004ø\u0001\u0000¢\u0006\f\u0012\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010*R\"\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000'8VX\u0096\u0004¢\u0006\f\u0012\u0004\b0\u0010\u001e\u001a\u0004\b1\u0010*R,\u00102\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000038VX\u0096\u0004¢\u0006\f\u0012\u0004\b4\u0010\u001e\u001a\u0004\b5\u00106R*\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000Ru\u00107\u001ac\u0012\u0017\u0012\u0015\u0012\u0002\b\u000309¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(<\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(=\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b:\u0012\b\b;\u0012\u0004\b\b(>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u000108j\u0004\u0018\u0001`?X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b@\u0010\u001eR\u0014\u0010A\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0018R\u0015\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\t\u0010D\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010E\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0012R\u0014\u0010G\u001a\u00020\u00168DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0018R\u0015\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u000bX\u0082\u0004R\t\u0010J\u001a\u00020\u000eX\u0082\u0004R\u0014\u0010K\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0012R\u0018\u0010M\u001a\u00020\u001c*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0018\u0010O\u001a\u00020\u001c*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010N\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006à\u0001"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel;", "E", "Lkotlinx/coroutines/channels/Channel;", "capacity", "", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "(ILkotlin/jvm/functions/Function1;)V", "_closeCause", "Lkotlinx/atomicfu/AtomicRef;", "", "bufferEnd", "Lkotlinx/atomicfu/AtomicLong;", "bufferEndCounter", "", "getBufferEndCounter", "()J", "bufferEndSegment", "Lkotlinx/coroutines/channels/ChannelSegment;", "closeCause", "", "getCloseCause", "()Ljava/lang/Throwable;", "closeHandler", "completedExpandBuffersAndPauseFlag", "isClosedForReceive", "", "isClosedForReceive$annotations", "()V", "()Z", "isClosedForSend", "isClosedForSend$annotations", "isConflatedDropOldest", "isEmpty", "isEmpty$annotations", "isRendezvousOrUnlimited", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive$annotations", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveCatching", "Lkotlinx/coroutines/channels/ChannelResult;", "getOnReceiveCatching$annotations", "getOnReceiveCatching", "onReceiveOrNull", "getOnReceiveOrNull$annotations", "getOnReceiveOrNull", "onSend", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend$annotations", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onUndeliveredElementReceiveCancellationConstructor", "Lkotlin/Function3;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/ParameterName;", "name", "select", "param", "internalResult", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "receiveException", "getReceiveException", "receiveSegment", "receivers", "receiversCounter", "getReceiversCounter$kotlinx_coroutines_core", "sendException", "getSendException", "sendSegment", "sendersAndCloseStatus", "sendersCounter", "getSendersCounter$kotlinx_coroutines_core", "isClosedForReceive0", "(J)Z", "isClosedForSend0", "bufferOrRendezvousSend", "curSenders", "cancel", "cause", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelImpl", "cancelImpl$kotlinx_coroutines_core", "cancelSuspendedReceiveRequests", "lastSegment", "checkSegmentStructureInvariants", "close", "closeLinkedList", "closeOrCancelImpl", "completeCancel", "sendersCur", "completeClose", "completeCloseOrCancel", "dropFirstElementUntilTheSpecifiedCellIsInTheBuffer", "globalCellIndex", "expandBuffer", "findSegmentBufferEnd", "id", "startFrom", "currentBufferEndCounter", "findSegmentReceive", "findSegmentSend", "hasElements", "hasElements$kotlinx_coroutines_core", "incCompletedExpandBufferAttempts", "nAttempts", "invokeCloseHandler", "invokeOnClose", "handler", "isCellNonEmpty", "segment", "index", "globalIndex", "isClosed", "sendersAndCloseStatusCur", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "markAllEmptyCellsAsClosed", "markCancellationStarted", "markCancelled", "markClosed", "moveSegmentBufferEndToSpecifiedOrLast", "onClosedIdempotent", "onClosedReceiveCatchingOnNoWaiterSuspend", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "onClosedReceiveOnNoWaiterSuspend", "onClosedSelectOnReceive", "onClosedSelectOnSend", "element", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)V", "onClosedSend", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClosedSendOnNoWaiterSuspend", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "onReceiveDequeued", "onReceiveEnqueued", "processResultSelectReceive", "ignoredParam", "selectResult", "processResultSelectReceiveCatching", "processResultSelectReceiveOrNull", "processResultSelectSend", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveCatching", "receiveCatching-JP2dKIU", "receiveCatchingOnNoWaiterSuspend", "r", "receiveCatchingOnNoWaiterSuspend-GKJJFZk", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveImpl", "R", "waiter", "onElementRetrieved", "onSuspend", "segm", "i", "onClosed", "Lkotlin/Function0;", "onNoWaiterSuspend", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "receiveImplOnNoWaiter", "Lkotlinx/coroutines/Waiter;", "receiveOnNoWaiterSuspend", "registerSelectForReceive", "registerSelectForSend", "removeUnprocessedElements", "send", "sendBroadcast", "sendBroadcast$kotlinx_coroutines_core", "sendImpl", "onRendezvousOrBuffered", "Lkotlin/Function2;", "Lkotlin/Function4;", "s", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "sendImplOnNoWaiter", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlinx/coroutines/Waiter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "sendOnNoWaiterSuspend", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldSendSuspend", "shouldSendSuspend$kotlinx_coroutines_core", "curSendersAndCloseStatus", "toString", "", "toStringDebug", "toStringDebug$kotlinx_coroutines_core", "tryReceive", "tryReceive-PtdJZtk", "()Ljava/lang/Object;", "trySend", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "updateCellExpandBuffer", "b", "updateCellExpandBufferSlow", "updateCellReceive", "updateCellReceiveSlow", "updateCellSend", "closed", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLjava/lang/Object;Z)I", "updateCellSendSlow", "updateReceiversCounterIfLower", "value", "updateSendersCounterIfLower", "waitExpandBufferCompletion", "waitExpandBufferCompletion$kotlinx_coroutines_core", "prepareReceiverForSuspension", "prepareSenderForSuspension", "resumeReceiverOnClosedChannel", "resumeSenderOnCancelledChannel", "resumeWaiterOnClosedChannel", "receiver", "tryResumeReceiver", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "tryResumeSender", "BufferedChannelIterator", "SendBroadcast", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class BufferedChannel<E> implements kotlinx.coroutines.channels.Channel<E> {
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater _closeCause$FU = null;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater bufferEnd$FU = null;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater bufferEndSegment$FU = null;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater closeHandler$FU = null;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater completedExpandBuffersAndPauseFlag$FU = null;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater receiveSegment$FU = null;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater receivers$FU = null;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater sendSegment$FU = null;
    private static final java.util.concurrent.atomic.AtomicLongFieldUpdater sendersAndCloseStatus$FU = null;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object _closeCause;
    @kotlin.jvm.Volatile
    private volatile long bufferEnd;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object bufferEndSegment;
    private final int capacity;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object closeHandler;
    @kotlin.jvm.Volatile
    private volatile long completedExpandBuffersAndPauseFlag;
    public final kotlin.jvm.functions.Function1<E, kotlin.Unit> onUndeliveredElement;
    private final kotlin.jvm.functions.Function3<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> onUndeliveredElementReceiveCancellationConstructor;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object receiveSegment;
    @kotlin.jvm.Volatile
    private volatile long receivers;
    @kotlin.jvm.Volatile
    private volatile java.lang.Object sendSegment;
    @kotlin.jvm.Volatile
    private volatile long sendersAndCloseStatus;

    /* compiled from: BufferedChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0011\u0010\t\u001a\u00020\u0006H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\nJ/\u0010\u000b\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00142\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0016\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u0013\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00028\u0000¢\u0006\u0002\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0014R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;", "Lkotlinx/coroutines/channels/ChannelIterator;", "Lkotlinx/coroutines/Waiter;", "(Lkotlinx/coroutines/channels/BufferedChannel;)V", "continuation", "Lkotlinx/coroutines/CancellableContinuationImpl;", "", "receiveResult", "", "hasNext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasNextOnNoWaiterSuspend", "segment", "Lkotlinx/coroutines/channels/ChannelSegment;", "index", "", "r", "", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeOnCancellation", "", "Lkotlinx/coroutines/internal/Segment;", "next", "()Ljava/lang/Object;", "onClosedHasNext", "onClosedHasNextNoWaiterSuspend", "tryResumeHasNext", "element", "(Ljava/lang/Object;)Z", "tryResumeHasNextOnClosedChannel", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    private final class BufferedChannelIterator implements kotlinx.coroutines.channels.ChannelIterator<E>, kotlinx.coroutines.Waiter {
        private kotlinx.coroutines.CancellableContinuationImpl<? super java.lang.Boolean> continuation;
        private java.lang.Object receiveResult;
        final /* synthetic */ kotlinx.coroutines.channels.BufferedChannel<E> this$0;

        public BufferedChannelIterator(kotlinx.coroutines.channels.BufferedChannel r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNO_RECEIVE_RESULT$p()
                r0.receiveResult = r1
                return
        }

        public static final /* synthetic */ java.lang.Object access$hasNextOnNoWaiterSuspend(kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator r0, kotlinx.coroutines.channels.ChannelSegment r1, int r2, long r3, kotlin.coroutines.Continuation r5) {
                java.lang.Object r0 = r0.hasNextOnNoWaiterSuspend(r1, r2, r3, r5)
                return r0
        }

        public static final /* synthetic */ void access$onClosedHasNextNoWaiterSuspend(kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator r0) {
                r0.onClosedHasNextNoWaiterSuspend()
                return
        }

        public static final /* synthetic */ void access$setContinuation$p(kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator r0, kotlinx.coroutines.CancellableContinuationImpl r1) {
                r0.continuation = r1
                return
        }

        public static final /* synthetic */ void access$setReceiveResult$p(kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator r0, java.lang.Object r1) {
                r0.receiveResult = r1
                return
        }

        private final java.lang.Object hasNextOnNoWaiterSuspend(kotlinx.coroutines.channels.ChannelSegment<E> r11, int r12, long r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r15) {
                r10 = this;
                kotlinx.coroutines.channels.BufferedChannel<E> r6 = r10.this$0
                kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r15)
                kotlinx.coroutines.CancellableContinuationImpl r7 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r0)
                access$setContinuation$p(r10, r7)     // Catch: java.lang.Throwable -> Lf9
                r5 = r10
                kotlinx.coroutines.Waiter r5 = (kotlinx.coroutines.Waiter) r5     // Catch: java.lang.Throwable -> Lf9
                r0 = r6
                r1 = r11
                r2 = r12
                r3 = r13
                java.lang.Object r0 = kotlinx.coroutines.channels.BufferedChannel.access$updateCellReceive(r0, r1, r2, r3, r5)     // Catch: java.lang.Throwable -> Lf9
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()     // Catch: java.lang.Throwable -> Lf9
                if (r0 != r1) goto L26
                r13 = r10
                kotlinx.coroutines.Waiter r13 = (kotlinx.coroutines.Waiter) r13     // Catch: java.lang.Throwable -> Lf9
                kotlinx.coroutines.channels.BufferedChannel.access$prepareReceiverForSuspension(r6, r13, r11, r12)     // Catch: java.lang.Throwable -> Lf9
                goto Leb
            L26:
                kotlinx.coroutines.internal.Symbol r12 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()     // Catch: java.lang.Throwable -> Lf9
                r8 = 1
                r9 = 0
                if (r0 != r12) goto Ld1
                long r0 = r6.getSendersCounter$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> Lf9
                int r12 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
                if (r12 >= 0) goto L39
                r11.cleanPrev()     // Catch: java.lang.Throwable -> Lf9
            L39:
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r11 = kotlinx.coroutines.channels.BufferedChannel.access$getReceiveSegment$FU$p()     // Catch: java.lang.Throwable -> Lf9
                java.lang.Object r11 = r11.get(r6)     // Catch: java.lang.Throwable -> Lf9
                kotlinx.coroutines.channels.ChannelSegment r11 = (kotlinx.coroutines.channels.ChannelSegment) r11     // Catch: java.lang.Throwable -> Lf9
            L43:
                boolean r12 = r6.isClosedForReceive()     // Catch: java.lang.Throwable -> Lf9
                if (r12 == 0) goto L4e
                access$onClosedHasNextNoWaiterSuspend(r10)     // Catch: java.lang.Throwable -> Lf9
                goto Leb
            L4e:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r12 = kotlinx.coroutines.channels.BufferedChannel.access$getReceivers$FU$p()     // Catch: java.lang.Throwable -> Lf9
                long r12 = r12.getAndIncrement(r6)     // Catch: java.lang.Throwable -> Lf9
                int r14 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE     // Catch: java.lang.Throwable -> Lf9
                long r0 = (long) r14     // Catch: java.lang.Throwable -> Lf9
                long r0 = r12 / r0
                int r14 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE     // Catch: java.lang.Throwable -> Lf9
                long r2 = (long) r14     // Catch: java.lang.Throwable -> Lf9
                long r2 = r12 % r2
                int r14 = (int) r2     // Catch: java.lang.Throwable -> Lf9
                long r2 = r11.id     // Catch: java.lang.Throwable -> Lf9
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 == 0) goto L6f
                kotlinx.coroutines.channels.ChannelSegment r0 = kotlinx.coroutines.channels.BufferedChannel.access$findSegmentReceive(r6, r0, r11)     // Catch: java.lang.Throwable -> Lf9
                if (r0 != 0) goto L6e
                goto L43
            L6e:
                r11 = r0
            L6f:
                r5 = r10
                kotlinx.coroutines.Waiter r5 = (kotlinx.coroutines.Waiter) r5     // Catch: java.lang.Throwable -> Lf9
                r0 = r6
                r1 = r11
                r2 = r14
                r3 = r12
                java.lang.Object r0 = kotlinx.coroutines.channels.BufferedChannel.access$updateCellReceive(r0, r1, r2, r3, r5)     // Catch: java.lang.Throwable -> Lf9
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()     // Catch: java.lang.Throwable -> Lf9
                if (r0 != r1) goto L90
                r12 = r10
                kotlinx.coroutines.Waiter r12 = (kotlinx.coroutines.Waiter) r12     // Catch: java.lang.Throwable -> Lf9
                boolean r12 = r12 instanceof kotlinx.coroutines.Waiter     // Catch: java.lang.Throwable -> Lf9
                if (r12 == 0) goto L8a
                r9 = r10
                kotlinx.coroutines.Waiter r9 = (kotlinx.coroutines.Waiter) r9     // Catch: java.lang.Throwable -> Lf9
            L8a:
                if (r9 == 0) goto Leb
                kotlinx.coroutines.channels.BufferedChannel.access$prepareReceiverForSuspension(r6, r9, r11, r14)     // Catch: java.lang.Throwable -> Lf9
                goto Leb
            L90:
                kotlinx.coroutines.internal.Symbol r14 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()     // Catch: java.lang.Throwable -> Lf9
                if (r0 != r14) goto La2
                long r0 = r6.getSendersCounter$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> Lf9
                int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
                if (r12 >= 0) goto L43
                r11.cleanPrev()     // Catch: java.lang.Throwable -> Lf9
                goto L43
            La2:
                kotlinx.coroutines.internal.Symbol r12 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()     // Catch: java.lang.Throwable -> Lf9
                if (r0 == r12) goto Lc5
                r11.cleanPrev()     // Catch: java.lang.Throwable -> Lf9
                access$setReceiveResult$p(r10, r0)     // Catch: java.lang.Throwable -> Lf9
                access$setContinuation$p(r10, r9)     // Catch: java.lang.Throwable -> Lf9
                java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)     // Catch: java.lang.Throwable -> Lf9
                kotlin.jvm.functions.Function1<E, kotlin.Unit> r12 = r6.onUndeliveredElement     // Catch: java.lang.Throwable -> Lf9
                if (r12 == 0) goto Lc1
                kotlin.coroutines.CoroutineContext r13 = r7.getContext()     // Catch: java.lang.Throwable -> Lf9
                kotlin.jvm.functions.Function1 r9 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r12, r0, r13)     // Catch: java.lang.Throwable -> Lf9
            Lc1:
                r7.resume(r11, r9)     // Catch: java.lang.Throwable -> Lf9
                goto Leb
            Lc5:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lf9
                java.lang.String r12 = "unexpected"
                java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> Lf9
                r11.<init>(r12)     // Catch: java.lang.Throwable -> Lf9
                throw r11     // Catch: java.lang.Throwable -> Lf9
            Ld1:
                r11.cleanPrev()     // Catch: java.lang.Throwable -> Lf9
                access$setReceiveResult$p(r10, r0)     // Catch: java.lang.Throwable -> Lf9
                access$setContinuation$p(r10, r9)     // Catch: java.lang.Throwable -> Lf9
                java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)     // Catch: java.lang.Throwable -> Lf9
                kotlin.jvm.functions.Function1<E, kotlin.Unit> r12 = r6.onUndeliveredElement     // Catch: java.lang.Throwable -> Lf9
                if (r12 == 0) goto Lc1
                kotlin.coroutines.CoroutineContext r13 = r7.getContext()     // Catch: java.lang.Throwable -> Lf9
                kotlin.jvm.functions.Function1 r9 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r12, r0, r13)     // Catch: java.lang.Throwable -> Lf9
                goto Lc1
            Leb:
                java.lang.Object r11 = r7.getResult()
                java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r11 != r12) goto Lf8
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r15)
            Lf8:
                return r11
            Lf9:
                r11 = move-exception
                r7.releaseClaimedReusableContinuation$kotlinx_coroutines_core()
                throw r11
        }

        private final boolean onClosedHasNext() {
                r1 = this;
                kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
                r1.receiveResult = r0
                kotlinx.coroutines.channels.BufferedChannel<E> r0 = r1.this$0
                java.lang.Throwable r0 = r0.getCloseCause()
                if (r0 != 0) goto L10
                r0 = 0
                return r0
            L10:
                java.lang.Throwable r0 = kotlinx.coroutines.internal.StackTraceRecoveryKt.recoverStackTrace(r0)
                throw r0
        }

        private final void onClosedHasNextNoWaiterSuspend() {
                r3 = this;
                kotlinx.coroutines.CancellableContinuationImpl<? super java.lang.Boolean> r0 = r3.continuation
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r1 = 0
                r3.continuation = r1
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
                r3.receiveResult = r1
                kotlinx.coroutines.channels.BufferedChannel<E> r1 = r3.this$0
                java.lang.Throwable r1 = r1.getCloseCause()
                if (r1 != 0) goto L27
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                kotlin.Result$Companion r1 = kotlin.Result.Companion
                r1 = 0
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)
                r0.resumeWith(r1)
                goto L48
            L27:
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                boolean r2 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
                if (r2 == 0) goto L3b
                boolean r2 = r0 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
                if (r2 != 0) goto L34
                goto L3b
            L34:
                r2 = r0
                kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r2
                java.lang.Throwable r1 = kotlinx.coroutines.internal.StackTraceRecoveryKt.access$recoverFromStackFrame(r1, r2)
            L3b:
                kotlin.Result$Companion r2 = kotlin.Result.Companion
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
                java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)
                r0.resumeWith(r1)
            L48:
                return
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public java.lang.Object hasNext(kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
                r13 = this;
                kotlinx.coroutines.channels.BufferedChannel<E> r6 = r13.this$0
                java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.access$getReceiveSegment$FU$p()
                java.lang.Object r0 = r0.get(r6)
                kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            Lc:
                boolean r1 = r6.isClosedForReceive()
                if (r1 == 0) goto L1b
                boolean r14 = r13.onClosedHasNext()
                java.lang.Boolean r14 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r14)
                goto L77
            L1b:
                java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.access$getReceivers$FU$p()
                long r10 = r1.getAndIncrement(r6)
                int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
                long r1 = (long) r1
                long r1 = r10 / r1
                int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
                long r3 = (long) r3
                long r3 = r10 % r3
                int r9 = (int) r3
                long r3 = r0.id
                int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r3 == 0) goto L3d
                kotlinx.coroutines.channels.ChannelSegment r1 = kotlinx.coroutines.channels.BufferedChannel.access$findSegmentReceive(r6, r1, r0)
                if (r1 != 0) goto L3b
                goto Lc
            L3b:
                r8 = r1
                goto L3e
            L3d:
                r8 = r0
            L3e:
                r5 = 0
                r0 = r6
                r1 = r8
                r2 = r9
                r3 = r10
                java.lang.Object r0 = kotlinx.coroutines.channels.BufferedChannel.access$updateCellReceive(r0, r1, r2, r3, r5)
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
                if (r0 == r1) goto L78
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
                if (r0 != r1) goto L60
                long r0 = r6.getSendersCounter$kotlinx_coroutines_core()
                int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r0 >= 0) goto L5e
                r8.cleanPrev()
            L5e:
                r0 = r8
                goto Lc
            L60:
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
                if (r0 != r1) goto L6d
                r7 = r13
                r12 = r14
                java.lang.Object r14 = r7.hasNextOnNoWaiterSuspend(r8, r9, r10, r12)
                return r14
            L6d:
                r8.cleanPrev()
                r13.receiveResult = r0
                r14 = 1
                java.lang.Boolean r14 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r14)
            L77:
                return r14
            L78:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "unreachable"
                java.lang.String r0 = r0.toString()
                r14.<init>(r0)
                throw r14
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(kotlinx.coroutines.internal.Segment<?> r2, int r3) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<? super java.lang.Boolean> r0 = r1.continuation
                if (r0 == 0) goto L7
                r0.invokeOnCancellation(r2, r3)
            L7:
                return
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public E next() {
                r2 = this;
                java.lang.Object r0 = r2.receiveResult
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNO_RECEIVE_RESULT$p()
                if (r0 == r1) goto L20
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNO_RECEIVE_RESULT$p()
                r2.receiveResult = r1
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
                if (r0 == r1) goto L15
                return r0
            L15:
                kotlinx.coroutines.channels.BufferedChannel<E> r0 = r2.this$0
                java.lang.Throwable r0 = kotlinx.coroutines.channels.BufferedChannel.access$getReceiveException(r0)
                java.lang.Throwable r0 = kotlinx.coroutines.internal.StackTraceRecoveryKt.recoverStackTrace(r0)
                throw r0
            L20:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "`hasNext()` has not been invoked"
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        public /* synthetic */ java.lang.Object next(kotlin.coroutines.Continuation r1) {
                r0 = this;
                java.lang.Object r1 = kotlinx.coroutines.channels.ChannelIterator.DefaultImpls.next(r0, r1)
                return r1
        }

        public final boolean tryResumeHasNext(E r6) {
                r5 = this;
                kotlinx.coroutines.CancellableContinuationImpl<? super java.lang.Boolean> r0 = r5.continuation
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r1 = 0
                r5.continuation = r1
                r5.receiveResult = r6
                r2 = r0
                kotlinx.coroutines.CancellableContinuation r2 = (kotlinx.coroutines.CancellableContinuation) r2
                r3 = 1
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                kotlinx.coroutines.channels.BufferedChannel<E> r4 = r5.this$0
                kotlin.jvm.functions.Function1<E, kotlin.Unit> r4 = r4.onUndeliveredElement
                if (r4 == 0) goto L20
                kotlin.coroutines.CoroutineContext r0 = r0.getContext()
                kotlin.jvm.functions.Function1 r1 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r4, r6, r0)
            L20:
                boolean r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$tryResume0(r2, r3, r1)
                return r6
        }

        public final void tryResumeHasNextOnClosedChannel() {
                r3 = this;
                kotlinx.coroutines.CancellableContinuationImpl<? super java.lang.Boolean> r0 = r3.continuation
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r1 = 0
                r3.continuation = r1
                kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
                r3.receiveResult = r1
                kotlinx.coroutines.channels.BufferedChannel<E> r1 = r3.this$0
                java.lang.Throwable r1 = r1.getCloseCause()
                if (r1 != 0) goto L27
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                kotlin.Result$Companion r1 = kotlin.Result.Companion
                r1 = 0
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)
                r0.resumeWith(r1)
                goto L48
            L27:
                kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                boolean r2 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
                if (r2 == 0) goto L3b
                boolean r2 = r0 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
                if (r2 != 0) goto L34
                goto L3b
            L34:
                r2 = r0
                kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r2
                java.lang.Throwable r1 = kotlinx.coroutines.internal.StackTraceRecoveryKt.access$recoverFromStackFrame(r1, r2)
            L3b:
                kotlin.Result$Companion r2 = kotlin.Result.Companion
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
                java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)
                r0.resumeWith(r1)
            L48:
                return
        }
    }

    /* compiled from: BufferedChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u001d\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$SendBroadcast;", "Lkotlinx/coroutines/Waiter;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/CancellableContinuation;)V", "getCont", "()Lkotlinx/coroutines/CancellableContinuation;", "invokeOnCancellation", "", "segment", "Lkotlinx/coroutines/internal/Segment;", "index", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    private static final class SendBroadcast implements kotlinx.coroutines.Waiter {
        private final /* synthetic */ kotlinx.coroutines.CancellableContinuationImpl<java.lang.Boolean> $$delegate_0;
        private final kotlinx.coroutines.CancellableContinuation<java.lang.Boolean> cont;

        public SendBroadcast(kotlinx.coroutines.CancellableContinuation<? super java.lang.Boolean> r2) {
                r1 = this;
                r1.<init>()
                r1.cont = r2
                java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                kotlinx.coroutines.CancellableContinuationImpl r2 = (kotlinx.coroutines.CancellableContinuationImpl) r2
                r1.$$delegate_0 = r2
                return
        }

        public final kotlinx.coroutines.CancellableContinuation<java.lang.Boolean> getCont() {
                r1 = this;
                kotlinx.coroutines.CancellableContinuation<java.lang.Boolean> r0 = r1.cont
                return r0
        }

        @Override // kotlinx.coroutines.Waiter
        public void invokeOnCancellation(kotlinx.coroutines.internal.Segment<?> r2, int r3) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuationImpl<java.lang.Boolean> r0 = r1.$$delegate_0
                r0.invokeOnCancellation(r2, r3)
                return
        }
    }

    static {
            java.lang.String r0 = "sendersAndCloseStatus"
            java.lang.Class<kotlinx.coroutines.channels.BufferedChannel> r1 = kotlinx.coroutines.channels.BufferedChannel.class
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU = r0
            java.lang.String r0 = "receivers"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            kotlinx.coroutines.channels.BufferedChannel.receivers$FU = r0
            java.lang.String r0 = "bufferEnd"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            kotlinx.coroutines.channels.BufferedChannel.bufferEnd$FU = r0
            java.lang.String r0 = "completedExpandBuffersAndPauseFlag"
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = java.util.concurrent.atomic.AtomicLongFieldUpdater.newUpdater(r1, r0)
            kotlinx.coroutines.channels.BufferedChannel.completedExpandBuffersAndPauseFlag$FU = r0
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r2 = "sendSegment"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r2)
            kotlinx.coroutines.channels.BufferedChannel.sendSegment$FU = r0
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r2 = "receiveSegment"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r2)
            kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU = r0
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r2 = "bufferEndSegment"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r2)
            kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU = r0
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r2 = "_closeCause"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r2)
            kotlinx.coroutines.channels.BufferedChannel._closeCause$FU = r0
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r2 = "closeHandler"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r2)
            kotlinx.coroutines.channels.BufferedChannel.closeHandler$FU = r0
            return
    }

    public BufferedChannel(int r9, kotlin.jvm.functions.Function1<? super E, kotlin.Unit> r10) {
            r8 = this;
            r8.<init>()
            r8.capacity = r9
            r8.onUndeliveredElement = r10
            if (r9 < 0) goto L49
            long r0 = kotlinx.coroutines.channels.BufferedChannelKt.access$initialBufferEnd(r9)
            r8.bufferEnd = r0
            long r0 = r8.getBufferEndCounter()
            r8.completedExpandBuffersAndPauseFlag = r0
            kotlinx.coroutines.channels.ChannelSegment r9 = new kotlinx.coroutines.channels.ChannelSegment
            r5 = 0
            r7 = 3
            r3 = 0
            r2 = r9
            r6 = r8
            r2.<init>(r3, r5, r6, r7)
            r8.sendSegment = r9
            r8.receiveSegment = r9
            boolean r0 = r8.isRendezvousOrUnlimited()
            if (r0 == 0) goto L33
            kotlinx.coroutines.channels.ChannelSegment r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNULL_SEGMENT$p()
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r0)
        L33:
            r8.bufferEndSegment = r9
            if (r10 == 0) goto L3f
            kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1 r9 = new kotlinx.coroutines.channels.BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1
            r9.<init>(r8)
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            goto L40
        L3f:
            r9 = 0
        L40:
            r8.onUndeliveredElementReceiveCancellationConstructor = r9
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNO_CLOSE_CAUSE$p()
            r8._closeCause = r9
            return
        L49:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid channel capacity: "
            r10.<init>(r0)
            java.lang.StringBuilder r9 = r10.append(r9)
            java.lang.String r10 = ", should be >=0"
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
    }

    public /* synthetic */ BufferedChannel(int r1, kotlin.jvm.functions.Function1 r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.channels.ChannelSegment access$findSegmentReceive(kotlinx.coroutines.channels.BufferedChannel r0, long r1, kotlinx.coroutines.channels.ChannelSegment r3) {
            kotlinx.coroutines.channels.ChannelSegment r0 = r0.findSegmentReceive(r1, r3)
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.channels.ChannelSegment access$findSegmentSend(kotlinx.coroutines.channels.BufferedChannel r0, long r1, kotlinx.coroutines.channels.ChannelSegment r3) {
            kotlinx.coroutines.channels.ChannelSegment r0 = r0.findSegmentSend(r1, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Throwable access$getReceiveException(kotlinx.coroutines.channels.BufferedChannel r0) {
            java.lang.Throwable r0 = r0.getReceiveException()
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater access$getReceiveSegment$FU$p() {
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater access$getReceivers$FU$p() {
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceFieldUpdater access$getSendSegment$FU$p() {
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendSegment$FU
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicLongFieldUpdater access$getSendersAndCloseStatus$FU$p() {
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            return r0
    }

    public static final /* synthetic */ boolean access$isClosedForSend0(kotlinx.coroutines.channels.BufferedChannel r0, long r1) {
            boolean r0 = r0.isClosedForSend0(r1)
            return r0
    }

    public static final /* synthetic */ void access$onClosedReceiveCatchingOnNoWaiterSuspend(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.CancellableContinuation r1) {
            r0.onClosedReceiveCatchingOnNoWaiterSuspend(r1)
            return
    }

    public static final /* synthetic */ void access$onClosedReceiveOnNoWaiterSuspend(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.CancellableContinuation r1) {
            r0.onClosedReceiveOnNoWaiterSuspend(r1)
            return
    }

    public static final /* synthetic */ java.lang.Object access$onClosedSend(kotlinx.coroutines.channels.BufferedChannel r0, java.lang.Object r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.onClosedSend(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$onClosedSendOnNoWaiterSuspend(kotlinx.coroutines.channels.BufferedChannel r0, java.lang.Object r1, kotlinx.coroutines.CancellableContinuation r2) {
            r0.onClosedSendOnNoWaiterSuspend(r1, r2)
            return
    }

    public static final /* synthetic */ void access$prepareReceiverForSuspension(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.Waiter r1, kotlinx.coroutines.channels.ChannelSegment r2, int r3) {
            r0.prepareReceiverForSuspension(r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$prepareSenderForSuspension(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.Waiter r1, kotlinx.coroutines.channels.ChannelSegment r2, int r3) {
            r0.prepareSenderForSuspension(r1, r2, r3)
            return
    }

    public static final /* synthetic */ java.lang.Object access$processResultSelectReceive(kotlinx.coroutines.channels.BufferedChannel r0, java.lang.Object r1, java.lang.Object r2) {
            java.lang.Object r0 = r0.processResultSelectReceive(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$processResultSelectReceiveCatching(kotlinx.coroutines.channels.BufferedChannel r0, java.lang.Object r1, java.lang.Object r2) {
            java.lang.Object r0 = r0.processResultSelectReceiveCatching(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$processResultSelectReceiveOrNull(kotlinx.coroutines.channels.BufferedChannel r0, java.lang.Object r1, java.lang.Object r2) {
            java.lang.Object r0 = r0.processResultSelectReceiveOrNull(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$processResultSelectSend(kotlinx.coroutines.channels.BufferedChannel r0, java.lang.Object r1, java.lang.Object r2) {
            java.lang.Object r0 = r0.processResultSelectSend(r1, r2)
            return r0
    }

    /* renamed from: access$receiveCatchingOnNoWaiterSuspend-GKJJFZk  reason: not valid java name */
    public static final /* synthetic */ java.lang.Object m8127access$receiveCatchingOnNoWaiterSuspendGKJJFZk(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.channels.ChannelSegment r1, int r2, long r3, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = r0.m8129receiveCatchingOnNoWaiterSuspendGKJJFZk(r1, r2, r3, r5)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$receiveOnNoWaiterSuspend(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.channels.ChannelSegment r1, int r2, long r3, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = r0.receiveOnNoWaiterSuspend(r1, r2, r3, r5)
            return r0
    }

    public static final /* synthetic */ void access$registerSelectForReceive(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.selects.SelectInstance r1, java.lang.Object r2) {
            r0.registerSelectForReceive(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$sendOnNoWaiterSuspend(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.channels.ChannelSegment r1, int r2, java.lang.Object r3, long r4, kotlin.coroutines.Continuation r6) {
            java.lang.Object r0 = r0.sendOnNoWaiterSuspend(r1, r2, r3, r4, r6)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$updateCellReceive(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.channels.ChannelSegment r1, int r2, long r3, java.lang.Object r5) {
            java.lang.Object r0 = r0.updateCellReceive(r1, r2, r3, r5)
            return r0
    }

    public static final /* synthetic */ int access$updateCellSend(kotlinx.coroutines.channels.BufferedChannel r0, kotlinx.coroutines.channels.ChannelSegment r1, int r2, java.lang.Object r3, long r4, java.lang.Object r6, boolean r7) {
            int r0 = r0.updateCellSend(r1, r2, r3, r4, r6, r7)
            return r0
    }

    private final boolean bufferOrRendezvousSend(long r5) {
            r4 = this;
            long r0 = r4.getBufferEndCounter()
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L17
            long r0 = r4.getReceiversCounter$kotlinx_coroutines_core()
            int r2 = r4.capacity
            long r2 = (long) r2
            long r0 = r0 + r2
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L15
            goto L17
        L15:
            r5 = 0
            goto L18
        L17:
            r5 = 1
        L18:
            return r5
    }

    private final void cancelSuspendedReceiveRequests(kotlinx.coroutines.channels.ChannelSegment<E> r9, long r10) {
            r8 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r0 = kotlinx.coroutines.internal.InlineList.m8174constructorimpl$default(r0, r1, r0)
        L6:
            r2 = -1
            if (r9 == 0) goto L6e
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            int r3 = r3 - r1
        Lc:
            if (r2 >= r3) goto L67
            long r4 = r9.id
            int r6 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r6 = (long) r6
            long r4 = r4 * r6
            long r6 = (long) r3
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 < 0) goto L6e
        L1a:
            java.lang.Object r4 = r9.getState$kotlinx_coroutines_core(r3)
            if (r4 == 0) goto L57
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            if (r4 != r5) goto L27
            goto L57
        L27:
            boolean r5 = r4 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r5 == 0) goto L41
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r5 = r9.casState$kotlinx_coroutines_core(r3, r4, r5)
            if (r5 == 0) goto L1a
            kotlinx.coroutines.channels.WaiterEB r4 = (kotlinx.coroutines.channels.WaiterEB) r4
            kotlinx.coroutines.Waiter r4 = r4.waiter
            java.lang.Object r0 = kotlinx.coroutines.internal.InlineList.m8179plusFjFbRPM(r0, r4)
            r9.onCancelledRequest(r3, r1)
            goto L64
        L41:
            boolean r5 = r4 instanceof kotlinx.coroutines.Waiter
            if (r5 == 0) goto L64
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r5 = r9.casState$kotlinx_coroutines_core(r3, r4, r5)
            if (r5 == 0) goto L1a
            java.lang.Object r0 = kotlinx.coroutines.internal.InlineList.m8179plusFjFbRPM(r0, r4)
            r9.onCancelledRequest(r3, r1)
            goto L64
        L57:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r4 = r9.casState$kotlinx_coroutines_core(r3, r4, r5)
            if (r4 == 0) goto L1a
            r9.onSlotCleaned()
        L64:
            int r3 = r3 + (-1)
            goto Lc
        L67:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r9 = r9.getPrev()
            kotlinx.coroutines.channels.ChannelSegment r9 = (kotlinx.coroutines.channels.ChannelSegment) r9
            goto L6
        L6e:
            if (r0 == 0) goto L94
            boolean r9 = r0 instanceof java.util.ArrayList
            if (r9 != 0) goto L7a
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0
            r8.resumeReceiverOnClosedChannel(r0)
            goto L94
        L7a:
            java.lang.String r9 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r9)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r9 = r0.size()
            int r9 = r9 - r1
        L86:
            if (r2 >= r9) goto L94
            java.lang.Object r10 = r0.get(r9)
            kotlinx.coroutines.Waiter r10 = (kotlinx.coroutines.Waiter) r10
            r8.resumeReceiverOnClosedChannel(r10)
            int r9 = r9 + (-1)
            goto L86
        L94:
            return
    }

    private final kotlinx.coroutines.channels.ChannelSegment<E> closeLinkedList() {
            r6 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r0 = r0.get(r6)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.sendSegment$FU
            java.lang.Object r1 = r1.get(r6)
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1
            long r2 = r1.id
            r4 = r0
            kotlinx.coroutines.channels.ChannelSegment r4 = (kotlinx.coroutines.channels.ChannelSegment) r4
            long r4 = r4.id
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L1a
            r0 = r1
        L1a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            java.lang.Object r1 = r1.get(r6)
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1
            long r2 = r1.id
            r4 = r0
            kotlinx.coroutines.channels.ChannelSegment r4 = (kotlinx.coroutines.channels.ChannelSegment) r4
            long r4 = r4.id
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L2e
            r0 = r1
        L2e:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = (kotlinx.coroutines.internal.ConcurrentLinkedListNode) r0
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.close(r0)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            return r0
    }

    private final void completeCancel(long r1) {
            r0 = this;
            kotlinx.coroutines.channels.ChannelSegment r1 = r0.completeClose(r1)
            r0.removeUnprocessedElements(r1)
            return
    }

    private final kotlinx.coroutines.channels.ChannelSegment<E> completeClose(long r6) {
            r5 = this;
            kotlinx.coroutines.channels.ChannelSegment r0 = r5.closeLinkedList()
            boolean r1 = r5.isConflatedDropOldest()
            if (r1 == 0) goto L17
            long r1 = r5.markAllEmptyCellsAsClosed(r0)
            r3 = -1
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L17
            r5.dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(r1)
        L17:
            r5.cancelSuspendedReceiveRequests(r0, r6)
            return r0
    }

    private final void completeCloseOrCancel() {
            r0 = this;
            r0.isClosedForSend()
            return
    }

    private final void expandBuffer() {
            r13 = this;
            boolean r0 = r13.isRendezvousOrUnlimited()
            if (r0 == 0) goto L7
            return
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r0 = r0.get(r13)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        Lf:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.bufferEnd$FU
            long r7 = r1.getAndIncrement(r13)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r2 = r7 / r1
            long r4 = r13.getSendersCounter$kotlinx_coroutines_core()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            r9 = 0
            r10 = 1
            r11 = 0
            if (r1 > 0) goto L39
            long r4 = r0.id
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 >= 0) goto L35
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r1 = r0.getNext()
            if (r1 == 0) goto L35
            r13.moveSegmentBufferEndToSpecifiedOrLast(r2, r0)
        L35:
            incCompletedExpandBufferAttempts$default(r13, r11, r10, r9)
            return
        L39:
            long r4 = r0.id
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 == 0) goto L4a
            r1 = r13
            r4 = r0
            r5 = r7
            kotlinx.coroutines.channels.ChannelSegment r1 = r1.findSegmentBufferEnd(r2, r4, r5)
            if (r1 != 0) goto L49
            goto Lf
        L49:
            r0 = r1
        L4a:
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r7 % r1
            int r1 = (int) r1
            boolean r1 = r13.updateCellExpandBuffer(r0, r1, r7)
            if (r1 == 0) goto L5a
            incCompletedExpandBufferAttempts$default(r13, r11, r10, r9)
            return
        L5a:
            incCompletedExpandBufferAttempts$default(r13, r11, r10, r9)
            goto Lf
    }

    private final kotlinx.coroutines.channels.ChannelSegment<E> findSegmentBufferEnd(long r15, kotlinx.coroutines.channels.ChannelSegment<E> r17, long r18) {
            r14 = this;
            r6 = r14
            r0 = r15
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            kotlin.reflect.KFunction r3 = kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction()
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
        La:
            r4 = r17
            kotlinx.coroutines.internal.Segment r4 = (kotlinx.coroutines.internal.Segment) r4
            java.lang.Object r4 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.findSegmentInternal(r4, r0, r3)
            boolean r5 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r4)
            if (r5 != 0) goto L4c
            kotlinx.coroutines.internal.Segment r5 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r4)
        L1c:
            java.lang.Object r7 = r2.get(r14)
            kotlinx.coroutines.internal.Segment r7 = (kotlinx.coroutines.internal.Segment) r7
            long r8 = r7.id
            long r10 = r5.id
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 < 0) goto L2b
            goto L4c
        L2b:
            boolean r8 = r5.tryIncPointers$kotlinx_coroutines_core()
            if (r8 != 0) goto L32
            goto La
        L32:
            boolean r8 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r2, r14, r7, r5)
            if (r8 == 0) goto L42
            boolean r2 = r7.decPointers$kotlinx_coroutines_core()
            if (r2 == 0) goto L4c
            r7.remove()
            goto L4c
        L42:
            boolean r7 = r5.decPointers$kotlinx_coroutines_core()
            if (r7 == 0) goto L1c
            r5.remove()
            goto L1c
        L4c:
            boolean r2 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r4)
            r7 = 1
            r8 = 0
            r10 = 0
            if (r2 == 0) goto L60
            r14.completeCloseOrCancel()
            r14.moveSegmentBufferEndToSpecifiedOrLast(r15, r17)
            incCompletedExpandBufferAttempts$default(r14, r8, r7, r10)
            goto La4
        L60:
            kotlinx.coroutines.internal.Segment r2 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r4)
            r11 = r2
            kotlinx.coroutines.channels.ChannelSegment r11 = (kotlinx.coroutines.channels.ChannelSegment) r11
            long r2 = r11.id
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L90
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.bufferEnd$FU
            r1 = 1
            long r2 = r18 + r1
            long r4 = r11.id
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r12 = (long) r1
            long r4 = r4 * r12
            r1 = r14
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L8c
            long r0 = r11.id
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r2
            long r0 = r0 * r2
            long r0 = r0 - r18
            r14.incCompletedExpandBufferAttempts(r0)
            goto La4
        L8c:
            incCompletedExpandBufferAttempts$default(r14, r8, r7, r10)
            goto La4
        L90:
            boolean r2 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r2 == 0) goto La3
            long r2 = r11.id
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L9d
            goto La3
        L9d:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        La3:
            r10 = r11
        La4:
            return r10
    }

    private final kotlinx.coroutines.channels.ChannelSegment<E> findSegmentReceive(long r10, kotlinx.coroutines.channels.ChannelSegment<E> r12) {
            r9 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            kotlin.reflect.KFunction r1 = kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction()
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
        L8:
            r2 = r12
            kotlinx.coroutines.internal.Segment r2 = (kotlinx.coroutines.internal.Segment) r2
            java.lang.Object r2 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.findSegmentInternal(r2, r10, r1)
            boolean r3 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r2)
            if (r3 != 0) goto L49
            kotlinx.coroutines.internal.Segment r3 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r2)
        L19:
            java.lang.Object r4 = r0.get(r9)
            kotlinx.coroutines.internal.Segment r4 = (kotlinx.coroutines.internal.Segment) r4
            long r5 = r4.id
            long r7 = r3.id
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L28
            goto L49
        L28:
            boolean r5 = r3.tryIncPointers$kotlinx_coroutines_core()
            if (r5 != 0) goto L2f
            goto L8
        L2f:
            boolean r5 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r9, r4, r3)
            if (r5 == 0) goto L3f
            boolean r0 = r4.decPointers$kotlinx_coroutines_core()
            if (r0 == 0) goto L49
            r4.remove()
            goto L49
        L3f:
            boolean r4 = r3.decPointers$kotlinx_coroutines_core()
            if (r4 == 0) goto L19
            r3.remove()
            goto L19
        L49:
            boolean r0 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r2)
            r1 = 0
            if (r0 == 0) goto L66
            r9.completeCloseOrCancel()
            long r10 = r12.id
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r0
            long r10 = r10 * r2
            long r2 = r9.getSendersCounter$kotlinx_coroutines_core()
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 >= 0) goto Le6
            r12.cleanPrev()
            goto Le6
        L66:
            kotlinx.coroutines.internal.Segment r12 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r2)
            kotlinx.coroutines.channels.ChannelSegment r12 = (kotlinx.coroutines.channels.ChannelSegment) r12
            boolean r0 = r9.isRendezvousOrUnlimited()
            if (r0 != 0) goto Lb1
            long r2 = r9.getBufferEndCounter()
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r4 = (long) r0
            long r2 = r2 / r4
            int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r0 > 0) goto Lb1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
        L80:
            java.lang.Object r2 = r0.get(r9)
            kotlinx.coroutines.internal.Segment r2 = (kotlinx.coroutines.internal.Segment) r2
            long r3 = r2.id
            r5 = r12
            kotlinx.coroutines.internal.Segment r5 = (kotlinx.coroutines.internal.Segment) r5
            long r6 = r5.id
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 >= 0) goto Lb1
            boolean r3 = r5.tryIncPointers$kotlinx_coroutines_core()
            if (r3 == 0) goto Lb1
            boolean r3 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r9, r2, r5)
            if (r3 == 0) goto La7
            boolean r0 = r2.decPointers$kotlinx_coroutines_core()
            if (r0 == 0) goto Lb1
            r2.remove()
            goto Lb1
        La7:
            boolean r2 = r5.decPointers$kotlinx_coroutines_core()
            if (r2 == 0) goto L80
            r5.remove()
            goto L80
        Lb1:
            long r2 = r12.id
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 <= 0) goto Ld2
            long r10 = r12.id
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r0
            long r10 = r10 * r2
            r9.updateReceiversCounterIfLower(r10)
            long r10 = r12.id
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r0
            long r10 = r10 * r2
            long r2 = r9.getSendersCounter$kotlinx_coroutines_core()
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 >= 0) goto Le6
            r12.cleanPrev()
            goto Le6
        Ld2:
            boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r0 == 0) goto Le5
            long r0 = r12.id
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r10 != 0) goto Ldf
            goto Le5
        Ldf:
            java.lang.AssertionError r10 = new java.lang.AssertionError
            r10.<init>()
            throw r10
        Le5:
            r1 = r12
        Le6:
            return r1
    }

    private final kotlinx.coroutines.channels.ChannelSegment<E> findSegmentSend(long r10, kotlinx.coroutines.channels.ChannelSegment<E> r12) {
            r9 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendSegment$FU
            kotlin.reflect.KFunction r1 = kotlinx.coroutines.channels.BufferedChannelKt.createSegmentFunction()
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
        L8:
            r2 = r12
            kotlinx.coroutines.internal.Segment r2 = (kotlinx.coroutines.internal.Segment) r2
            java.lang.Object r2 = kotlinx.coroutines.internal.ConcurrentLinkedListKt.findSegmentInternal(r2, r10, r1)
            boolean r3 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r2)
            if (r3 != 0) goto L49
            kotlinx.coroutines.internal.Segment r3 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r2)
        L19:
            java.lang.Object r4 = r0.get(r9)
            kotlinx.coroutines.internal.Segment r4 = (kotlinx.coroutines.internal.Segment) r4
            long r5 = r4.id
            long r7 = r3.id
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 < 0) goto L28
            goto L49
        L28:
            boolean r5 = r3.tryIncPointers$kotlinx_coroutines_core()
            if (r5 != 0) goto L2f
            goto L8
        L2f:
            boolean r5 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r9, r4, r3)
            if (r5 == 0) goto L3f
            boolean r0 = r4.decPointers$kotlinx_coroutines_core()
            if (r0 == 0) goto L49
            r4.remove()
            goto L49
        L3f:
            boolean r4 = r3.decPointers$kotlinx_coroutines_core()
            if (r4 == 0) goto L19
            r3.remove()
            goto L19
        L49:
            boolean r0 = kotlinx.coroutines.internal.SegmentOrClosed.m8191isClosedimpl(r2)
            r1 = 0
            if (r0 == 0) goto L65
            r9.completeCloseOrCancel()
            long r10 = r12.id
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r0
            long r10 = r10 * r2
            long r2 = r9.getReceiversCounter$kotlinx_coroutines_core()
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 >= 0) goto La0
            r12.cleanPrev()
            goto La0
        L65:
            kotlinx.coroutines.internal.Segment r12 = kotlinx.coroutines.internal.SegmentOrClosed.m8189getSegmentimpl(r2)
            kotlinx.coroutines.channels.ChannelSegment r12 = (kotlinx.coroutines.channels.ChannelSegment) r12
            long r2 = r12.id
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 <= 0) goto L8c
            long r10 = r12.id
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r0
            long r10 = r10 * r2
            r9.updateSendersCounterIfLower(r10)
            long r10 = r12.id
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r0
            long r10 = r10 * r2
            long r2 = r9.getReceiversCounter$kotlinx_coroutines_core()
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 >= 0) goto La0
            r12.cleanPrev()
            goto La0
        L8c:
            boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r0 == 0) goto L9f
            long r0 = r12.id
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r10 != 0) goto L99
            goto L9f
        L99:
            java.lang.AssertionError r10 = new java.lang.AssertionError
            r10.<init>()
            throw r10
        L9f:
            r1 = r12
        La0:
            return r1
    }

    private final java.lang.Object getAndUpdate$atomicfu(java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3, kotlin.jvm.functions.Function1<java.lang.Object, ? extends java.lang.Object> r4, java.lang.Object r5) {
            r2 = this;
        L0:
            java.lang.Object r0 = r3.get(r5)
            java.lang.Object r1 = r4.invoke(r0)
            boolean r1 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r3, r5, r0, r1)
            if (r1 == 0) goto L0
            return r0
    }

    private final long getBufferEndCounter() {
            r2 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.bufferEnd$FU
            long r0 = r0.get(r2)
            return r0
    }

    public static /* synthetic */ void getOnReceive$annotations() {
            return
    }

    public static /* synthetic */ void getOnReceiveCatching$annotations() {
            return
    }

    public static /* synthetic */ void getOnReceiveOrNull$annotations() {
            return
    }

    public static /* synthetic */ void getOnSend$annotations() {
            return
    }

    private static /* synthetic */ void getOnUndeliveredElementReceiveCancellationConstructor$annotations() {
            return
    }

    private final java.lang.Throwable getReceiveException() {
            r2 = this;
            java.lang.Throwable r0 = r2.getCloseCause()
            if (r0 != 0) goto Lf
            kotlinx.coroutines.channels.ClosedReceiveChannelException r0 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.String r1 = "Channel was closed"
            r0.<init>(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
        Lf:
            return r0
    }

    private final void incCompletedExpandBufferAttempts(long r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.completedExpandBuffersAndPauseFlag$FU
            long r5 = r0.addAndGet(r4, r5)
            r0 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r5 = r5 & r0
            r2 = 0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L1b
        Lf:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = kotlinx.coroutines.channels.BufferedChannel.completedExpandBuffersAndPauseFlag$FU
            long r5 = r5.get(r4)
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L1b
            goto Lf
        L1b:
            return
    }

    static /* synthetic */ void incCompletedExpandBufferAttempts$default(kotlinx.coroutines.channels.BufferedChannel r0, long r1, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 1
            if (r3 == 0) goto L8
            r1 = 1
        L8:
            r0.incCompletedExpandBufferAttempts(r1)
            return
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts"
            r0.<init>(r1)
            throw r0
    }

    private final void invokeCloseHandler() {
            r3 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.closeHandler$FU
        L2:
            java.lang.Object r1 = r0.get(r3)
            if (r1 != 0) goto Ld
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p()
            goto L11
        Ld:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p()
        L11:
            boolean r2 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r3, r1, r2)
            if (r2 == 0) goto L2
            if (r1 != 0) goto L1a
            return
        L1a:
            r0 = 1
            java.lang.Object r0 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r1, r0)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Throwable r0 = r3.getCloseCause()
            r1.invoke(r0)
            return
    }

    private final boolean isCellNonEmpty(kotlinx.coroutines.channels.ChannelSegment<E> r5, int r6, long r7) {
            r4 = this;
        L0:
            java.lang.Object r0 = r5.getState$kotlinx_coroutines_core(r6)
            r1 = 0
            if (r0 == 0) goto L48
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            if (r0 != r2) goto Le
            goto L48
        Le:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            r6 = 1
            if (r0 != r5) goto L14
            return r6
        L14:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            if (r0 != r5) goto L1b
            return r1
        L1b:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r0 != r5) goto L22
            return r1
        L22:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            if (r0 != r5) goto L29
            return r1
        L29:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$getPOISONED$p()
            if (r0 != r5) goto L30
            return r1
        L30:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_EB$p()
            if (r0 != r5) goto L37
            return r6
        L37:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_RCV$p()
            if (r0 != r5) goto L3e
            return r1
        L3e:
            long r2 = r4.getReceiversCounter$kotlinx_coroutines_core()
            int r5 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r5 != 0) goto L47
            r1 = r6
        L47:
            return r1
        L48:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getPOISONED$p()
            boolean r0 = r5.casState$kotlinx_coroutines_core(r6, r0, r2)
            if (r0 == 0) goto L0
            r4.expandBuffer()
            return r1
    }

    private final boolean isClosed(long r7, boolean r9) {
            r6 = this;
            r0 = 60
            long r0 = r7 >> r0
            int r0 = (int) r0
            r1 = 0
            if (r0 == 0) goto L42
            r2 = 1
            if (r0 == r2) goto L42
            r3 = 2
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r0 == r3) goto L35
            r9 = 3
            if (r0 != r9) goto L1c
            long r7 = r7 & r4
            r6.completeCancel(r7)
        L1a:
            r1 = r2
            goto L42
        L1c:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "unexpected close status: "
            r7.<init>(r8)
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L35:
            long r7 = r7 & r4
            r6.completeClose(r7)
            if (r9 == 0) goto L1a
            boolean r7 = r6.hasElements$kotlinx_coroutines_core()
            if (r7 != 0) goto L42
            goto L1a
        L42:
            return r1
    }

    public static /* synthetic */ void isClosedForReceive$annotations() {
            return
    }

    private final boolean isClosedForReceive0(long r2) {
            r1 = this;
            r0 = 1
            boolean r2 = r1.isClosed(r2, r0)
            return r2
    }

    public static /* synthetic */ void isClosedForSend$annotations() {
            return
    }

    private final boolean isClosedForSend0(long r2) {
            r1 = this;
            r0 = 0
            boolean r2 = r1.isClosed(r2, r0)
            return r2
    }

    public static /* synthetic */ void isEmpty$annotations() {
            return
    }

    private final boolean isRendezvousOrUnlimited() {
            r4 = this;
            long r0 = r4.getBufferEndCounter()
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L16
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L14
            goto L16
        L14:
            r0 = 0
            goto L17
        L16:
            r0 = 1
        L17:
            return r0
    }

    private final void loop$atomicfu(java.util.concurrent.atomic.AtomicLongFieldUpdater r3, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r4, java.lang.Object r5) {
            r2 = this;
        L0:
            long r0 = r3.get(r5)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.invoke(r0)
            goto L0
    }

    private final void loop$atomicfu(java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2, kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r3, java.lang.Object r4) {
            r1 = this;
        L0:
            java.lang.Object r0 = r2.get(r4)
            r3.invoke(r0)
            goto L0
    }

    private final long markAllEmptyCellsAsClosed(kotlinx.coroutines.channels.ChannelSegment<E> r8) {
            r7 = this;
        L0:
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3c
            long r3 = r8.id
            int r5 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r7.getReceiversCounter$kotlinx_coroutines_core()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L1a
            return r1
        L1a:
            java.lang.Object r1 = r8.getState$kotlinx_coroutines_core(r0)
            if (r1 == 0) goto L2c
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            if (r1 != r2) goto L27
            goto L2c
        L27:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            if (r1 != r2) goto L39
            return r3
        L2c:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r1 = r8.casState$kotlinx_coroutines_core(r0, r1, r2)
            if (r1 == 0) goto L1a
            r8.onSlotCleaned()
        L39:
            int r0 = r0 + (-1)
            goto L4
        L3c:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r8 = r8.getPrev()
            kotlinx.coroutines.channels.ChannelSegment r8 = (kotlinx.coroutines.channels.ChannelSegment) r8
            if (r8 != 0) goto L0
            return r1
    }

    private final void markCancellationStarted() {
            r7 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
        L2:
            long r2 = r6.get(r7)
            r0 = 60
            long r0 = r2 >> r0
            int r0 = (int) r0
            if (r0 != 0) goto L20
            r0 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r0 = r0 & r2
            r4 = 1
            long r4 = kotlinx.coroutines.channels.BufferedChannelKt.access$constructSendersAndCloseStatus(r0, r4)
            r0 = r6
            r1 = r7
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L2
        L20:
            return
    }

    private final void markCancelled() {
            r7 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
        L2:
            long r2 = r6.get(r7)
            r0 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r0 = r0 & r2
            r4 = 3
            long r4 = kotlinx.coroutines.channels.BufferedChannelKt.access$constructSendersAndCloseStatus(r0, r4)
            r0 = r6
            r1 = r7
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L2
            return
    }

    private final void markClosed() {
            r7 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
        L2:
            long r2 = r6.get(r7)
            r0 = 60
            long r0 = r2 >> r0
            int r0 = (int) r0
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r0 == 0) goto L1e
            r1 = 1
            if (r0 == r1) goto L16
            return
        L16:
            long r0 = r2 & r4
            r4 = 3
            long r0 = kotlinx.coroutines.channels.BufferedChannelKt.access$constructSendersAndCloseStatus(r0, r4)
            goto L25
        L1e:
            long r0 = r2 & r4
            r4 = 2
            long r0 = kotlinx.coroutines.channels.BufferedChannelKt.access$constructSendersAndCloseStatus(r0, r4)
        L25:
            r4 = r0
            r0 = r6
            r1 = r7
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L2
            return
    }

    private final void moveSegmentBufferEndToSpecifiedOrLast(long r6, kotlinx.coroutines.channels.ChannelSegment<E> r8) {
            r5 = this;
        L0:
            long r0 = r8.id
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 >= 0) goto L11
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r8.getNext()
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r8 = r0
            goto L0
        L11:
            boolean r6 = r8.isRemoved()
            if (r6 == 0) goto L22
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r6 = r8.getNext()
            kotlinx.coroutines.channels.ChannelSegment r6 = (kotlinx.coroutines.channels.ChannelSegment) r6
            if (r6 != 0) goto L20
            goto L22
        L20:
            r8 = r6
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
        L24:
            java.lang.Object r7 = r6.get(r5)
            kotlinx.coroutines.internal.Segment r7 = (kotlinx.coroutines.internal.Segment) r7
            long r0 = r7.id
            r2 = r8
            kotlinx.coroutines.internal.Segment r2 = (kotlinx.coroutines.internal.Segment) r2
            long r3 = r2.id
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L36
            goto L4c
        L36:
            boolean r0 = r2.tryIncPointers$kotlinx_coroutines_core()
            if (r0 != 0) goto L3d
            goto L11
        L3d:
            boolean r0 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r6, r5, r7, r2)
            if (r0 == 0) goto L4d
            boolean r6 = r7.decPointers$kotlinx_coroutines_core()
            if (r6 == 0) goto L4c
            r7.remove()
        L4c:
            return
        L4d:
            boolean r7 = r2.decPointers$kotlinx_coroutines_core()
            if (r7 == 0) goto L24
            r2.remove()
            goto L24
    }

    private final void onClosedReceiveCatchingOnNoWaiterSuspend(kotlinx.coroutines.CancellableContinuation<? super kotlinx.coroutines.channels.ChannelResult<? extends E>> r3) {
            r2 = this;
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            kotlinx.coroutines.channels.ChannelResult$Companion r0 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r1 = r2.getCloseCause()
            java.lang.Object r0 = r0.m8149closedJP2dKIU(r1)
            kotlinx.coroutines.channels.ChannelResult r0 = kotlinx.coroutines.channels.ChannelResult.m8136boximpl(r0)
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r3.resumeWith(r0)
            return
    }

    private final void onClosedReceiveOnNoWaiterSuspend(kotlinx.coroutines.CancellableContinuation<? super E> r2) {
            r1 = this;
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Throwable r0 = r1.getReceiveException()
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r2.resumeWith(r0)
            return
    }

    private final void onClosedSelectOnReceive(kotlinx.coroutines.selects.SelectInstance<?> r2) {
            r1 = this;
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            r2.selectInRegistrationPhase(r0)
            return
    }

    private final void onClosedSelectOnSend(E r3, kotlinx.coroutines.selects.SelectInstance<?> r4) {
            r2 = this;
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r2.onUndeliveredElement
            if (r0 == 0) goto Lb
            kotlin.coroutines.CoroutineContext r1 = r4.getContext()
            kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElement(r0, r3, r1)
        Lb:
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            r4.selectInRegistrationPhase(r3)
            return
    }

    private final java.lang.Object onClosedSend(E r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r5 = this;
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r7)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r2 = r5.onUndeliveredElement
            if (r2 == 0) goto L47
            r3 = 2
            r4 = 0
            kotlinx.coroutines.internal.UndeliveredElementException r6 = kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(r2, r6, r4, r3, r4)
            if (r6 == 0) goto L47
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.Throwable r2 = r5.getSendException()
            kotlin.ExceptionsKt.addSuppressed(r6, r2)
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            boolean r2 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r2 == 0) goto L3b
            boolean r2 = r1 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r2 != 0) goto L34
            goto L3b
        L34:
            r2 = r1
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r2
            java.lang.Throwable r6 = kotlinx.coroutines.internal.StackTraceRecoveryKt.access$recoverFromStackFrame(r6, r2)
        L3b:
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m6622constructorimpl(r6)
            r1.resumeWith(r6)
            goto L6c
        L47:
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Throwable r6 = r5.getSendException()
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            boolean r2 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r2 == 0) goto L61
            boolean r2 = r1 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r2 != 0) goto L5a
            goto L61
        L5a:
            r2 = r1
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r2 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r2
            java.lang.Throwable r6 = kotlinx.coroutines.internal.StackTraceRecoveryKt.access$recoverFromStackFrame(r6, r2)
        L61:
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m6622constructorimpl(r6)
            r1.resumeWith(r6)
        L6c:
            java.lang.Object r6 = r0.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r0) goto L79
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L79:
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r7) goto L80
            return r6
        L80:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
    }

    private final void onClosedSendOnNoWaiterSuspend(E r3, kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> r4) {
            r2 = this;
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r2.onUndeliveredElement
            if (r0 == 0) goto Lb
            kotlin.coroutines.CoroutineContext r1 = r4.getContext()
            kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElement(r0, r3, r1)
        Lb:
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Throwable r3 = r2.getSendException()
            boolean r0 = kotlinx.coroutines.DebugKt.getRECOVER_STACK_TRACES()
            if (r0 == 0) goto L23
            boolean r0 = r4 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r0 != 0) goto L1c
            goto L23
        L1c:
            r0 = r4
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r0 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r0
            java.lang.Throwable r3 = kotlinx.coroutines.internal.StackTraceRecoveryKt.access$recoverFromStackFrame(r3, r0)
        L23:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m6622constructorimpl(r3)
            r4.resumeWith(r3)
            return
    }

    private final void prepareReceiverForSuspension(kotlinx.coroutines.Waiter r1, kotlinx.coroutines.channels.ChannelSegment<E> r2, int r3) {
            r0 = this;
            r0.onReceiveEnqueued()
            kotlinx.coroutines.internal.Segment r2 = (kotlinx.coroutines.internal.Segment) r2
            r1.invokeOnCancellation(r2, r3)
            return
    }

    private final void prepareSenderForSuspension(kotlinx.coroutines.Waiter r2, kotlinx.coroutines.channels.ChannelSegment<E> r3, int r4) {
            r1 = this;
            kotlinx.coroutines.internal.Segment r3 = (kotlinx.coroutines.internal.Segment) r3
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            int r4 = r4 + r0
            r2.invokeOnCancellation(r3, r4)
            return
    }

    private final java.lang.Object processResultSelectReceive(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r2 == r1) goto L7
            return r2
        L7:
            java.lang.Throwable r1 = r0.getReceiveException()
            throw r1
    }

    private final java.lang.Object processResultSelectReceiveCatching(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r2 != r1) goto L11
            kotlinx.coroutines.channels.ChannelResult$Companion r1 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r2 = r0.getCloseCause()
            java.lang.Object r1 = r1.m8149closedJP2dKIU(r2)
            goto L17
        L11:
            kotlinx.coroutines.channels.ChannelResult$Companion r1 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Object r1 = r1.m8151successJP2dKIU(r2)
        L17:
            kotlinx.coroutines.channels.ChannelResult r1 = kotlinx.coroutines.channels.ChannelResult.m8136boximpl(r1)
            return r1
    }

    private final java.lang.Object processResultSelectReceiveOrNull(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r2 != r1) goto L13
            java.lang.Throwable r1 = r0.getCloseCause()
            if (r1 != 0) goto Le
            r2 = 0
            goto L13
        Le:
            java.lang.Throwable r1 = r0.getReceiveException()
            throw r1
        L13:
            return r2
    }

    private final java.lang.Object processResultSelectSend(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r2 == r1) goto L7
            return r0
        L7:
            java.lang.Throwable r1 = r0.getSendException()
            throw r1
    }

    static /* synthetic */ <E> java.lang.Object receive$suspendImpl(kotlinx.coroutines.channels.BufferedChannel<E> r11, kotlin.coroutines.Continuation<? super E> r12) {
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getReceiveSegment$FU$p()
            java.lang.Object r0 = r0.get(r11)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        La:
            boolean r1 = r11.isClosedForReceive()
            if (r1 != 0) goto L72
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getReceivers$FU$p()
            long r8 = r1.getAndIncrement(r11)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r8 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r3 = r8 % r3
            int r10 = (int) r3
            long r3 = r0.id
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L31
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentReceive(r11, r1, r0)
            if (r1 != 0) goto L30
            goto La
        L30:
            r0 = r1
        L31:
            r7 = 0
            r2 = r11
            r3 = r0
            r4 = r10
            r5 = r8
            java.lang.Object r1 = access$updateCellReceive(r2, r3, r4, r5, r7)
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r1 == r2) goto L66
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r1 != r2) goto L52
            long r1 = r11.getSendersCounter$kotlinx_coroutines_core()
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 >= 0) goto La
            r0.cleanPrev()
            goto La
        L52:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            if (r1 != r2) goto L62
            r2 = r11
            r3 = r0
            r4 = r10
            r5 = r8
            r7 = r12
            java.lang.Object r11 = r2.receiveOnNoWaiterSuspend(r3, r4, r5, r7)
            return r11
        L62:
            r0.cleanPrev()
            return r1
        L66:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "unexpected"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L72:
            java.lang.Throwable r11 = r11.getReceiveException()
            java.lang.Throwable r11 = kotlinx.coroutines.internal.StackTraceRecoveryKt.recoverStackTrace(r11)
            throw r11
    }

    /* renamed from: receiveCatching-JP2dKIU$suspendImpl  reason: not valid java name */
    static /* synthetic */ <E> java.lang.Object m8128receiveCatchingJP2dKIU$suspendImpl(kotlinx.coroutines.channels.BufferedChannel<E> r13, kotlin.coroutines.Continuation<? super kotlinx.coroutines.channels.ChannelResult<? extends E>> r14) {
            boolean r0 = r14 instanceof kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1
            if (r0 == 0) goto L14
            r0 = r14
            kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1 r0 = (kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1 r0 = new kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1
            r0.<init>(r13, r14)
        L19:
            r6 = r0
            java.lang.Object r14 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.coroutines.channels.ChannelResult r14 = (kotlinx.coroutines.channels.ChannelResult) r14
            java.lang.Object r13 = r14.m8148unboximpl()
            goto Lb4
        L32:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3a:
            kotlin.ResultKt.throwOnFailure(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = access$getReceiveSegment$FU$p()
            java.lang.Object r14 = r14.get(r13)
            kotlinx.coroutines.channels.ChannelSegment r14 = (kotlinx.coroutines.channels.ChannelSegment) r14
        L47:
            boolean r1 = r13.isClosedForReceive()
            if (r1 == 0) goto L58
            kotlinx.coroutines.channels.ChannelResult$Companion r14 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r13 = r13.getCloseCause()
            java.lang.Object r13 = r14.m8149closedJP2dKIU(r13)
            goto Lb4
        L58:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getReceivers$FU$p()
            long r4 = r1.getAndIncrement(r13)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r7 = (long) r1
            long r7 = r4 / r7
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.id
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L79
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentReceive(r13, r7, r14)
            if (r1 != 0) goto L78
            goto L47
        L78:
            r14 = r1
        L79:
            r12 = 0
            r7 = r13
            r8 = r14
            r9 = r3
            r10 = r4
            java.lang.Object r1 = access$updateCellReceive(r7, r8, r9, r10, r12)
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r1 == r7) goto Lb5
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r1 != r7) goto L9a
            long r7 = r13.getSendersCounter$kotlinx_coroutines_core()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L47
            r14.cleanPrev()
            goto L47
        L9a:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            if (r1 != r7) goto Lab
            r6.label = r2
            r1 = r13
            r2 = r14
            java.lang.Object r13 = r1.m8129receiveCatchingOnNoWaiterSuspendGKJJFZk(r2, r3, r4, r6)
            if (r13 != r0) goto Lb4
            return r0
        Lab:
            r14.cleanPrev()
            kotlinx.coroutines.channels.ChannelResult$Companion r13 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Object r13 = r13.m8151successJP2dKIU(r1)
        Lb4:
            return r13
        Lb5:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
    }

    /* renamed from: receiveCatchingOnNoWaiterSuspend-GKJJFZk  reason: not valid java name */
    private final java.lang.Object m8129receiveCatchingOnNoWaiterSuspendGKJJFZk(kotlinx.coroutines.channels.ChannelSegment<E> r17, int r18, long r19, kotlin.coroutines.Continuation<? super kotlinx.coroutines.channels.ChannelResult<? extends E>> r21) {
            r16 = this;
            r7 = r16
            r0 = r17
            r8 = r18
            r9 = r19
            r1 = r21
            boolean r2 = r1 instanceof kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1
            if (r2 == 0) goto L1e
            r2 = r1
            kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 r2 = (kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L1e
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L23
        L1e:
            kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 r2 = new kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1
            r2.<init>(r7, r1)
        L23:
            java.lang.Object r1 = r2.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r4 = 1
            if (r3 == 0) goto L49
            if (r3 != r4) goto L41
            long r3 = r2.J$0
            int r0 = r2.I$0
            java.lang.Object r0 = r2.L$1
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            java.lang.Object r0 = r2.L$0
            kotlinx.coroutines.channels.BufferedChannel r0 = (kotlinx.coroutines.channels.BufferedChannel) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L15f
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            kotlin.ResultKt.throwOnFailure(r1)
            r2.L$0 = r7
            r2.L$1 = r0
            r2.I$0 = r8
            r2.J$0 = r9
            r2.label = r4
            r12 = r2
            kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r12)
            kotlinx.coroutines.CancellableContinuationImpl r13 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r1)
            kotlinx.coroutines.channels.ReceiveCatching r14 = new kotlinx.coroutines.channels.ReceiveCatching     // Catch: java.lang.Throwable -> L166
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$35>>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r1)     // Catch: java.lang.Throwable -> L166
            r14.<init>(r13)     // Catch: java.lang.Throwable -> L166
            r6 = r14
            kotlinx.coroutines.Waiter r6 = (kotlinx.coroutines.Waiter) r6     // Catch: java.lang.Throwable -> L166
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            java.lang.Object r1 = access$updateCellReceive(r1, r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L166
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()     // Catch: java.lang.Throwable -> L166
            if (r1 != r2) goto L87
            kotlinx.coroutines.Waiter r14 = (kotlinx.coroutines.Waiter) r14     // Catch: java.lang.Throwable -> L166
            access$prepareReceiverForSuspension(r7, r14, r0, r8)     // Catch: java.lang.Throwable -> L166
            goto L14f
        L87:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()     // Catch: java.lang.Throwable -> L166
            r8 = 0
            if (r1 != r2) goto L135
            long r1 = r16.getSendersCounter$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L166
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 >= 0) goto L99
            r17.cleanPrev()     // Catch: java.lang.Throwable -> L166
        L99:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getReceiveSegment$FU$p()     // Catch: java.lang.Throwable -> L166
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L166
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0     // Catch: java.lang.Throwable -> L166
        La3:
            boolean r1 = r16.isClosedForReceive()     // Catch: java.lang.Throwable -> L166
            if (r1 == 0) goto Lb1
            r0 = r13
            kotlinx.coroutines.CancellableContinuation r0 = (kotlinx.coroutines.CancellableContinuation) r0     // Catch: java.lang.Throwable -> L166
            access$onClosedReceiveCatchingOnNoWaiterSuspend(r7, r0)     // Catch: java.lang.Throwable -> L166
            goto L14f
        Lb1:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getReceivers$FU$p()     // Catch: java.lang.Throwable -> L166
            long r9 = r1.getAndIncrement(r7)     // Catch: java.lang.Throwable -> L166
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE     // Catch: java.lang.Throwable -> L166
            long r1 = (long) r1     // Catch: java.lang.Throwable -> L166
            long r1 = r9 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE     // Catch: java.lang.Throwable -> L166
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L166
            long r3 = r9 % r3
            int r15 = (int) r3     // Catch: java.lang.Throwable -> L166
            long r3 = r0.id     // Catch: java.lang.Throwable -> L166
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto Ld2
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentReceive(r7, r1, r0)     // Catch: java.lang.Throwable -> L166
            if (r1 != 0) goto Ld1
            goto La3
        Ld1:
            r0 = r1
        Ld2:
            r6 = r14
            kotlinx.coroutines.Waiter r6 = (kotlinx.coroutines.Waiter) r6     // Catch: java.lang.Throwable -> L166
            r1 = r16
            r2 = r0
            r3 = r15
            r4 = r9
            java.lang.Object r1 = access$updateCellReceive(r1, r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L166
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()     // Catch: java.lang.Throwable -> L166
            if (r1 != r2) goto Lf4
            r1 = r14
            kotlinx.coroutines.Waiter r1 = (kotlinx.coroutines.Waiter) r1     // Catch: java.lang.Throwable -> L166
            boolean r1 = r1 instanceof kotlinx.coroutines.Waiter     // Catch: java.lang.Throwable -> L166
            if (r1 == 0) goto Lee
            r8 = r14
            kotlinx.coroutines.Waiter r8 = (kotlinx.coroutines.Waiter) r8     // Catch: java.lang.Throwable -> L166
        Lee:
            if (r8 == 0) goto L14f
            access$prepareReceiverForSuspension(r7, r8, r0, r15)     // Catch: java.lang.Throwable -> L166
            goto L14f
        Lf4:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()     // Catch: java.lang.Throwable -> L166
            if (r1 != r2) goto L106
            long r1 = r16.getSendersCounter$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L166
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 >= 0) goto La3
            r0.cleanPrev()     // Catch: java.lang.Throwable -> L166
            goto La3
        L106:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()     // Catch: java.lang.Throwable -> L166
            if (r1 == r2) goto L129
            r0.cleanPrev()     // Catch: java.lang.Throwable -> L166
            kotlinx.coroutines.channels.ChannelResult$Companion r0 = kotlinx.coroutines.channels.ChannelResult.Companion     // Catch: java.lang.Throwable -> L166
            java.lang.Object r0 = r0.m8151successJP2dKIU(r1)     // Catch: java.lang.Throwable -> L166
            kotlinx.coroutines.channels.ChannelResult r0 = kotlinx.coroutines.channels.ChannelResult.m8136boximpl(r0)     // Catch: java.lang.Throwable -> L166
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r2 = r7.onUndeliveredElement     // Catch: java.lang.Throwable -> L166
            if (r2 == 0) goto L125
            kotlin.coroutines.CoroutineContext r3 = r13.getContext()     // Catch: java.lang.Throwable -> L166
            kotlin.jvm.functions.Function1 r8 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r2, r1, r3)     // Catch: java.lang.Throwable -> L166
        L125:
            r13.resume(r0, r8)     // Catch: java.lang.Throwable -> L166
            goto L14f
        L129:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L166
            java.lang.String r1 = "unexpected"
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L166
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L166
            throw r0     // Catch: java.lang.Throwable -> L166
        L135:
            r17.cleanPrev()     // Catch: java.lang.Throwable -> L166
            kotlinx.coroutines.channels.ChannelResult$Companion r0 = kotlinx.coroutines.channels.ChannelResult.Companion     // Catch: java.lang.Throwable -> L166
            java.lang.Object r0 = r0.m8151successJP2dKIU(r1)     // Catch: java.lang.Throwable -> L166
            kotlinx.coroutines.channels.ChannelResult r0 = kotlinx.coroutines.channels.ChannelResult.m8136boximpl(r0)     // Catch: java.lang.Throwable -> L166
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r2 = r7.onUndeliveredElement     // Catch: java.lang.Throwable -> L166
            if (r2 == 0) goto L125
            kotlin.coroutines.CoroutineContext r3 = r13.getContext()     // Catch: java.lang.Throwable -> L166
            kotlin.jvm.functions.Function1 r8 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r2, r1, r3)     // Catch: java.lang.Throwable -> L166
            goto L125
        L14f:
            java.lang.Object r1 = r13.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L15c
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r12)
        L15c:
            if (r1 != r11) goto L15f
            return r11
        L15f:
            kotlinx.coroutines.channels.ChannelResult r1 = (kotlinx.coroutines.channels.ChannelResult) r1
            java.lang.Object r0 = r1.m8148unboximpl()
            return r0
        L166:
            r0 = move-exception
            r13.releaseClaimedReusableContinuation$kotlinx_coroutines_core()
            throw r0
    }

    private final <R> R receiveImpl(java.lang.Object r13, kotlin.jvm.functions.Function1<? super E, ? extends R> r14, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.channels.ChannelSegment<E>, ? super java.lang.Integer, ? super java.lang.Long, ? extends R> r15, kotlin.jvm.functions.Function0<? extends R> r16, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.channels.ChannelSegment<E>, ? super java.lang.Integer, ? super java.lang.Long, ? extends R> r17) {
            r12 = this;
            r6 = r12
            r7 = r13
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getReceiveSegment$FU$p()
            java.lang.Object r0 = r0.get(r12)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        Lc:
            boolean r1 = r12.isClosedForReceive()
            if (r1 == 0) goto L17
            java.lang.Object r0 = r16.invoke()
            return r0
        L17:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getReceivers$FU$p()
            long r8 = r1.getAndIncrement(r12)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r8 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r3 = r8 % r3
            int r10 = (int) r3
            long r3 = r0.id
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L39
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentReceive(r12, r1, r0)
            if (r1 != 0) goto L37
            goto Lc
        L37:
            r11 = r1
            goto L3a
        L39:
            r11 = r0
        L3a:
            r0 = r12
            r1 = r11
            r2 = r10
            r3 = r8
            r5 = r13
            java.lang.Object r0 = access$updateCellReceive(r0, r1, r2, r3, r5)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r0 != r1) goto L65
            boolean r0 = r7 instanceof kotlinx.coroutines.Waiter
            if (r0 == 0) goto L51
            r0 = r7
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0
            goto L52
        L51:
            r0 = 0
        L52:
            if (r0 == 0) goto L57
            access$prepareReceiverForSuspension(r12, r0, r11, r10)
        L57:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            r2 = r15
            java.lang.Object r0 = r15.invoke(r11, r0, r1)
            goto L96
        L65:
            r2 = r15
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r0 != r1) goto L79
            long r0 = r12.getSendersCounter$kotlinx_coroutines_core()
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 >= 0) goto L77
            r11.cleanPrev()
        L77:
            r0 = r11
            goto Lc
        L79:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            if (r0 != r1) goto L8e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            r2 = r17
            java.lang.Object r0 = r2.invoke(r11, r0, r1)
            goto L96
        L8e:
            r11.cleanPrev()
            r1 = r14
            java.lang.Object r0 = r14.invoke(r0)
        L96:
            return r0
    }

    static /* synthetic */ java.lang.Object receiveImpl$default(kotlinx.coroutines.channels.BufferedChannel r8, java.lang.Object r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function3 r11, kotlin.jvm.functions.Function0 r12, kotlin.jvm.functions.Function3 r13, int r14, java.lang.Object r15) {
            if (r15 != 0) goto L96
            r14 = r14 & 16
            if (r14 == 0) goto La
            kotlinx.coroutines.channels.BufferedChannel$receiveImpl$1 r13 = kotlinx.coroutines.channels.BufferedChannel$receiveImpl$1.INSTANCE
            kotlin.jvm.functions.Function3 r13 = (kotlin.jvm.functions.Function3) r13
        La:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = access$getReceiveSegment$FU$p()
            java.lang.Object r14 = r14.get(r8)
            kotlinx.coroutines.channels.ChannelSegment r14 = (kotlinx.coroutines.channels.ChannelSegment) r14
        L14:
            boolean r15 = r8.isClosedForReceive()
            if (r15 == 0) goto L1f
            java.lang.Object r8 = r12.invoke()
            return r8
        L1f:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r15 = access$getReceivers$FU$p()
            long r6 = r15.getAndIncrement(r8)
            int r15 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r0 = (long) r15
            long r0 = r6 / r0
            int r15 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r15
            long r2 = r6 % r2
            int r15 = (int) r2
            long r2 = r14.id
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L40
            kotlinx.coroutines.channels.ChannelSegment r0 = access$findSegmentReceive(r8, r0, r14)
            if (r0 != 0) goto L3f
            goto L14
        L3f:
            r14 = r0
        L40:
            r0 = r8
            r1 = r14
            r2 = r15
            r3 = r6
            r5 = r9
            java.lang.Object r0 = access$updateCellReceive(r0, r1, r2, r3, r5)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r0 != r1) goto L69
            boolean r10 = r9 instanceof kotlinx.coroutines.Waiter
            if (r10 == 0) goto L56
            kotlinx.coroutines.Waiter r9 = (kotlinx.coroutines.Waiter) r9
            goto L57
        L56:
            r9 = 0
        L57:
            if (r9 == 0) goto L5c
            access$prepareReceiverForSuspension(r8, r9, r14, r15)
        L5c:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r15)
            java.lang.Long r9 = java.lang.Long.valueOf(r6)
            java.lang.Object r8 = r11.invoke(r14, r8, r9)
            goto L95
        L69:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r0 != r1) goto L7b
            long r0 = r8.getSendersCounter$kotlinx_coroutines_core()
            int r15 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r15 >= 0) goto L14
            r14.cleanPrev()
            goto L14
        L7b:
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            if (r0 != r8) goto L8e
            java.lang.Integer r8 = java.lang.Integer.valueOf(r15)
            java.lang.Long r9 = java.lang.Long.valueOf(r6)
            java.lang.Object r8 = r13.invoke(r14, r8, r9)
            goto L95
        L8e:
            r14.cleanPrev()
            java.lang.Object r8 = r10.invoke(r0)
        L95:
            return r8
        L96:
            java.lang.UnsupportedOperationException r8 = new java.lang.UnsupportedOperationException
            java.lang.String r9 = "Super calls with default arguments not supported in this target, function: receiveImpl"
            r8.<init>(r9)
            throw r8
    }

    private final void receiveImplOnNoWaiter(kotlinx.coroutines.channels.ChannelSegment<E> r7, int r8, long r9, kotlinx.coroutines.Waiter r11, kotlin.jvm.functions.Function1<? super E, kotlin.Unit> r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13) {
            r6 = this;
            java.lang.Object r0 = access$updateCellReceive(r6, r7, r8, r9, r11)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r0 != r1) goto Lf
            access$prepareReceiverForSuspension(r6, r11, r7, r8)
            goto La4
        Lf:
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r0 != r8) goto L9e
            long r0 = r6.getSendersCounter$kotlinx_coroutines_core()
            int r8 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r8 >= 0) goto L20
            r7.cleanPrev()
        L20:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = access$getReceiveSegment$FU$p()
            java.lang.Object r7 = r7.get(r6)
            kotlinx.coroutines.channels.ChannelSegment r7 = (kotlinx.coroutines.channels.ChannelSegment) r7
        L2a:
            boolean r8 = r6.isClosedForReceive()
            if (r8 == 0) goto L35
            r13.invoke()
            goto La4
        L35:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = access$getReceivers$FU$p()
            long r8 = r8.getAndIncrement(r6)
            int r10 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r0 = (long) r10
            long r0 = r8 / r0
            int r10 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r10
            long r2 = r8 % r2
            int r10 = (int) r2
            long r2 = r7.id
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L56
            kotlinx.coroutines.channels.ChannelSegment r0 = access$findSegmentReceive(r6, r0, r7)
            if (r0 != 0) goto L55
            goto L2a
        L55:
            r7 = r0
        L56:
            r0 = r6
            r1 = r7
            r2 = r10
            r3 = r8
            r5 = r11
            java.lang.Object r0 = access$updateCellReceive(r0, r1, r2, r3, r5)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r0 != r1) goto L73
            boolean r8 = r11 instanceof kotlinx.coroutines.Waiter
            if (r8 == 0) goto L6a
            goto L6b
        L6a:
            r11 = 0
        L6b:
            if (r11 == 0) goto L70
            access$prepareReceiverForSuspension(r6, r11, r7, r10)
        L70:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto La4
        L73:
            kotlinx.coroutines.internal.Symbol r10 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r0 != r10) goto L85
            long r0 = r6.getSendersCounter$kotlinx_coroutines_core()
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 >= 0) goto L2a
            r7.cleanPrev()
            goto L2a
        L85:
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            if (r0 == r8) goto L92
            r7.cleanPrev()
            r12.invoke(r0)
            goto La4
        L92:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "unexpected"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L9e:
            r7.cleanPrev()
            r12.invoke(r0)
        La4:
            return
    }

    private final java.lang.Object receiveOnNoWaiterSuspend(kotlinx.coroutines.channels.ChannelSegment<E> r10, int r11, long r12, kotlin.coroutines.Continuation<? super E> r14) {
            r9 = this;
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r14)
            kotlinx.coroutines.CancellableContinuationImpl r0 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r0)
            r6 = r0
            kotlinx.coroutines.Waiter r6 = (kotlinx.coroutines.Waiter) r6     // Catch: java.lang.Throwable -> Le2
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            java.lang.Object r1 = access$updateCellReceive(r1, r2, r3, r4, r6)     // Catch: java.lang.Throwable -> Le2
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()     // Catch: java.lang.Throwable -> Le2
            if (r1 != r2) goto L21
            r12 = r0
            kotlinx.coroutines.Waiter r12 = (kotlinx.coroutines.Waiter) r12     // Catch: java.lang.Throwable -> Le2
            access$prepareReceiverForSuspension(r9, r12, r10, r11)     // Catch: java.lang.Throwable -> Le2
            goto Ld4
        L21:
            kotlinx.coroutines.internal.Symbol r11 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()     // Catch: java.lang.Throwable -> Le2
            r2 = 0
            if (r1 != r11) goto Lc4
            long r3 = r9.getSendersCounter$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> Le2
            int r11 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r11 >= 0) goto L33
            r10.cleanPrev()     // Catch: java.lang.Throwable -> Le2
        L33:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = access$getReceiveSegment$FU$p()     // Catch: java.lang.Throwable -> Le2
            java.lang.Object r10 = r10.get(r9)     // Catch: java.lang.Throwable -> Le2
            kotlinx.coroutines.channels.ChannelSegment r10 = (kotlinx.coroutines.channels.ChannelSegment) r10     // Catch: java.lang.Throwable -> Le2
        L3d:
            boolean r11 = r9.isClosedForReceive()     // Catch: java.lang.Throwable -> Le2
            if (r11 == 0) goto L4b
            r10 = r0
            kotlinx.coroutines.CancellableContinuation r10 = (kotlinx.coroutines.CancellableContinuation) r10     // Catch: java.lang.Throwable -> Le2
            access$onClosedReceiveOnNoWaiterSuspend(r9, r10)     // Catch: java.lang.Throwable -> Le2
            goto Ld4
        L4b:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r11 = access$getReceivers$FU$p()     // Catch: java.lang.Throwable -> Le2
            long r11 = r11.getAndIncrement(r9)     // Catch: java.lang.Throwable -> Le2
            int r13 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE     // Catch: java.lang.Throwable -> Le2
            long r3 = (long) r13     // Catch: java.lang.Throwable -> Le2
            long r3 = r11 / r3
            int r13 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE     // Catch: java.lang.Throwable -> Le2
            long r5 = (long) r13     // Catch: java.lang.Throwable -> Le2
            long r5 = r11 % r5
            int r13 = (int) r5     // Catch: java.lang.Throwable -> Le2
            long r5 = r10.id     // Catch: java.lang.Throwable -> Le2
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 == 0) goto L6c
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentReceive(r9, r3, r10)     // Catch: java.lang.Throwable -> Le2
            if (r1 != 0) goto L6b
            goto L3d
        L6b:
            r10 = r1
        L6c:
            r8 = r0
            kotlinx.coroutines.Waiter r8 = (kotlinx.coroutines.Waiter) r8     // Catch: java.lang.Throwable -> Le2
            r3 = r9
            r4 = r10
            r5 = r13
            r6 = r11
            java.lang.Object r1 = access$updateCellReceive(r3, r4, r5, r6, r8)     // Catch: java.lang.Throwable -> Le2
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()     // Catch: java.lang.Throwable -> Le2
            if (r1 != r3) goto L8d
            r11 = r0
            kotlinx.coroutines.Waiter r11 = (kotlinx.coroutines.Waiter) r11     // Catch: java.lang.Throwable -> Le2
            boolean r11 = r11 instanceof kotlinx.coroutines.Waiter     // Catch: java.lang.Throwable -> Le2
            if (r11 == 0) goto L87
            r2 = r0
            kotlinx.coroutines.Waiter r2 = (kotlinx.coroutines.Waiter) r2     // Catch: java.lang.Throwable -> Le2
        L87:
            if (r2 == 0) goto Ld4
            access$prepareReceiverForSuspension(r9, r2, r10, r13)     // Catch: java.lang.Throwable -> Le2
            goto Ld4
        L8d:
            kotlinx.coroutines.internal.Symbol r13 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()     // Catch: java.lang.Throwable -> Le2
            if (r1 != r13) goto L9f
            long r3 = r9.getSendersCounter$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> Le2
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 >= 0) goto L3d
            r10.cleanPrev()     // Catch: java.lang.Throwable -> Le2
            goto L3d
        L9f:
            kotlinx.coroutines.internal.Symbol r11 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()     // Catch: java.lang.Throwable -> Le2
            if (r1 == r11) goto Lb8
            r10.cleanPrev()     // Catch: java.lang.Throwable -> Le2
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r10 = r9.onUndeliveredElement     // Catch: java.lang.Throwable -> Le2
            if (r10 == 0) goto Lb4
            kotlin.coroutines.CoroutineContext r11 = r0.getContext()     // Catch: java.lang.Throwable -> Le2
            kotlin.jvm.functions.Function1 r2 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r10, r1, r11)     // Catch: java.lang.Throwable -> Le2
        Lb4:
            r0.resume(r1, r2)     // Catch: java.lang.Throwable -> Le2
            goto Ld4
        Lb8:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Le2
            java.lang.String r11 = "unexpected"
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> Le2
            r10.<init>(r11)     // Catch: java.lang.Throwable -> Le2
            throw r10     // Catch: java.lang.Throwable -> Le2
        Lc4:
            r10.cleanPrev()     // Catch: java.lang.Throwable -> Le2
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r10 = r9.onUndeliveredElement     // Catch: java.lang.Throwable -> Le2
            if (r10 == 0) goto Lb4
            kotlin.coroutines.CoroutineContext r11 = r0.getContext()     // Catch: java.lang.Throwable -> Le2
            kotlin.jvm.functions.Function1 r2 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r10, r1, r11)     // Catch: java.lang.Throwable -> Le2
            goto Lb4
        Ld4:
            java.lang.Object r10 = r0.getResult()
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r10 != r11) goto Le1
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r14)
        Le1:
            return r10
        Le2:
            r10 = move-exception
            r0.releaseClaimedReusableContinuation$kotlinx_coroutines_core()
            throw r10
    }

    private final void registerSelectForReceive(kotlinx.coroutines.selects.SelectInstance<?> r11, java.lang.Object r12) {
            r10 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = access$getReceiveSegment$FU$p()
            java.lang.Object r12 = r12.get(r10)
            kotlinx.coroutines.channels.ChannelSegment r12 = (kotlinx.coroutines.channels.ChannelSegment) r12
        La:
            boolean r0 = r10.isClosedForReceive()
            if (r0 == 0) goto L14
            r10.onClosedSelectOnReceive(r11)
            goto L70
        L14:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = access$getReceivers$FU$p()
            long r7 = r0.getAndIncrement(r10)
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r0 = (long) r0
            long r0 = r7 / r0
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r2
            long r2 = r7 % r2
            int r9 = (int) r2
            long r2 = r12.id
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L35
            kotlinx.coroutines.channels.ChannelSegment r0 = access$findSegmentReceive(r10, r0, r12)
            if (r0 != 0) goto L34
            goto La
        L34:
            r12 = r0
        L35:
            r1 = r10
            r2 = r12
            r3 = r9
            r4 = r7
            r6 = r11
            java.lang.Object r0 = access$updateCellReceive(r1, r2, r3, r4, r6)
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r0 != r1) goto L52
            boolean r0 = r11 instanceof kotlinx.coroutines.Waiter
            if (r0 == 0) goto L4b
            kotlinx.coroutines.Waiter r11 = (kotlinx.coroutines.Waiter) r11
            goto L4c
        L4b:
            r11 = 0
        L4c:
            if (r11 == 0) goto L70
            access$prepareReceiverForSuspension(r10, r11, r12, r9)
            goto L70
        L52:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r0 != r1) goto L64
            long r0 = r10.getSendersCounter$kotlinx_coroutines_core()
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 >= 0) goto La
            r12.cleanPrev()
            goto La
        L64:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            if (r0 == r1) goto L71
            r12.cleanPrev()
            r11.selectInRegistrationPhase(r0)
        L70:
            return
        L71:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "unexpected"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    private final void removeUnprocessedElements(kotlinx.coroutines.channels.ChannelSegment<E> r12) {
            r11 = this;
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r11.onUndeliveredElement
            r1 = 0
            r2 = 1
            java.lang.Object r3 = kotlinx.coroutines.internal.InlineList.m8174constructorimpl$default(r1, r2, r1)
        L8:
            int r4 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            int r4 = r4 - r2
        Lb:
            r5 = -1
            if (r5 >= r4) goto Lb3
            long r6 = r12.id
            int r8 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L16:
            java.lang.Object r8 = r12.getState$kotlinx_coroutines_core(r4)
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            if (r8 == r9) goto Lbb
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            if (r8 != r9) goto L48
            long r9 = r11.getReceiversCounter$kotlinx_coroutines_core()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r8 = r12.casState$kotlinx_coroutines_core(r4, r8, r9)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L40
            java.lang.Object r5 = r12.getElement$kotlinx_coroutines_core(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElementCatchingException(r0, r5, r1)
        L40:
            r12.cleanElement$kotlinx_coroutines_core(r4)
            r12.onSlotCleaned()
            goto Laf
        L48:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            if (r8 == r9) goto La2
            if (r8 != 0) goto L51
            goto La2
        L51:
            boolean r9 = r8 instanceof kotlinx.coroutines.Waiter
            if (r9 != 0) goto L6e
            boolean r9 = r8 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r9 == 0) goto L5a
            goto L6e
        L5a:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_EB$p()
            if (r8 == r9) goto Lbb
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_RCV$p()
            if (r8 != r9) goto L67
            goto Lbb
        L67:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_EB$p()
            if (r8 == r9) goto L16
            goto Laf
        L6e:
            long r9 = r11.getReceiversCounter$kotlinx_coroutines_core()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            boolean r9 = r8 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r9 == 0) goto L80
            r9 = r8
            kotlinx.coroutines.channels.WaiterEB r9 = (kotlinx.coroutines.channels.WaiterEB) r9
            kotlinx.coroutines.Waiter r9 = r9.waiter
            goto L83
        L80:
            r9 = r8
            kotlinx.coroutines.Waiter r9 = (kotlinx.coroutines.Waiter) r9
        L83:
            kotlinx.coroutines.internal.Symbol r10 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r8 = r12.casState$kotlinx_coroutines_core(r4, r8, r10)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L97
            java.lang.Object r5 = r12.getElement$kotlinx_coroutines_core(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElementCatchingException(r0, r5, r1)
        L97:
            java.lang.Object r3 = kotlinx.coroutines.internal.InlineList.m8179plusFjFbRPM(r3, r9)
            r12.cleanElement$kotlinx_coroutines_core(r4)
            r12.onSlotCleaned()
            goto Laf
        La2:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r8 = r12.casState$kotlinx_coroutines_core(r4, r8, r9)
            if (r8 == 0) goto L16
            r12.onSlotCleaned()
        Laf:
            int r4 = r4 + (-1)
            goto Lb
        Lb3:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r12 = r12.getPrev()
            kotlinx.coroutines.channels.ChannelSegment r12 = (kotlinx.coroutines.channels.ChannelSegment) r12
            if (r12 != 0) goto L8
        Lbb:
            if (r3 == 0) goto Le1
            boolean r12 = r3 instanceof java.util.ArrayList
            if (r12 != 0) goto Lc7
            kotlinx.coroutines.Waiter r3 = (kotlinx.coroutines.Waiter) r3
            r11.resumeSenderOnCancelledChannel(r3)
            goto Le1
        Lc7:
            java.lang.String r12 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r12)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r12 = r3.size()
            int r12 = r12 - r2
        Ld3:
            if (r5 >= r12) goto Le1
            java.lang.Object r0 = r3.get(r12)
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0
            r11.resumeSenderOnCancelledChannel(r0)
            int r12 = r12 + (-1)
            goto Ld3
        Le1:
            if (r1 != 0) goto Le4
            return
        Le4:
            throw r1
    }

    private final void resumeReceiverOnClosedChannel(kotlinx.coroutines.Waiter r2) {
            r1 = this;
            r0 = 1
            r1.resumeWaiterOnClosedChannel(r2, r0)
            return
    }

    private final void resumeSenderOnCancelledChannel(kotlinx.coroutines.Waiter r2) {
            r1 = this;
            r0 = 0
            r1.resumeWaiterOnClosedChannel(r2, r0)
            return
    }

    private final void resumeWaiterOnClosedChannel(kotlinx.coroutines.Waiter r3, boolean r4) {
            r2 = this;
            boolean r0 = r3 instanceof kotlinx.coroutines.channels.BufferedChannel.SendBroadcast
            if (r0 == 0) goto L1b
            kotlinx.coroutines.channels.BufferedChannel$SendBroadcast r3 = (kotlinx.coroutines.channels.BufferedChannel.SendBroadcast) r3
            kotlinx.coroutines.CancellableContinuation r3 = r3.getCont()
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            r4 = 0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object r4 = kotlin.Result.m6622constructorimpl(r4)
            r3.resumeWith(r4)
            goto L73
        L1b:
            boolean r0 = r3 instanceof kotlinx.coroutines.CancellableContinuation
            if (r0 == 0) goto L3a
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            if (r4 == 0) goto L2a
            java.lang.Throwable r4 = r2.getReceiveException()
            goto L2e
        L2a:
            java.lang.Throwable r4 = r2.getSendException()
        L2e:
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m6622constructorimpl(r4)
            r3.resumeWith(r4)
            goto L73
        L3a:
            boolean r4 = r3 instanceof kotlinx.coroutines.channels.ReceiveCatching
            if (r4 == 0) goto L5c
            kotlinx.coroutines.channels.ReceiveCatching r3 = (kotlinx.coroutines.channels.ReceiveCatching) r3
            kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<? extends E>> r3 = r3.cont
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            kotlinx.coroutines.channels.ChannelResult$Companion r4 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r0 = r2.getCloseCause()
            java.lang.Object r4 = r4.m8149closedJP2dKIU(r0)
            kotlinx.coroutines.channels.ChannelResult r4 = kotlinx.coroutines.channels.ChannelResult.m8136boximpl(r4)
            java.lang.Object r4 = kotlin.Result.m6622constructorimpl(r4)
            r3.resumeWith(r4)
            goto L73
        L5c:
            boolean r4 = r3 instanceof kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator
            if (r4 == 0) goto L66
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r3 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r3
            r3.tryResumeHasNextOnClosedChannel()
            goto L73
        L66:
            boolean r4 = r3 instanceof kotlinx.coroutines.selects.SelectInstance
            if (r4 == 0) goto L74
            kotlinx.coroutines.selects.SelectInstance r3 = (kotlinx.coroutines.selects.SelectInstance) r3
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            r3.trySelect(r2, r4)
        L73:
            return
        L74:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected waiter: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    static /* synthetic */ <E> java.lang.Object send$suspendImpl(kotlinx.coroutines.channels.BufferedChannel<E> r13, E r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$FU$p()
            java.lang.Object r0 = r0.get(r13)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        La:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$FU$p()
            long r1 = r1.getAndIncrement(r13)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r3 = r3 & r1
            boolean r1 = access$isClosedForSend0(r13, r1)
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r5 = (long) r2
            long r5 = r3 / r5
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r7 = (long) r2
            long r7 = r3 % r7
            int r2 = (int) r7
            long r7 = r0.id
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L41
            kotlinx.coroutines.channels.ChannelSegment r5 = access$findSegmentSend(r13, r5, r0)
            if (r5 != 0) goto L40
            if (r1 == 0) goto La
            java.lang.Object r13 = r13.onClosedSend(r14, r15)
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r13 != r14) goto La9
            return r13
        L40:
            r0 = r5
        L41:
            r11 = 0
            r5 = r13
            r6 = r0
            r7 = r2
            r8 = r14
            r9 = r3
            r12 = r1
            int r5 = access$updateCellSend(r5, r6, r7, r8, r9, r11, r12)
            if (r5 == 0) goto La6
            r6 = 1
            if (r5 == r6) goto La9
            r6 = 2
            if (r5 == r6) goto L89
            r1 = 3
            if (r5 == r1) goto L78
            r1 = 4
            if (r5 == r1) goto L62
            r1 = 5
            if (r5 == r1) goto L5e
            goto La
        L5e:
            r0.cleanPrev()
            goto La
        L62:
            long r1 = r13.getReceiversCounter$kotlinx_coroutines_core()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L6d
            r0.cleanPrev()
        L6d:
            java.lang.Object r13 = r13.onClosedSend(r14, r15)
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r13 != r14) goto La9
            return r13
        L78:
            r5 = r13
            r6 = r0
            r7 = r2
            r8 = r14
            r9 = r3
            r11 = r15
            java.lang.Object r13 = r5.sendOnNoWaiterSuspend(r6, r7, r8, r9, r11)
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r13 != r14) goto La9
            return r13
        L89:
            if (r1 == 0) goto L99
            r0.onSlotCleaned()
            java.lang.Object r13 = r13.onClosedSend(r14, r15)
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r13 != r14) goto La9
            return r13
        L99:
            boolean r13 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r13 != 0) goto La0
            goto La9
        La0:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            r13.<init>()
            throw r13
        La6:
            r0.cleanPrev()
        La9:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
    }

    static /* synthetic */ <E> java.lang.Object sendBroadcast$suspendImpl(kotlinx.coroutines.channels.BufferedChannel<E> r19, E r20, kotlin.coroutines.Continuation<? super java.lang.Boolean> r21) {
            r8 = r19
            kotlinx.coroutines.CancellableContinuationImpl r9 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r21)
            r10 = 1
            r9.<init>(r0, r10)
            r9.initCancellability()
            r11 = r9
            kotlinx.coroutines.CancellableContinuation r11 = (kotlinx.coroutines.CancellableContinuation) r11
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r8.onUndeliveredElement
            if (r0 != 0) goto Le0
            kotlinx.coroutines.channels.BufferedChannel$SendBroadcast r12 = new kotlinx.coroutines.channels.BufferedChannel$SendBroadcast
            r12.<init>(r11)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$FU$p()
            java.lang.Object r0 = r0.get(r8)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        L25:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$FU$p()
            long r1 = r1.getAndIncrement(r8)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r13 = r1 & r3
            boolean r15 = access$isClosedForSend0(r8, r1)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r13 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r3 = r13 % r3
            int r7 = (int) r3
            long r3 = r0.id
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r16 = 0
            if (r3 == 0) goto L56
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentSend(r8, r1, r0)
            if (r1 != 0) goto L54
            if (r15 == 0) goto L25
            goto L9c
        L54:
            r6 = r1
            goto L57
        L56:
            r6 = r0
        L57:
            r0 = r19
            r1 = r6
            r2 = r7
            r3 = r20
            r4 = r13
            r17 = r6
            r6 = r12
            r18 = r7
            r7 = r15
            int r0 = access$updateCellSend(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Lbe
            if (r0 == r10) goto Lc3
            r1 = 2
            if (r0 == r1) goto L97
            r1 = 3
            if (r0 == r1) goto L8b
            r1 = 4
            if (r0 == r1) goto L7f
            r1 = 5
            if (r0 == r1) goto L79
            goto L7c
        L79:
            r17.cleanPrev()
        L7c:
            r0 = r17
            goto L25
        L7f:
            long r0 = r19.getReceiversCounter$kotlinx_coroutines_core()
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 >= 0) goto L9c
            r17.cleanPrev()
            goto L9c
        L8b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L97:
            if (r15 == 0) goto Lac
            r17.onSlotCleaned()
        L9c:
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r16)
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r11.resumeWith(r0)
            goto Ld2
        Lac:
            boolean r0 = r12 instanceof kotlinx.coroutines.Waiter
            if (r0 == 0) goto Lb3
            kotlinx.coroutines.Waiter r12 = (kotlinx.coroutines.Waiter) r12
            goto Lb4
        Lb3:
            r12 = 0
        Lb4:
            if (r12 == 0) goto Ld2
            r1 = r17
            r0 = r18
            access$prepareSenderForSuspension(r8, r12, r1, r0)
            goto Ld2
        Lbe:
            r1 = r17
            r1.cleanPrev()
        Lc3:
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r10)
            java.lang.Object r0 = kotlin.Result.m6622constructorimpl(r0)
            r11.resumeWith(r0)
        Ld2:
            java.lang.Object r0 = r9.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto Ldf
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r21)
        Ldf:
            return r0
        Le0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static /* synthetic */ java.lang.Object sendImpl$default(kotlinx.coroutines.channels.BufferedChannel r16, java.lang.Object r17, java.lang.Object r18, kotlin.jvm.functions.Function0 r19, kotlin.jvm.functions.Function2 r20, kotlin.jvm.functions.Function0 r21, kotlin.jvm.functions.Function4 r22, int r23, java.lang.Object r24) {
            r8 = r16
            r9 = r18
            if (r24 != 0) goto Lc4
            r0 = r23 & 32
            if (r0 == 0) goto L10
            kotlinx.coroutines.channels.BufferedChannel$sendImpl$1 r0 = kotlinx.coroutines.channels.BufferedChannel$sendImpl$1.INSTANCE
            kotlin.jvm.functions.Function4 r0 = (kotlin.jvm.functions.Function4) r0
            r10 = r0
            goto L12
        L10:
            r10 = r22
        L12:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$FU$p()
            java.lang.Object r0 = r0.get(r8)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        L1c:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$FU$p()
            long r1 = r1.getAndIncrement(r8)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r11 = r1 & r3
            boolean r13 = access$isClosedForSend0(r8, r1)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r11 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r3 = r11 % r3
            int r14 = (int) r3
            long r3 = r0.id
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L4f
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentSend(r8, r1, r0)
            if (r1 != 0) goto L4d
            if (r13 == 0) goto L1c
            java.lang.Object r0 = r21.invoke()
            return r0
        L4d:
            r15 = r1
            goto L50
        L4f:
            r15 = r0
        L50:
            r0 = r16
            r1 = r15
            r2 = r14
            r3 = r17
            r4 = r11
            r6 = r18
            r7 = r13
            int r0 = access$updateCellSend(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Lbc
            r1 = 1
            if (r0 == r1) goto Lb7
            r1 = 2
            if (r0 == r1) goto L94
            r1 = 3
            if (r0 == r1) goto L85
            r1 = 4
            if (r0 == r1) goto L75
            r1 = 5
            if (r0 == r1) goto L70
            goto L73
        L70:
            r15.cleanPrev()
        L73:
            r0 = r15
            goto L1c
        L75:
            long r0 = r16.getReceiversCounter$kotlinx_coroutines_core()
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 >= 0) goto L80
            r15.cleanPrev()
        L80:
            java.lang.Object r0 = r21.invoke()
            return r0
        L85:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Long r1 = java.lang.Long.valueOf(r11)
            r2 = r17
            java.lang.Object r0 = r10.invoke(r15, r0, r2, r1)
            return r0
        L94:
            if (r13 == 0) goto L9e
            r15.onSlotCleaned()
            java.lang.Object r0 = r21.invoke()
            return r0
        L9e:
            boolean r0 = r9 instanceof kotlinx.coroutines.Waiter
            if (r0 == 0) goto La6
            r0 = r9
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0
            goto La7
        La6:
            r0 = 0
        La7:
            if (r0 == 0) goto Lac
            access$prepareSenderForSuspension(r8, r0, r15, r14)
        Lac:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            r1 = r20
            java.lang.Object r0 = r1.invoke(r15, r0)
            return r0
        Lb7:
            java.lang.Object r0 = r19.invoke()
            return r0
        Lbc:
            r15.cleanPrev()
            java.lang.Object r0 = r19.invoke()
            return r0
        Lc4:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: sendImpl"
            r0.<init>(r1)
            throw r0
    }

    private final void sendImplOnNoWaiter(kotlinx.coroutines.channels.ChannelSegment<E> r20, int r21, E r22, long r23, kotlinx.coroutines.Waiter r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27) {
            r19 = this;
            r8 = r19
            r9 = r25
            r7 = 0
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r6 = r25
            int r0 = access$updateCellSend(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Lf4
            r10 = 1
            if (r0 == r10) goto Lf0
            r11 = 2
            if (r0 == r11) goto Le8
            r12 = 4
            if (r0 == r12) goto Ld9
            java.lang.String r13 = "unexpected"
            r14 = 5
            if (r0 != r14) goto Lcf
            r20.cleanPrev()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$FU$p()
            java.lang.Object r0 = r0.get(r8)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        L32:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$FU$p()
            long r1 = r1.getAndIncrement(r8)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r15 = r1 & r3
            boolean r17 = access$isClosedForSend0(r8, r1)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r15 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r3 = r15 % r3
            int r7 = (int) r3
            long r3 = r0.id
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L65
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentSend(r8, r1, r0)
            if (r1 != 0) goto L63
            if (r17 == 0) goto L32
            r27.invoke()
            goto Lfc
        L63:
            r6 = r1
            goto L66
        L65:
            r6 = r0
        L66:
            r0 = r19
            r1 = r6
            r2 = r7
            r3 = r22
            r4 = r15
            r20 = r6
            r6 = r25
            r18 = r7
            r7 = r17
            int r0 = access$updateCellSend(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Lc6
            if (r0 == r10) goto Lc2
            if (r0 == r11) goto La6
            r1 = 3
            if (r0 == r1) goto L9c
            if (r0 == r12) goto L8d
            if (r0 == r14) goto L87
            goto L8a
        L87:
            r20.cleanPrev()
        L8a:
            r0 = r20
            goto L32
        L8d:
            long r0 = r19.getReceiversCounter$kotlinx_coroutines_core()
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 >= 0) goto L98
            r20.cleanPrev()
        L98:
            r27.invoke()
            goto Lfc
        L9c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r13.toString()
            r0.<init>(r1)
            throw r0
        La6:
            if (r17 == 0) goto Laf
            r20.onSlotCleaned()
            r27.invoke()
            goto Lfc
        Laf:
            boolean r0 = r9 instanceof kotlinx.coroutines.Waiter
            if (r0 == 0) goto Lb4
            goto Lb6
        Lb4:
            r0 = 0
            r9 = r0
        Lb6:
            if (r9 == 0) goto Lbf
            r1 = r20
            r0 = r18
            access$prepareSenderForSuspension(r8, r9, r1, r0)
        Lbf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto Lfc
        Lc2:
            r26.invoke()
            goto Lfc
        Lc6:
            r1 = r20
            r1.cleanPrev()
            r26.invoke()
            goto Lfc
        Lcf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r13.toString()
            r0.<init>(r1)
            throw r0
        Ld9:
            long r0 = r19.getReceiversCounter$kotlinx_coroutines_core()
            int r0 = (r23 > r0 ? 1 : (r23 == r0 ? 0 : -1))
            if (r0 >= 0) goto Le4
            r20.cleanPrev()
        Le4:
            r27.invoke()
            goto Lfc
        Le8:
            r0 = r20
            r1 = r21
            access$prepareSenderForSuspension(r8, r9, r0, r1)
            goto Lfc
        Lf0:
            r26.invoke()
            goto Lfc
        Lf4:
            r0 = r20
            r20.cleanPrev()
            r26.invoke()
        Lfc:
            return
    }

    private final java.lang.Object sendOnNoWaiterSuspend(kotlinx.coroutines.channels.ChannelSegment<E> r22, int r23, E r24, long r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
            r21 = this;
            r9 = r21
            r0 = r24
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r27)
            kotlinx.coroutines.CancellableContinuationImpl r10 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r1)
            r7 = r10
            kotlinx.coroutines.Waiter r7 = (kotlinx.coroutines.Waiter) r7     // Catch: java.lang.Throwable -> L14f
            r8 = 0
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            int r1 = access$updateCellSend(r1, r2, r3, r4, r5, r7, r8)     // Catch: java.lang.Throwable -> L14f
            if (r1 == 0) goto L127
            r11 = 1
            if (r1 == r11) goto L11b
            r12 = 2
            if (r1 == r12) goto L110
            r13 = 4
            if (r1 == r13) goto L100
            java.lang.String r14 = "unexpected"
            r15 = 5
            if (r1 != r15) goto Lf6
            r22.cleanPrev()     // Catch: java.lang.Throwable -> L14f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = access$getSendSegment$FU$p()     // Catch: java.lang.Throwable -> L14f
            java.lang.Object r1 = r1.get(r9)     // Catch: java.lang.Throwable -> L14f
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1     // Catch: java.lang.Throwable -> L14f
        L3b:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = access$getSendersAndCloseStatus$FU$p()     // Catch: java.lang.Throwable -> L14f
            long r2 = r2.getAndIncrement(r9)     // Catch: java.lang.Throwable -> L14f
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r16 = r2 & r4
            boolean r18 = access$isClosedForSend0(r9, r2)     // Catch: java.lang.Throwable -> L14f
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE     // Catch: java.lang.Throwable -> L14f
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L14f
            long r2 = r16 / r2
            int r4 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE     // Catch: java.lang.Throwable -> L14f
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L14f
            long r4 = r16 % r4
            int r8 = (int) r4     // Catch: java.lang.Throwable -> L14f
            long r4 = r1.id     // Catch: java.lang.Throwable -> L14f
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L71
            kotlinx.coroutines.channels.ChannelSegment r2 = access$findSegmentSend(r9, r2, r1)     // Catch: java.lang.Throwable -> L14f
            if (r2 != 0) goto L6f
            if (r18 == 0) goto L3b
            r1 = r10
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1     // Catch: java.lang.Throwable -> L14f
        L6a:
            access$onClosedSendOnNoWaiterSuspend(r9, r0, r1)     // Catch: java.lang.Throwable -> L14f
            goto L138
        L6f:
            r7 = r2
            goto L72
        L71:
            r7 = r1
        L72:
            r19 = r10
            kotlinx.coroutines.Waiter r19 = (kotlinx.coroutines.Waiter) r19     // Catch: java.lang.Throwable -> L14f
            r1 = r21
            r2 = r7
            r3 = r8
            r4 = r24
            r5 = r16
            r22 = r7
            r7 = r19
            r20 = r8
            r8 = r18
            int r1 = access$updateCellSend(r1, r2, r3, r4, r5, r7, r8)     // Catch: java.lang.Throwable -> L14f
            if (r1 == 0) goto Le5
            if (r1 == r11) goto Ld6
            if (r1 == r12) goto Lb7
            r2 = 3
            if (r1 == r2) goto Lad
            if (r1 == r13) goto L9e
            if (r1 == r15) goto L98
            goto L9b
        L98:
            r22.cleanPrev()     // Catch: java.lang.Throwable -> L14f
        L9b:
            r1 = r22
            goto L3b
        L9e:
            long r1 = r21.getReceiversCounter$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L14f
            int r1 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r1 >= 0) goto La9
            r22.cleanPrev()     // Catch: java.lang.Throwable -> L14f
        La9:
            r1 = r10
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1     // Catch: java.lang.Throwable -> L14f
            goto L6a
        Lad:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14f
            java.lang.String r1 = r14.toString()     // Catch: java.lang.Throwable -> L14f
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L14f
            throw r0     // Catch: java.lang.Throwable -> L14f
        Lb7:
            if (r18 == 0) goto Lc0
            r22.onSlotCleaned()     // Catch: java.lang.Throwable -> L14f
            r1 = r10
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1     // Catch: java.lang.Throwable -> L14f
            goto L6a
        Lc0:
            r0 = r10
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0     // Catch: java.lang.Throwable -> L14f
            boolean r0 = r0 instanceof kotlinx.coroutines.Waiter     // Catch: java.lang.Throwable -> L14f
            if (r0 == 0) goto Lcb
            r0 = r10
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0     // Catch: java.lang.Throwable -> L14f
            goto Lcc
        Lcb:
            r0 = 0
        Lcc:
            if (r0 == 0) goto L138
            r2 = r22
            r1 = r20
            access$prepareSenderForSuspension(r9, r0, r2, r1)     // Catch: java.lang.Throwable -> L14f
            goto L138
        Ld6:
            r0 = r10
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> L14f
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L14f
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L14f
            java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)     // Catch: java.lang.Throwable -> L14f
        Le1:
            r0.resumeWith(r1)     // Catch: java.lang.Throwable -> L14f
            goto L138
        Le5:
            r2 = r22
            r2.cleanPrev()     // Catch: java.lang.Throwable -> L14f
            r0 = r10
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> L14f
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L14f
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L14f
            java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)     // Catch: java.lang.Throwable -> L14f
            goto Le1
        Lf6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14f
            java.lang.String r1 = r14.toString()     // Catch: java.lang.Throwable -> L14f
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L14f
            throw r0     // Catch: java.lang.Throwable -> L14f
        L100:
            long r1 = r21.getReceiversCounter$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> L14f
            int r1 = (r25 > r1 ? 1 : (r25 == r1 ? 0 : -1))
            if (r1 >= 0) goto L10b
            r22.cleanPrev()     // Catch: java.lang.Throwable -> L14f
        L10b:
            r1 = r10
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1     // Catch: java.lang.Throwable -> L14f
            goto L6a
        L110:
            r0 = r10
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0     // Catch: java.lang.Throwable -> L14f
            r1 = r22
            r2 = r23
            access$prepareSenderForSuspension(r9, r0, r1, r2)     // Catch: java.lang.Throwable -> L14f
            goto L138
        L11b:
            r0 = r10
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> L14f
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L14f
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L14f
            java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)     // Catch: java.lang.Throwable -> L14f
            goto Le1
        L127:
            r1 = r22
            r22.cleanPrev()     // Catch: java.lang.Throwable -> L14f
            r0 = r10
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> L14f
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L14f
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L14f
            java.lang.Object r1 = kotlin.Result.m6622constructorimpl(r1)     // Catch: java.lang.Throwable -> L14f
            goto Le1
        L138:
            java.lang.Object r0 = r10.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L145
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r27)
        L145:
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L14c
            return r0
        L14c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14f:
            r0 = move-exception
            r10.releaseClaimedReusableContinuation$kotlinx_coroutines_core()
            throw r0
    }

    private final boolean shouldSendSuspend(long r3) {
            r2 = this;
            boolean r0 = r2.isClosedForSend0(r3)
            if (r0 == 0) goto L8
            r3 = 0
            return r3
        L8:
            r0 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r3 = r3 & r0
            boolean r3 = r2.bufferOrRendezvousSend(r3)
            r3 = r3 ^ 1
            return r3
    }

    private final boolean tryResumeReceiver(java.lang.Object r5, E r6) {
            r4 = this;
            boolean r0 = r5 instanceof kotlinx.coroutines.selects.SelectInstance
            if (r0 == 0) goto Lb
            kotlinx.coroutines.selects.SelectInstance r5 = (kotlinx.coroutines.selects.SelectInstance) r5
            boolean r5 = r5.trySelect(r4, r6)
            goto L63
        Lb:
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.ReceiveCatching
            r1 = 0
            if (r0 == 0) goto L38
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            kotlinx.coroutines.channels.ReceiveCatching r5 = (kotlinx.coroutines.channels.ReceiveCatching) r5
            kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<? extends E>> r0 = r5.cont
            kotlinx.coroutines.CancellableContinuation r0 = (kotlinx.coroutines.CancellableContinuation) r0
            kotlinx.coroutines.channels.ChannelResult$Companion r2 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Object r2 = r2.m8151successJP2dKIU(r6)
            kotlinx.coroutines.channels.ChannelResult r2 = kotlinx.coroutines.channels.ChannelResult.m8136boximpl(r2)
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r3 = r4.onUndeliveredElement
            if (r3 == 0) goto L33
            kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<? extends E>> r5 = r5.cont
            kotlin.coroutines.CoroutineContext r5 = r5.getContext()
            kotlin.jvm.functions.Function1 r1 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r3, r6, r5)
        L33:
            boolean r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$tryResume0(r0, r2, r1)
            goto L63
        L38:
            boolean r0 = r5 instanceof kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator
            if (r0 == 0) goto L48
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r5 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r5
            boolean r5 = r5.tryResumeHasNext(r6)
            goto L63
        L48:
            boolean r0 = r5 instanceof kotlinx.coroutines.CancellableContinuation
            if (r0 == 0) goto L64
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            kotlinx.coroutines.CancellableContinuation r5 = (kotlinx.coroutines.CancellableContinuation) r5
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r4.onUndeliveredElement
            if (r0 == 0) goto L5f
            kotlin.coroutines.CoroutineContext r1 = r5.getContext()
            kotlin.jvm.functions.Function1 r1 = kotlinx.coroutines.internal.OnUndeliveredElementKt.bindCancellationFun(r0, r6, r1)
        L5f:
            boolean r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$tryResume0(r5, r6, r1)
        L63:
            return r5
        L64:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected receiver type: "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    private final boolean tryResumeSender(java.lang.Object r5, kotlinx.coroutines.channels.ChannelSegment<E> r6, int r7) {
            r4 = this;
            boolean r0 = r5 instanceof kotlinx.coroutines.CancellableContinuation
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L14
            java.lang.String r6 = "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            kotlinx.coroutines.CancellableContinuation r5 = (kotlinx.coroutines.CancellableContinuation) r5
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            boolean r5 = kotlinx.coroutines.channels.BufferedChannelKt.tryResume0$default(r5, r6, r2, r1, r2)
            goto L47
        L14:
            boolean r0 = r5 instanceof kotlinx.coroutines.selects.SelectInstance
            r3 = 1
            if (r0 == 0) goto L35
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            kotlinx.coroutines.selects.SelectImplementation r5 = (kotlinx.coroutines.selects.SelectImplementation) r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlinx.coroutines.selects.TrySelectDetailedResult r5 = r5.trySelectDetailed(r4, r0)
            kotlinx.coroutines.selects.TrySelectDetailedResult r0 = kotlinx.coroutines.selects.TrySelectDetailedResult.REREGISTER
            if (r5 != r0) goto L2d
            r6.cleanElement$kotlinx_coroutines_core(r7)
        L2d:
            kotlinx.coroutines.selects.TrySelectDetailedResult r6 = kotlinx.coroutines.selects.TrySelectDetailedResult.SUCCESSFUL
            if (r5 != r6) goto L33
            r5 = r3
            goto L47
        L33:
            r5 = 0
            goto L47
        L35:
            boolean r6 = r5 instanceof kotlinx.coroutines.channels.BufferedChannel.SendBroadcast
            if (r6 == 0) goto L48
            kotlinx.coroutines.channels.BufferedChannel$SendBroadcast r5 = (kotlinx.coroutines.channels.BufferedChannel.SendBroadcast) r5
            kotlinx.coroutines.CancellableContinuation r5 = r5.getCont()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            boolean r5 = kotlinx.coroutines.channels.BufferedChannelKt.tryResume0$default(r5, r6, r2, r1, r2)
        L47:
            return r5
        L48:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected waiter: "
            r7.<init>(r0)
            java.lang.StringBuilder r5 = r7.append(r5)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    private final void update$atomicfu(java.util.concurrent.atomic.AtomicLongFieldUpdater r7, kotlin.jvm.functions.Function1<? super java.lang.Long, java.lang.Long> r8, java.lang.Object r9) {
            r6 = this;
        L0:
            long r2 = r7.get(r9)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.Object r0 = r8.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            r0 = r7
            r1 = r9
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            return
    }

    private final boolean updateCellExpandBuffer(kotlinx.coroutines.channels.ChannelSegment<E> r4, int r5, long r6) {
            r3 = this;
            java.lang.Object r0 = r4.getState$kotlinx_coroutines_core(r5)
            boolean r1 = r0 instanceof kotlinx.coroutines.Waiter
            if (r1 == 0) goto L36
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
            long r1 = r1.get(r3)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 < 0) goto L36
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_EB$p()
            boolean r1 = r4.casState$kotlinx_coroutines_core(r5, r0, r1)
            if (r1 == 0) goto L36
            boolean r6 = r3.tryResumeSender(r0, r4, r5)
            if (r6 == 0) goto L29
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            r4.setState$kotlinx_coroutines_core(r5, r6)
            r4 = 1
            goto L35
        L29:
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            r4.setState$kotlinx_coroutines_core(r5, r6)
            r6 = 0
            r4.onCancelledRequest(r5, r6)
            r4 = r6
        L35:
            return r4
        L36:
            boolean r4 = r3.updateCellExpandBufferSlow(r4, r5, r6)
            return r4
    }

    private final boolean updateCellExpandBufferSlow(kotlinx.coroutines.channels.ChannelSegment<E> r7, int r8, long r9) {
            r6 = this;
        L0:
            java.lang.Object r0 = r7.getState$kotlinx_coroutines_core(r8)
            boolean r1 = r0 instanceof kotlinx.coroutines.Waiter
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L45
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
            long r4 = r1.get(r6)
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 >= 0) goto L23
            kotlinx.coroutines.channels.WaiterEB r1 = new kotlinx.coroutines.channels.WaiterEB
            r2 = r0
            kotlinx.coroutines.Waiter r2 = (kotlinx.coroutines.Waiter) r2
            r1.<init>(r2)
            boolean r0 = r7.casState$kotlinx_coroutines_core(r8, r0, r1)
            if (r0 == 0) goto L0
            return r3
        L23:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_EB$p()
            boolean r1 = r7.casState$kotlinx_coroutines_core(r8, r0, r1)
            if (r1 == 0) goto L0
            boolean r9 = r6.tryResumeSender(r0, r7, r8)
            if (r9 == 0) goto L3a
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            r7.setState$kotlinx_coroutines_core(r8, r9)
            r2 = r3
            goto L44
        L3a:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            r7.setState$kotlinx_coroutines_core(r8, r9)
            r7.onCancelledRequest(r8, r2)
        L44:
            return r2
        L45:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            if (r0 != r1) goto L4c
            return r2
        L4c:
            if (r0 != 0) goto L59
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            boolean r0 = r7.casState$kotlinx_coroutines_core(r8, r0, r1)
            if (r0 == 0) goto L0
            return r3
        L59:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            if (r0 != r1) goto L5e
            return r3
        L5e:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getPOISONED$p()
            if (r0 == r1) goto L98
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            if (r0 == r1) goto L98
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            if (r0 != r1) goto L71
            goto L98
        L71:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r0 != r1) goto L78
            return r3
        L78:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_RCV$p()
            if (r0 != r1) goto L7f
            goto L0
        L7f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Unexpected cell state: "
            r8.<init>(r9)
            java.lang.StringBuilder r8 = r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L98:
            return r3
    }

    private final java.lang.Object updateCellReceive(kotlinx.coroutines.channels.ChannelSegment<E> r6, int r7, long r8, java.lang.Object r10) {
            r5 = this;
            java.lang.Object r0 = r6.getState$kotlinx_coroutines_core(r7)
            if (r0 != 0) goto L2b
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r1 = r1.get(r5)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r1 = r1 & r3
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 < 0) goto L41
            if (r10 != 0) goto L1d
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            return r6
        L1d:
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r0, r10)
            if (r0 == 0) goto L41
            r5.expandBuffer()
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            return r6
        L2b:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            if (r0 != r1) goto L41
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r0, r1)
            if (r0 == 0) goto L41
            r5.expandBuffer()
            java.lang.Object r6 = r6.retrieveElement$kotlinx_coroutines_core(r7)
            return r6
        L41:
            java.lang.Object r6 = r5.updateCellReceiveSlow(r6, r7, r8, r10)
            return r6
    }

    private final java.lang.Object updateCellReceiveSlow(kotlinx.coroutines.channels.ChannelSegment<E> r6, int r7, long r8, java.lang.Object r10) {
            r5 = this;
        L0:
            java.lang.Object r0 = r6.getState$kotlinx_coroutines_core(r7)
            if (r0 == 0) goto L8a
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            if (r0 != r1) goto Le
            goto L8a
        Le:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            if (r0 != r1) goto L24
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r0, r1)
            if (r0 == 0) goto L0
            r5.expandBuffer()
            java.lang.Object r6 = r6.retrieveElement$kotlinx_coroutines_core(r7)
            return r6
        L24:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            if (r0 != r1) goto L2f
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            return r6
        L2f:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getPOISONED$p()
            if (r0 != r1) goto L3a
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            return r6
        L3a:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r0 != r1) goto L48
            r5.expandBuffer()
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            return r6
        L48:
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_EB$p()
            if (r0 == r1) goto L0
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_RCV$p()
            boolean r1 = r6.casState$kotlinx_coroutines_core(r7, r0, r1)
            if (r1 == 0) goto L0
            boolean r8 = r0 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r8 == 0) goto L60
            kotlinx.coroutines.channels.WaiterEB r0 = (kotlinx.coroutines.channels.WaiterEB) r0
            kotlinx.coroutines.Waiter r0 = r0.waiter
        L60:
            boolean r9 = r5.tryResumeSender(r0, r6, r7)
            if (r9 == 0) goto L75
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            r6.setState$kotlinx_coroutines_core(r7, r8)
            r5.expandBuffer()
            java.lang.Object r6 = r6.retrieveElement$kotlinx_coroutines_core(r7)
            goto L89
        L75:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            r6.setState$kotlinx_coroutines_core(r7, r9)
            r9 = 0
            r6.onCancelledRequest(r7, r9)
            if (r8 == 0) goto L85
            r5.expandBuffer()
        L85:
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
        L89:
            return r6
        L8a:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r1 = r1.get(r5)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r1 = r1 & r3
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 >= 0) goto Lac
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getPOISONED$p()
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r0, r1)
            if (r0 == 0) goto L0
            r5.expandBuffer()
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            return r6
        Lac:
            if (r10 != 0) goto Lb3
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            return r6
        Lb3:
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r0, r10)
            if (r0 == 0) goto L0
            r5.expandBuffer()
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            return r6
    }

    private final int updateCellSend(kotlinx.coroutines.channels.ChannelSegment<E> r4, int r5, E r6, long r7, java.lang.Object r9, boolean r10) {
            r3 = this;
            r4.storeElement$kotlinx_coroutines_core(r5, r6)
            if (r10 == 0) goto La
            int r4 = r3.updateCellSendSlow(r4, r5, r6, r7, r9, r10)
            return r4
        La:
            java.lang.Object r0 = r4.getState$kotlinx_coroutines_core(r5)
            r1 = 1
            if (r0 != 0) goto L2d
            boolean r0 = r3.bufferOrRendezvousSend(r7)
            r2 = 0
            if (r0 == 0) goto L21
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            boolean r0 = r4.casState$kotlinx_coroutines_core(r5, r2, r0)
            if (r0 == 0) goto L59
            return r1
        L21:
            if (r9 != 0) goto L25
            r4 = 3
            return r4
        L25:
            boolean r0 = r4.casState$kotlinx_coroutines_core(r5, r2, r9)
            if (r0 == 0) goto L59
            r4 = 2
            return r4
        L2d:
            boolean r2 = r0 instanceof kotlinx.coroutines.Waiter
            if (r2 == 0) goto L59
            r4.cleanElement$kotlinx_coroutines_core(r5)
            boolean r6 = r3.tryResumeReceiver(r0, r6)
            if (r6 == 0) goto L46
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            r4.setState$kotlinx_coroutines_core(r5, r6)
            r3.onReceiveDequeued()
            r4 = 0
            goto L58
        L46:
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            java.lang.Object r6 = r4.getAndSetState$kotlinx_coroutines_core(r5, r6)
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            if (r6 == r7) goto L57
            r4.onCancelledRequest(r5, r1)
        L57:
            r4 = 5
        L58:
            return r4
        L59:
            int r4 = r3.updateCellSendSlow(r4, r5, r6, r7, r9, r10)
            return r4
    }

    private final int updateCellSendSlow(kotlinx.coroutines.channels.ChannelSegment<E> r6, int r7, E r8, long r9, java.lang.Object r11, boolean r12) {
            r5 = this;
        L0:
            java.lang.Object r0 = r6.getState$kotlinx_coroutines_core(r7)
            r1 = 4
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L37
            boolean r0 = r5.bufferOrRendezvousSend(r9)
            r4 = 0
            if (r0 == 0) goto L1b
            if (r12 != 0) goto L1b
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r4, r0)
            if (r0 == 0) goto L0
            return r3
        L1b:
            if (r12 == 0) goto L2b
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r4, r0)
            if (r0 == 0) goto L0
            r6.onCancelledRequest(r7, r2)
            return r1
        L2b:
            if (r11 != 0) goto L2f
            r6 = 3
            return r6
        L2f:
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r4, r11)
            if (r0 == 0) goto L0
            r6 = 2
            return r6
        L37:
            kotlinx.coroutines.internal.Symbol r4 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            if (r0 != r4) goto L46
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            boolean r0 = r6.casState$kotlinx_coroutines_core(r7, r0, r1)
            if (r0 == 0) goto L0
            return r3
        L46:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            r10 = 5
            if (r0 != r9) goto L51
            r6.cleanElement$kotlinx_coroutines_core(r7)
            return r10
        L51:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getPOISONED$p()
            if (r0 != r9) goto L5b
            r6.cleanElement$kotlinx_coroutines_core(r7)
            return r10
        L5b:
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            if (r0 != r9) goto L68
            r6.cleanElement$kotlinx_coroutines_core(r7)
            r5.completeCloseOrCancel()
            return r1
        L68:
            boolean r9 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r9 == 0) goto L7d
            boolean r9 = r0 instanceof kotlinx.coroutines.Waiter
            if (r9 != 0) goto L7d
            boolean r9 = r0 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r9 == 0) goto L77
            goto L7d
        L77:
            java.lang.AssertionError r6 = new java.lang.AssertionError
            r6.<init>()
            throw r6
        L7d:
            r6.cleanElement$kotlinx_coroutines_core(r7)
            boolean r9 = r0 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r9 == 0) goto L88
            kotlinx.coroutines.channels.WaiterEB r0 = (kotlinx.coroutines.channels.WaiterEB) r0
            kotlinx.coroutines.Waiter r0 = r0.waiter
        L88:
            boolean r8 = r5.tryResumeReceiver(r0, r8)
            if (r8 == 0) goto L99
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            r6.setState$kotlinx_coroutines_core(r7, r8)
            r5.onReceiveDequeued()
            goto Lab
        L99:
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            java.lang.Object r8 = r6.getAndSetState$kotlinx_coroutines_core(r7, r8)
            kotlinx.coroutines.internal.Symbol r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            if (r8 == r9) goto Laa
            r6.onCancelledRequest(r7, r3)
        Laa:
            r2 = r10
        Lab:
            return r2
    }

    private final void updateReceiversCounterIfLower(long r8) {
            r7 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
        L2:
            long r3 = r0.get(r7)
            int r1 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r1 < 0) goto Lb
            return
        Lb:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
            r2 = r7
            r5 = r8
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L2
            return
    }

    private final void updateSendersCounterIfLower(long r8) {
            r7 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
        L2:
            long r3 = r0.get(r7)
            r1 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r1 = r1 & r3
            int r5 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r5 < 0) goto L11
            return
        L11:
            r5 = 60
            long r5 = r3 >> r5
            int r5 = (int) r5
            long r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$constructSendersAndCloseStatus(r1, r5)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            r2 = r7
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L2
            return
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel() {
            r1 = this;
            r0 = 0
            r1.cancelImpl$kotlinx_coroutines_core(r0)
            return
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel(java.util.concurrent.CancellationException r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r0.cancelImpl$kotlinx_coroutines_core(r1)
            return
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final boolean cancel(java.lang.Throwable r1) {
            r0 = this;
            boolean r1 = r0.cancelImpl$kotlinx_coroutines_core(r1)
            return r1
    }

    public boolean cancelImpl$kotlinx_coroutines_core(java.lang.Throwable r2) {
            r1 = this;
            if (r2 != 0) goto Lb
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Channel was cancelled"
            r2.<init>(r0)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
        Lb:
            r0 = 1
            boolean r2 = r1.closeOrCancelImpl(r2, r0)
            return r2
    }

    public final void checkSegmentStructureInvariants() {
            r10 = this;
            boolean r0 = r10.isRendezvousOrUnlimited()
            if (r0 == 0) goto L2c
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r0 = r0.get(r10)
            kotlinx.coroutines.channels.ChannelSegment r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNULL_SEGMENT$p()
            if (r0 != r1) goto L13
            goto L44
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L2c:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            java.lang.Object r0 = r0.get(r10)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            long r0 = r0.id
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r2 = r2.get(r10)
            kotlinx.coroutines.channels.ChannelSegment r2 = (kotlinx.coroutines.channels.ChannelSegment) r2
            long r2 = r2.id
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L20a
        L44:
            r0 = 3
            kotlinx.coroutines.channels.ChannelSegment[] r0 = new kotlinx.coroutines.channels.ChannelSegment[r0]
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            java.lang.Object r1 = r1.get(r10)
            r2 = 0
            r0[r2] = r1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.sendSegment$FU
            java.lang.Object r1 = r1.get(r10)
            r3 = 1
            r0[r3] = r1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r1 = r1.get(r10)
            r4 = 2
            r0[r4] = r1
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r0 = r0.iterator()
        L73:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L8a
            java.lang.Object r4 = r0.next()
            r5 = r4
            kotlinx.coroutines.channels.ChannelSegment r5 = (kotlinx.coroutines.channels.ChannelSegment) r5
            kotlinx.coroutines.channels.ChannelSegment r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNULL_SEGMENT$p()
            if (r5 == r6) goto L73
            r1.add(r4)
            goto L73
        L8a:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r0 = r1.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L204
            java.lang.Object r1 = r0.next()
            boolean r4 = r0.hasNext()
            if (r4 != 0) goto La3
            goto Lbd
        La3:
            r4 = r1
            kotlinx.coroutines.channels.ChannelSegment r4 = (kotlinx.coroutines.channels.ChannelSegment) r4
            long r4 = r4.id
        La8:
            java.lang.Object r6 = r0.next()
            r7 = r6
            kotlinx.coroutines.channels.ChannelSegment r7 = (kotlinx.coroutines.channels.ChannelSegment) r7
            long r7 = r7.id
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 <= 0) goto Lb7
            r1 = r6
            r4 = r7
        Lb7:
            boolean r6 = r0.hasNext()
            if (r6 != 0) goto La8
        Lbd:
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r1.getPrev()
            if (r0 != 0) goto L1eb
        Lc5:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r1.getNext()
            if (r0 == 0) goto L1ea
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r1.getNext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r0.getPrev()
            if (r0 == 0) goto L103
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r1.getNext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r0.getPrev()
            if (r0 != r1) goto Lea
            goto L103
        Lea:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The `segment.next.prev === segment` invariant is violated.\nChannel state: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L103:
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            r4 = r2
            r5 = r4
        L107:
            if (r4 >= r0) goto L1a8
            java.lang.Object r6 = r1.getState$kotlinx_coroutines_core(r4)
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.BUFFERED
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r7 != 0) goto L1a4
            boolean r7 = r6 instanceof kotlinx.coroutines.Waiter
            if (r7 != 0) goto L1a4
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r7 == 0) goto L125
            r7 = r3
            goto L12d
        L125:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
        L12d:
            if (r7 == 0) goto L131
            r7 = r3
            goto L139
        L131:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
        L139:
            java.lang.String r8 = "Check failed."
            if (r7 == 0) goto L155
            java.lang.Object r6 = r1.getElement$kotlinx_coroutines_core(r4)
            if (r6 != 0) goto L145
            r6 = r3
            goto L146
        L145:
            r6 = r2
        L146:
            if (r6 == 0) goto L14b
            int r5 = r5 + 1
            goto L1a4
        L14b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r8.toString()
            r0.<init>(r1)
            throw r0
        L155:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getPOISONED$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r7 == 0) goto L161
            r7 = r3
            goto L169
        L161:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
        L169:
            if (r7 == 0) goto L181
            java.lang.Object r6 = r1.getElement$kotlinx_coroutines_core(r4)
            if (r6 != 0) goto L173
            r6 = r3
            goto L174
        L173:
            r6 = r2
        L174:
            if (r6 == 0) goto L177
            goto L1a4
        L177:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = r8.toString()
            r0.<init>(r1)
            throw r0
        L181:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected segment cell state: "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = ".\nChannel state: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r10)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1a4:
            int r4 = r4 + 1
            goto L107
        L1a8:
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            if (r5 != r0) goto L1de
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            java.lang.Object r0 = r0.get(r10)
            if (r1 == r0) goto L1de
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendSegment$FU
            java.lang.Object r0 = r0.get(r10)
            if (r1 == r0) goto L1de
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r0 = r0.get(r10)
            if (r1 != r0) goto L1c5
            goto L1de
        L1c5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Logically removed segment is reachable.\nChannel state: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L1de:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r1.getNext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = r0
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1
            goto Lc5
        L1ea:
            return
        L1eb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L204:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L20a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "bufferEndSegment should not have lower id than receiveSegment.\nChannel state: "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean close(java.lang.Throwable r2) {
            r1 = this;
            r0 = 0
            boolean r2 = r1.closeOrCancelImpl(r2, r0)
            return r2
    }

    protected boolean closeOrCancelImpl(java.lang.Throwable r3, boolean r4) {
            r2 = this;
            if (r4 == 0) goto L5
            r2.markCancellationStarted()
        L5:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel._closeCause$FU
            kotlinx.coroutines.internal.Symbol r1 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNO_CLOSE_CAUSE$p()
            boolean r3 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r2, r1, r3)
            if (r4 == 0) goto L15
            r2.markCancelled()
            goto L18
        L15:
            r2.markClosed()
        L18:
            r2.completeCloseOrCancel()
            r2.onClosedIdempotent()
            if (r3 == 0) goto L23
            r2.invokeCloseHandler()
        L23:
            return r3
    }

    protected final void dropFirstElementUntilTheSpecifiedCellIsInTheBuffer(long r11) {
            r10 = this;
            boolean r0 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED()
            if (r0 == 0) goto L13
            boolean r0 = r10.isConflatedDropOldest()
            if (r0 == 0) goto Ld
            goto L13
        Ld:
            java.lang.AssertionError r11 = new java.lang.AssertionError
            r11.<init>()
            throw r11
        L13:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            java.lang.Object r0 = r0.get(r10)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        L1b:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
            long r8 = r1.get(r10)
            int r2 = r10.capacity
            long r2 = (long) r2
            long r2 = r2 + r8
            long r4 = r10.getBufferEndCounter()
            long r2 = java.lang.Math.max(r2, r4)
            int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r2 >= 0) goto L32
            return
        L32:
            r2 = 1
            long r5 = r8 + r2
            r2 = r10
            r3 = r8
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L1b
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r8 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r3 = r8 % r3
            int r4 = (int) r3
            long r5 = r0.id
            int r3 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r3 == 0) goto L57
            kotlinx.coroutines.channels.ChannelSegment r1 = r10.findSegmentReceive(r1, r0)
            if (r1 != 0) goto L56
            goto L1b
        L56:
            r0 = r1
        L57:
            r7 = 0
            r2 = r10
            r3 = r0
            r5 = r8
            java.lang.Object r1 = r2.updateCellReceive(r3, r4, r5, r7)
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r1 != r2) goto L71
            long r1 = r10.getSendersCounter$kotlinx_coroutines_core()
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 >= 0) goto L1b
            r0.cleanPrev()
            goto L1b
        L71:
            r0.cleanPrev()
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r2 = r10.onUndeliveredElement
            if (r2 == 0) goto L1b
            r3 = 2
            r4 = 0
            kotlinx.coroutines.internal.UndeliveredElementException r1 = kotlinx.coroutines.internal.OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(r2, r1, r4, r3, r4)
            if (r1 != 0) goto L81
            goto L1b
        L81:
            throw r1
    }

    protected final java.lang.Throwable getCloseCause() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel._closeCause$FU
            java.lang.Object r0 = r0.get(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            return r0
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public kotlinx.coroutines.selects.SelectClause1<E> getOnReceive() {
            r5 = this;
            kotlinx.coroutines.selects.SelectClause1Impl r0 = new kotlinx.coroutines.selects.SelectClause1Impl
            kotlinx.coroutines.channels.BufferedChannel$onReceive$1 r1 = kotlinx.coroutines.channels.BufferedChannel$onReceive$1.INSTANCE
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            r2 = 3
            java.lang.Object r1 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r1, r2)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            kotlinx.coroutines.channels.BufferedChannel$onReceive$2 r3 = kotlinx.coroutines.channels.BufferedChannel$onReceive$2.INSTANCE
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            java.lang.Object r2 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r3, r2)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            kotlin.jvm.functions.Function3<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> r3 = r5.onUndeliveredElementReceiveCancellationConstructor
            r0.<init>(r5, r1, r2, r3)
            kotlinx.coroutines.selects.SelectClause1 r0 = (kotlinx.coroutines.selects.SelectClause1) r0
            return r0
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public kotlinx.coroutines.selects.SelectClause1<kotlinx.coroutines.channels.ChannelResult<E>> getOnReceiveCatching() {
            r5 = this;
            kotlinx.coroutines.selects.SelectClause1Impl r0 = new kotlinx.coroutines.selects.SelectClause1Impl
            kotlinx.coroutines.channels.BufferedChannel$onReceiveCatching$1 r1 = kotlinx.coroutines.channels.BufferedChannel$onReceiveCatching$1.INSTANCE
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            r2 = 3
            java.lang.Object r1 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r1, r2)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            kotlinx.coroutines.channels.BufferedChannel$onReceiveCatching$2 r3 = kotlinx.coroutines.channels.BufferedChannel$onReceiveCatching$2.INSTANCE
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            java.lang.Object r2 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r3, r2)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            kotlin.jvm.functions.Function3<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> r3 = r5.onUndeliveredElementReceiveCancellationConstructor
            r0.<init>(r5, r1, r2, r3)
            kotlinx.coroutines.selects.SelectClause1 r0 = (kotlinx.coroutines.selects.SelectClause1) r0
            return r0
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public kotlinx.coroutines.selects.SelectClause1<E> getOnReceiveOrNull() {
            r5 = this;
            kotlinx.coroutines.selects.SelectClause1Impl r0 = new kotlinx.coroutines.selects.SelectClause1Impl
            kotlinx.coroutines.channels.BufferedChannel$onReceiveOrNull$1 r1 = kotlinx.coroutines.channels.BufferedChannel$onReceiveOrNull$1.INSTANCE
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            r2 = 3
            java.lang.Object r1 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r1, r2)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            kotlinx.coroutines.channels.BufferedChannel$onReceiveOrNull$2 r3 = kotlinx.coroutines.channels.BufferedChannel$onReceiveOrNull$2.INSTANCE
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            java.lang.Object r2 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r3, r2)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            kotlin.jvm.functions.Function3<kotlinx.coroutines.selects.SelectInstance<?>, java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit>> r3 = r5.onUndeliveredElementReceiveCancellationConstructor
            r0.<init>(r5, r1, r2, r3)
            kotlinx.coroutines.selects.SelectClause1 r0 = (kotlinx.coroutines.selects.SelectClause1) r0
            return r0
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public kotlinx.coroutines.selects.SelectClause2<E, kotlinx.coroutines.channels.BufferedChannel<E>> getOnSend() {
            r8 = this;
            kotlinx.coroutines.selects.SelectClause2Impl r7 = new kotlinx.coroutines.selects.SelectClause2Impl
            kotlinx.coroutines.channels.BufferedChannel$onSend$1 r0 = kotlinx.coroutines.channels.BufferedChannel$onSend$1.INSTANCE
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            r1 = 3
            java.lang.Object r0 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r0, r1)
            r2 = r0
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            kotlinx.coroutines.channels.BufferedChannel$onSend$2 r0 = kotlinx.coroutines.channels.BufferedChannel$onSend$2.INSTANCE
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            java.lang.Object r0 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r0, r1)
            r3 = r0
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r5 = 8
            r6 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlinx.coroutines.selects.SelectClause2 r7 = (kotlinx.coroutines.selects.SelectClause2) r7
            return r7
    }

    public final long getReceiversCounter$kotlinx_coroutines_core() {
            r2 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
            long r0 = r0.get(r2)
            return r0
    }

    protected final java.lang.Throwable getSendException() {
            r2 = this;
            java.lang.Throwable r0 = r2.getCloseCause()
            if (r0 != 0) goto Lf
            kotlinx.coroutines.channels.ClosedSendChannelException r0 = new kotlinx.coroutines.channels.ClosedSendChannelException
            java.lang.String r1 = "Channel was closed"
            r0.<init>(r1)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
        Lf:
            return r0
    }

    public final long getSendersCounter$kotlinx_coroutines_core() {
            r4 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r0 = r0.get(r4)
            r2 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r0 = r0 & r2
            return r0
    }

    public final boolean hasElements$kotlinx_coroutines_core() {
            r10 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            java.lang.Object r1 = r0.get(r10)
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1
            long r4 = r10.getReceiversCounter$kotlinx_coroutines_core()
            long r2 = r10.getSendersCounter$kotlinx_coroutines_core()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            if (r2 > 0) goto L16
            return r3
        L16:
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r6 = (long) r2
            long r6 = r4 / r6
            long r8 = r1.id
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 == 0) goto L34
            kotlinx.coroutines.channels.ChannelSegment r1 = r10.findSegmentReceive(r6, r1)
            if (r1 != 0) goto L34
            java.lang.Object r0 = r0.get(r10)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
            long r0 = r0.id
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 >= 0) goto L0
            return r3
        L34:
            r1.cleanPrev()
            int r0 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r0
            long r2 = r4 % r2
            int r0 = (int) r2
            boolean r0 = r10.isCellNonEmpty(r1, r0, r4)
            if (r0 == 0) goto L45
            r0 = 1
            return r0
        L45:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
            r0 = 1
            long r6 = r4 + r0
            r3 = r10
            r2.compareAndSet(r3, r4, r6)
            goto L0
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public void invokeOnClose(kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.closeHandler$FU
            r1 = 0
            boolean r1 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r0, r4, r1, r5)
            if (r1 == 0) goto La
            return
        La:
            java.lang.Object r1 = r0.get(r4)
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p()
            if (r1 != r2) goto L2c
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.channels.BufferedChannel.closeHandler$FU
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getCLOSE_HANDLER_CLOSED$p()
            kotlinx.coroutines.internal.Symbol r3 = kotlinx.coroutines.channels.BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p()
            boolean r1 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(r1, r4, r2, r3)
            if (r1 == 0) goto La
            java.lang.Throwable r0 = r4.getCloseCause()
            r5.invoke(r0)
            return
        L2c:
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.channels.BufferedChannelKt.access$getCLOSE_HANDLER_INVOKED$p()
            if (r1 != r5) goto L3e
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Another handler was already registered and successfully invoked"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L3e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Another handler is already registered: "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public boolean isClosedForReceive() {
            r2 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r0 = r0.get(r2)
            boolean r0 = r2.isClosedForReceive0(r0)
            return r0
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public boolean isClosedForSend() {
            r2 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r0 = r0.get(r2)
            boolean r0 = r2.isClosedForSend0(r0)
            return r0
    }

    protected boolean isConflatedDropOldest() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public boolean isEmpty() {
            r2 = this;
            boolean r0 = r2.isClosedForReceive()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = r2.hasElements$kotlinx_coroutines_core()
            if (r0 == 0) goto Lf
            return r1
        Lf:
            boolean r0 = r2.isClosedForReceive()
            r0 = r0 ^ 1
            return r0
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public kotlinx.coroutines.channels.ChannelIterator<E> iterator() {
            r1 = this;
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r0 = new kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator
            r0.<init>(r1)
            kotlinx.coroutines.channels.ChannelIterator r0 = (kotlinx.coroutines.channels.ChannelIterator) r0
            return r0
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @kotlin.ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E r1) {
            r0 = this;
            boolean r1 = kotlinx.coroutines.channels.Channel.DefaultImpls.offer(r0, r1)
            return r1
    }

    protected void onClosedIdempotent() {
            r0 = this;
            return
    }

    protected void onReceiveDequeued() {
            r0 = this;
            return
    }

    protected void onReceiveEnqueued() {
            r0 = this;
            return
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @kotlin.ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
    public E poll() {
            r1 = this;
            java.lang.Object r0 = kotlinx.coroutines.channels.Channel.DefaultImpls.poll(r1)
            return r0
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public java.lang.Object receive(kotlin.coroutines.Continuation<? super E> r1) {
            r0 = this;
            java.lang.Object r1 = receive$suspendImpl(r0, r1)
            return r1
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: receiveCatching-JP2dKIU  reason: not valid java name */
    public java.lang.Object mo8130receiveCatchingJP2dKIU(kotlin.coroutines.Continuation<? super kotlinx.coroutines.channels.ChannelResult<? extends E>> r1) {
            r0 = this;
            java.lang.Object r1 = m8128receiveCatchingJP2dKIU$suspendImpl(r0, r1)
            return r1
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @kotlin.ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    public java.lang.Object receiveOrNull(kotlin.coroutines.Continuation<? super E> r1) {
            r0 = this;
            java.lang.Object r1 = kotlinx.coroutines.channels.Channel.DefaultImpls.receiveOrNull(r0, r1)
            return r1
    }

    protected void registerSelectForSend(kotlinx.coroutines.selects.SelectInstance<?> r14, java.lang.Object r15) {
            r13 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$FU$p()
            java.lang.Object r0 = r0.get(r13)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        La:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$FU$p()
            long r1 = r1.getAndIncrement(r13)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r3 = r3 & r1
            boolean r1 = access$isClosedForSend0(r13, r1)
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r5 = (long) r2
            long r5 = r3 / r5
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r7 = (long) r2
            long r7 = r3 % r7
            int r2 = (int) r7
            long r7 = r0.id
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L37
            kotlinx.coroutines.channels.ChannelSegment r5 = access$findSegmentSend(r13, r5, r0)
            if (r5 != 0) goto L36
            if (r1 == 0) goto La
            goto L75
        L36:
            r0 = r5
        L37:
            r5 = r13
            r6 = r0
            r7 = r2
            r8 = r15
            r9 = r3
            r11 = r14
            r12 = r1
            int r5 = access$updateCellSend(r5, r6, r7, r8, r9, r11, r12)
            if (r5 == 0) goto L87
            r6 = 1
            if (r5 == r6) goto L8a
            r6 = 2
            if (r5 == r6) goto L70
            r1 = 3
            if (r5 == r1) goto L64
            r1 = 4
            if (r5 == r1) goto L58
            r1 = 5
            if (r5 == r1) goto L54
            goto La
        L54:
            r0.cleanPrev()
            goto La
        L58:
            long r1 = r13.getReceiversCounter$kotlinx_coroutines_core()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L75
            r0.cleanPrev()
            goto L75
        L64:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "unexpected"
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        L70:
            if (r1 == 0) goto L79
            r0.onSlotCleaned()
        L75:
            r13.onClosedSelectOnSend(r15, r14)
            goto L8f
        L79:
            boolean r15 = r14 instanceof kotlinx.coroutines.Waiter
            if (r15 == 0) goto L80
            kotlinx.coroutines.Waiter r14 = (kotlinx.coroutines.Waiter) r14
            goto L81
        L80:
            r14 = 0
        L81:
            if (r14 == 0) goto L8f
            access$prepareSenderForSuspension(r13, r14, r0, r2)
            goto L8f
        L87:
            r0.cleanPrev()
        L8a:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            r14.selectInRegistrationPhase(r15)
        L8f:
            return
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public java.lang.Object send(E r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            java.lang.Object r1 = send$suspendImpl(r0, r1, r2)
            return r1
    }

    public java.lang.Object sendBroadcast$kotlinx_coroutines_core(E r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
            r0 = this;
            java.lang.Object r1 = sendBroadcast$suspendImpl(r0, r1, r2)
            return r1
    }

    protected final <R> R sendImpl(E r16, java.lang.Object r17, kotlin.jvm.functions.Function0<? extends R> r18, kotlin.jvm.functions.Function2<? super kotlinx.coroutines.channels.ChannelSegment<E>, ? super java.lang.Integer, ? extends R> r19, kotlin.jvm.functions.Function0<? extends R> r20, kotlin.jvm.functions.Function4<? super kotlinx.coroutines.channels.ChannelSegment<E>, ? super java.lang.Integer, ? super E, ? super java.lang.Long, ? extends R> r21) {
            r15 = this;
            r8 = r15
            r9 = r17
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$FU$p()
            java.lang.Object r0 = r0.get(r15)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        Ld:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$FU$p()
            long r1 = r1.getAndIncrement(r15)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r10 = r1 & r3
            boolean r12 = access$isClosedForSend0(r15, r1)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r10 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r3 = r10 % r3
            int r13 = (int) r3
            long r3 = r0.id
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L40
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentSend(r15, r1, r0)
            if (r1 != 0) goto L3e
            if (r12 == 0) goto Ld
            java.lang.Object r0 = r20.invoke()
            return r0
        L3e:
            r14 = r1
            goto L41
        L40:
            r14 = r0
        L41:
            r0 = r15
            r1 = r14
            r2 = r13
            r3 = r16
            r4 = r10
            r6 = r17
            r7 = r12
            int r0 = access$updateCellSend(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Lae
            r1 = 1
            if (r0 == r1) goto La9
            r1 = 2
            if (r0 == r1) goto L86
            r1 = 3
            if (r0 == r1) goto L75
            r1 = 4
            if (r0 == r1) goto L65
            r1 = 5
            if (r0 == r1) goto L60
            goto L63
        L60:
            r14.cleanPrev()
        L63:
            r0 = r14
            goto Ld
        L65:
            long r0 = r15.getReceiversCounter$kotlinx_coroutines_core()
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 >= 0) goto L70
            r14.cleanPrev()
        L70:
            java.lang.Object r0 = r20.invoke()
            return r0
        L75:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.Long r1 = java.lang.Long.valueOf(r10)
            r2 = r16
            r3 = r21
            java.lang.Object r0 = r3.invoke(r14, r0, r2, r1)
            return r0
        L86:
            if (r12 == 0) goto L90
            r14.onSlotCleaned()
            java.lang.Object r0 = r20.invoke()
            return r0
        L90:
            boolean r0 = r9 instanceof kotlinx.coroutines.Waiter
            if (r0 == 0) goto L98
            r0 = r9
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0
            goto L99
        L98:
            r0 = 0
        L99:
            if (r0 == 0) goto L9e
            access$prepareSenderForSuspension(r15, r0, r14, r13)
        L9e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            r1 = r19
            java.lang.Object r0 = r1.invoke(r14, r0)
            return r0
        La9:
            java.lang.Object r0 = r18.invoke()
            return r0
        Lae:
            r14.cleanPrev()
            java.lang.Object r0 = r18.invoke()
            return r0
    }

    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
            r2 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r0 = r0.get(r2)
            boolean r0 = r2.shouldSendSuspend(r0)
            return r0
    }

    public java.lang.String toString() {
            r16 = this;
            r0 = r16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r2 = r2.get(r0)
            r4 = 60
            long r2 = r2 >> r4
            int r2 = (int) r2
            r3 = 3
            r4 = 2
            if (r2 == r4) goto L1e
            if (r2 == r3) goto L18
            goto L23
        L18:
            java.lang.String r2 = "cancelled,"
            r1.append(r2)
            goto L23
        L1e:
            java.lang.String r2 = "closed,"
            r1.append(r2)
        L23:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "capacity="
            r2.<init>(r5)
            int r5 = r0.capacity
            java.lang.StringBuilder r2 = r2.append(r5)
            r5 = 44
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.String r2 = "data=["
            r1.append(r2)
            kotlinx.coroutines.channels.ChannelSegment[] r2 = new kotlinx.coroutines.channels.ChannelSegment[r3]
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            java.lang.Object r3 = r3.get(r0)
            r6 = 0
            r2[r6] = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.channels.BufferedChannel.sendSegment$FU
            java.lang.Object r3 = r3.get(r0)
            r7 = 1
            r2[r7] = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r3 = r3.get(r0)
            r2[r4] = r3
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Iterator r2 = r2.iterator()
        L6f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L86
            java.lang.Object r4 = r2.next()
            r8 = r4
            kotlinx.coroutines.channels.ChannelSegment r8 = (kotlinx.coroutines.channels.ChannelSegment) r8
            kotlinx.coroutines.channels.ChannelSegment r9 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNULL_SEGMENT$p()
            if (r8 == r9) goto L6f
            r3.add(r4)
            goto L6f
        L86:
            java.util.List r3 = (java.util.List) r3
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r2 = r3.iterator()
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L212
            java.lang.Object r3 = r2.next()
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L9f
            goto Lb9
        L9f:
            r4 = r3
            kotlinx.coroutines.channels.ChannelSegment r4 = (kotlinx.coroutines.channels.ChannelSegment) r4
            long r8 = r4.id
        La4:
            java.lang.Object r4 = r2.next()
            r10 = r4
            kotlinx.coroutines.channels.ChannelSegment r10 = (kotlinx.coroutines.channels.ChannelSegment) r10
            long r10 = r10.id
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 <= 0) goto Lb3
            r3 = r4
            r8 = r10
        Lb3:
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto La4
        Lb9:
            kotlinx.coroutines.channels.ChannelSegment r3 = (kotlinx.coroutines.channels.ChannelSegment) r3
            long r10 = r16.getReceiversCounter$kotlinx_coroutines_core()
            long r12 = r16.getSendersCounter$kotlinx_coroutines_core()
        Lc3:
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            r4 = r6
        Lc6:
            if (r4 >= r2) goto L1e3
            long r8 = r3.id
            int r14 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r14 = (long) r14
            long r8 = r8 * r14
            long r14 = (long) r4
            long r8 = r8 + r14
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r14 < 0) goto Ld8
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 >= 0) goto L1ec
        Ld8:
            java.lang.Object r15 = r3.getState$kotlinx_coroutines_core(r4)
            java.lang.Object r6 = r3.getElement$kotlinx_coroutines_core(r4)
            boolean r7 = r15 instanceof kotlinx.coroutines.CancellableContinuation
            if (r7 == 0) goto Lfa
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto Lee
            if (r14 < 0) goto Lee
            java.lang.String r7 = "receive"
            goto L1a6
        Lee:
            if (r14 >= 0) goto Lf6
            if (r7 < 0) goto Lf6
            java.lang.String r7 = "send"
            goto L1a6
        Lf6:
            java.lang.String r7 = "cont"
            goto L1a6
        Lfa:
            boolean r7 = r15 instanceof kotlinx.coroutines.selects.SelectInstance
            if (r7 == 0) goto L114
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto L108
            if (r14 < 0) goto L108
            java.lang.String r7 = "onReceive"
            goto L1a6
        L108:
            if (r14 >= 0) goto L110
            if (r7 < 0) goto L110
            java.lang.String r7 = "onSend"
            goto L1a6
        L110:
            java.lang.String r7 = "select"
            goto L1a6
        L114:
            boolean r7 = r15 instanceof kotlinx.coroutines.channels.ReceiveCatching
            if (r7 == 0) goto L11c
            java.lang.String r7 = "receiveCatching"
            goto L1a6
        L11c:
            boolean r7 = r15 instanceof kotlinx.coroutines.channels.BufferedChannel.SendBroadcast
            if (r7 == 0) goto L124
            java.lang.String r7 = "sendBroadcast"
            goto L1a6
        L124:
            boolean r7 = r15 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r7 == 0) goto L13f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "EB("
            r7.<init>(r8)
            java.lang.StringBuilder r7 = r7.append(r15)
            r8 = 41
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            goto L1a6
        L13f:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_RCV$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
            if (r7 == 0) goto L14b
            r7 = 1
            goto L153
        L14b:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getRESUMING_BY_EB$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
        L153:
            if (r7 == 0) goto L158
            java.lang.String r7 = "resuming_sender"
            goto L1a6
        L158:
            if (r15 != 0) goto L15c
            r7 = 1
            goto L164
        L15c:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getIN_BUFFER$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
        L164:
            if (r7 == 0) goto L168
            r7 = 1
            goto L170
        L168:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getDONE_RCV$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
        L170:
            if (r7 == 0) goto L174
            r7 = 1
            goto L17c
        L174:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getPOISONED$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
        L17c:
            if (r7 == 0) goto L180
            r7 = 1
            goto L188
        L180:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
        L188:
            if (r7 == 0) goto L18c
            r7 = 1
            goto L194
        L18c:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
        L194:
            if (r7 == 0) goto L198
            r7 = 1
            goto L1a0
        L198:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.getCHANNEL_CLOSED()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
        L1a0:
            if (r7 != 0) goto L1dd
            java.lang.String r7 = r15.toString()
        L1a6:
            if (r6 == 0) goto L1c9
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "("
            r8.<init>(r9)
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.StringBuilder r7 = r7.append(r5)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.String r7 = "),"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r1.append(r6)
            goto L1dd
        L1c9:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r5)
            java.lang.String r6 = r6.toString()
            r1.append(r6)
        L1dd:
            int r4 = r4 + 1
            r6 = 0
            r7 = 1
            goto Lc6
        L1e3:
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r2 = r3.getNext()
            r3 = r2
            kotlinx.coroutines.channels.ChannelSegment r3 = (kotlinx.coroutines.channels.ChannelSegment) r3
            if (r3 != 0) goto L20e
        L1ec:
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            char r2 = kotlin.text.StringsKt.last(r2)
            if (r2 != r5) goto L204
            int r2 = r1.length()
            r4 = 1
            int r2 = r2 - r4
            java.lang.StringBuilder r2 = r1.deleteCharAt(r2)
            java.lang.String r3 = "this.deleteCharAt(index)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
        L204:
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L20e:
            r6 = 0
            r7 = 1
            goto Lc3
        L212:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }

    public final java.lang.String toStringDebug$kotlinx_coroutines_core() {
            r11 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "S="
            r1.<init>(r2)
            long r2 = r11.getSendersCounter$kotlinx_coroutines_core()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",R="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r11.getReceiversCounter$kotlinx_coroutines_core()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",B="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r11.getBufferEndCounter()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",B'="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.completedExpandBuffersAndPauseFlag$FU
            long r2 = r2.get(r11)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ",C="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r3 = r2.get(r11)
            r5 = 60
            long r3 = r3 >> r5
            int r3 = (int) r3
            java.lang.StringBuilder r1 = r1.append(r3)
            r3 = 44
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            long r1 = r2.get(r11)
            long r1 = r1 >> r5
            int r1 = (int) r1
            r2 = 3
            r4 = 2
            r5 = 1
            if (r1 == r5) goto L7d
            if (r1 == r4) goto L77
            if (r1 == r2) goto L71
            goto L82
        L71:
            java.lang.String r1 = "CANCELLED,"
            r0.append(r1)
            goto L82
        L77:
            java.lang.String r1 = "CLOSED,"
            r0.append(r1)
            goto L82
        L7d:
            java.lang.String r1 = "CANCELLATION_STARTED,"
            r0.append(r1)
        L82:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "SEND_SEGM="
            r1.<init>(r6)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = kotlinx.coroutines.channels.BufferedChannel.sendSegment$FU
            java.lang.Object r7 = r6.get(r11)
            java.lang.String r7 = kotlinx.coroutines.DebugStringsKt.getHexAddress(r7)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r7 = ",RCV_SEGM="
            java.lang.StringBuilder r1 = r1.append(r7)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = kotlinx.coroutines.channels.BufferedChannel.receiveSegment$FU
            java.lang.Object r8 = r7.get(r11)
            java.lang.String r8 = kotlinx.coroutines.DebugStringsKt.getHexAddress(r8)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            boolean r1 = r11.isRendezvousOrUnlimited()
            if (r1 != 0) goto Ld4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r8 = ",EB_SEGM="
            r1.<init>(r8)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r8 = r8.get(r11)
            java.lang.String r8 = kotlinx.coroutines.DebugStringsKt.getHexAddress(r8)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
        Ld4:
            java.lang.String r1 = "  "
            r0.append(r1)
            kotlinx.coroutines.channels.ChannelSegment[] r1 = new kotlinx.coroutines.channels.ChannelSegment[r2]
            java.lang.Object r2 = r7.get(r11)
            r7 = 0
            r1[r7] = r2
            java.lang.Object r2 = r6.get(r11)
            r1[r5] = r2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.bufferEndSegment$FU
            java.lang.Object r2 = r2.get(r11)
            r1[r4] = r2
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L101:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L118
            java.lang.Object r4 = r1.next()
            r5 = r4
            kotlinx.coroutines.channels.ChannelSegment r5 = (kotlinx.coroutines.channels.ChannelSegment) r5
            kotlinx.coroutines.channels.ChannelSegment r6 = kotlinx.coroutines.channels.BufferedChannelKt.access$getNULL_SEGMENT$p()
            if (r5 == r6) goto L101
            r2.add(r4)
            goto L101
        L118:
            java.util.List r2 = (java.util.List) r2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r1 = r2.iterator()
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L23f
            java.lang.Object r2 = r1.next()
            boolean r4 = r1.hasNext()
            if (r4 != 0) goto L131
            goto L14b
        L131:
            r4 = r2
            kotlinx.coroutines.channels.ChannelSegment r4 = (kotlinx.coroutines.channels.ChannelSegment) r4
            long r4 = r4.id
        L136:
            java.lang.Object r6 = r1.next()
            r8 = r6
            kotlinx.coroutines.channels.ChannelSegment r8 = (kotlinx.coroutines.channels.ChannelSegment) r8
            long r8 = r8.id
            int r10 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r10 <= 0) goto L145
            r2 = r6
            r4 = r8
        L145:
            boolean r6 = r1.hasNext()
            if (r6 != 0) goto L136
        L14b:
            kotlinx.coroutines.channels.ChannelSegment r2 = (kotlinx.coroutines.channels.ChannelSegment) r2
        L14d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = kotlinx.coroutines.DebugStringsKt.getHexAddress(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r4 = "=["
            java.lang.StringBuilder r1 = r1.append(r4)
            boolean r4 = r2.isRemoved()
            if (r4 == 0) goto L169
            java.lang.String r4 = "*"
            goto L16b
        L169:
            java.lang.String r4 = ""
        L16b:
            java.lang.StringBuilder r1 = r1.append(r4)
            long r4 = r2.id
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r4 = ",prev="
            java.lang.StringBuilder r1 = r1.append(r4)
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r4 = r2.getPrev()
            kotlinx.coroutines.channels.ChannelSegment r4 = (kotlinx.coroutines.channels.ChannelSegment) r4
            r5 = 0
            if (r4 == 0) goto L189
            java.lang.String r4 = kotlinx.coroutines.DebugStringsKt.getHexAddress(r4)
            goto L18a
        L189:
            r4 = r5
        L18a:
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            r4 = r7
        L19c:
            if (r4 >= r1) goto L20d
            java.lang.Object r6 = r2.getState$kotlinx_coroutines_core(r4)
            java.lang.Object r8 = r2.getElement$kotlinx_coroutines_core(r4)
            boolean r9 = r6 instanceof kotlinx.coroutines.CancellableContinuation
            if (r9 == 0) goto L1ad
            java.lang.String r6 = "cont"
            goto L1e0
        L1ad:
            boolean r9 = r6 instanceof kotlinx.coroutines.selects.SelectInstance
            if (r9 == 0) goto L1b4
            java.lang.String r6 = "select"
            goto L1e0
        L1b4:
            boolean r9 = r6 instanceof kotlinx.coroutines.channels.ReceiveCatching
            if (r9 == 0) goto L1bb
            java.lang.String r6 = "receiveCatching"
            goto L1e0
        L1bb:
            boolean r9 = r6 instanceof kotlinx.coroutines.channels.BufferedChannel.SendBroadcast
            if (r9 == 0) goto L1c2
            java.lang.String r6 = "send(broadcast)"
            goto L1e0
        L1c2:
            boolean r9 = r6 instanceof kotlinx.coroutines.channels.WaiterEB
            if (r9 == 0) goto L1dc
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "EB("
            r9.<init>(r10)
            java.lang.StringBuilder r6 = r9.append(r6)
            r9 = 41
            java.lang.StringBuilder r6 = r6.append(r9)
            java.lang.String r6 = r6.toString()
            goto L1e0
        L1dc:
            java.lang.String r6 = java.lang.String.valueOf(r6)
        L1e0:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "["
            r9.<init>(r10)
            java.lang.StringBuilder r9 = r9.append(r4)
            java.lang.String r10 = "]=("
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.StringBuilder r6 = r9.append(r6)
            java.lang.StringBuilder r6 = r6.append(r3)
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r8 = "),"
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r6 = r6.toString()
            r0.append(r6)
            int r4 = r4 + 1
            goto L19c
        L20d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "next="
            r1.<init>(r4)
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r4 = r2.getNext()
            kotlinx.coroutines.channels.ChannelSegment r4 = (kotlinx.coroutines.channels.ChannelSegment) r4
            if (r4 == 0) goto L220
            java.lang.String r5 = kotlinx.coroutines.DebugStringsKt.getHexAddress(r4)
        L220:
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r4 = "]  "
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r1 = r2.getNext()
            r2 = r1
            kotlinx.coroutines.channels.ChannelSegment r2 = (kotlinx.coroutines.channels.ChannelSegment) r2
            if (r2 != 0) goto L14d
            java.lang.String r0 = r0.toString()
            return r0
        L23f:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* renamed from: tryReceive-PtdJZtk  reason: not valid java name */
    public java.lang.Object mo8131tryReceivePtdJZtk() {
            r11 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.receivers$FU
            long r0 = r0.get(r11)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r2 = r2.get(r11)
            boolean r4 = r11.isClosedForReceive0(r2)
            if (r4 == 0) goto L1d
            kotlinx.coroutines.channels.ChannelResult$Companion r0 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r1 = r11.getCloseCause()
            java.lang.Object r0 = r0.m8149closedJP2dKIU(r1)
            return r0
        L1d:
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r2 = r2 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L2e
            kotlinx.coroutines.channels.ChannelResult$Companion r0 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Object r0 = r0.m8150failurePtdJZtk()
            return r0
        L2e:
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_RCV$p()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = access$getReceiveSegment$FU$p()
            java.lang.Object r1 = r1.get(r11)
            kotlinx.coroutines.channels.ChannelSegment r1 = (kotlinx.coroutines.channels.ChannelSegment) r1
        L3c:
            boolean r2 = r11.isClosedForReceive()
            if (r2 == 0) goto L4e
            kotlinx.coroutines.channels.ChannelResult$Companion r0 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r1 = r11.getCloseCause()
            java.lang.Object r0 = r0.m8149closedJP2dKIU(r1)
            goto Lbc
        L4e:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = access$getReceivers$FU$p()
            long r7 = r2.getAndIncrement(r11)
            int r2 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r2 = (long) r2
            long r2 = r7 / r2
            int r4 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r4 = (long) r4
            long r4 = r7 % r4
            int r9 = (int) r4
            long r4 = r1.id
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L70
            kotlinx.coroutines.channels.ChannelSegment r2 = access$findSegmentReceive(r11, r2, r1)
            if (r2 != 0) goto L6e
            goto L3c
        L6e:
            r10 = r2
            goto L71
        L70:
            r10 = r1
        L71:
            r1 = r11
            r2 = r10
            r3 = r9
            r4 = r7
            r6 = r0
            java.lang.Object r1 = access$updateCellReceive(r1, r2, r3, r4, r6)
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND$p()
            if (r1 != r2) goto L9a
            boolean r1 = r0 instanceof kotlinx.coroutines.Waiter
            if (r1 == 0) goto L87
            kotlinx.coroutines.Waiter r0 = (kotlinx.coroutines.Waiter) r0
            goto L88
        L87:
            r0 = 0
        L88:
            if (r0 == 0) goto L8d
            access$prepareReceiverForSuspension(r11, r0, r10, r9)
        L8d:
            r11.waitExpandBufferCompletion$kotlinx_coroutines_core(r7)
            r10.onSlotCleaned()
            kotlinx.coroutines.channels.ChannelResult$Companion r0 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Object r0 = r0.m8150failurePtdJZtk()
            goto Lbc
        L9a:
            kotlinx.coroutines.internal.Symbol r2 = kotlinx.coroutines.channels.BufferedChannelKt.access$getFAILED$p()
            if (r1 != r2) goto Lad
            long r1 = r11.getSendersCounter$kotlinx_coroutines_core()
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 >= 0) goto Lab
            r10.cleanPrev()
        Lab:
            r1 = r10
            goto L3c
        Lad:
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.channels.BufferedChannelKt.access$getSUSPEND_NO_WAITER$p()
            if (r1 == r0) goto Lbd
            r10.cleanPrev()
            kotlinx.coroutines.channels.ChannelResult$Companion r0 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Object r0 = r0.m8151successJP2dKIU(r1)
        Lbc:
            return r0
        Lbd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* renamed from: trySend-JP2dKIU */
    public java.lang.Object mo8126trySendJP2dKIU(E r15) {
            r14 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = kotlinx.coroutines.channels.BufferedChannel.sendersAndCloseStatus$FU
            long r0 = r0.get(r14)
            boolean r0 = r14.shouldSendSuspend(r0)
            if (r0 == 0) goto L13
            kotlinx.coroutines.channels.ChannelResult$Companion r15 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Object r15 = r15.m8150failurePtdJZtk()
            return r15
        L13:
            kotlinx.coroutines.internal.Symbol r8 = kotlinx.coroutines.channels.BufferedChannelKt.access$getINTERRUPTED_SEND$p()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = access$getSendSegment$FU$p()
            java.lang.Object r0 = r0.get(r14)
            kotlinx.coroutines.channels.ChannelSegment r0 = (kotlinx.coroutines.channels.ChannelSegment) r0
        L21:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = access$getSendersAndCloseStatus$FU$p()
            long r1 = r1.getAndIncrement(r14)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r9 = r1 & r3
            boolean r11 = access$isClosedForSend0(r14, r1)
            int r1 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r1 = (long) r1
            long r1 = r9 / r1
            int r3 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r3 = (long) r3
            long r3 = r9 % r3
            int r12 = (int) r3
            long r3 = r0.id
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L50
            kotlinx.coroutines.channels.ChannelSegment r1 = access$findSegmentSend(r14, r1, r0)
            if (r1 != 0) goto L4e
            if (r11 == 0) goto L21
            goto L90
        L4e:
            r13 = r1
            goto L51
        L50:
            r13 = r0
        L51:
            r0 = r14
            r1 = r13
            r2 = r12
            r3 = r15
            r4 = r9
            r6 = r8
            r7 = r11
            int r0 = access$updateCellSend(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Lb2
            r1 = 1
            if (r0 == r1) goto Lb5
            r1 = 2
            if (r0 == r1) goto L8b
            r1 = 3
            if (r0 == r1) goto L7f
            r1 = 4
            if (r0 == r1) goto L73
            r1 = 5
            if (r0 == r1) goto L6e
            goto L71
        L6e:
            r13.cleanPrev()
        L71:
            r0 = r13
            goto L21
        L73:
            long r0 = r14.getReceiversCounter$kotlinx_coroutines_core()
            int r15 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r15 >= 0) goto L90
            r13.cleanPrev()
            goto L90
        L7f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L8b:
            if (r11 == 0) goto L9b
            r13.onSlotCleaned()
        L90:
            kotlinx.coroutines.channels.ChannelResult$Companion r15 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Throwable r0 = r14.getSendException()
            java.lang.Object r15 = r15.m8149closedJP2dKIU(r0)
            goto Lbd
        L9b:
            boolean r15 = r8 instanceof kotlinx.coroutines.Waiter
            if (r15 == 0) goto La2
            kotlinx.coroutines.Waiter r8 = (kotlinx.coroutines.Waiter) r8
            goto La3
        La2:
            r8 = 0
        La3:
            if (r8 == 0) goto La8
            access$prepareSenderForSuspension(r14, r8, r13, r12)
        La8:
            r13.onSlotCleaned()
            kotlinx.coroutines.channels.ChannelResult$Companion r15 = kotlinx.coroutines.channels.ChannelResult.Companion
            java.lang.Object r15 = r15.m8150failurePtdJZtk()
            goto Lbd
        Lb2:
            r13.cleanPrev()
        Lb5:
            kotlinx.coroutines.channels.ChannelResult$Companion r15 = kotlinx.coroutines.channels.ChannelResult.Companion
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            java.lang.Object r15 = r15.m8151successJP2dKIU(r0)
        Lbd:
            return r15
    }

    public final void waitExpandBufferCompletion$kotlinx_coroutines_core(long r14) {
            r13 = this;
            boolean r0 = r13.isRendezvousOrUnlimited()
            if (r0 == 0) goto L7
            return
        L7:
            long r0 = r13.getBufferEndCounter()
            int r0 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r0 <= 0) goto L7
            int r14 = kotlinx.coroutines.channels.BufferedChannelKt.access$getEXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS$p()
            r0 = 0
            r15 = r0
        L15:
            r1 = 4611686018427387903(0x3fffffffffffffff, double:1.9999999999999998)
            if (r15 >= r14) goto L37
            long r3 = r13.getBufferEndCounter()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = kotlinx.coroutines.channels.BufferedChannel.completedExpandBuffersAndPauseFlag$FU
            long r5 = r5.get(r13)
            long r1 = r1 & r5
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L34
            long r1 = r13.getBufferEndCounter()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L34
            return
        L34:
            int r15 = r15 + 1
            goto L15
        L37:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = kotlinx.coroutines.channels.BufferedChannel.completedExpandBuffersAndPauseFlag$FU
        L39:
            long r5 = r9.get(r13)
            long r14 = r5 & r1
            r10 = 1
            long r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$constructEBCompletedAndPauseFlag(r14, r10)
            r3 = r9
            r4 = r13
            boolean r14 = r3.compareAndSet(r4, r5, r7)
            if (r14 == 0) goto L39
        L4c:
            long r14 = r13.getBufferEndCounter()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = kotlinx.coroutines.channels.BufferedChannel.completedExpandBuffersAndPauseFlag$FU
            long r5 = r9.get(r13)
            long r3 = r5 & r1
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r7 = r7 & r5
            r11 = 0
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 == 0) goto L63
            r7 = r10
            goto L64
        L63:
            r7 = r0
        L64:
            int r8 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r8 != 0) goto L83
            long r11 = r13.getBufferEndCounter()
            int r14 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r14 != 0) goto L83
        L70:
            long r5 = r9.get(r13)
            long r14 = r5 & r1
            long r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$constructEBCompletedAndPauseFlag(r14, r0)
            r3 = r9
            r4 = r13
            boolean r14 = r3.compareAndSet(r4, r5, r7)
            if (r14 == 0) goto L70
            return
        L83:
            if (r7 != 0) goto L4c
            long r7 = kotlinx.coroutines.channels.BufferedChannelKt.access$constructEBCompletedAndPauseFlag(r3, r10)
            r3 = r9
            r4 = r13
            r3.compareAndSet(r4, r5, r7)
            goto L4c
    }
}
