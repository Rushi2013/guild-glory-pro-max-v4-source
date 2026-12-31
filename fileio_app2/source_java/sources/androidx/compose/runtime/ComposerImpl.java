package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000ñ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\u0010\f\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\u0010\n\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b**\u0001A\b\u0000\u0018\u00002\u00020\u0001:\u0004Ø\u0002Ù\u0002BG\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\n\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\n\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0002JM\u0010\u0090\u0001\u001a\u00030\u008e\u0001\"\u0005\b\u0000\u0010\u0091\u0001\"\u0005\b\u0001\u0010\u0092\u00012\b\u0010\u0093\u0001\u001a\u0003H\u0091\u00012#\u0010\u0094\u0001\u001a\u001e\u0012\u0005\u0012\u0003H\u0092\u0001\u0012\u0005\u0012\u0003H\u0091\u0001\u0012\u0005\u0012\u00030\u008e\u00010\u0095\u0001¢\u0006\u0003\b\u0096\u0001H\u0016¢\u0006\u0003\u0010\u0097\u0001J\t\u0010\u0098\u0001\u001a\u00020\u0005H\u0016J2\u0010\u0099\u0001\u001a\u0003H\u0092\u0001\"\u0005\b\u0000\u0010\u0092\u00012\u0007\u0010\u009a\u0001\u001a\u00020\u00182\u000f\u0010\u0094\u0001\u001a\n\u0012\u0005\u0012\u0003H\u0092\u00010\u009b\u0001H\u0087\b¢\u0006\u0003\u0010\u009c\u0001J\u0014\u0010\u009d\u0001\u001a\u00020\u00182\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010~H\u0017J\u0012\u0010\u009d\u0001\u001a\u00020\u00182\u0007\u0010\u0093\u0001\u001a\u00020\u0018H\u0017J\u0013\u0010\u009d\u0001\u001a\u00020\u00182\b\u0010\u0093\u0001\u001a\u00030\u009e\u0001H\u0017J\u0013\u0010\u009d\u0001\u001a\u00020\u00182\b\u0010\u0093\u0001\u001a\u00030\u009f\u0001H\u0017J\u0013\u0010\u009d\u0001\u001a\u00020\u00182\b\u0010\u0093\u0001\u001a\u00030 \u0001H\u0017J\u0013\u0010\u009d\u0001\u001a\u00020\u00182\b\u0010\u0093\u0001\u001a\u00030¡\u0001H\u0017J\u0012\u0010\u009d\u0001\u001a\u00020\u00182\u0007\u0010\u0093\u0001\u001a\u00020\u001cH\u0017J\u0013\u0010\u009d\u0001\u001a\u00020\u00182\b\u0010\u0093\u0001\u001a\u00030¢\u0001H\u0017J\u0013\u0010\u009d\u0001\u001a\u00020\u00182\b\u0010\u0093\u0001\u001a\u00030£\u0001H\u0017J\u0014\u0010¤\u0001\u001a\u00020\u00182\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010~H\u0017J\u0010\u0010¥\u0001\u001a\u00030\u008e\u0001H\u0000¢\u0006\u0003\b¦\u0001J\n\u0010§\u0001\u001a\u00030\u008e\u0001H\u0002J\n\u0010¨\u0001\u001a\u00030\u008e\u0001H\u0002J\n\u0010©\u0001\u001a\u00030\u008e\u0001H\u0016J@\u0010ª\u0001\u001a\u00030\u008e\u00012\u0014\u0010«\u0001\u001a\u000f\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020~0¬\u00012\u0015\u0010\u00ad\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u008e\u00010\u009b\u0001¢\u0006\u0003\b®\u0001H\u0000¢\u0006\u0006\b¯\u0001\u0010°\u0001J,\u0010±\u0001\u001a\u00020\u001c2\u0007\u0010²\u0001\u001a\u00020\u001c2\u0006\u0010r\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c2\u0007\u0010´\u0001\u001a\u00020\u001cH\u0002J(\u0010µ\u0001\u001a\u0003H\u0092\u0001\"\u0005\b\u0000\u0010\u0092\u00012\u000f\u0010¶\u0001\u001a\n\u0012\u0005\u0012\u0003H\u0092\u00010·\u0001H\u0017¢\u0006\u0003\u0010¸\u0001J\n\u0010¹\u0001\u001a\u00030\u008e\u0001H\u0002J\"\u0010º\u0001\u001a\u00030\u008e\u0001\"\u0005\b\u0000\u0010\u0092\u00012\u000f\u0010»\u0001\u001a\n\u0012\u0005\u0012\u0003H\u0092\u00010\u009b\u0001H\u0016J\t\u0010¼\u0001\u001a\u00020hH\u0002J\u0012\u0010¼\u0001\u001a\u00020h2\u0007\u0010²\u0001\u001a\u00020\u001cH\u0002J\u0010\u0010½\u0001\u001a\u00030\u008e\u0001H\u0000¢\u0006\u0003\b¾\u0001J\u0013\u0010¿\u0001\u001a\u00030\u008e\u00012\u0007\u0010\u009d\u0001\u001a\u00020\u0018H\u0017J\n\u0010À\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010Á\u0001\u001a\u00030\u008e\u0001H\u0016J\u0010\u0010Â\u0001\u001a\u00030\u008e\u0001H\u0000¢\u0006\u0003\bÃ\u0001J?\u0010Ä\u0001\u001a\u00030\u008e\u00012\u0014\u0010«\u0001\u001a\u000f\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020~0¬\u00012\u0017\u0010\u00ad\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u008e\u0001\u0018\u00010\u009b\u0001¢\u0006\u0003\b®\u0001H\u0002¢\u0006\u0003\u0010°\u0001J\u001c\u0010Å\u0001\u001a\u00030\u008e\u00012\u0007\u0010²\u0001\u001a\u00020\u001c2\u0007\u0010Æ\u0001\u001a\u00020\u001cH\u0002J\n\u0010Ç\u0001\u001a\u00030\u008e\u0001H\u0016J\u0013\u0010È\u0001\u001a\u00030\u008e\u00012\u0007\u0010É\u0001\u001a\u00020\u0018H\u0002J\n\u0010Ê\u0001\u001a\u00030\u008e\u0001H\u0017J\n\u0010Ë\u0001\u001a\u00030\u008e\u0001H\u0002J\n\u0010Ì\u0001\u001a\u00030\u008e\u0001H\u0017J\n\u0010Í\u0001\u001a\u00030\u008e\u0001H\u0016J\n\u0010Î\u0001\u001a\u00030\u008e\u0001H\u0017J\n\u0010Ï\u0001\u001a\u00030\u008e\u0001H\u0017J\n\u0010Ð\u0001\u001a\u00030\u008e\u0001H\u0017J\n\u0010Ñ\u0001\u001a\u00030\u008e\u0001H\u0017J\f\u0010Ò\u0001\u001a\u0005\u0018\u00010Ó\u0001H\u0017J\n\u0010Ô\u0001\u001a\u00030\u008e\u0001H\u0016J\b\u0010Õ\u0001\u001a\u00030\u008e\u0001J\n\u0010Ö\u0001\u001a\u00030\u008e\u0001H\u0002J\u0013\u0010×\u0001\u001a\u00030\u008e\u00012\u0007\u0010Ø\u0001\u001a\u00020\u001cH\u0016J\n\u0010Ù\u0001\u001a\u00030\u008e\u0001H\u0002J\u001e\u0010Ú\u0001\u001a\u00030\u008e\u00012\u0007\u0010É\u0001\u001a\u00020\u00182\t\u0010Û\u0001\u001a\u0004\u0018\u00010kH\u0002J\u001b\u0010Ü\u0001\u001a\u00030\u008e\u00012\u0007\u0010Ý\u0001\u001a\u00020\u001c2\u0006\u0010U\u001a\u00020\u0018H\u0002J\n\u0010Þ\u0001\u001a\u00030\u008e\u0001H\u0002J\n\u0010ß\u0001\u001a\u00030\u008e\u0001H\u0002J\u000e\u0010E\u001a\u00020\u0018H\u0000¢\u0006\u0003\bà\u0001J#\u0010á\u0001\u001a\u00030\u008e\u00012\f\u0010\u0093\u0001\u001a\u0007\u0012\u0002\b\u00030â\u00012\t\u0010ã\u0001\u001a\u0004\u0018\u00010~H\u0017J+\u0010ä\u0001\u001a\u00030\u008e\u00012\u001f\u0010å\u0001\u001a\u001a\u0012\u0015\u0012\u0013\u0012\u0005\u0012\u00030è\u0001\u0012\u0007\u0012\u0005\u0018\u00010è\u00010ç\u00010æ\u0001H\u0002J+\u0010é\u0001\u001a\u00030\u008e\u00012\u001f\u0010å\u0001\u001a\u001a\u0012\u0015\u0012\u0013\u0012\u0005\u0012\u00030è\u0001\u0012\u0007\u0012\u0005\u0018\u00010è\u00010ç\u00010æ\u0001H\u0017J\u0012\u0010ê\u0001\u001a\u00020\u001c2\u0007\u0010ë\u0001\u001a\u00020\u001cH\u0002J9\u0010ì\u0001\u001a\u00030\u008e\u00012\u0010\u0010\u00ad\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010~0â\u00012\u0007\u0010í\u0001\u001a\u00020h2\t\u0010ã\u0001\u001a\u0004\u0018\u00010~2\u0007\u0010î\u0001\u001a\u00020\u0018H\u0002J\u001f\u0010ï\u0001\u001a\u00020~2\t\u0010ð\u0001\u001a\u0004\u0018\u00010~2\t\u0010ñ\u0001\u001a\u0004\u0018\u00010~H\u0017J\u000b\u0010ò\u0001\u001a\u0004\u0018\u00010~H\u0001J\u000b\u0010ó\u0001\u001a\u0004\u0018\u00010~H\u0001J-\u0010ô\u0001\u001a\u00020\u001c2\u0007\u0010õ\u0001\u001a\u00020\u001c2\u0007\u0010²\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c2\u0007\u0010ö\u0001\u001a\u00020\u001cH\u0002J\u000f\u0010÷\u0001\u001a\u00020\u001cH\u0001¢\u0006\u0003\bø\u0001J!\u0010ù\u0001\u001a\u00030\u008e\u00012\u000f\u0010\u0094\u0001\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u009b\u0001H\u0000¢\u0006\u0003\bú\u0001J\u0012\u0010û\u0001\u001a\u00020\u001c2\u0007\u0010²\u0001\u001a\u00020\u001cH\u0002J%\u0010ü\u0001\u001a\u00020\u00182\u0014\u0010«\u0001\u001a\u000f\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020~0¬\u0001H\u0000¢\u0006\u0003\bý\u0001Jo\u0010þ\u0001\u001a\u0003Hÿ\u0001\"\u0005\b\u0000\u0010ÿ\u00012\u000b\b\u0002\u0010\u0080\u0002\u001a\u0004\u0018\u00010\u000f2\u000b\b\u0002\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u000f2\u000b\b\u0002\u0010ë\u0001\u001a\u0004\u0018\u00010\u001c2\u001e\b\u0002\u0010Z\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u000205\u0012\u0006\u0012\u0004\u0018\u00010~0ç\u00010æ\u00012\u000f\u0010\u0094\u0001\u001a\n\u0012\u0005\u0012\u0003Hÿ\u00010\u009b\u0001H\u0002¢\u0006\u0003\u0010\u0082\u0002J\n\u0010\u0083\u0002\u001a\u00030\u008e\u0001H\u0002J\n\u0010\u0084\u0002\u001a\u00030\u008e\u0001H\u0002J\u0013\u0010\u0085\u0002\u001a\u00030\u008e\u00012\u0007\u0010\u0086\u0002\u001a\u00020MH\u0002J\u0013\u0010\u0087\u0002\u001a\u00030\u008e\u00012\u0007\u0010\u0088\u0002\u001a\u00020hH\u0002J\u001b\u0010\u0089\u0002\u001a\u00030\u008e\u00012\u000f\u0010\u008a\u0002\u001a\n\u0012\u0005\u0012\u00030\u008e\u00010\u009b\u0001H\u0016J%\u0010\u008b\u0002\u001a\u00030\u008e\u00012\u0007\u0010\u008c\u0002\u001a\u00020\u001c2\u0007\u0010\u008d\u0002\u001a\u00020\u001c2\u0007\u0010\u008e\u0002\u001a\u00020\u001cH\u0002J\u0013\u0010\u008f\u0002\u001a\u00030\u008e\u00012\u0007\u0010\u0090\u0002\u001a\u00020zH\u0016J\u000b\u0010\u0091\u0002\u001a\u0004\u0018\u00010MH\u0002J\u000b\u0010\u0092\u0002\u001a\u0004\u0018\u00010~H\u0016J\n\u0010\u0093\u0002\u001a\u00030\u008e\u0001H\u0002J\u0013\u0010\u0094\u0002\u001a\u00030\u008e\u00012\u0007\u0010\u0095\u0002\u001a\u00020\u001cH\u0002J\n\u0010\u0096\u0002\u001a\u00030\u008e\u0001H\u0017J\n\u0010\u0097\u0002\u001a\u00030\u008e\u0001H\u0002J\n\u0010\u0098\u0002\u001a\u00030\u008e\u0001H\u0002J\n\u0010\u0099\u0002\u001a\u00030\u008e\u0001H\u0017J\u0014\u0010\u009a\u0002\u001a\u00030\u008e\u00012\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0017J\n\u0010\u009c\u0002\u001a\u00030\u008e\u0001H\u0017J\u001d\u0010\u009d\u0002\u001a\u00030\u008e\u00012\u0007\u0010¶\u0001\u001a\u00020\u001c2\b\u0010\u009a\u0002\u001a\u00030\u009b\u0002H\u0017J\u000f\u0010\u009e\u0002\u001a\u00020\u001cH\u0000¢\u0006\u0003\b\u009f\u0002J?\u0010 \u0002\u001a\u00030\u008e\u00012\u0007\u0010¶\u0001\u001a\u00020\u001c2\t\u0010¡\u0002\u001a\u0004\u0018\u00010~2\b\u0010¢\u0002\u001a\u00030£\u00022\t\u0010¤\u0002\u001a\u0004\u0018\u00010~H\u0002ø\u0001\u0000¢\u0006\u0006\b¥\u0002\u0010¦\u0002J\n\u0010§\u0002\u001a\u00030\u008e\u0001H\u0017J\u0013\u0010¨\u0002\u001a\u00030\u008e\u00012\u0007\u0010¶\u0001\u001a\u00020\u001cH\u0002J\u001e\u0010¨\u0002\u001a\u00030\u008e\u00012\u0007\u0010¶\u0001\u001a\u00020\u001c2\t\u0010©\u0002\u001a\u0004\u0018\u00010~H\u0002J\u001e\u0010ª\u0002\u001a\u00030\u008e\u00012\u0007\u0010¶\u0001\u001a\u00020\u001c2\t\u0010©\u0002\u001a\u0004\u0018\u00010~H\u0017J\n\u0010«\u0002\u001a\u00030\u008e\u0001H\u0016J\u0018\u0010¬\u0002\u001a\u00030\u008e\u00012\f\u0010\u0093\u0001\u001a\u0007\u0012\u0002\b\u00030\u00ad\u0002H\u0017J'\u0010®\u0002\u001a\u00030\u008e\u00012\u0015\u0010¯\u0002\u001a\u0010\u0012\u000b\b\u0001\u0012\u0007\u0012\u0002\b\u00030\u00ad\u00020°\u0002H\u0017¢\u0006\u0003\u0010±\u0002J\u001e\u0010²\u0002\u001a\u00030\u008e\u00012\u0007\u0010É\u0001\u001a\u00020\u00182\t\u0010¤\u0002\u001a\u0004\u0018\u00010~H\u0002J\u0013\u0010³\u0002\u001a\u00030\u008e\u00012\u0007\u0010¶\u0001\u001a\u00020\u001cH\u0017J\u0013\u0010´\u0002\u001a\u00030\u008e\u00012\u0007\u0010¶\u0001\u001a\u00020\u001cH\u0017J\u0012\u0010µ\u0002\u001a\u00020\u00012\u0007\u0010¶\u0001\u001a\u00020\u001cH\u0017J\u001e\u0010¶\u0002\u001a\u00030\u008e\u00012\u0007\u0010¶\u0001\u001a\u00020\u001c2\t\u0010©\u0002\u001a\u0004\u0018\u00010~H\u0016J\n\u0010·\u0002\u001a\u00030\u008e\u0001H\u0016J\b\u0010¸\u0002\u001a\u00030\u008e\u0001J\n\u0010¹\u0002\u001a\u00030\u008e\u0001H\u0002J#\u0010º\u0002\u001a\u00020\u00182\u0007\u0010\u0090\u0002\u001a\u0002052\t\u0010»\u0002\u001a\u0004\u0018\u00010~H\u0000¢\u0006\u0003\b¼\u0002J\u0015\u0010½\u0002\u001a\u00030\u008e\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010~H\u0001J2\u0010¾\u0002\u001a\u00030\u008e\u00012\u0007\u0010¿\u0002\u001a\u00020\u001c2\u0006\u0010r\u001a\u00020\u001c2\t\u0010©\u0002\u001a\u0004\u0018\u00010~2\t\u0010¤\u0002\u001a\u0004\u0018\u00010~H\u0082\bJ\u001c\u0010À\u0002\u001a\u00030\u008e\u00012\u0007\u0010Á\u0002\u001a\u00020\u001c2\u0006\u0010r\u001a\u00020\u001cH\u0082\bJ2\u0010Â\u0002\u001a\u00030\u008e\u00012\u0007\u0010¿\u0002\u001a\u00020\u001c2\u0006\u0010r\u001a\u00020\u001c2\t\u0010©\u0002\u001a\u0004\u0018\u00010~2\t\u0010¤\u0002\u001a\u0004\u0018\u00010~H\u0082\bJ\u001c\u0010Ã\u0002\u001a\u00030\u008e\u00012\u0007\u0010¿\u0002\u001a\u00020\u001c2\u0006\u0010r\u001a\u00020\u001cH\u0082\bJ\u001c\u0010Ä\u0002\u001a\u00030\u008e\u00012\u0007\u0010²\u0001\u001a\u00020\u001c2\u0007\u0010Å\u0002\u001a\u00020\u001cH\u0002J\u001c\u0010Æ\u0002\u001a\u00030\u008e\u00012\u0007\u0010²\u0001\u001a\u00020\u001c2\u0007\u0010Ç\u0002\u001a\u00020\u001cH\u0002J\u001b\u0010È\u0002\u001a\u00020h2\u0007\u0010É\u0002\u001a\u00020h2\u0007\u0010Ê\u0002\u001a\u00020hH\u0002J\u0015\u0010Ë\u0002\u001a\u00030\u008e\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010~H\u0016J\u0015\u0010Ì\u0002\u001a\u00030\u008e\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010~H\u0002J\u0015\u0010Í\u0002\u001a\u00030\u008e\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010~H\u0001J\u0012\u0010Î\u0002\u001a\u00020\u001c2\u0007\u0010²\u0001\u001a\u00020\u001cH\u0002J\n\u0010Ï\u0002\u001a\u00030\u008e\u0001H\u0016J\n\u0010Ð\u0002\u001a\u00030\u008e\u0001H\u0002J\n\u0010Ñ\u0002\u001a\u00030\u008e\u0001H\u0002J\u0010\u0010Ò\u0002\u001a\u00030\u008e\u0001H\u0000¢\u0006\u0003\bÓ\u0002J1\u0010Ô\u0002\u001a\u0003Hÿ\u0001\"\u0005\b\u0000\u0010ÿ\u00012\u0006\u0010s\u001a\u00020t2\u000f\u0010\u0094\u0001\u001a\n\u0012\u0005\u0012\u0003Hÿ\u00010\u009b\u0001H\u0082\b¢\u0006\u0003\u0010Õ\u0002J\u0016\u0010Ö\u0002\u001a\u00020\u001c*\u00020t2\u0007\u0010²\u0001\u001a\u00020\u001cH\u0002J\u0018\u0010×\u0002\u001a\u0004\u0018\u00010~*\u00020t2\u0007\u0010ë\u0001\u001a\u00020\u001cH\u0002R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c8\u0016@RX\u0097\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001eR\u0014\u0010.\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00102\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u001eR\u0016\u00104\u001a\u0004\u0018\u0001058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001a\u00108\u001a\u00020\u00188VX\u0097\u0004¢\u0006\f\u0012\u0004\b9\u0010,\u001a\u0004\b:\u0010\u001aR\u001c\u0010;\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0010\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0004\n\u0002\u0010BR\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010H\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\bI\u0010\u001aR\u0014\u0010J\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u001aR\u000e\u0010L\u001a\u00020MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010P\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR&\u0010U\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u00188\u0016@RX\u0097\u000e¢\u0006\u000e\n\u0000\u0012\u0004\bV\u0010,\u001a\u0004\bW\u0010\u001aR\u0014\u0010X\u001a\b\u0012\u0004\u0012\u0002050YX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010]\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u0018@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b^\u0010\u001aR\u001e\u0010_\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u0018@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b`\u0010\u001aR\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020hX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010j\u001a\u0004\u0018\u00010kX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010k0YX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010m\u001a\u0004\u0018\u00010hX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010n\u001a\n\u0012\u0004\u0012\u00020h\u0018\u00010oX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010s\u001a\u00020tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0016\u0010y\u001a\u0004\u0018\u00010z8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0017\u0010}\u001a\u0004\u0018\u00010~8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u000f\u0010\u0081\u0001\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0083\u0001\u001a\u00020\u00188VX\u0097\u0004¢\u0006\u000e\u0012\u0005\b\u0084\u0001\u0010,\u001a\u0005\b\u0085\u0001\u0010\u001aR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0087\u0001\u001a\u00030\u0088\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u008a\u0001\u001a\u0004\u0018\u00010~*\u00020t8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Ú\u0002"}, d2 = {"Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/Composer;", "applier", "Landroidx/compose/runtime/Applier;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", "slotTable", "Landroidx/compose/runtime/SlotTable;", "abandonSet", "", "Landroidx/compose/runtime/RememberObserver;", "changes", "Landroidx/compose/runtime/changelist/ChangeList;", "lateChanges", "composition", "Landroidx/compose/runtime/ControlledComposition;", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/SlotTable;Ljava/util/Set;Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/ControlledComposition;)V", "getApplier", "()Landroidx/compose/runtime/Applier;", "applyCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getApplyCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "areChildrenComposing", "", "getAreChildrenComposing$runtime_release", "()Z", "changeCount", "", "getChangeCount$runtime_release", "()I", "changeListWriter", "Landroidx/compose/runtime/changelist/ComposerChangeListWriter;", "childrenComposing", "getComposition", "()Landroidx/compose/runtime/ControlledComposition;", "compositionData", "Landroidx/compose/runtime/tooling/CompositionData;", "getCompositionData", "()Landroidx/compose/runtime/tooling/CompositionData;", "compositionToken", "<set-?>", "compoundKeyHash", "getCompoundKeyHash$annotations", "()V", "getCompoundKeyHash", "currentCompositionLocalMap", "Landroidx/compose/runtime/CompositionLocalMap;", "getCurrentCompositionLocalMap", "()Landroidx/compose/runtime/CompositionLocalMap;", "currentMarker", "getCurrentMarker", "currentRecomposeScope", "Landroidx/compose/runtime/RecomposeScopeImpl;", "getCurrentRecomposeScope$runtime_release", "()Landroidx/compose/runtime/RecomposeScopeImpl;", "defaultsInvalid", "getDefaultsInvalid$annotations", "getDefaultsInvalid", "deferredChanges", "getDeferredChanges$runtime_release", "()Landroidx/compose/runtime/changelist/ChangeList;", "setDeferredChanges$runtime_release", "(Landroidx/compose/runtime/changelist/ChangeList;)V", "derivedStateObserver", "androidx/compose/runtime/ComposerImpl$derivedStateObserver$1", "Landroidx/compose/runtime/ComposerImpl$derivedStateObserver$1;", "entersStack", "Landroidx/compose/runtime/IntStack;", "forceRecomposeScopes", "forciblyRecompose", "groupNodeCount", "hasInvalidations", "getHasInvalidations", "hasPendingChanges", "getHasPendingChanges$runtime_release", "insertAnchor", "Landroidx/compose/runtime/Anchor;", "insertFixups", "Landroidx/compose/runtime/changelist/FixupList;", "insertTable", "getInsertTable$runtime_release", "()Landroidx/compose/runtime/SlotTable;", "setInsertTable$runtime_release", "(Landroidx/compose/runtime/SlotTable;)V", "inserting", "getInserting$annotations", "getInserting", "invalidateStack", "Landroidx/compose/runtime/Stack;", "invalidations", "", "Landroidx/compose/runtime/Invalidation;", "isComposing", "isComposing$runtime_release", "isDisposed", "isDisposed$runtime_release", "nodeCountOverrides", "", "nodeCountVirtualOverrides", "Landroidx/collection/MutableIntIntMap;", "nodeExpected", "nodeIndex", "parentProvider", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "parentStateStack", "pending", "Landroidx/compose/runtime/Pending;", "pendingStack", "providerCache", "providerUpdates", "Landroidx/compose/runtime/collection/IntMap;", "providersInvalid", "providersInvalidStack", "rGroupIndex", "reader", "Landroidx/compose/runtime/SlotReader;", "getReader$runtime_release", "()Landroidx/compose/runtime/SlotReader;", "setReader$runtime_release", "(Landroidx/compose/runtime/SlotReader;)V", "recomposeScope", "Landroidx/compose/runtime/RecomposeScope;", "getRecomposeScope", "()Landroidx/compose/runtime/RecomposeScope;", "recomposeScopeIdentity", "", "getRecomposeScopeIdentity", "()Ljava/lang/Object;", "reusing", "reusingGroup", "skipping", "getSkipping$annotations", "getSkipping", "sourceMarkersEnabled", "writer", "Landroidx/compose/runtime/SlotWriter;", "writerHasAProvider", "node", "getNode", "(Landroidx/compose/runtime/SlotReader;)Ljava/lang/Object;", "abortRoot", "", "addRecomposeScope", "apply", "V", "T", "value", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "buildContext", "cache", "invalid", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "changed", "", "", "", "", "", "", "changedInstance", "changesApplied", "changesApplied$runtime_release", "cleanUpCompose", "clearUpdatedNodeCounts", "collectParameterInformation", "composeContent", "invalidationsRequested", "Landroidx/compose/runtime/collection/ScopeMap;", "content", "Landroidx/compose/runtime/Composable;", "composeContent$runtime_release", "(Landroidx/compose/runtime/collection/ScopeMap;Lkotlin/jvm/functions/Function2;)V", "compoundKeyOf", "group", "recomposeGroup", "recomposeKey", "consume", "key", "Landroidx/compose/runtime/CompositionLocal;", "(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "createFreshInsertTable", "createNode", "factory", "currentCompositionLocalScope", "deactivate", "deactivate$runtime_release", "deactivateToEndGroup", "disableReusing", "disableSourceInformation", "dispose", "dispose$runtime_release", "doCompose", "doRecordDownsFor", "nearestCommonRoot", "enableReusing", "end", "isNode", "endDefaults", "endGroup", "endMovableGroup", "endNode", "endProvider", "endProviders", "endReplaceGroup", "endReplaceableGroup", "endRestartGroup", "Landroidx/compose/runtime/ScopeUpdateScope;", "endReusableGroup", "endReuseFromRoot", "endRoot", "endToMarker", "marker", "ensureWriter", "enterGroup", "newPending", "exitGroup", "expectedNodeCount", "finalizeCompose", "forceFreshInsertTable", "forceRecomposeScopes$runtime_release", "insertMovableContent", "Landroidx/compose/runtime/MovableContent;", "parameter", "insertMovableContentGuarded", "references", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/MovableContentStateReference;", "insertMovableContentReferences", "insertedGroupVirtualIndex", "index", "invokeMovableContentLambda", "locals", "force", "joinKey", "left", "right", "nextSlot", "nextSlotForCache", "nodeIndexOf", "groupLocation", "recomposeIndex", "parentKey", "parentKey$runtime_release", "prepareCompose", "prepareCompose$runtime_release", "rGroupIndexOf", "recompose", "recompose$runtime_release", "recomposeMovableContent", "R", "from", "to", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/ControlledComposition;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "recomposeToGroupEnd", "recordDelete", "recordInsert", "anchor", "recordProviderUpdate", "providers", "recordSideEffect", "effect", "recordUpsAndDowns", "oldGroup", "newGroup", "commonRoot", "recordUsed", "scope", "rememberObserverAnchor", "rememberedValue", "reportAllMovableContent", "reportFreeMovableContent", "groupBeingRemoved", "skipCurrentGroup", "skipGroup", "skipReaderToGroupEnd", "skipToGroupEnd", "sourceInformation", "", "sourceInformationMarkerEnd", "sourceInformationMarkerStart", "stacksSize", "stacksSize$runtime_release", "start", "objectKey", "kind", "Landroidx/compose/runtime/GroupKind;", "data", "start-BaiHCIY", "(ILjava/lang/Object;ILjava/lang/Object;)V", "startDefaults", "startGroup", "dataKey", "startMovableGroup", "startNode", "startProvider", "Landroidx/compose/runtime/ProvidedValue;", "startProviders", "values", "", "([Landroidx/compose/runtime/ProvidedValue;)V", "startReaderGroup", "startReplaceGroup", "startReplaceableGroup", "startRestartGroup", "startReusableGroup", "startReusableNode", "startReuseFromRoot", "startRoot", "tryImminentInvalidation", "instance", "tryImminentInvalidation$runtime_release", "updateCachedValue", "updateCompoundKeyWhenWeEnterGroup", "groupKey", "updateCompoundKeyWhenWeEnterGroupKeyHash", "keyHash", "updateCompoundKeyWhenWeExitGroup", "updateCompoundKeyWhenWeExitGroupKeyHash", "updateNodeCount", "count", "updateNodeCountOverrides", "newCount", "updateProviderMapGroup", "parentScope", "currentProviders", "updateRememberedValue", "updateSlot", "updateValue", "updatedNodeCount", "useNode", "validateNodeExpected", "validateNodeNotExpected", "verifyConsistent", "verifyConsistent$runtime_release", "withReader", "(Landroidx/compose/runtime/SlotReader;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "groupCompoundKeyPart", "nodeAt", "CompositionContextHolder", "CompositionContextImpl", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposerImpl implements androidx.compose.runtime.Composer {
    public static final int $stable = 8;
    private final java.util.Set<androidx.compose.runtime.RememberObserver> abandonSet;
    private final androidx.compose.runtime.Applier<?> applier;
    private final androidx.compose.runtime.changelist.ComposerChangeListWriter changeListWriter;
    private androidx.compose.runtime.changelist.ChangeList changes;
    private int childrenComposing;
    private final androidx.compose.runtime.ControlledComposition composition;
    private int compositionToken;
    private int compoundKeyHash;
    private androidx.compose.runtime.changelist.ChangeList deferredChanges;
    private final androidx.compose.runtime.ComposerImpl$derivedStateObserver$1 derivedStateObserver;
    private final androidx.compose.runtime.IntStack entersStack;
    private boolean forceRecomposeScopes;
    private boolean forciblyRecompose;
    private int groupNodeCount;
    private androidx.compose.runtime.Anchor insertAnchor;
    private androidx.compose.runtime.changelist.FixupList insertFixups;
    private androidx.compose.runtime.SlotTable insertTable;
    private boolean inserting;
    private final androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> invalidateStack;
    private final java.util.List<androidx.compose.runtime.Invalidation> invalidations;
    private boolean isComposing;
    private boolean isDisposed;
    private androidx.compose.runtime.changelist.ChangeList lateChanges;
    private int[] nodeCountOverrides;
    private androidx.collection.MutableIntIntMap nodeCountVirtualOverrides;
    private boolean nodeExpected;
    private int nodeIndex;
    private final androidx.compose.runtime.CompositionContext parentContext;
    private androidx.compose.runtime.PersistentCompositionLocalMap parentProvider;
    private final androidx.compose.runtime.IntStack parentStateStack;
    private androidx.compose.runtime.Pending pending;
    private final androidx.compose.runtime.Stack<androidx.compose.runtime.Pending> pendingStack;
    private androidx.compose.runtime.PersistentCompositionLocalMap providerCache;
    private androidx.compose.runtime.collection.IntMap<androidx.compose.runtime.PersistentCompositionLocalMap> providerUpdates;
    private boolean providersInvalid;
    private final androidx.compose.runtime.IntStack providersInvalidStack;
    private int rGroupIndex;
    private androidx.compose.runtime.SlotReader reader;
    private boolean reusing;
    private int reusingGroup;
    private final androidx.compose.runtime.SlotTable slotTable;
    private boolean sourceMarkersEnabled;
    private androidx.compose.runtime.SlotWriter writer;
    private boolean writerHasAProvider;

    /* compiled from: Composer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016R\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/ComposerImpl$CompositionContextHolder;", "Landroidx/compose/runtime/ReusableRememberObserver;", "ref", "Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "Landroidx/compose/runtime/ComposerImpl;", "(Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;)V", "getRef", "()Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "onAbandoned", "", "onForgotten", "onRemembered", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class CompositionContextHolder implements androidx.compose.runtime.ReusableRememberObserver {
        private final androidx.compose.runtime.ComposerImpl.CompositionContextImpl ref;

        public CompositionContextHolder(androidx.compose.runtime.ComposerImpl.CompositionContextImpl r1) {
                r0 = this;
                r0.<init>()
                r0.ref = r1
                return
        }

        public final androidx.compose.runtime.ComposerImpl.CompositionContextImpl getRef() {
                r1 = this;
                androidx.compose.runtime.ComposerImpl$CompositionContextImpl r0 = r1.ref
                return r0
        }

        @Override // androidx.compose.runtime.RememberObserver
        public void onAbandoned() {
                r1 = this;
                androidx.compose.runtime.ComposerImpl$CompositionContextImpl r0 = r1.ref
                r0.dispose()
                return
        }

        @Override // androidx.compose.runtime.RememberObserver
        public void onForgotten() {
                r1 = this;
                androidx.compose.runtime.ComposerImpl$CompositionContextImpl r0 = r1.ref
                r0.dispose()
                return
        }

        @Override // androidx.compose.runtime.RememberObserver
        public void onRemembered() {
                r0 = this;
                return
        }
    }

    /* compiled from: Composer.kt */
    @kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ*\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0011\u00102\u001a\r\u0012\u0004\u0012\u00020/03¢\u0006\u0002\b4H\u0010¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020/2\u0006\u00108\u001a\u000209H\u0010¢\u0006\u0002\b:J\u0006\u0010;\u001a\u00020/J\r\u0010<\u001a\u00020/H\u0010¢\u0006\u0002\b=J\r\u0010\u0017\u001a\u00020\u0015H\u0010¢\u0006\u0002\b>J\u0015\u0010?\u001a\u00020/2\u0006\u00108\u001a\u000209H\u0010¢\u0006\u0002\b@J\u0015\u0010A\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0010¢\u0006\u0002\bBJ\u0015\u0010C\u001a\u00020/2\u0006\u0010D\u001a\u00020EH\u0010¢\u0006\u0002\bFJ\u001d\u0010G\u001a\u00020/2\u0006\u00108\u001a\u0002092\u0006\u0010H\u001a\u00020IH\u0010¢\u0006\u0002\bJJ\u0017\u0010K\u001a\u0004\u0018\u00010I2\u0006\u00108\u001a\u000209H\u0010¢\u0006\u0002\bLJ\u001b\u0010M\u001a\u00020/2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020$0\u0010H\u0010¢\u0006\u0002\bOJ\u0015\u0010P\u001a\u00020/2\u0006\u0010Q\u001a\u00020RH\u0010¢\u0006\u0002\bSJ\u0015\u0010T\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0010¢\u0006\u0002\bUJ\u0015\u0010V\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0010¢\u0006\u0002\bWJ\r\u0010X\u001a\u00020/H\u0010¢\u0006\u0002\bYJ\u0015\u0010Z\u001a\u00020/2\u0006\u0010Q\u001a\u00020RH\u0010¢\u0006\u0002\b[J\u0015\u0010\\\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0010¢\u0006\u0002\b]J\u000e\u0010^\u001a\u00020/2\u0006\u0010D\u001a\u00020\u0015R\u0014\u0010\n\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u0003X\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R(\u0010#\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0010\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0013\"\u0004\b&\u0010'R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020 8PX\u0090\u0004¢\u0006\f\u0012\u0004\b+\u0010,\u001a\u0004\b-\u0010\"¨\u0006_"}, d2 = {"Landroidx/compose/runtime/ComposerImpl$CompositionContextImpl;", "Landroidx/compose/runtime/CompositionContext;", "compoundHashKey", "", "collectingParameterInformation", "", "collectingSourceInformation", "observerHolder", "Landroidx/compose/runtime/CompositionObserverHolder;", "(Landroidx/compose/runtime/ComposerImpl;IZZLandroidx/compose/runtime/CompositionObserverHolder;)V", "collectingCallByInformation", "getCollectingCallByInformation$runtime_release", "()Z", "getCollectingParameterInformation$runtime_release", "getCollectingSourceInformation$runtime_release", "composers", "", "Landroidx/compose/runtime/ComposerImpl;", "getComposers", "()Ljava/util/Set;", "<set-?>", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "compositionLocalScope", "getCompositionLocalScope", "()Landroidx/compose/runtime/PersistentCompositionLocalMap;", "setCompositionLocalScope", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;)V", "compositionLocalScope$delegate", "Landroidx/compose/runtime/MutableState;", "getCompoundHashKey$runtime_release", "()I", "effectCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getEffectCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "inspectionTables", "Landroidx/compose/runtime/tooling/CompositionData;", "getInspectionTables", "setInspectionTables", "(Ljava/util/Set;)V", "getObserverHolder$runtime_release", "()Landroidx/compose/runtime/CompositionObserverHolder;", "recomposeCoroutineContext", "getRecomposeCoroutineContext$runtime_release$annotations", "()V", "getRecomposeCoroutineContext$runtime_release", "composeInitial", "", "composition", "Landroidx/compose/runtime/ControlledComposition;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "composeInitial$runtime_release", "(Landroidx/compose/runtime/ControlledComposition;Lkotlin/jvm/functions/Function2;)V", "deletedMovableContent", "reference", "Landroidx/compose/runtime/MovableContentStateReference;", "deletedMovableContent$runtime_release", "dispose", "doneComposing", "doneComposing$runtime_release", "getCompositionLocalScope$runtime_release", "insertMovableContent", "insertMovableContent$runtime_release", "invalidate", "invalidate$runtime_release", "invalidateScope", "scope", "Landroidx/compose/runtime/RecomposeScopeImpl;", "invalidateScope$runtime_release", "movableContentStateReleased", "data", "Landroidx/compose/runtime/MovableContentState;", "movableContentStateReleased$runtime_release", "movableContentStateResolve", "movableContentStateResolve$runtime_release", "recordInspectionTable", "table", "recordInspectionTable$runtime_release", "registerComposer", "composer", "Landroidx/compose/runtime/Composer;", "registerComposer$runtime_release", "registerComposition", "registerComposition$runtime_release", "reportRemovedComposition", "reportRemovedComposition$runtime_release", "startComposing", "startComposing$runtime_release", "unregisterComposer", "unregisterComposer$runtime_release", "unregisterComposition", "unregisterComposition$runtime_release", "updateCompositionLocalScope", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class CompositionContextImpl extends androidx.compose.runtime.CompositionContext {
        private final boolean collectingParameterInformation;
        private final boolean collectingSourceInformation;
        private final java.util.Set<androidx.compose.runtime.ComposerImpl> composers;
        private final androidx.compose.runtime.MutableState compositionLocalScope$delegate;
        private final int compoundHashKey;
        private java.util.Set<java.util.Set<androidx.compose.runtime.tooling.CompositionData>> inspectionTables;
        private final androidx.compose.runtime.CompositionObserverHolder observerHolder;
        final /* synthetic */ androidx.compose.runtime.ComposerImpl this$0;

        public CompositionContextImpl(androidx.compose.runtime.ComposerImpl r1, int r2, boolean r3, boolean r4, androidx.compose.runtime.CompositionObserverHolder r5) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.compoundHashKey = r2
                r0.collectingParameterInformation = r3
                r0.collectingSourceInformation = r4
                r0.observerHolder = r5
                java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
                r1.<init>()
                java.util.Set r1 = (java.util.Set) r1
                r0.composers = r1
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r1 = androidx.compose.runtime.internal.PersistentCompositionLocalMapKt.persistentCompositionLocalHashMapOf()
                androidx.compose.runtime.SnapshotMutationPolicy r2 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
                androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r2)
                r0.compositionLocalScope$delegate = r1
                return
        }

        private final androidx.compose.runtime.PersistentCompositionLocalMap getCompositionLocalScope() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.compositionLocalScope$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                androidx.compose.runtime.PersistentCompositionLocalMap r0 = (androidx.compose.runtime.PersistentCompositionLocalMap) r0
                return r0
        }

        public static /* synthetic */ void getRecomposeCoroutineContext$runtime_release$annotations() {
                return
        }

        private final void setCompositionLocalScope(androidx.compose.runtime.PersistentCompositionLocalMap r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.compositionLocalScope$delegate
                r0.setValue(r2)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void composeInitial$runtime_release(androidx.compose.runtime.ControlledComposition r2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.composeInitial$runtime_release(r2, r3)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void deletedMovableContent$runtime_release(androidx.compose.runtime.MovableContentStateReference r2) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.deletedMovableContent$runtime_release(r2)
                return
        }

        public final void dispose() {
                r6 = this;
                java.util.Set<androidx.compose.runtime.ComposerImpl> r0 = r6.composers
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L3d
                java.util.Set<java.util.Set<androidx.compose.runtime.tooling.CompositionData>> r0 = r6.inspectionTables
                if (r0 == 0) goto L38
                java.util.Set<androidx.compose.runtime.ComposerImpl> r1 = r6.composers
                java.util.Iterator r1 = r1.iterator()
            L14:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L38
                java.lang.Object r2 = r1.next()
                androidx.compose.runtime.ComposerImpl r2 = (androidx.compose.runtime.ComposerImpl) r2
                java.util.Iterator r3 = r0.iterator()
            L24:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L14
                java.lang.Object r4 = r3.next()
                java.util.Set r4 = (java.util.Set) r4
                androidx.compose.runtime.SlotTable r5 = androidx.compose.runtime.ComposerImpl.access$getSlotTable$p(r2)
                r4.remove(r5)
                goto L24
            L38:
                java.util.Set<androidx.compose.runtime.ComposerImpl> r0 = r6.composers
                r0.clear()
            L3d:
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void doneComposing$runtime_release() {
                r2 = this;
                androidx.compose.runtime.ComposerImpl r0 = r2.this$0
                int r1 = androidx.compose.runtime.ComposerImpl.access$getChildrenComposing$p(r0)
                int r1 = r1 + (-1)
                androidx.compose.runtime.ComposerImpl.access$setChildrenComposing$p(r0, r1)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public boolean getCollectingCallByInformation$runtime_release() {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                boolean r0 = r0.getCollectingCallByInformation$runtime_release()
                return r0
        }

        @Override // androidx.compose.runtime.CompositionContext
        public boolean getCollectingParameterInformation$runtime_release() {
                r1 = this;
                boolean r0 = r1.collectingParameterInformation
                return r0
        }

        @Override // androidx.compose.runtime.CompositionContext
        public boolean getCollectingSourceInformation$runtime_release() {
                r1 = this;
                boolean r0 = r1.collectingSourceInformation
                return r0
        }

        public final java.util.Set<androidx.compose.runtime.ComposerImpl> getComposers() {
                r1 = this;
                java.util.Set<androidx.compose.runtime.ComposerImpl> r0 = r1.composers
                return r0
        }

        @Override // androidx.compose.runtime.CompositionContext
        public androidx.compose.runtime.PersistentCompositionLocalMap getCompositionLocalScope$runtime_release() {
                r1 = this;
                androidx.compose.runtime.PersistentCompositionLocalMap r0 = r1.getCompositionLocalScope()
                return r0
        }

        @Override // androidx.compose.runtime.CompositionContext
        public int getCompoundHashKey$runtime_release() {
                r1 = this;
                int r0 = r1.compoundHashKey
                return r0
        }

        @Override // androidx.compose.runtime.CompositionContext
        public kotlin.coroutines.CoroutineContext getEffectCoroutineContext() {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                kotlin.coroutines.CoroutineContext r0 = r0.getEffectCoroutineContext()
                return r0
        }

        public final java.util.Set<java.util.Set<androidx.compose.runtime.tooling.CompositionData>> getInspectionTables() {
                r1 = this;
                java.util.Set<java.util.Set<androidx.compose.runtime.tooling.CompositionData>> r0 = r1.inspectionTables
                return r0
        }

        @Override // androidx.compose.runtime.CompositionContext
        public androidx.compose.runtime.CompositionObserverHolder getObserverHolder$runtime_release() {
                r1 = this;
                androidx.compose.runtime.CompositionObserverHolder r0 = r1.observerHolder
                return r0
        }

        @Override // androidx.compose.runtime.CompositionContext
        public kotlin.coroutines.CoroutineContext getRecomposeCoroutineContext$runtime_release() {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.ControlledComposition r0 = r0.getComposition()
                kotlin.coroutines.CoroutineContext r0 = androidx.compose.runtime.CompositionKt.getRecomposeCoroutineContext(r0)
                return r0
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void insertMovableContent$runtime_release(androidx.compose.runtime.MovableContentStateReference r2) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.insertMovableContent$runtime_release(r2)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void invalidate$runtime_release(androidx.compose.runtime.ControlledComposition r3) {
                r2 = this;
                androidx.compose.runtime.ComposerImpl r0 = r2.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                androidx.compose.runtime.ComposerImpl r1 = r2.this$0
                androidx.compose.runtime.ControlledComposition r1 = r1.getComposition()
                r0.invalidate$runtime_release(r1)
                androidx.compose.runtime.ComposerImpl r0 = r2.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.invalidate$runtime_release(r3)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void invalidateScope$runtime_release(androidx.compose.runtime.RecomposeScopeImpl r2) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.invalidateScope$runtime_release(r2)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void movableContentStateReleased$runtime_release(androidx.compose.runtime.MovableContentStateReference r2, androidx.compose.runtime.MovableContentState r3) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.movableContentStateReleased$runtime_release(r2, r3)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public androidx.compose.runtime.MovableContentState movableContentStateResolve$runtime_release(androidx.compose.runtime.MovableContentStateReference r2) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                androidx.compose.runtime.MovableContentState r2 = r0.movableContentStateResolve$runtime_release(r2)
                return r2
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void recordInspectionTable$runtime_release(java.util.Set<androidx.compose.runtime.tooling.CompositionData> r2) {
                r1 = this;
                java.util.Set<java.util.Set<androidx.compose.runtime.tooling.CompositionData>> r0 = r1.inspectionTables
                if (r0 != 0) goto Ld
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                java.util.Set r0 = (java.util.Set) r0
                r1.inspectionTables = r0
            Ld:
                r0.add(r2)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void registerComposer$runtime_release(androidx.compose.runtime.Composer r2) {
                r1 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                r0 = r2
                androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
                androidx.compose.runtime.Composer r0 = (androidx.compose.runtime.Composer) r0
                super.registerComposer$runtime_release(r0)
                java.util.Set<androidx.compose.runtime.ComposerImpl> r0 = r1.composers
                r0.add(r2)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void registerComposition$runtime_release(androidx.compose.runtime.ControlledComposition r2) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.registerComposition$runtime_release(r2)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void reportRemovedComposition$runtime_release(androidx.compose.runtime.ControlledComposition r2) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.reportRemovedComposition$runtime_release(r2)
                return
        }

        public final void setInspectionTables(java.util.Set<java.util.Set<androidx.compose.runtime.tooling.CompositionData>> r1) {
                r0 = this;
                r0.inspectionTables = r1
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void startComposing$runtime_release() {
                r2 = this;
                androidx.compose.runtime.ComposerImpl r0 = r2.this$0
                int r1 = androidx.compose.runtime.ComposerImpl.access$getChildrenComposing$p(r0)
                int r1 = r1 + 1
                androidx.compose.runtime.ComposerImpl.access$setChildrenComposing$p(r0, r1)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void unregisterComposer$runtime_release(androidx.compose.runtime.Composer r4) {
                r3 = this;
                java.util.Set<java.util.Set<androidx.compose.runtime.tooling.CompositionData>> r0 = r3.inspectionTables
                if (r0 == 0) goto L26
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L26
                java.lang.Object r1 = r0.next()
                java.util.Set r1 = (java.util.Set) r1
                java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r2)
                r2 = r4
                androidx.compose.runtime.ComposerImpl r2 = (androidx.compose.runtime.ComposerImpl) r2
                androidx.compose.runtime.SlotTable r2 = androidx.compose.runtime.ComposerImpl.access$getSlotTable$p(r2)
                r1.remove(r2)
                goto La
            L26:
                java.util.Set<androidx.compose.runtime.ComposerImpl> r0 = r3.composers
                java.util.Collection r0 = (java.util.Collection) r0
                java.util.Collection r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableCollection(r0)
                r0.remove(r4)
                return
        }

        @Override // androidx.compose.runtime.CompositionContext
        public void unregisterComposition$runtime_release(androidx.compose.runtime.ControlledComposition r2) {
                r1 = this;
                androidx.compose.runtime.ComposerImpl r0 = r1.this$0
                androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposerImpl.access$getParentContext$p(r0)
                r0.unregisterComposition$runtime_release(r2)
                return
        }

        public final void updateCompositionLocalScope(androidx.compose.runtime.PersistentCompositionLocalMap r1) {
                r0 = this;
                r0.setCompositionLocalScope(r1)
                return
        }
    }

    static {
            return
    }

    public ComposerImpl(androidx.compose.runtime.Applier<?> r1, androidx.compose.runtime.CompositionContext r2, androidx.compose.runtime.SlotTable r3, java.util.Set<androidx.compose.runtime.RememberObserver> r4, androidx.compose.runtime.changelist.ChangeList r5, androidx.compose.runtime.changelist.ChangeList r6, androidx.compose.runtime.ControlledComposition r7) {
            r0 = this;
            r0.<init>()
            r0.applier = r1
            r0.parentContext = r2
            r0.slotTable = r3
            r0.abandonSet = r4
            r0.changes = r5
            r0.lateChanges = r6
            r0.composition = r7
            androidx.compose.runtime.Stack r1 = new androidx.compose.runtime.Stack
            r1.<init>()
            r0.pendingStack = r1
            androidx.compose.runtime.IntStack r1 = new androidx.compose.runtime.IntStack
            r1.<init>()
            r0.parentStateStack = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r0.invalidations = r1
            androidx.compose.runtime.IntStack r1 = new androidx.compose.runtime.IntStack
            r1.<init>()
            r0.entersStack = r1
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r1 = androidx.compose.runtime.internal.PersistentCompositionLocalMapKt.persistentCompositionLocalHashMapOf()
            androidx.compose.runtime.PersistentCompositionLocalMap r1 = (androidx.compose.runtime.PersistentCompositionLocalMap) r1
            r0.parentProvider = r1
            androidx.compose.runtime.IntStack r1 = new androidx.compose.runtime.IntStack
            r1.<init>()
            r0.providersInvalidStack = r1
            r1 = -1
            r0.reusingGroup = r1
            boolean r1 = r2.getCollectingSourceInformation$runtime_release()
            r4 = 0
            r5 = 1
            if (r1 != 0) goto L52
            boolean r1 = r2.getCollectingCallByInformation$runtime_release()
            if (r1 == 0) goto L50
            goto L52
        L50:
            r1 = r4
            goto L53
        L52:
            r1 = r5
        L53:
            r0.sourceMarkersEnabled = r1
            androidx.compose.runtime.ComposerImpl$derivedStateObserver$1 r1 = new androidx.compose.runtime.ComposerImpl$derivedStateObserver$1
            r1.<init>(r0)
            r0.derivedStateObserver = r1
            androidx.compose.runtime.Stack r1 = new androidx.compose.runtime.Stack
            r1.<init>()
            r0.invalidateStack = r1
            androidx.compose.runtime.SlotReader r1 = r3.openReader()
            r1.close()
            r0.reader = r1
            androidx.compose.runtime.SlotTable r1 = new androidx.compose.runtime.SlotTable
            r1.<init>()
            boolean r3 = r2.getCollectingSourceInformation$runtime_release()
            if (r3 == 0) goto L7a
            r1.collectSourceInformation()
        L7a:
            boolean r2 = r2.getCollectingCallByInformation$runtime_release()
            if (r2 == 0) goto L83
            r1.collectCalledByInformation()
        L83:
            r0.insertTable = r1
            androidx.compose.runtime.SlotWriter r1 = r1.openWriter()
            r1.close(r5)
            r0.writer = r1
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = new androidx.compose.runtime.changelist.ComposerChangeListWriter
            androidx.compose.runtime.changelist.ChangeList r2 = r0.changes
            r1.<init>(r0, r2)
            r0.changeListWriter = r1
            androidx.compose.runtime.SlotTable r1 = r0.insertTable
            androidx.compose.runtime.SlotReader r1 = r1.openReader()
            androidx.compose.runtime.Anchor r2 = r1.anchor(r4)     // Catch: java.lang.Throwable -> Lae
            r1.close()
            r0.insertAnchor = r2
            androidx.compose.runtime.changelist.FixupList r1 = new androidx.compose.runtime.changelist.FixupList
            r1.<init>()
            r0.insertFixups = r1
            return
        Lae:
            r2 = move-exception
            r1.close()
            throw r2
    }

    private final void abortRoot() {
            r1 = this;
            r1.cleanUpCompose()
            androidx.compose.runtime.Stack<androidx.compose.runtime.Pending> r0 = r1.pendingStack
            r0.clear()
            androidx.compose.runtime.IntStack r0 = r1.parentStateStack
            r0.clear()
            androidx.compose.runtime.IntStack r0 = r1.entersStack
            r0.clear()
            androidx.compose.runtime.IntStack r0 = r1.providersInvalidStack
            r0.clear()
            r0 = 0
            r1.providerUpdates = r0
            androidx.compose.runtime.changelist.FixupList r0 = r1.insertFixups
            r0.clear()
            r0 = 0
            r1.compoundKeyHash = r0
            r1.childrenComposing = r0
            r1.nodeExpected = r0
            r1.inserting = r0
            r1.reusing = r0
            r1.isComposing = r0
            r1.forciblyRecompose = r0
            r0 = -1
            r1.reusingGroup = r0
            androidx.compose.runtime.SlotReader r0 = r1.reader
            boolean r0 = r0.getClosed()
            if (r0 != 0) goto L3e
            androidx.compose.runtime.SlotReader r0 = r1.reader
            r0.close()
        L3e:
            androidx.compose.runtime.SlotWriter r0 = r1.writer
            boolean r0 = r0.getClosed()
            if (r0 != 0) goto L49
            r1.forceFreshInsertTable()
        L49:
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.changelist.ComposerChangeListWriter access$getChangeListWriter$p(androidx.compose.runtime.ComposerImpl r0) {
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r0.changeListWriter
            return r0
    }

    public static final /* synthetic */ int access$getChildrenComposing$p(androidx.compose.runtime.ComposerImpl r0) {
            int r0 = r0.childrenComposing
            return r0
    }

    public static final /* synthetic */ int[] access$getNodeCountOverrides$p(androidx.compose.runtime.ComposerImpl r0) {
            int[] r0 = r0.nodeCountOverrides
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.CompositionContext access$getParentContext$p(androidx.compose.runtime.ComposerImpl r0) {
            androidx.compose.runtime.CompositionContext r0 = r0.parentContext
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.IntMap access$getProviderUpdates$p(androidx.compose.runtime.ComposerImpl r0) {
            androidx.compose.runtime.collection.IntMap<androidx.compose.runtime.PersistentCompositionLocalMap> r0 = r0.providerUpdates
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.SlotTable access$getSlotTable$p(androidx.compose.runtime.ComposerImpl r0) {
            androidx.compose.runtime.SlotTable r0 = r0.slotTable
            return r0
    }

    public static final /* synthetic */ void access$invokeMovableContentLambda(androidx.compose.runtime.ComposerImpl r0, androidx.compose.runtime.MovableContent r1, androidx.compose.runtime.PersistentCompositionLocalMap r2, java.lang.Object r3, boolean r4) {
            r0.invokeMovableContentLambda(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$setChildrenComposing$p(androidx.compose.runtime.ComposerImpl r0, int r1) {
            r0.childrenComposing = r1
            return
    }

    public static final /* synthetic */ void access$setNodeCountOverrides$p(androidx.compose.runtime.ComposerImpl r0, int[] r1) {
            r0.nodeCountOverrides = r1
            return
    }

    public static final /* synthetic */ void access$setProviderUpdates$p(androidx.compose.runtime.ComposerImpl r0, androidx.compose.runtime.collection.IntMap r1) {
            r0.providerUpdates = r1
            return
    }

    private final void addRecomposeScope() {
            r4 = this;
            boolean r0 = r4.getInserting()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl"
            if (r0 == 0) goto L26
            androidx.compose.runtime.RecomposeScopeImpl r0 = new androidx.compose.runtime.RecomposeScopeImpl
            androidx.compose.runtime.ControlledComposition r2 = r4.getComposition()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r1)
            androidx.compose.runtime.CompositionImpl r2 = (androidx.compose.runtime.CompositionImpl) r2
            androidx.compose.runtime.RecomposeScopeOwner r2 = (androidx.compose.runtime.RecomposeScopeOwner) r2
            r0.<init>(r2)
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r1 = r4.invalidateStack
            r1.push(r0)
            r4.updateValue(r0)
            int r1 = r4.compositionToken
            r0.start(r1)
            goto L7b
        L26:
            java.util.List<androidx.compose.runtime.Invalidation> r0 = r4.invalidations
            androidx.compose.runtime.SlotReader r2 = r4.reader
            int r2 = r2.getParent()
            androidx.compose.runtime.Invalidation r0 = androidx.compose.runtime.ComposerKt.access$removeLocation(r0, r2)
            androidx.compose.runtime.SlotReader r2 = r4.reader
            java.lang.Object r2 = r2.next()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L58
            androidx.compose.runtime.RecomposeScopeImpl r2 = new androidx.compose.runtime.RecomposeScopeImpl
            androidx.compose.runtime.ControlledComposition r3 = r4.getComposition()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            androidx.compose.runtime.CompositionImpl r3 = (androidx.compose.runtime.CompositionImpl) r3
            androidx.compose.runtime.RecomposeScopeOwner r3 = (androidx.compose.runtime.RecomposeScopeOwner) r3
            r2.<init>(r3)
            r4.updateValue(r2)
            goto L5f
        L58:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r1)
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
        L5f:
            if (r0 != 0) goto L6d
            boolean r0 = r2.getForcedRecompose()
            r1 = 0
            if (r0 == 0) goto L6b
            r2.setForcedRecompose(r1)
        L6b:
            if (r0 == 0) goto L6e
        L6d:
            r1 = 1
        L6e:
            r2.setRequiresRecompose(r1)
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r0 = r4.invalidateStack
            r0.push(r2)
            int r0 = r4.compositionToken
            r2.start(r0)
        L7b:
            return
    }

    private final void cleanUpCompose() {
            r1 = this;
            r0 = 0
            r1.pending = r0
            r0 = 0
            r1.nodeIndex = r0
            r1.groupNodeCount = r0
            r1.compoundKeyHash = r0
            r1.nodeExpected = r0
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r1.changeListWriter
            r0.resetTransientState()
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r0 = r1.invalidateStack
            r0.clear()
            r1.clearUpdatedNodeCounts()
            return
    }

    private final void clearUpdatedNodeCounts() {
            r1 = this;
            r0 = 0
            r1.nodeCountOverrides = r0
            r1.nodeCountVirtualOverrides = r0
            return
    }

    private final int compoundKeyOf(int r4, int r5, int r6, int r7) {
            r3 = this;
            if (r4 != r6) goto L3
            goto L39
        L3:
            r0 = r3
            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
            androidx.compose.runtime.SlotReader r0 = r3.reader
            int r0 = r3.groupCompoundKeyPart(r0, r4)
            r1 = 126665345(0x78cc281, float:2.1179178E-34)
            if (r0 != r1) goto L13
            r7 = r0
            goto L39
        L13:
            androidx.compose.runtime.SlotReader r1 = r3.reader
            int r1 = r1.parent(r4)
            if (r1 != r6) goto L1c
            goto L24
        L1c:
            int r2 = r3.rGroupIndexOf(r1)
            int r7 = r3.compoundKeyOf(r1, r2, r6, r7)
        L24:
            androidx.compose.runtime.SlotReader r6 = r3.reader
            boolean r4 = r6.hasObjectKey(r4)
            if (r4 == 0) goto L2d
            r5 = 0
        L2d:
            r4 = 3
            int r6 = java.lang.Integer.rotateLeft(r7, r4)
            r6 = r6 ^ r0
            int r4 = java.lang.Integer.rotateLeft(r6, r4)
            r4 = r4 ^ r5
            r7 = r4
        L39:
            return r7
    }

    private final void createFreshInsertTable() {
            r1 = this;
            androidx.compose.runtime.SlotWriter r0 = r1.writer
            boolean r0 = r0.getClosed()
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            r1.forceFreshInsertTable()
            return
    }

    private final androidx.compose.runtime.PersistentCompositionLocalMap currentCompositionLocalScope() {
            r1 = this;
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r1.providerCache
            if (r0 == 0) goto L5
            return r0
        L5:
            androidx.compose.runtime.SlotReader r0 = r1.reader
            int r0 = r0.getParent()
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r1.currentCompositionLocalScope(r0)
            return r0
    }

    private final androidx.compose.runtime.PersistentCompositionLocalMap currentCompositionLocalScope(int r6) {
            r5 = this;
            boolean r0 = r5.getInserting()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            r2 = 202(0xca, float:2.83E-43)
            if (r0 == 0) goto L43
            boolean r0 = r5.writerHasAProvider
            if (r0 == 0) goto L43
            androidx.compose.runtime.SlotWriter r0 = r5.writer
            int r0 = r0.getParent()
        L14:
            if (r0 <= 0) goto L43
            androidx.compose.runtime.SlotWriter r3 = r5.writer
            int r3 = r3.groupKey(r0)
            if (r3 != r2) goto L3c
            androidx.compose.runtime.SlotWriter r3 = r5.writer
            java.lang.Object r3 = r3.groupObjectKey(r0)
            java.lang.Object r4 = androidx.compose.runtime.ComposerKt.getCompositionLocalMap()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L3c
            androidx.compose.runtime.SlotWriter r6 = r5.writer
            java.lang.Object r6 = r6.groupAux(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r1)
            androidx.compose.runtime.PersistentCompositionLocalMap r6 = (androidx.compose.runtime.PersistentCompositionLocalMap) r6
            r5.providerCache = r6
            return r6
        L3c:
            androidx.compose.runtime.SlotWriter r3 = r5.writer
            int r0 = r3.parent(r0)
            goto L14
        L43:
            androidx.compose.runtime.SlotReader r0 = r5.reader
            int r0 = r0.getSize()
            if (r0 <= 0) goto L87
        L4b:
            if (r6 <= 0) goto L87
            androidx.compose.runtime.SlotReader r0 = r5.reader
            int r0 = r0.groupKey(r6)
            if (r0 != r2) goto L80
            androidx.compose.runtime.SlotReader r0 = r5.reader
            java.lang.Object r0 = r0.groupObjectKey(r6)
            java.lang.Object r3 = androidx.compose.runtime.ComposerKt.getCompositionLocalMap()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L80
            androidx.compose.runtime.collection.IntMap<androidx.compose.runtime.PersistentCompositionLocalMap> r0 = r5.providerUpdates
            if (r0 == 0) goto L71
            java.lang.Object r0 = r0.get(r6)
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = (androidx.compose.runtime.PersistentCompositionLocalMap) r0
            if (r0 != 0) goto L7d
        L71:
            androidx.compose.runtime.SlotReader r0 = r5.reader
            java.lang.Object r6 = r0.groupAux(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r1)
            r0 = r6
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = (androidx.compose.runtime.PersistentCompositionLocalMap) r0
        L7d:
            r5.providerCache = r0
            return r0
        L80:
            androidx.compose.runtime.SlotReader r0 = r5.reader
            int r6 = r0.parent(r6)
            goto L4b
        L87:
            androidx.compose.runtime.PersistentCompositionLocalMap r6 = r5.parentProvider
            r5.providerCache = r6
            return r6
    }

    private final void doCompose(androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r22) {
            r20 = this;
            r1 = r20
            r0 = r22
            boolean r2 = r1.isComposing
            if (r2 == 0) goto Ld
            java.lang.String r2 = "Reentrant composition is not supported"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r2)
        Ld:
            java.lang.String r2 = "Compose:recompose"
            androidx.compose.runtime.Trace r3 = androidx.compose.runtime.Trace.INSTANCE
            java.lang.Object r2 = r3.beginSection(r2)
            androidx.compose.runtime.snapshots.Snapshot r3 = androidx.compose.runtime.snapshots.SnapshotKt.currentSnapshot()     // Catch: java.lang.Throwable -> L156
            int r3 = r3.getId()     // Catch: java.lang.Throwable -> L156
            r1.compositionToken = r3     // Catch: java.lang.Throwable -> L156
            r3 = 0
            r1.providerUpdates = r3     // Catch: java.lang.Throwable -> L156
            androidx.collection.MutableScatterMap r4 = r21.getMap()     // Catch: java.lang.Throwable -> L156
            androidx.collection.ScatterMap r4 = (androidx.collection.ScatterMap) r4     // Catch: java.lang.Throwable -> L156
            java.lang.Object[] r5 = r4.keys     // Catch: java.lang.Throwable -> L156
            java.lang.Object[] r6 = r4.values     // Catch: java.lang.Throwable -> L156
            long[] r4 = r4.metadata     // Catch: java.lang.Throwable -> L156
            int r7 = r4.length     // Catch: java.lang.Throwable -> L156
            r8 = 2
            int r7 = r7 - r8
            if (r7 < 0) goto Lad
            r10 = 0
        L34:
            r11 = r4[r10]     // Catch: java.lang.Throwable -> L156
            long r13 = ~r11     // Catch: java.lang.Throwable -> L156
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto La2
            int r13 = r10 - r7
            int r13 = ~r13     // Catch: java.lang.Throwable -> L156
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L4e:
            if (r15 >= r13) goto L9c
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L90
            int r16 = r10 << 3
            int r16 = r16 + r15
            r3 = r5[r16]     // Catch: java.lang.Throwable -> L156
            r8 = r6[r16]     // Catch: java.lang.Throwable -> L156
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r9)     // Catch: java.lang.Throwable -> L156
            r9 = r3
            androidx.compose.runtime.RecomposeScopeImpl r9 = (androidx.compose.runtime.RecomposeScopeImpl) r9     // Catch: java.lang.Throwable -> L156
            r9 = r3
            androidx.compose.runtime.RecomposeScopeImpl r9 = (androidx.compose.runtime.RecomposeScopeImpl) r9     // Catch: java.lang.Throwable -> L156
            androidx.compose.runtime.Anchor r9 = r9.getAnchor()     // Catch: java.lang.Throwable -> L156
            if (r9 == 0) goto L8b
            int r9 = r9.getLocation$runtime_release()     // Catch: java.lang.Throwable -> L156
            java.util.List<androidx.compose.runtime.Invalidation> r14 = r1.invalidations     // Catch: java.lang.Throwable -> L156
            androidx.compose.runtime.RecomposeScopeImpl r3 = (androidx.compose.runtime.RecomposeScopeImpl) r3     // Catch: java.lang.Throwable -> L156
            r19 = r4
            androidx.compose.runtime.ScopeInvalidated r4 = androidx.compose.runtime.ScopeInvalidated.INSTANCE     // Catch: java.lang.Throwable -> L156
            if (r8 != r4) goto L82
            r8 = 0
        L82:
            androidx.compose.runtime.Invalidation r4 = new androidx.compose.runtime.Invalidation     // Catch: java.lang.Throwable -> L156
            r4.<init>(r3, r9, r8)     // Catch: java.lang.Throwable -> L156
            r14.add(r4)     // Catch: java.lang.Throwable -> L156
            goto L8d
        L8b:
            r19 = r4
        L8d:
            r3 = 8
            goto L93
        L90:
            r19 = r4
            r3 = r14
        L93:
            long r11 = r11 >> r3
            int r15 = r15 + 1
            r14 = r3
            r4 = r19
            r3 = 0
            r8 = 2
            goto L4e
        L9c:
            r19 = r4
            r3 = r14
            if (r13 != r3) goto Lad
            goto La4
        La2:
            r19 = r4
        La4:
            if (r10 == r7) goto Lad
            int r10 = r10 + 1
            r4 = r19
            r3 = 0
            r8 = 2
            goto L34
        Lad:
            java.util.List<androidx.compose.runtime.Invalidation> r3 = r1.invalidations     // Catch: java.lang.Throwable -> L156
            java.util.Comparator r4 = androidx.compose.runtime.ComposerKt.access$getInvalidationLocationAscending$p()     // Catch: java.lang.Throwable -> L156
            kotlin.collections.CollectionsKt.sortWith(r3, r4)     // Catch: java.lang.Throwable -> L156
            r3 = 0
            r1.nodeIndex = r3     // Catch: java.lang.Throwable -> L156
            r3 = 1
            r1.isComposing = r3     // Catch: java.lang.Throwable -> L156
            r20.startRoot()     // Catch: java.lang.Throwable -> L146
            java.lang.Object r4 = r20.nextSlot()     // Catch: java.lang.Throwable -> L146
            if (r4 == r0) goto Lcd
            if (r0 == 0) goto Lcd
            r5 = r0
            java.lang.Object r5 = (java.lang.Object) r5     // Catch: java.lang.Throwable -> L146
            r1.updateValue(r5)     // Catch: java.lang.Throwable -> L146
        Lcd:
            androidx.compose.runtime.ComposerImpl$derivedStateObserver$1 r5 = r1.derivedStateObserver     // Catch: java.lang.Throwable -> L146
            androidx.compose.runtime.DerivedStateObserver r5 = (androidx.compose.runtime.DerivedStateObserver) r5     // Catch: java.lang.Throwable -> L146
            androidx.compose.runtime.collection.MutableVector r6 = androidx.compose.runtime.SnapshotStateKt.derivedStateObservers()     // Catch: java.lang.Throwable -> L146
            r6.add(r5)     // Catch: java.lang.Throwable -> L13c
            r5 = 200(0xc8, float:2.8E-43)
            if (r0 == 0) goto Led
            java.lang.Object r4 = androidx.compose.runtime.ComposerKt.getInvocation()     // Catch: java.lang.Throwable -> L13c
            r1.startGroup(r5, r4)     // Catch: java.lang.Throwable -> L13c
            r4 = r1
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4     // Catch: java.lang.Throwable -> L13c
            androidx.compose.runtime.ActualJvm_jvmKt.invokeComposable(r4, r0)     // Catch: java.lang.Throwable -> L13c
            r20.endGroup()     // Catch: java.lang.Throwable -> L13c
            goto L11e
        Led:
            boolean r0 = r1.forciblyRecompose     // Catch: java.lang.Throwable -> L13c
            if (r0 != 0) goto Lf5
            boolean r0 = r1.providersInvalid     // Catch: java.lang.Throwable -> L13c
            if (r0 == 0) goto L11b
        Lf5:
            if (r4 == 0) goto L11b
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion     // Catch: java.lang.Throwable -> L13c
            java.lang.Object r0 = r0.getEmpty()     // Catch: java.lang.Throwable -> L13c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)     // Catch: java.lang.Throwable -> L13c
            if (r0 != 0) goto L11b
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.getInvocation()     // Catch: java.lang.Throwable -> L13c
            r1.startGroup(r5, r0)     // Catch: java.lang.Throwable -> L13c
            r0 = r1
            androidx.compose.runtime.Composer r0 = (androidx.compose.runtime.Composer) r0     // Catch: java.lang.Throwable -> L13c
            r5 = 2
            java.lang.Object r4 = kotlin.jvm.internal.TypeIntrinsics.beforeCheckcastToFunctionOfArity(r4, r5)     // Catch: java.lang.Throwable -> L13c
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Throwable -> L13c
            androidx.compose.runtime.ActualJvm_jvmKt.invokeComposable(r0, r4)     // Catch: java.lang.Throwable -> L13c
            r20.endGroup()     // Catch: java.lang.Throwable -> L13c
            goto L11e
        L11b:
            r20.skipCurrentGroup()     // Catch: java.lang.Throwable -> L13c
        L11e:
            int r0 = r6.getSize()     // Catch: java.lang.Throwable -> L146
            int r0 = r0 - r3
            r6.removeAt(r0)     // Catch: java.lang.Throwable -> L146
            r20.endRoot()     // Catch: java.lang.Throwable -> L146
            r3 = 0
            r1.isComposing = r3     // Catch: java.lang.Throwable -> L156
            java.util.List<androidx.compose.runtime.Invalidation> r0 = r1.invalidations     // Catch: java.lang.Throwable -> L156
            r0.clear()     // Catch: java.lang.Throwable -> L156
            r20.createFreshInsertTable()     // Catch: java.lang.Throwable -> L156
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L156
            androidx.compose.runtime.Trace r0 = androidx.compose.runtime.Trace.INSTANCE
            r0.endSection(r2)
            return
        L13c:
            r0 = move-exception
            int r4 = r6.getSize()     // Catch: java.lang.Throwable -> L146
            int r4 = r4 - r3
            r6.removeAt(r4)     // Catch: java.lang.Throwable -> L146
            throw r0     // Catch: java.lang.Throwable -> L146
        L146:
            r0 = move-exception
            r3 = 0
            r1.isComposing = r3     // Catch: java.lang.Throwable -> L156
            java.util.List<androidx.compose.runtime.Invalidation> r3 = r1.invalidations     // Catch: java.lang.Throwable -> L156
            r3.clear()     // Catch: java.lang.Throwable -> L156
            r20.abortRoot()     // Catch: java.lang.Throwable -> L156
            r20.createFreshInsertTable()     // Catch: java.lang.Throwable -> L156
            throw r0     // Catch: java.lang.Throwable -> L156
        L156:
            r0 = move-exception
            androidx.compose.runtime.Trace r3 = androidx.compose.runtime.Trace.INSTANCE
            r3.endSection(r2)
            throw r0
    }

    private final void doRecordDownsFor(int r2, int r3) {
            r1 = this;
            if (r2 <= 0) goto L20
            if (r2 == r3) goto L20
            androidx.compose.runtime.SlotReader r0 = r1.reader
            int r0 = r0.parent(r2)
            r1.doRecordDownsFor(r0, r3)
            androidx.compose.runtime.SlotReader r3 = r1.reader
            boolean r3 = r3.isNode(r2)
            if (r3 == 0) goto L20
            androidx.compose.runtime.changelist.ComposerChangeListWriter r3 = r1.changeListWriter
            androidx.compose.runtime.SlotReader r0 = r1.reader
            java.lang.Object r2 = r1.nodeAt(r0, r2)
            r3.moveDown(r2)
        L20:
            return
    }

    private final void end(boolean r21) {
            r20 = this;
            r0 = r20
            androidx.compose.runtime.IntStack r1 = r0.parentStateStack
            int r1 = r1.peek2()
            r2 = 1
            int r1 = r1 - r2
            boolean r3 = r20.getInserting()
            r4 = 207(0xcf, float:2.9E-43)
            r5 = 3
            if (r3 == 0) goto L8a
            androidx.compose.runtime.SlotWriter r3 = r0.writer
            int r3 = r3.getParent()
            androidx.compose.runtime.SlotWriter r6 = r0.writer
            int r6 = r6.groupKey(r3)
            androidx.compose.runtime.SlotWriter r7 = r0.writer
            java.lang.Object r7 = r7.groupObjectKey(r3)
            androidx.compose.runtime.SlotWriter r8 = r0.writer
            java.lang.Object r3 = r8.groupAux(r3)
            if (r7 != 0) goto L66
            if (r3 == 0) goto L57
            if (r6 != r4) goto L57
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r4 != 0) goto L57
            int r3 = r3.hashCode()
            int r4 = r20.getCompoundKeyHash()
            r1 = r1 ^ r4
            int r1 = java.lang.Integer.rotateRight(r1, r5)
            int r3 = java.lang.Integer.hashCode(r3)
            r1 = r1 ^ r3
            int r1 = java.lang.Integer.rotateRight(r1, r5)
            r0.compoundKeyHash = r1
            goto Lfe
        L57:
            int r3 = r20.getCompoundKeyHash()
            r1 = r1 ^ r3
            int r1 = java.lang.Integer.rotateRight(r1, r5)
            int r3 = java.lang.Integer.hashCode(r6)
            r1 = r1 ^ r3
            goto L82
        L66:
            boolean r1 = r7 instanceof java.lang.Enum
            if (r1 == 0) goto L71
            java.lang.Enum r7 = (java.lang.Enum) r7
            int r1 = r7.ordinal()
            goto L75
        L71:
            int r1 = r7.hashCode()
        L75:
            int r3 = r20.getCompoundKeyHash()
            int r3 = java.lang.Integer.rotateRight(r3, r5)
            int r1 = java.lang.Integer.hashCode(r1)
            r1 = r1 ^ r3
        L82:
            int r1 = java.lang.Integer.rotateRight(r1, r5)
            r0.compoundKeyHash = r1
            goto Lfe
        L8a:
            androidx.compose.runtime.SlotReader r3 = r0.reader
            int r3 = r3.getParent()
            androidx.compose.runtime.SlotReader r6 = r0.reader
            int r6 = r6.groupKey(r3)
            androidx.compose.runtime.SlotReader r7 = r0.reader
            java.lang.Object r7 = r7.groupObjectKey(r3)
            androidx.compose.runtime.SlotReader r8 = r0.reader
            java.lang.Object r3 = r8.groupAux(r3)
            if (r7 != 0) goto Ldc
            if (r3 == 0) goto Lcd
            if (r6 != r4) goto Lcd
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r4 != 0) goto Lcd
            int r3 = r3.hashCode()
            int r4 = r20.getCompoundKeyHash()
            r1 = r1 ^ r4
            int r1 = java.lang.Integer.rotateRight(r1, r5)
            int r3 = java.lang.Integer.hashCode(r3)
            r1 = r1 ^ r3
            int r1 = java.lang.Integer.rotateRight(r1, r5)
            r0.compoundKeyHash = r1
            goto Lfe
        Lcd:
            int r3 = r20.getCompoundKeyHash()
            r1 = r1 ^ r3
            int r1 = java.lang.Integer.rotateRight(r1, r5)
            int r3 = java.lang.Integer.hashCode(r6)
            r1 = r1 ^ r3
            goto Lf8
        Ldc:
            boolean r1 = r7 instanceof java.lang.Enum
            if (r1 == 0) goto Le7
            java.lang.Enum r7 = (java.lang.Enum) r7
            int r1 = r7.ordinal()
            goto Leb
        Le7:
            int r1 = r7.hashCode()
        Leb:
            int r3 = r20.getCompoundKeyHash()
            int r3 = java.lang.Integer.rotateRight(r3, r5)
            int r1 = java.lang.Integer.hashCode(r1)
            r1 = r1 ^ r3
        Lf8:
            int r1 = java.lang.Integer.rotateRight(r1, r5)
            r0.compoundKeyHash = r1
        Lfe:
            int r1 = r0.groupNodeCount
            androidx.compose.runtime.Pending r3 = r0.pending
            if (r3 == 0) goto L1f3
            java.util.List r5 = r3.getKeyInfos()
            int r5 = r5.size()
            if (r5 <= 0) goto L1f3
            java.util.List r5 = r3.getKeyInfos()
            java.util.List r6 = r3.getUsed()
            java.util.Set r7 = androidx.compose.runtime.snapshots.ListUtilsKt.fastToSet(r6)
            java.util.LinkedHashSet r8 = new java.util.LinkedHashSet
            r8.<init>()
            java.util.Set r8 = (java.util.Set) r8
            int r9 = r6.size()
            int r10 = r5.size()
            r11 = 0
            r12 = 0
            r13 = 0
        L12c:
            if (r11 >= r10) goto L1d8
            java.lang.Object r14 = r5.get(r11)
            androidx.compose.runtime.KeyInfo r14 = (androidx.compose.runtime.KeyInfo) r14
            boolean r15 = r7.contains(r14)
            if (r15 != 0) goto L18f
            int r15 = r3.nodePositionOf(r14)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r2 = r0.changeListWriter
            int r16 = r3.getStartIndex()
            int r15 = r15 + r16
            int r4 = r14.getNodes()
            r2.removeNode(r15, r4)
            int r2 = r14.getLocation()
            r4 = 0
            r3.updateNodeCount(r2, r4)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r2 = r0.changeListWriter
            int r4 = r14.getLocation()
            r2.moveReaderRelativeTo(r4)
            androidx.compose.runtime.SlotReader r2 = r0.reader
            int r4 = r14.getLocation()
            r2.reposition(r4)
            r20.recordDelete()
            androidx.compose.runtime.SlotReader r2 = r0.reader
            r2.skipGroup()
            java.util.List<androidx.compose.runtime.Invalidation> r2 = r0.invalidations
            int r4 = r14.getLocation()
            int r15 = r14.getLocation()
            r17 = r7
            androidx.compose.runtime.SlotReader r7 = r0.reader
            int r14 = r14.getLocation()
            int r7 = r7.groupSize(r14)
            int r15 = r15 + r7
            androidx.compose.runtime.ComposerKt.access$removeRange(r2, r4, r15)
        L189:
            int r11 = r11 + 1
        L18b:
            r7 = r17
        L18d:
            r2 = 1
            goto L12c
        L18f:
            r17 = r7
            boolean r2 = r8.contains(r14)
            if (r2 == 0) goto L198
            goto L189
        L198:
            if (r12 >= r9) goto L18b
            java.lang.Object r2 = r6.get(r12)
            androidx.compose.runtime.KeyInfo r2 = (androidx.compose.runtime.KeyInfo) r2
            if (r2 == r14) goto L1c8
            int r4 = r3.nodePositionOf(r2)
            r8.add(r2)
            if (r4 == r13) goto L1c5
            int r7 = r3.updatedNodeCountOf(r2)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r14 = r0.changeListWriter
            int r15 = r3.getStartIndex()
            int r15 = r15 + r4
            int r18 = r3.getStartIndex()
            r19 = r6
            int r6 = r13 + r18
            r14.moveNode(r15, r6, r7)
            r3.registerMoveNode(r4, r13, r7)
            goto L1cc
        L1c5:
            r19 = r6
            goto L1cc
        L1c8:
            r19 = r6
            int r11 = r11 + 1
        L1cc:
            int r12 = r12 + 1
            int r2 = r3.updatedNodeCountOf(r2)
            int r13 = r13 + r2
            r7 = r17
            r6 = r19
            goto L18d
        L1d8:
            androidx.compose.runtime.changelist.ComposerChangeListWriter r2 = r0.changeListWriter
            r2.endNodeMovement()
            int r2 = r5.size()
            if (r2 <= 0) goto L1f3
            androidx.compose.runtime.changelist.ComposerChangeListWriter r2 = r0.changeListWriter
            androidx.compose.runtime.SlotReader r3 = r0.reader
            int r3 = r3.getGroupEnd()
            r2.moveReaderRelativeTo(r3)
            androidx.compose.runtime.SlotReader r2 = r0.reader
            r2.skipToGroupEnd()
        L1f3:
            int r2 = r0.nodeIndex
        L1f5:
            androidx.compose.runtime.SlotReader r3 = r0.reader
            boolean r3 = r3.isGroupEnd()
            if (r3 != 0) goto L21d
            androidx.compose.runtime.SlotReader r3 = r0.reader
            int r3 = r3.getCurrentGroup()
            r20.recordDelete()
            androidx.compose.runtime.SlotReader r4 = r0.reader
            int r4 = r4.skipGroup()
            androidx.compose.runtime.changelist.ComposerChangeListWriter r5 = r0.changeListWriter
            r5.removeNode(r2, r4)
            java.util.List<androidx.compose.runtime.Invalidation> r4 = r0.invalidations
            androidx.compose.runtime.SlotReader r5 = r0.reader
            int r5 = r5.getCurrentGroup()
            androidx.compose.runtime.ComposerKt.access$removeRange(r4, r3, r5)
            goto L1f5
        L21d:
            boolean r2 = r20.getInserting()
            if (r2 == 0) goto L269
            if (r21 == 0) goto L22b
            androidx.compose.runtime.changelist.FixupList r1 = r0.insertFixups
            r1.endNodeInsert()
            r1 = 1
        L22b:
            androidx.compose.runtime.SlotReader r3 = r0.reader
            r3.endEmpty()
            androidx.compose.runtime.SlotWriter r3 = r0.writer
            int r3 = r3.getParent()
            androidx.compose.runtime.SlotWriter r4 = r0.writer
            r4.endGroup()
            androidx.compose.runtime.SlotReader r4 = r0.reader
            boolean r4 = r4.getInEmpty()
            if (r4 != 0) goto L29f
            int r3 = r0.insertedGroupVirtualIndex(r3)
            androidx.compose.runtime.SlotWriter r4 = r0.writer
            r4.endInsert()
            androidx.compose.runtime.SlotWriter r4 = r0.writer
            r5 = 1
            r4.close(r5)
            androidx.compose.runtime.Anchor r4 = r0.insertAnchor
            r0.recordInsert(r4)
            r4 = 0
            r0.inserting = r4
            androidx.compose.runtime.SlotTable r5 = r0.slotTable
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L29f
            r0.updateNodeCount(r3, r4)
            r0.updateNodeCountOverrides(r3, r1)
            goto L29f
        L269:
            r5 = 1
            if (r21 == 0) goto L271
            androidx.compose.runtime.changelist.ComposerChangeListWriter r3 = r0.changeListWriter
            r3.moveUp()
        L271:
            androidx.compose.runtime.SlotReader r3 = r0.reader
            int r3 = r3.getRemainingSlots()
            if (r3 <= 0) goto L27e
            androidx.compose.runtime.changelist.ComposerChangeListWriter r4 = r0.changeListWriter
            r4.trimValues(r3)
        L27e:
            androidx.compose.runtime.changelist.ComposerChangeListWriter r3 = r0.changeListWriter
            r3.endCurrentGroup()
            androidx.compose.runtime.SlotReader r3 = r0.reader
            int r3 = r3.getParent()
            int r4 = r0.updatedNodeCount(r3)
            if (r1 == r4) goto L292
            r0.updateNodeCountOverrides(r3, r1)
        L292:
            if (r21 == 0) goto L295
            r1 = r5
        L295:
            androidx.compose.runtime.SlotReader r3 = r0.reader
            r3.endGroup()
            androidx.compose.runtime.changelist.ComposerChangeListWriter r3 = r0.changeListWriter
            r3.endNodeMovement()
        L29f:
            r0.exitGroup(r1, r2)
            return
    }

    private final void endGroup() {
            r1 = this;
            r0 = 0
            r1.end(r0)
            return
    }

    private final void endRoot() {
            r1 = this;
            r1.endGroup()
            androidx.compose.runtime.CompositionContext r0 = r1.parentContext
            r0.doneComposing$runtime_release()
            r1.endGroup()
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r1.changeListWriter
            r0.endRoot()
            r1.finalizeCompose()
            androidx.compose.runtime.SlotReader r0 = r1.reader
            r0.close()
            r0 = 0
            r1.forciblyRecompose = r0
            androidx.compose.runtime.IntStack r0 = r1.providersInvalidStack
            int r0 = r0.pop()
            boolean r0 = androidx.compose.runtime.ComposerKt.access$asBool(r0)
            r1.providersInvalid = r0
            return
    }

    private final void ensureWriter() {
            r1 = this;
            androidx.compose.runtime.SlotWriter r0 = r1.writer
            boolean r0 = r0.getClosed()
            if (r0 == 0) goto L19
            androidx.compose.runtime.SlotTable r0 = r1.insertTable
            androidx.compose.runtime.SlotWriter r0 = r0.openWriter()
            r1.writer = r0
            r0.skipToGroupEnd()
            r0 = 0
            r1.writerHasAProvider = r0
            r0 = 0
            r1.providerCache = r0
        L19:
            return
    }

    private final void enterGroup(boolean r3, androidx.compose.runtime.Pending r4) {
            r2 = this;
            androidx.compose.runtime.Stack<androidx.compose.runtime.Pending> r0 = r2.pendingStack
            androidx.compose.runtime.Pending r1 = r2.pending
            r0.push(r1)
            r2.pending = r4
            androidx.compose.runtime.IntStack r4 = r2.parentStateStack
            int r0 = r2.groupNodeCount
            r4.push(r0)
            androidx.compose.runtime.IntStack r4 = r2.parentStateStack
            int r0 = r2.rGroupIndex
            r4.push(r0)
            androidx.compose.runtime.IntStack r4 = r2.parentStateStack
            int r0 = r2.nodeIndex
            r4.push(r0)
            r4 = 0
            if (r3 == 0) goto L23
            r2.nodeIndex = r4
        L23:
            r2.groupNodeCount = r4
            r2.rGroupIndex = r4
            return
    }

    private final void exitGroup(int r2, boolean r3) {
            r1 = this;
            androidx.compose.runtime.Stack<androidx.compose.runtime.Pending> r0 = r1.pendingStack
            java.lang.Object r0 = r0.pop()
            androidx.compose.runtime.Pending r0 = (androidx.compose.runtime.Pending) r0
            if (r0 == 0) goto L15
            if (r3 != 0) goto L15
            int r3 = r0.getGroupIndex()
            int r3 = r3 + 1
            r0.setGroupIndex(r3)
        L15:
            r1.pending = r0
            androidx.compose.runtime.IntStack r3 = r1.parentStateStack
            int r3 = r3.pop()
            int r3 = r3 + r2
            r1.nodeIndex = r3
            androidx.compose.runtime.IntStack r3 = r1.parentStateStack
            int r3 = r3.pop()
            r1.rGroupIndex = r3
            androidx.compose.runtime.IntStack r3 = r1.parentStateStack
            int r3 = r3.pop()
            int r3 = r3 + r2
            r1.groupNodeCount = r3
            return
    }

    private final void finalizeCompose() {
            r1 = this;
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r1.changeListWriter
            r0.finalizeComposition()
            androidx.compose.runtime.Stack<androidx.compose.runtime.Pending> r0 = r1.pendingStack
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L12
            java.lang.String r0 = "Start/end imbalance"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L12:
            r1.cleanUpCompose()
            return
    }

    private final void forceFreshInsertTable() {
            r2 = this;
            androidx.compose.runtime.SlotTable r0 = new androidx.compose.runtime.SlotTable
            r0.<init>()
            boolean r1 = r2.sourceMarkersEnabled
            if (r1 == 0) goto Lc
            r0.collectSourceInformation()
        Lc:
            androidx.compose.runtime.CompositionContext r1 = r2.parentContext
            boolean r1 = r1.getCollectingCallByInformation$runtime_release()
            if (r1 == 0) goto L17
            r0.collectCalledByInformation()
        L17:
            r2.insertTable = r0
            androidx.compose.runtime.SlotWriter r0 = r0.openWriter()
            r1 = 1
            r0.close(r1)
            r2.writer = r0
            return
    }

    public static /* synthetic */ void getCompoundKeyHash$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static /* synthetic */ void getDefaultsInvalid$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static /* synthetic */ void getInserting$annotations() {
            return
    }

    private final java.lang.Object getNode(androidx.compose.runtime.SlotReader r2) {
            r1 = this;
            int r0 = r2.getParent()
            java.lang.Object r2 = r2.node(r0)
            return r2
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static /* synthetic */ void getSkipping$annotations() {
            return
    }

    private final int groupCompoundKeyPart(androidx.compose.runtime.SlotReader r3, int r4) {
            r2 = this;
            boolean r0 = r3.hasObjectKey(r4)
            if (r0 == 0) goto L26
            java.lang.Object r3 = r3.groupObjectKey(r4)
            if (r3 == 0) goto L24
            boolean r4 = r3 instanceof java.lang.Enum
            if (r4 == 0) goto L17
            java.lang.Enum r3 = (java.lang.Enum) r3
            int r3 = r3.ordinal()
            goto L46
        L17:
            boolean r4 = r3 instanceof androidx.compose.runtime.MovableContent
            if (r4 == 0) goto L1f
            r3 = 126665345(0x78cc281, float:2.1179178E-34)
            goto L46
        L1f:
            int r3 = r3.hashCode()
            goto L46
        L24:
            r3 = 0
            goto L46
        L26:
            int r0 = r3.groupKey(r4)
            r1 = 207(0xcf, float:2.9E-43)
            if (r0 != r1) goto L45
            java.lang.Object r3 = r3.groupAux(r4)
            if (r3 == 0) goto L45
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r4 == 0) goto L41
            goto L45
        L41:
            int r0 = r3.hashCode()
        L45:
            r3 = r0
        L46:
            return r3
    }

    private final void insertMovableContentGuarded(java.util.List<kotlin.Pair<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentStateReference>> r24) {
            r23 = this;
            r9 = r23
            androidx.compose.runtime.changelist.ComposerChangeListWriter r10 = r9.changeListWriter
            androidx.compose.runtime.changelist.ChangeList r0 = r9.lateChanges
            androidx.compose.runtime.changelist.ChangeList r11 = r10.getChangeList()
            r10.setChangeList(r0)     // Catch: java.lang.Throwable -> L21a
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r9.changeListWriter     // Catch: java.lang.Throwable -> L21a
            r0.resetSlots()     // Catch: java.lang.Throwable -> L21a
            int r0 = r24.size()     // Catch: java.lang.Throwable -> L21a
            r12 = 0
            r13 = r12
        L18:
            if (r13 >= r0) goto L1fd
            r14 = r24
            java.lang.Object r1 = r14.get(r13)     // Catch: java.lang.Throwable -> L1f7
            kotlin.Pair r1 = (kotlin.Pair) r1     // Catch: java.lang.Throwable -> L1f7
            java.lang.Object r2 = r1.component1()     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.MovableContentStateReference r2 = (androidx.compose.runtime.MovableContentStateReference) r2     // Catch: java.lang.Throwable -> L1f7
            java.lang.Object r1 = r1.component2()     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.MovableContentStateReference r1 = (androidx.compose.runtime.MovableContentStateReference) r1     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.Anchor r3 = r2.getAnchor$runtime_release()     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.SlotTable r4 = r2.getSlotTable$runtime_release()     // Catch: java.lang.Throwable -> L1f7
            int r4 = r4.anchorIndex(r3)     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.internal.IntRef r15 = new androidx.compose.runtime.internal.IntRef     // Catch: java.lang.Throwable -> L1f7
            r5 = 1
            r6 = 0
            r15.<init>(r12, r5, r6)     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.changelist.ComposerChangeListWriter r5 = r9.changeListWriter     // Catch: java.lang.Throwable -> L1f7
            r5.determineMovableContentNodeIndex(r15, r3)     // Catch: java.lang.Throwable -> L1f7
            if (r1 != 0) goto La4
            androidx.compose.runtime.SlotTable r1 = r2.getSlotTable$runtime_release()     // Catch: java.lang.Throwable -> L21a
            androidx.compose.runtime.SlotTable r3 = r9.insertTable     // Catch: java.lang.Throwable -> L21a
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)     // Catch: java.lang.Throwable -> L21a
            if (r1 == 0) goto L57
            r23.createFreshInsertTable()     // Catch: java.lang.Throwable -> L21a
        L57:
            androidx.compose.runtime.SlotTable r1 = r2.getSlotTable$runtime_release()     // Catch: java.lang.Throwable -> L21a
            androidx.compose.runtime.SlotReader r8 = r1.openReader()     // Catch: java.lang.Throwable -> L21a
            r8.reposition(r4)     // Catch: java.lang.Throwable -> L9d
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r9.changeListWriter     // Catch: java.lang.Throwable -> L9d
            r1.moveReaderToAbsolute(r4)     // Catch: java.lang.Throwable -> L9d
            androidx.compose.runtime.changelist.ChangeList r7 = new androidx.compose.runtime.changelist.ChangeList     // Catch: java.lang.Throwable -> L9d
            r7.<init>()     // Catch: java.lang.Throwable -> L9d
            androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$1$1 r1 = new androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$1$1     // Catch: java.lang.Throwable -> L9d
            r1.<init>(r9, r7, r8, r2)     // Catch: java.lang.Throwable -> L9d
            r6 = r1
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6     // Catch: java.lang.Throwable -> L9d
            r16 = 15
            r17 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r23
            r12 = r7
            r7 = r16
            r16 = r8
            r8 = r17
            recomposeMovableContent$default(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L9b
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r9.changeListWriter     // Catch: java.lang.Throwable -> L9b
            r1.includeOperationsIn(r12, r15)     // Catch: java.lang.Throwable -> L9b
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9b
            r16.close()     // Catch: java.lang.Throwable -> L21a
            r17 = r0
            r16 = r10
            r22 = r11
            r0 = r13
            goto L195
        L9b:
            r0 = move-exception
            goto La0
        L9d:
            r0 = move-exception
            r16 = r8
        La0:
            r16.close()     // Catch: java.lang.Throwable -> L21a
            throw r0     // Catch: java.lang.Throwable -> L21a
        La4:
            androidx.compose.runtime.CompositionContext r4 = r9.parentContext     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.MovableContentState r4 = r4.movableContentStateResolve$runtime_release(r1)     // Catch: java.lang.Throwable -> L1f7
            if (r4 == 0) goto Lb2
            androidx.compose.runtime.SlotTable r5 = r4.getSlotTable$runtime_release()     // Catch: java.lang.Throwable -> L21a
            if (r5 != 0) goto Lb6
        Lb2:
            androidx.compose.runtime.SlotTable r5 = r1.getSlotTable$runtime_release()     // Catch: java.lang.Throwable -> L1f7
        Lb6:
            if (r4 == 0) goto Lc5
            androidx.compose.runtime.SlotTable r7 = r4.getSlotTable$runtime_release()     // Catch: java.lang.Throwable -> L21a
            if (r7 == 0) goto Lc5
            r8 = 0
            androidx.compose.runtime.Anchor r7 = r7.anchor(r8)     // Catch: java.lang.Throwable -> L21a
            if (r7 != 0) goto Lc9
        Lc5:
            androidx.compose.runtime.Anchor r7 = r1.getAnchor$runtime_release()     // Catch: java.lang.Throwable -> L1f7
        Lc9:
            java.util.List r8 = androidx.compose.runtime.ComposerKt.access$collectNodesFrom(r5, r7)     // Catch: java.lang.Throwable -> L1f7
            r12 = r8
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.lang.Throwable -> L1f7
            boolean r12 = r12.isEmpty()     // Catch: java.lang.Throwable -> L1f7
            if (r12 != 0) goto Lf9
            androidx.compose.runtime.changelist.ComposerChangeListWriter r12 = r9.changeListWriter     // Catch: java.lang.Throwable -> L21a
            r12.copyNodesToNewAnchorLocation(r8, r15)     // Catch: java.lang.Throwable -> L21a
            androidx.compose.runtime.SlotTable r12 = r2.getSlotTable$runtime_release()     // Catch: java.lang.Throwable -> L21a
            androidx.compose.runtime.SlotTable r6 = r9.slotTable     // Catch: java.lang.Throwable -> L21a
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r6)     // Catch: java.lang.Throwable -> L21a
            if (r6 == 0) goto Lf9
            androidx.compose.runtime.SlotTable r6 = r9.slotTable     // Catch: java.lang.Throwable -> L21a
            int r3 = r6.anchorIndex(r3)     // Catch: java.lang.Throwable -> L21a
            int r6 = r9.updatedNodeCount(r3)     // Catch: java.lang.Throwable -> L21a
            int r8 = r8.size()     // Catch: java.lang.Throwable -> L21a
            int r6 = r6 + r8
            r9.updateNodeCount(r3, r6)     // Catch: java.lang.Throwable -> L21a
        Lf9:
            androidx.compose.runtime.changelist.ComposerChangeListWriter r3 = r9.changeListWriter     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.CompositionContext r6 = r9.parentContext     // Catch: java.lang.Throwable -> L1f7
            r3.copySlotTableToAnchorLocation(r4, r6, r1, r2)     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.SlotReader r8 = r5.openReader()     // Catch: java.lang.Throwable -> L1f7
            androidx.compose.runtime.SlotReader r12 = r23.getReader$runtime_release()     // Catch: java.lang.Throwable -> L1ec
            int[] r6 = access$getNodeCountOverrides$p(r23)     // Catch: java.lang.Throwable -> L1ec
            androidx.compose.runtime.collection.IntMap r4 = access$getProviderUpdates$p(r23)     // Catch: java.lang.Throwable -> L1ec
            r3 = 0
            access$setNodeCountOverrides$p(r9, r3)     // Catch: java.lang.Throwable -> L1ec
            access$setProviderUpdates$p(r9, r3)     // Catch: java.lang.Throwable -> L1ec
            r9.setReader$runtime_release(r8)     // Catch: java.lang.Throwable -> L1d7
            int r3 = r5.anchorIndex(r7)     // Catch: java.lang.Throwable -> L1d7
            r8.reposition(r3)     // Catch: java.lang.Throwable -> L1d7
            androidx.compose.runtime.changelist.ComposerChangeListWriter r5 = r9.changeListWriter     // Catch: java.lang.Throwable -> L1d7
            r5.moveReaderToAbsolute(r3)     // Catch: java.lang.Throwable -> L1d7
            androidx.compose.runtime.changelist.ChangeList r7 = new androidx.compose.runtime.changelist.ChangeList     // Catch: java.lang.Throwable -> L1d7
            r7.<init>()     // Catch: java.lang.Throwable -> L1d7
            androidx.compose.runtime.changelist.ComposerChangeListWriter r5 = r9.changeListWriter     // Catch: java.lang.Throwable -> L1d7
            androidx.compose.runtime.changelist.ChangeList r3 = r5.getChangeList()     // Catch: java.lang.Throwable -> L1d7
            r5.setChangeList(r7)     // Catch: java.lang.Throwable -> L1c6
            androidx.compose.runtime.changelist.ComposerChangeListWriter r14 = r9.changeListWriter     // Catch: java.lang.Throwable -> L1c6
            r16 = r10
            boolean r10 = r14.getImplicitRootStart()     // Catch: java.lang.Throwable -> L1c0
            r17 = r0
            r0 = 0
            r14.setImplicitRootStart(r0)     // Catch: java.lang.Throwable -> L1b1
            androidx.compose.runtime.ControlledComposition r0 = r1.getComposition$runtime_release()     // Catch: java.lang.Throwable -> L1b1
            androidx.compose.runtime.ControlledComposition r18 = r2.getComposition$runtime_release()     // Catch: java.lang.Throwable -> L1b1
            int r19 = r8.getCurrentGroup()     // Catch: java.lang.Throwable -> L1b1
            java.lang.Integer r19 = java.lang.Integer.valueOf(r19)     // Catch: java.lang.Throwable -> L1b1
            java.util.List r20 = r1.getInvalidations$runtime_release()     // Catch: java.lang.Throwable -> L1b1
            androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$2$1$1$1$1 r1 = new androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$2$1$1$1$1     // Catch: java.lang.Throwable -> L1b1
            r1.<init>(r9, r2)     // Catch: java.lang.Throwable -> L1b1
            r21 = r1
            kotlin.jvm.functions.Function0 r21 = (kotlin.jvm.functions.Function0) r21     // Catch: java.lang.Throwable -> L1b1
            r1 = r23
            r2 = r0
            r22 = r11
            r11 = r3
            r3 = r18
            r0 = r13
            r13 = r4
            r4 = r19
            r18 = r8
            r8 = r5
            r5 = r20
            r19 = r13
            r13 = r6
            r6 = r21
            r1.recomposeMovableContent(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L1ad
            r14.setImplicitRootStart(r10)     // Catch: java.lang.Throwable -> L1a9
            r8.setChangeList(r11)     // Catch: java.lang.Throwable -> L1a5
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r9.changeListWriter     // Catch: java.lang.Throwable -> L1a5
            r1.includeOperationsIn(r7, r15)     // Catch: java.lang.Throwable -> L1a5
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1a5
            r9.setReader$runtime_release(r12)     // Catch: java.lang.Throwable -> L1ea
            access$setNodeCountOverrides$p(r9, r13)     // Catch: java.lang.Throwable -> L1ea
            r1 = r19
            access$setProviderUpdates$p(r9, r1)     // Catch: java.lang.Throwable -> L1ea
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1ea
            r18.close()     // Catch: java.lang.Throwable -> L214
        L195:
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r9.changeListWriter     // Catch: java.lang.Throwable -> L214
            r1.skipToEndOfCurrentGroup()     // Catch: java.lang.Throwable -> L214
            int r13 = r0 + 1
            r10 = r16
            r0 = r17
            r11 = r22
            r12 = 0
            goto L18
        L1a5:
            r0 = move-exception
            r1 = r19
            goto L1e0
        L1a9:
            r0 = move-exception
            r1 = r19
            goto L1d1
        L1ad:
            r0 = move-exception
            r1 = r19
            goto L1ba
        L1b1:
            r0 = move-exception
            r1 = r4
            r13 = r6
            r18 = r8
            r22 = r11
            r11 = r3
            r8 = r5
        L1ba:
            r14.setImplicitRootStart(r10)     // Catch: java.lang.Throwable -> L1be
            throw r0     // Catch: java.lang.Throwable -> L1be
        L1be:
            r0 = move-exception
            goto L1d1
        L1c0:
            r0 = move-exception
            r1 = r4
            r13 = r6
            r18 = r8
            goto L1cd
        L1c6:
            r0 = move-exception
            r1 = r4
            r13 = r6
            r18 = r8
            r16 = r10
        L1cd:
            r22 = r11
            r11 = r3
            r8 = r5
        L1d1:
            r8.setChangeList(r11)     // Catch: java.lang.Throwable -> L1d5
            throw r0     // Catch: java.lang.Throwable -> L1d5
        L1d5:
            r0 = move-exception
            goto L1e0
        L1d7:
            r0 = move-exception
            r1 = r4
            r13 = r6
            r18 = r8
            r16 = r10
            r22 = r11
        L1e0:
            r9.setReader$runtime_release(r12)     // Catch: java.lang.Throwable -> L1ea
            access$setNodeCountOverrides$p(r9, r13)     // Catch: java.lang.Throwable -> L1ea
            access$setProviderUpdates$p(r9, r1)     // Catch: java.lang.Throwable -> L1ea
            throw r0     // Catch: java.lang.Throwable -> L1ea
        L1ea:
            r0 = move-exception
            goto L1f3
        L1ec:
            r0 = move-exception
            r18 = r8
            r16 = r10
            r22 = r11
        L1f3:
            r18.close()     // Catch: java.lang.Throwable -> L214
            throw r0     // Catch: java.lang.Throwable -> L214
        L1f7:
            r0 = move-exception
            r16 = r10
            r22 = r11
            goto L215
        L1fd:
            r16 = r10
            r22 = r11
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r9.changeListWriter     // Catch: java.lang.Throwable -> L214
            r0.endMovableContentPlacement()     // Catch: java.lang.Throwable -> L214
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r9.changeListWriter     // Catch: java.lang.Throwable -> L214
            r1 = 0
            r0.moveReaderToAbsolute(r1)     // Catch: java.lang.Throwable -> L214
            r1 = r16
            r2 = r22
            r1.setChangeList(r2)
            return
        L214:
            r0 = move-exception
        L215:
            r1 = r16
            r2 = r22
            goto L21d
        L21a:
            r0 = move-exception
            r1 = r10
            r2 = r11
        L21d:
            r1.setChangeList(r2)
            throw r0
    }

    private final int insertedGroupVirtualIndex(int r1) {
            r0 = this;
            int r1 = (-2) - r1
            return r1
    }

    private final void invokeMovableContentLambda(androidx.compose.runtime.MovableContent<java.lang.Object> r12, androidx.compose.runtime.PersistentCompositionLocalMap r13, java.lang.Object r14, boolean r15) {
            r11 = this;
            r0 = 126665345(0x78cc281, float:2.1179178E-34)
            r11.startMovableGroup(r0, r12)
            r11.updateSlot(r14)
            int r1 = r11.getCompoundKeyHash()
            r2 = 0
            r11.compoundKeyHash = r0     // Catch: java.lang.Throwable -> La0
            boolean r0 = r11.getInserting()     // Catch: java.lang.Throwable -> La0
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L1d
            androidx.compose.runtime.SlotWriter r0 = r11.writer     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.SlotWriter.markGroup$default(r0, r3, r4, r2)     // Catch: java.lang.Throwable -> La0
        L1d:
            boolean r0 = r11.getInserting()     // Catch: java.lang.Throwable -> La0
            if (r0 == 0) goto L24
            goto L31
        L24:
            androidx.compose.runtime.SlotReader r0 = r11.reader     // Catch: java.lang.Throwable -> La0
            java.lang.Object r0 = r0.getGroupAux()     // Catch: java.lang.Throwable -> La0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r13)     // Catch: java.lang.Throwable -> La0
            if (r0 != 0) goto L31
            r3 = r4
        L31:
            if (r3 == 0) goto L36
            r11.recordProviderUpdate(r13)     // Catch: java.lang.Throwable -> La0
        L36:
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.getCompositionLocalMap()     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.GroupKind$Companion r5 = androidx.compose.runtime.GroupKind.Companion     // Catch: java.lang.Throwable -> La0
            int r5 = r5.m3310getGroupULZAiWs()     // Catch: java.lang.Throwable -> La0
            r6 = 202(0xca, float:2.83E-43)
            r11.m3300startBaiHCIY(r6, r0, r5, r13)     // Catch: java.lang.Throwable -> La0
            r11.providerCache = r2     // Catch: java.lang.Throwable -> La0
            boolean r13 = r11.getInserting()     // Catch: java.lang.Throwable -> La0
            if (r13 == 0) goto L7b
            if (r15 != 0) goto L7b
            r11.writerHasAProvider = r4     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.SlotWriter r13 = r11.writer     // Catch: java.lang.Throwable -> La0
            int r15 = r13.getParent()     // Catch: java.lang.Throwable -> La0
            int r15 = r13.parent(r15)     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.Anchor r8 = r13.anchor(r15)     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.MovableContentStateReference r13 = new androidx.compose.runtime.MovableContentStateReference     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.ControlledComposition r6 = r11.getComposition()     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.SlotTable r7 = r11.insertTable     // Catch: java.lang.Throwable -> La0
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.PersistentCompositionLocalMap r10 = r11.currentCompositionLocalScope()     // Catch: java.lang.Throwable -> La0
            r3 = r13
            r4 = r12
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.CompositionContext r12 = r11.parentContext     // Catch: java.lang.Throwable -> La0
            r12.insertMovableContent$runtime_release(r13)     // Catch: java.lang.Throwable -> La0
            goto L95
        L7b:
            boolean r13 = r11.providersInvalid     // Catch: java.lang.Throwable -> La0
            r11.providersInvalid = r3     // Catch: java.lang.Throwable -> La0
            r15 = r11
            androidx.compose.runtime.Composer r15 = (androidx.compose.runtime.Composer) r15     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.ComposerImpl$invokeMovableContentLambda$1 r0 = new androidx.compose.runtime.ComposerImpl$invokeMovableContentLambda$1     // Catch: java.lang.Throwable -> La0
            r0.<init>(r12, r14)     // Catch: java.lang.Throwable -> La0
            r12 = 316014703(0x12d6006f, float:1.3505406E-27)
            androidx.compose.runtime.internal.ComposableLambda r12 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r12, r4, r0)     // Catch: java.lang.Throwable -> La0
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12     // Catch: java.lang.Throwable -> La0
            androidx.compose.runtime.ActualJvm_jvmKt.invokeComposable(r15, r12)     // Catch: java.lang.Throwable -> La0
            r11.providersInvalid = r13     // Catch: java.lang.Throwable -> La0
        L95:
            r11.endGroup()
            r11.providerCache = r2
            r11.compoundKeyHash = r1
            r11.endMovableGroup()
            return
        La0:
            r12 = move-exception
            r11.endGroup()
            r11.providerCache = r2
            r11.compoundKeyHash = r1
            r11.endMovableGroup()
            throw r12
    }

    private final java.lang.Object nodeAt(androidx.compose.runtime.SlotReader r1, int r2) {
            r0 = this;
            java.lang.Object r1 = r1.node(r2)
            return r1
    }

    private final int nodeIndexOf(int r3, int r4, int r5, int r6) {
            r2 = this;
            androidx.compose.runtime.SlotReader r0 = r2.reader
            int r0 = r0.parent(r4)
        L6:
            if (r0 == r5) goto L17
            androidx.compose.runtime.SlotReader r1 = r2.reader
            boolean r1 = r1.isNode(r0)
            if (r1 != 0) goto L17
            androidx.compose.runtime.SlotReader r1 = r2.reader
            int r0 = r1.parent(r0)
            goto L6
        L17:
            androidx.compose.runtime.SlotReader r5 = r2.reader
            boolean r5 = r5.isNode(r0)
            if (r5 == 0) goto L20
            r6 = 0
        L20:
            if (r0 != r4) goto L23
            return r6
        L23:
            int r5 = r2.updatedNodeCount(r0)
            androidx.compose.runtime.SlotReader r1 = r2.reader
            int r4 = r1.nodeCount(r4)
            int r5 = r5 - r4
            int r5 = r5 + r6
        L2f:
            if (r6 >= r5) goto L51
            if (r0 == r3) goto L51
            int r0 = r0 + 1
        L35:
            if (r0 >= r3) goto L51
            androidx.compose.runtime.SlotReader r4 = r2.reader
            int r4 = r4.groupSize(r0)
            int r4 = r4 + r0
            if (r3 < r4) goto L2f
            androidx.compose.runtime.SlotReader r1 = r2.reader
            boolean r1 = r1.isNode(r0)
            if (r1 == 0) goto L4a
            r0 = 1
            goto L4e
        L4a:
            int r0 = r2.updatedNodeCount(r0)
        L4e:
            int r6 = r6 + r0
            r0 = r4
            goto L35
        L51:
            return r6
    }

    private final int rGroupIndexOf(int r4) {
            r3 = this;
            androidx.compose.runtime.SlotReader r0 = r3.reader
            int r0 = r0.parent(r4)
            int r0 = r0 + 1
            r1 = 0
        L9:
            if (r0 >= r4) goto L1d
            androidx.compose.runtime.SlotReader r2 = r3.reader
            boolean r2 = r2.hasObjectKey(r0)
            if (r2 != 0) goto L15
            int r1 = r1 + 1
        L15:
            androidx.compose.runtime.SlotReader r2 = r3.reader
            int r2 = r2.groupSize(r0)
            int r0 = r0 + r2
            goto L9
        L1d:
            return r1
    }

    private final <R> R recomposeMovableContent(androidx.compose.runtime.ControlledComposition r7, androidx.compose.runtime.ControlledComposition r8, java.lang.Integer r9, java.util.List<? extends kotlin.Pair<androidx.compose.runtime.RecomposeScopeImpl, ? extends java.lang.Object>> r10, kotlin.jvm.functions.Function0<? extends R> r11) {
            r6 = this;
            boolean r0 = r6.isComposing
            int r1 = r6.nodeIndex
            r2 = 1
            r6.isComposing = r2     // Catch: java.lang.Throwable -> L46
            r2 = 0
            r6.nodeIndex = r2     // Catch: java.lang.Throwable -> L46
            int r3 = r10.size()     // Catch: java.lang.Throwable -> L46
        Le:
            if (r2 >= r3) goto L2d
            java.lang.Object r4 = r10.get(r2)     // Catch: java.lang.Throwable -> L46
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch: java.lang.Throwable -> L46
            java.lang.Object r5 = r4.component1()     // Catch: java.lang.Throwable -> L46
            androidx.compose.runtime.RecomposeScopeImpl r5 = (androidx.compose.runtime.RecomposeScopeImpl) r5     // Catch: java.lang.Throwable -> L46
            java.lang.Object r4 = r4.component2()     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L26
            r6.tryImminentInvalidation$runtime_release(r5, r4)     // Catch: java.lang.Throwable -> L46
            goto L2a
        L26:
            r4 = 0
            r6.tryImminentInvalidation$runtime_release(r5, r4)     // Catch: java.lang.Throwable -> L46
        L2a:
            int r2 = r2 + 1
            goto Le
        L2d:
            if (r7 == 0) goto L3d
            if (r9 == 0) goto L36
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L46
            goto L37
        L36:
            r9 = -1
        L37:
            java.lang.Object r7 = r7.delegateInvalidations(r8, r9, r11)     // Catch: java.lang.Throwable -> L46
            if (r7 != 0) goto L41
        L3d:
            java.lang.Object r7 = r11.invoke()     // Catch: java.lang.Throwable -> L46
        L41:
            r6.isComposing = r0
            r6.nodeIndex = r1
            return r7
        L46:
            r7 = move-exception
            r6.isComposing = r0
            r6.nodeIndex = r1
            throw r7
    }

    static /* synthetic */ java.lang.Object recomposeMovableContent$default(androidx.compose.runtime.ComposerImpl r7, androidx.compose.runtime.ControlledComposition r8, androidx.compose.runtime.ControlledComposition r9, java.lang.Integer r10, java.util.List r11, kotlin.jvm.functions.Function0 r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            r0 = 0
            if (r14 == 0) goto L7
            r2 = r0
            goto L8
        L7:
            r2 = r8
        L8:
            r8 = r13 & 2
            if (r8 == 0) goto Le
            r3 = r0
            goto Lf
        Le:
            r3 = r9
        Lf:
            r8 = r13 & 4
            if (r8 == 0) goto L15
            r4 = r0
            goto L16
        L15:
            r4 = r10
        L16:
            r8 = r13 & 8
            if (r8 == 0) goto L1e
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
        L1e:
            r5 = r11
            r1 = r7
            r6 = r12
            java.lang.Object r7 = r1.recomposeMovableContent(r2, r3, r4, r5, r6)
            return r7
    }

    private final void recomposeToGroupEnd() {
            r13 = this;
            boolean r0 = r13.isComposing
            r1 = 1
            r13.isComposing = r1
            androidx.compose.runtime.SlotReader r2 = r13.reader
            int r2 = r2.getParent()
            androidx.compose.runtime.SlotReader r3 = r13.reader
            int r3 = r3.groupSize(r2)
            int r3 = r3 + r2
            int r4 = r13.nodeIndex
            int r5 = r13.getCompoundKeyHash()
            int r6 = r13.groupNodeCount
            int r7 = r13.rGroupIndex
            java.util.List<androidx.compose.runtime.Invalidation> r8 = r13.invalidations
            androidx.compose.runtime.SlotReader r9 = r13.reader
            int r9 = r9.getCurrentGroup()
            androidx.compose.runtime.Invalidation r8 = androidx.compose.runtime.ComposerKt.access$firstInRange(r8, r9, r3)
            r9 = 0
            r10 = r2
        L2a:
            if (r8 == 0) goto L9e
            int r11 = r8.getLocation()
            java.util.List<androidx.compose.runtime.Invalidation> r12 = r13.invalidations
            androidx.compose.runtime.ComposerKt.access$removeLocation(r12, r11)
            boolean r12 = r8.isInvalid()
            if (r12 == 0) goto L7c
            androidx.compose.runtime.SlotReader r9 = r13.reader
            r9.reposition(r11)
            androidx.compose.runtime.SlotReader r9 = r13.reader
            int r9 = r9.getCurrentGroup()
            r13.recordUpsAndDowns(r10, r9, r2)
            int r10 = r13.nodeIndexOf(r11, r9, r2, r4)
            r13.nodeIndex = r10
            int r10 = r13.rGroupIndexOf(r9)
            r13.rGroupIndex = r10
            androidx.compose.runtime.SlotReader r10 = r13.reader
            int r10 = r10.parent(r9)
            int r11 = r13.rGroupIndexOf(r10)
            int r10 = r13.compoundKeyOf(r10, r11, r2, r5)
            r13.compoundKeyHash = r10
            r10 = 0
            r13.providerCache = r10
            androidx.compose.runtime.RecomposeScopeImpl r8 = r8.getScope()
            r11 = r13
            androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
            r8.compose(r11)
            r13.providerCache = r10
            androidx.compose.runtime.SlotReader r8 = r13.reader
            r8.restoreParent(r2)
            r10 = r9
            r9 = r1
            goto L91
        L7c:
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r11 = r13.invalidateStack
            androidx.compose.runtime.RecomposeScopeImpl r12 = r8.getScope()
            r11.push(r12)
            androidx.compose.runtime.RecomposeScopeImpl r8 = r8.getScope()
            r8.rereadTrackedInstances()
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r8 = r13.invalidateStack
            r8.pop()
        L91:
            java.util.List<androidx.compose.runtime.Invalidation> r8 = r13.invalidations
            androidx.compose.runtime.SlotReader r11 = r13.reader
            int r11 = r11.getCurrentGroup()
            androidx.compose.runtime.Invalidation r8 = androidx.compose.runtime.ComposerKt.access$firstInRange(r8, r11, r3)
            goto L2a
        L9e:
            if (r9 == 0) goto Lb5
            r13.recordUpsAndDowns(r10, r2, r2)
            androidx.compose.runtime.SlotReader r1 = r13.reader
            r1.skipToGroupEnd()
            int r1 = r13.updatedNodeCount(r2)
            int r4 = r4 + r1
            r13.nodeIndex = r4
            int r6 = r6 + r1
            r13.groupNodeCount = r6
            r13.rGroupIndex = r7
            goto Lb8
        Lb5:
            r13.skipReaderToGroupEnd()
        Lb8:
            r13.compoundKeyHash = r5
            r13.isComposing = r0
            return
    }

    private final void recordDelete() {
            r1 = this;
            androidx.compose.runtime.SlotReader r0 = r1.reader
            int r0 = r0.getCurrentGroup()
            r1.reportFreeMovableContent(r0)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r1.changeListWriter
            r0.removeCurrentGroup()
            return
    }

    private final void recordInsert(androidx.compose.runtime.Anchor r4) {
            r3 = this;
            androidx.compose.runtime.changelist.FixupList r0 = r3.insertFixups
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L10
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r3.changeListWriter
            androidx.compose.runtime.SlotTable r1 = r3.insertTable
            r0.insertSlots(r4, r1)
            goto L20
        L10:
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r3.changeListWriter
            androidx.compose.runtime.SlotTable r1 = r3.insertTable
            androidx.compose.runtime.changelist.FixupList r2 = r3.insertFixups
            r0.insertSlots(r4, r1, r2)
            androidx.compose.runtime.changelist.FixupList r4 = new androidx.compose.runtime.changelist.FixupList
            r4.<init>()
            r3.insertFixups = r4
        L20:
            return
    }

    private final void recordProviderUpdate(androidx.compose.runtime.PersistentCompositionLocalMap r5) {
            r4 = this;
            androidx.compose.runtime.collection.IntMap<androidx.compose.runtime.PersistentCompositionLocalMap> r0 = r4.providerUpdates
            if (r0 != 0) goto L11
            r0 = r4
            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
            androidx.compose.runtime.collection.IntMap r0 = new androidx.compose.runtime.collection.IntMap
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r4.providerUpdates = r0
        L11:
            androidx.compose.runtime.SlotReader r1 = r4.reader
            int r1 = r1.getCurrentGroup()
            r0.set(r1, r5)
            return
    }

    private final void recordUpsAndDowns(int r3, int r4, int r5) {
            r2 = this;
            androidx.compose.runtime.SlotReader r0 = r2.reader
            int r5 = androidx.compose.runtime.ComposerKt.access$nearestCommonRootOf(r0, r3, r4, r5)
        L6:
            if (r3 <= 0) goto L1a
            if (r3 == r5) goto L1a
            boolean r1 = r0.isNode(r3)
            if (r1 == 0) goto L15
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r2.changeListWriter
            r1.moveUp()
        L15:
            int r3 = r0.parent(r3)
            goto L6
        L1a:
            r2.doRecordDownsFor(r4, r5)
            return
    }

    private final androidx.compose.runtime.Anchor rememberObserverAnchor() {
            r4 = this;
            boolean r0 = r4.getInserting()
            r1 = 0
            if (r0 == 0) goto L38
            androidx.compose.runtime.SlotWriter r0 = r4.writer
            boolean r0 = androidx.compose.runtime.ComposerKt.isAfterFirstChild(r0)
            if (r0 == 0) goto L68
            androidx.compose.runtime.SlotWriter r0 = r4.writer
            int r0 = r0.getCurrentGroup()
            int r0 = r0 + (-1)
            androidx.compose.runtime.SlotWriter r1 = r4.writer
            int r1 = r1.parent(r0)
        L1d:
            r3 = r1
            r1 = r0
            r0 = r3
            androidx.compose.runtime.SlotWriter r2 = r4.writer
            int r2 = r2.getParent()
            if (r0 == r2) goto L31
            if (r0 < 0) goto L31
            androidx.compose.runtime.SlotWriter r1 = r4.writer
            int r1 = r1.parent(r0)
            goto L1d
        L31:
            androidx.compose.runtime.SlotWriter r0 = r4.writer
            androidx.compose.runtime.Anchor r1 = r0.anchor(r1)
            goto L68
        L38:
            androidx.compose.runtime.SlotReader r0 = r4.reader
            boolean r0 = androidx.compose.runtime.ComposerKt.isAfterFirstChild(r0)
            if (r0 == 0) goto L68
            androidx.compose.runtime.SlotReader r0 = r4.reader
            int r0 = r0.getCurrentGroup()
            int r0 = r0 + (-1)
            androidx.compose.runtime.SlotReader r1 = r4.reader
            int r1 = r1.parent(r0)
        L4e:
            r3 = r1
            r1 = r0
            r0 = r3
            androidx.compose.runtime.SlotReader r2 = r4.reader
            int r2 = r2.getParent()
            if (r0 == r2) goto L62
            if (r0 < 0) goto L62
            androidx.compose.runtime.SlotReader r1 = r4.reader
            int r1 = r1.parent(r0)
            goto L4e
        L62:
            androidx.compose.runtime.SlotReader r0 = r4.reader
            androidx.compose.runtime.Anchor r1 = r0.anchor(r1)
        L68:
            return r1
    }

    private final void reportAllMovableContent() {
            r4 = this;
            androidx.compose.runtime.SlotTable r0 = r4.slotTable
            boolean r0 = r0.containsMark()
            if (r0 == 0) goto L3c
            androidx.compose.runtime.changelist.ChangeList r0 = new androidx.compose.runtime.changelist.ChangeList
            r0.<init>()
            r4.deferredChanges = r0
            androidx.compose.runtime.SlotTable r1 = r4.slotTable
            androidx.compose.runtime.SlotReader r1 = r1.openReader()
            r4.reader = r1     // Catch: java.lang.Throwable -> L37
            androidx.compose.runtime.changelist.ComposerChangeListWriter r2 = r4.changeListWriter     // Catch: java.lang.Throwable -> L37
            androidx.compose.runtime.changelist.ChangeList r3 = r2.getChangeList()     // Catch: java.lang.Throwable -> L37
            r2.setChangeList(r0)     // Catch: java.lang.Throwable -> L32
            r0 = 0
            r4.reportFreeMovableContent(r0)     // Catch: java.lang.Throwable -> L32
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r4.changeListWriter     // Catch: java.lang.Throwable -> L32
            r0.releaseMovableContent()     // Catch: java.lang.Throwable -> L32
            r2.setChangeList(r3)     // Catch: java.lang.Throwable -> L37
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L37
            r1.close()
            goto L3c
        L32:
            r0 = move-exception
            r2.setChangeList(r3)     // Catch: java.lang.Throwable -> L37
            throw r0     // Catch: java.lang.Throwable -> L37
        L37:
            r0 = move-exception
            r1.close()
            throw r0
        L3c:
            return
    }

    private final void reportFreeMovableContent(int r2) {
            r1 = this;
            r0 = 0
            reportFreeMovableContent$reportGroup(r1, r2, r0, r0)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r2 = r1.changeListWriter
            r2.endNodeMovement()
            return
    }

    private static final int reportFreeMovableContent$reportGroup(androidx.compose.runtime.ComposerImpl r17, int r18, boolean r19, int r20) {
            r0 = r17
            r1 = r18
            r2 = r20
            androidx.compose.runtime.SlotReader r3 = r0.reader
            boolean r4 = r3.hasMark(r1)
            r5 = 1
            r6 = 0
            if (r4 == 0) goto Lf1
            int r4 = r3.groupKey(r1)
            java.lang.Object r7 = r3.groupObjectKey(r1)
            r8 = 126665345(0x78cc281, float:2.1179178E-34)
            if (r4 != r8) goto L9a
            boolean r8 = r7 instanceof androidx.compose.runtime.MovableContent
            if (r8 == 0) goto L9a
            r10 = r7
            androidx.compose.runtime.MovableContent r10 = (androidx.compose.runtime.MovableContent) r10
            java.lang.Object r11 = r3.groupGet(r1, r6)
            androidx.compose.runtime.Anchor r14 = r3.anchor(r1)
            int r4 = r3.groupSize(r1)
            int r4 = r4 + r1
            java.util.List<androidx.compose.runtime.Invalidation> r5 = r0.invalidations
            java.util.List r4 = androidx.compose.runtime.ComposerKt.access$filterToRange(r5, r1, r4)
            java.util.ArrayList r5 = new java.util.ArrayList
            int r7 = r4.size()
            r5.<init>(r7)
            int r7 = r4.size()
            r8 = r6
        L45:
            if (r8 >= r7) goto L62
            java.lang.Object r9 = r4.get(r8)
            r12 = r5
            java.util.Collection r12 = (java.util.Collection) r12
            androidx.compose.runtime.Invalidation r9 = (androidx.compose.runtime.Invalidation) r9
            androidx.compose.runtime.RecomposeScopeImpl r13 = r9.getScope()
            java.lang.Object r9 = r9.getInstances()
            kotlin.Pair r9 = kotlin.TuplesKt.to(r13, r9)
            r12.add(r9)
            int r8 = r8 + 1
            goto L45
        L62:
            r15 = r5
            java.util.List r15 = (java.util.List) r15
            androidx.compose.runtime.MovableContentStateReference r4 = new androidx.compose.runtime.MovableContentStateReference
            androidx.compose.runtime.ControlledComposition r12 = r17.getComposition()
            androidx.compose.runtime.SlotTable r13 = r0.slotTable
            androidx.compose.runtime.PersistentCompositionLocalMap r16 = r17.currentCompositionLocalScope(r18)
            r9 = r4
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.runtime.CompositionContext r5 = r0.parentContext
            r5.deletedMovableContent$runtime_release(r4)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r5 = r0.changeListWriter
            r5.recordSlotEditing()
            androidx.compose.runtime.changelist.ComposerChangeListWriter r5 = r0.changeListWriter
            androidx.compose.runtime.ControlledComposition r7 = r17.getComposition()
            androidx.compose.runtime.CompositionContext r8 = r0.parentContext
            r5.releaseMovableGroupAtCurrent(r7, r8, r4)
            if (r19 == 0) goto L94
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r0.changeListWriter
            r0.endNodeMovementAndDeleteNode(r2, r1)
            r5 = r6
            goto L14e
        L94:
            int r5 = r3.nodeCount(r1)
            goto L14e
        L9a:
            r2 = 206(0xce, float:2.89E-43)
            if (r4 != r2) goto Le3
            java.lang.Object r2 = androidx.compose.runtime.ComposerKt.getReference()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r2 == 0) goto Le3
            java.lang.Object r2 = r3.groupGet(r1, r6)
            boolean r4 = r2 instanceof androidx.compose.runtime.ComposerImpl.CompositionContextHolder
            if (r4 == 0) goto Lb3
            androidx.compose.runtime.ComposerImpl$CompositionContextHolder r2 = (androidx.compose.runtime.ComposerImpl.CompositionContextHolder) r2
            goto Lb4
        Lb3:
            r2 = 0
        Lb4:
            if (r2 == 0) goto Ldd
            androidx.compose.runtime.ComposerImpl$CompositionContextImpl r2 = r2.getRef()
            java.util.Set r2 = r2.getComposers()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Lc4:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto Ldd
            java.lang.Object r4 = r2.next()
            androidx.compose.runtime.ComposerImpl r4 = (androidx.compose.runtime.ComposerImpl) r4
            r4.reportAllMovableContent()
            androidx.compose.runtime.CompositionContext r5 = r0.parentContext
            androidx.compose.runtime.ControlledComposition r4 = r4.getComposition()
            r5.reportRemovedComposition$runtime_release(r4)
            goto Lc4
        Ldd:
            int r5 = r3.nodeCount(r1)
            goto L14e
        Le3:
            boolean r0 = r3.isNode(r1)
            if (r0 == 0) goto Leb
            goto L14e
        Leb:
            int r5 = r3.nodeCount(r1)
            goto L14e
        Lf1:
            boolean r4 = r3.containsMark(r1)
            if (r4 == 0) goto L143
            int r4 = r3.groupSize(r1)
            int r4 = r4 + r1
            int r7 = r1 + 1
            r8 = r6
        Lff:
            if (r7 >= r4) goto L13a
            boolean r9 = r3.isNode(r7)
            if (r9 == 0) goto L115
            androidx.compose.runtime.changelist.ComposerChangeListWriter r10 = r0.changeListWriter
            r10.endNodeMovement()
            androidx.compose.runtime.changelist.ComposerChangeListWriter r10 = r0.changeListWriter
            java.lang.Object r11 = r3.node(r7)
            r10.moveDown(r11)
        L115:
            if (r9 != 0) goto L11c
            if (r19 == 0) goto L11a
            goto L11c
        L11a:
            r10 = r6
            goto L11d
        L11c:
            r10 = r5
        L11d:
            if (r9 == 0) goto L121
            r11 = r6
            goto L123
        L121:
            int r11 = r2 + r8
        L123:
            int r10 = reportFreeMovableContent$reportGroup(r0, r7, r10, r11)
            int r8 = r8 + r10
            if (r9 == 0) goto L134
            androidx.compose.runtime.changelist.ComposerChangeListWriter r9 = r0.changeListWriter
            r9.endNodeMovement()
            androidx.compose.runtime.changelist.ComposerChangeListWriter r9 = r0.changeListWriter
            r9.moveUp()
        L134:
            int r9 = r3.groupSize(r7)
            int r7 = r7 + r9
            goto Lff
        L13a:
            boolean r0 = r3.isNode(r1)
            if (r0 == 0) goto L141
            goto L14e
        L141:
            r5 = r8
            goto L14e
        L143:
            boolean r0 = r3.isNode(r1)
            if (r0 == 0) goto L14a
            goto L14e
        L14a:
            int r5 = r3.nodeCount(r1)
        L14e:
            return r5
    }

    private final void skipGroup() {
            r2 = this;
            int r0 = r2.groupNodeCount
            androidx.compose.runtime.SlotReader r1 = r2.reader
            int r1 = r1.skipGroup()
            int r0 = r0 + r1
            r2.groupNodeCount = r0
            return
    }

    private final void skipReaderToGroupEnd() {
            r1 = this;
            androidx.compose.runtime.SlotReader r0 = r1.reader
            int r0 = r0.getParentNodes()
            r1.groupNodeCount = r0
            androidx.compose.runtime.SlotReader r0 = r1.reader
            r0.skipToGroupEnd()
            return
    }

    /* renamed from: start-BaiHCIY  reason: not valid java name */
    private final void m3300startBaiHCIY(int r14, java.lang.Object r15, int r16, java.lang.Object r17) {
            r13 = this;
            r0 = r13
            r2 = r14
            r1 = r15
            r3 = r16
            r4 = r17
            r13.validateNodeNotExpected()
            int r5 = r0.rGroupIndex
            r6 = 3
            if (r1 != 0) goto L45
            if (r4 == 0) goto L36
            r7 = 207(0xcf, float:2.9E-43)
            if (r2 != r7) goto L36
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            if (r7 != 0) goto L36
            int r7 = r17.hashCode()
            int r8 = r13.getCompoundKeyHash()
            int r8 = java.lang.Integer.rotateLeft(r8, r6)
            r7 = r7 ^ r8
            int r6 = java.lang.Integer.rotateLeft(r7, r6)
            r5 = r5 ^ r6
            r0.compoundKeyHash = r5
            goto L64
        L36:
            int r7 = r13.getCompoundKeyHash()
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r2
            int r6 = java.lang.Integer.rotateLeft(r7, r6)
            r5 = r5 ^ r6
            goto L62
        L45:
            boolean r5 = r1 instanceof java.lang.Enum
            if (r5 == 0) goto L51
            r5 = r1
            java.lang.Enum r5 = (java.lang.Enum) r5
            int r5 = r5.ordinal()
            goto L55
        L51:
            int r5 = r15.hashCode()
        L55:
            int r7 = r13.getCompoundKeyHash()
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r5 = r5 ^ r7
            int r5 = java.lang.Integer.rotateLeft(r5, r6)
        L62:
            r0.compoundKeyHash = r5
        L64:
            r5 = 1
            if (r1 != 0) goto L6c
            int r6 = r0.rGroupIndex
            int r6 = r6 + r5
            r0.rGroupIndex = r6
        L6c:
            androidx.compose.runtime.GroupKind$Companion r6 = androidx.compose.runtime.GroupKind.Companion
            int r6 = r6.m3310getGroupULZAiWs()
            r7 = 0
            if (r3 == r6) goto L77
            r8 = r5
            goto L78
        L77:
            r8 = r7
        L78:
            boolean r6 = r13.getInserting()
            r9 = -1
            r10 = 0
            if (r6 == 0) goto Le0
            androidx.compose.runtime.SlotReader r3 = r0.reader
            r3.beginEmpty()
            androidx.compose.runtime.SlotWriter r3 = r0.writer
            int r3 = r3.getCurrentGroup()
            if (r8 == 0) goto L99
            androidx.compose.runtime.SlotWriter r1 = r0.writer
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            r1.startNode(r14, r4)
            goto Lb6
        L99:
            if (r4 == 0) goto La9
            androidx.compose.runtime.SlotWriter r5 = r0.writer
            if (r1 != 0) goto La5
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
        La5:
            r5.startData(r14, r1, r4)
            goto Lb6
        La9:
            androidx.compose.runtime.SlotWriter r4 = r0.writer
            if (r1 != 0) goto Lb3
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
        Lb3:
            r4.startGroup(r14, r1)
        Lb6:
            androidx.compose.runtime.Pending r7 = r0.pending
            if (r7 == 0) goto Ldc
            androidx.compose.runtime.KeyInfo r11 = new androidx.compose.runtime.KeyInfo
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            int r5 = r13.insertedGroupVirtualIndex(r3)
            r6 = -1
            r9 = 0
            r1 = r11
            r2 = r14
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            int r1 = r0.nodeIndex
            int r2 = r7.getStartIndex()
            int r1 = r1 - r2
            r7.registerInsert(r11, r1)
            r7.recordUsed(r11)
        Ldc:
            r13.enterGroup(r8, r10)
            return
        Le0:
            androidx.compose.runtime.GroupKind$Companion r6 = androidx.compose.runtime.GroupKind.Companion
            int r6 = r6.m3311getNodeULZAiWs()
            if (r3 == r6) goto Le9
            goto Lef
        Le9:
            boolean r3 = r0.reusing
            if (r3 == 0) goto Lef
            r3 = r5
            goto Lf0
        Lef:
            r3 = r7
        Lf0:
            androidx.compose.runtime.Pending r6 = r0.pending
            if (r6 != 0) goto L11d
            androidx.compose.runtime.SlotReader r6 = r0.reader
            int r6 = r6.getGroupKey()
            if (r3 != 0) goto L10e
            if (r6 != r2) goto L10e
            androidx.compose.runtime.SlotReader r6 = r0.reader
            java.lang.Object r6 = r6.getGroupObjectKey()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r6)
            if (r6 == 0) goto L10e
            r13.startReaderGroup(r8, r4)
            goto L11d
        L10e:
            androidx.compose.runtime.Pending r6 = new androidx.compose.runtime.Pending
            androidx.compose.runtime.SlotReader r11 = r0.reader
            java.util.List r11 = r11.extractKeys()
            int r12 = r0.nodeIndex
            r6.<init>(r11, r12)
            r0.pending = r6
        L11d:
            androidx.compose.runtime.Pending r11 = r0.pending
            if (r11 == 0) goto L1df
            androidx.compose.runtime.KeyInfo r6 = r11.getNext(r14, r15)
            if (r3 != 0) goto L162
            if (r6 == 0) goto L162
            r11.recordUsed(r6)
            int r1 = r6.getLocation()
            int r2 = r11.nodePositionOf(r6)
            int r3 = r11.getStartIndex()
            int r2 = r2 + r3
            r0.nodeIndex = r2
            int r2 = r11.slotPositionOf(r6)
            int r3 = r11.getGroupIndex()
            int r3 = r2 - r3
            int r5 = r11.getGroupIndex()
            r11.registerMoveSlot(r2, r5)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r2 = r0.changeListWriter
            r2.moveReaderRelativeTo(r1)
            androidx.compose.runtime.SlotReader r2 = r0.reader
            r2.reposition(r1)
            if (r3 <= 0) goto L15d
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r0.changeListWriter
            r1.moveCurrentGroup(r3)
        L15d:
            r13.startReaderGroup(r8, r4)
            goto L1df
        L162:
            androidx.compose.runtime.SlotReader r3 = r0.reader
            r3.beginEmpty()
            r0.inserting = r5
            r0.providerCache = r10
            r13.ensureWriter()
            androidx.compose.runtime.SlotWriter r3 = r0.writer
            r3.beginInsert()
            androidx.compose.runtime.SlotWriter r3 = r0.writer
            int r3 = r3.getCurrentGroup()
            if (r8 == 0) goto L187
            androidx.compose.runtime.SlotWriter r1 = r0.writer
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            r1.startNode(r14, r4)
            goto L1a4
        L187:
            if (r4 == 0) goto L197
            androidx.compose.runtime.SlotWriter r5 = r0.writer
            if (r1 != 0) goto L193
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
        L193:
            r5.startData(r14, r1, r4)
            goto L1a4
        L197:
            androidx.compose.runtime.SlotWriter r4 = r0.writer
            if (r1 != 0) goto L1a1
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
        L1a1:
            r4.startGroup(r14, r1)
        L1a4:
            androidx.compose.runtime.SlotWriter r1 = r0.writer
            androidx.compose.runtime.Anchor r1 = r1.anchor(r3)
            r0.insertAnchor = r1
            androidx.compose.runtime.KeyInfo r10 = new androidx.compose.runtime.KeyInfo
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            int r5 = r13.insertedGroupVirtualIndex(r3)
            r6 = -1
            r9 = 0
            r1 = r10
            r2 = r14
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            int r1 = r0.nodeIndex
            int r2 = r11.getStartIndex()
            int r1 = r1 - r2
            r11.registerInsert(r10, r1)
            r11.recordUsed(r10)
            androidx.compose.runtime.Pending r10 = new androidx.compose.runtime.Pending
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            if (r8 == 0) goto L1da
            goto L1dc
        L1da:
            int r7 = r0.nodeIndex
        L1dc:
            r10.<init>(r1, r7)
        L1df:
            r13.enterGroup(r8, r10)
            return
    }

    private final void startGroup(int r3) {
            r2 = this;
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3310getGroupULZAiWs()
            r1 = 0
            r2.m3300startBaiHCIY(r3, r1, r0, r1)
            return
    }

    private final void startGroup(int r3, java.lang.Object r4) {
            r2 = this;
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3310getGroupULZAiWs()
            r1 = 0
            r2.m3300startBaiHCIY(r3, r4, r0, r1)
            return
    }

    private final void startReaderGroup(boolean r1, java.lang.Object r2) {
            r0 = this;
            if (r1 == 0) goto L8
            androidx.compose.runtime.SlotReader r1 = r0.reader
            r1.startNode()
            goto L1c
        L8:
            if (r2 == 0) goto L17
            androidx.compose.runtime.SlotReader r1 = r0.reader
            java.lang.Object r1 = r1.getGroupAux()
            if (r1 == r2) goto L17
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r0.changeListWriter
            r1.updateAuxData(r2)
        L17:
            androidx.compose.runtime.SlotReader r1 = r0.reader
            r1.startGroup()
        L1c:
            return
    }

    private final void startRoot() {
            r2 = this;
            r0 = 0
            r2.rGroupIndex = r0
            androidx.compose.runtime.SlotTable r0 = r2.slotTable
            androidx.compose.runtime.SlotReader r0 = r0.openReader()
            r2.reader = r0
            r0 = 100
            r2.startGroup(r0)
            androidx.compose.runtime.CompositionContext r0 = r2.parentContext
            r0.startComposing$runtime_release()
            androidx.compose.runtime.CompositionContext r0 = r2.parentContext
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r0.getCompositionLocalScope$runtime_release()
            r2.parentProvider = r0
            androidx.compose.runtime.IntStack r0 = r2.providersInvalidStack
            boolean r1 = r2.providersInvalid
            int r1 = androidx.compose.runtime.ComposerKt.access$asInt(r1)
            r0.push(r1)
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r2.parentProvider
            boolean r0 = r2.changed(r0)
            r2.providersInvalid = r0
            r0 = 0
            r2.providerCache = r0
            boolean r0 = r2.forceRecomposeScopes
            if (r0 != 0) goto L3f
            androidx.compose.runtime.CompositionContext r0 = r2.parentContext
            boolean r0 = r0.getCollectingParameterInformation$runtime_release()
            r2.forceRecomposeScopes = r0
        L3f:
            boolean r0 = r2.sourceMarkersEnabled
            if (r0 != 0) goto L4b
            androidx.compose.runtime.CompositionContext r0 = r2.parentContext
            boolean r0 = r0.getCollectingSourceInformation$runtime_release()
            r2.sourceMarkersEnabled = r0
        L4b:
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r2.parentProvider
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.runtime.tooling.InspectionTablesKt.getLocalInspectionTables()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.runtime.CompositionLocalMapKt.read(r0, r1)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L65
            androidx.compose.runtime.SlotTable r1 = r2.slotTable
            r0.add(r1)
            androidx.compose.runtime.CompositionContext r1 = r2.parentContext
            r1.recordInspectionTable$runtime_release(r0)
        L65:
            androidx.compose.runtime.CompositionContext r0 = r2.parentContext
            int r0 = r0.getCompoundHashKey$runtime_release()
            r2.startGroup(r0)
            return
    }

    private final void updateCompoundKeyWhenWeEnterGroup(int r2, int r3, java.lang.Object r4, java.lang.Object r5) {
            r1 = this;
            r0 = 3
            if (r4 != 0) goto L3b
            if (r5 == 0) goto L2a
            r4 = 207(0xcf, float:2.9E-43)
            if (r2 != r4) goto L2a
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r4 != 0) goto L2a
            int r2 = r5.hashCode()
            int r4 = r1.getCompoundKeyHash()
            int r4 = java.lang.Integer.rotateLeft(r4, r0)
            r2 = r2 ^ r4
            int r2 = java.lang.Integer.rotateLeft(r2, r0)
            r2 = r2 ^ r3
            r1.compoundKeyHash = r2
            goto L68
        L2a:
            int r4 = r1.getCompoundKeyHash()
            int r4 = java.lang.Integer.rotateLeft(r4, r0)
            r2 = r2 ^ r4
            int r2 = java.lang.Integer.rotateLeft(r2, r0)
            r2 = r2 ^ r3
            r1.compoundKeyHash = r2
            goto L68
        L3b:
            boolean r2 = r4 instanceof java.lang.Enum
            if (r2 == 0) goto L55
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r2 = r4.ordinal()
            int r3 = r1.getCompoundKeyHash()
            int r3 = java.lang.Integer.rotateLeft(r3, r0)
            r2 = r2 ^ r3
            int r2 = java.lang.Integer.rotateLeft(r2, r0)
            r1.compoundKeyHash = r2
            goto L68
        L55:
            int r2 = r4.hashCode()
            int r3 = r1.getCompoundKeyHash()
            int r3 = java.lang.Integer.rotateLeft(r3, r0)
            r2 = r2 ^ r3
            int r2 = java.lang.Integer.rotateLeft(r2, r0)
            r1.compoundKeyHash = r2
        L68:
            return
    }

    private final void updateCompoundKeyWhenWeEnterGroupKeyHash(int r3, int r4) {
            r2 = this;
            int r0 = r2.getCompoundKeyHash()
            r1 = 3
            int r0 = java.lang.Integer.rotateLeft(r0, r1)
            r3 = r3 ^ r0
            int r3 = java.lang.Integer.rotateLeft(r3, r1)
            r3 = r3 ^ r4
            r2.compoundKeyHash = r3
            return
    }

    private final void updateCompoundKeyWhenWeExitGroup(int r2, int r3, java.lang.Object r4, java.lang.Object r5) {
            r1 = this;
            r0 = 3
            if (r4 != 0) goto L43
            if (r5 == 0) goto L2e
            r4 = 207(0xcf, float:2.9E-43)
            if (r2 != r4) goto L2e
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)
            if (r4 != 0) goto L2e
            int r2 = r5.hashCode()
            int r4 = r1.getCompoundKeyHash()
            r3 = r3 ^ r4
            int r3 = java.lang.Integer.rotateRight(r3, r0)
            int r2 = java.lang.Integer.hashCode(r2)
            r2 = r2 ^ r3
            int r2 = java.lang.Integer.rotateRight(r2, r0)
            r1.compoundKeyHash = r2
            goto L78
        L2e:
            int r4 = r1.getCompoundKeyHash()
            r3 = r3 ^ r4
            int r3 = java.lang.Integer.rotateRight(r3, r0)
            int r2 = java.lang.Integer.hashCode(r2)
            r2 = r2 ^ r3
            int r2 = java.lang.Integer.rotateRight(r2, r0)
            r1.compoundKeyHash = r2
            goto L78
        L43:
            boolean r2 = r4 instanceof java.lang.Enum
            if (r2 == 0) goto L61
            java.lang.Enum r4 = (java.lang.Enum) r4
            int r2 = r4.ordinal()
            int r3 = r1.getCompoundKeyHash()
            int r3 = java.lang.Integer.rotateRight(r3, r0)
            int r2 = java.lang.Integer.hashCode(r2)
            r2 = r2 ^ r3
            int r2 = java.lang.Integer.rotateRight(r2, r0)
            r1.compoundKeyHash = r2
            goto L78
        L61:
            int r2 = r4.hashCode()
            int r3 = r1.getCompoundKeyHash()
            int r3 = java.lang.Integer.rotateRight(r3, r0)
            int r2 = java.lang.Integer.hashCode(r2)
            r2 = r2 ^ r3
            int r2 = java.lang.Integer.rotateRight(r2, r0)
            r1.compoundKeyHash = r2
        L78:
            return
    }

    private final void updateCompoundKeyWhenWeExitGroupKeyHash(int r2, int r3) {
            r1 = this;
            int r0 = r1.getCompoundKeyHash()
            r3 = r3 ^ r0
            r0 = 3
            int r3 = java.lang.Integer.rotateRight(r3, r0)
            int r2 = java.lang.Integer.hashCode(r2)
            r2 = r2 ^ r3
            int r2 = java.lang.Integer.rotateRight(r2, r0)
            r1.compoundKeyHash = r2
            return
    }

    private final void updateNodeCount(int r8, int r9) {
            r7 = this;
            int r0 = r7.updatedNodeCount(r8)
            if (r0 == r9) goto L39
            if (r8 >= 0) goto L1d
            androidx.collection.MutableIntIntMap r0 = r7.nodeCountVirtualOverrides
            if (r0 != 0) goto L19
            r0 = r7
            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
            androidx.collection.MutableIntIntMap r0 = new androidx.collection.MutableIntIntMap
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r7.nodeCountVirtualOverrides = r0
        L19:
            r0.set(r8, r9)
            goto L39
        L1d:
            int[] r0 = r7.nodeCountOverrides
            if (r0 != 0) goto L37
            r0 = r7
            androidx.compose.runtime.ComposerImpl r0 = (androidx.compose.runtime.ComposerImpl) r0
            androidx.compose.runtime.SlotReader r0 = r7.reader
            int r0 = r0.getSize()
            int[] r0 = new int[r0]
            r5 = 6
            r6 = 0
            r2 = -1
            r3 = 0
            r4 = 0
            r1 = r0
            kotlin.collections.ArraysKt.fill$default(r1, r2, r3, r4, r5, r6)
            r7.nodeCountOverrides = r0
        L37:
            r0[r8] = r9
        L39:
            return
    }

    private final void updateNodeCountOverrides(int r6, int r7) {
            r5 = this;
            int r0 = r5.updatedNodeCount(r6)
            if (r0 == r7) goto L4c
            int r7 = r7 - r0
            androidx.compose.runtime.Stack<androidx.compose.runtime.Pending> r0 = r5.pendingStack
            int r0 = r0.getSize()
            int r0 = r0 + (-1)
        Lf:
            r1 = -1
            if (r6 == r1) goto L4c
            int r2 = r5.updatedNodeCount(r6)
            int r2 = r2 + r7
            r5.updateNodeCount(r6, r2)
            r3 = r0
        L1b:
            if (r1 >= r3) goto L34
            androidx.compose.runtime.Stack<androidx.compose.runtime.Pending> r4 = r5.pendingStack
            java.lang.Object r4 = r4.peek(r3)
            androidx.compose.runtime.Pending r4 = (androidx.compose.runtime.Pending) r4
            if (r4 == 0) goto L31
            boolean r4 = r4.updateNodeCount(r6, r2)
            if (r4 == 0) goto L31
            int r3 = r3 + (-1)
            r0 = r3
            goto L34
        L31:
            int r3 = r3 + (-1)
            goto L1b
        L34:
            if (r6 >= 0) goto L3d
            androidx.compose.runtime.SlotReader r6 = r5.reader
            int r6 = r6.getParent()
            goto Lf
        L3d:
            androidx.compose.runtime.SlotReader r1 = r5.reader
            boolean r1 = r1.isNode(r6)
            if (r1 != 0) goto L4c
            androidx.compose.runtime.SlotReader r1 = r5.reader
            int r6 = r1.parent(r6)
            goto Lf
        L4c:
            return
    }

    private final androidx.compose.runtime.PersistentCompositionLocalMap updateProviderMapGroup(androidx.compose.runtime.PersistentCompositionLocalMap r3, androidx.compose.runtime.PersistentCompositionLocalMap r4) {
            r2 = this;
            androidx.compose.runtime.PersistentCompositionLocalMap$Builder r3 = r3.builder()
            r0 = r3
            java.util.Map r0 = (java.util.Map) r0
            r1 = r4
            java.util.Map r1 = (java.util.Map) r1
            r0.putAll(r1)
            androidx.compose.runtime.PersistentCompositionLocalMap r3 = r3.build()
            r0 = 204(0xcc, float:2.86E-43)
            java.lang.Object r1 = androidx.compose.runtime.ComposerKt.getProviderMaps()
            r2.startGroup(r0, r1)
            r2.updateSlot(r3)
            r2.updateSlot(r4)
            r2.endGroup()
            return r3
    }

    private final void updateSlot(java.lang.Object r1) {
            r0 = this;
            r0.nextSlot()
            r0.updateValue(r1)
            return
    }

    private final int updatedNodeCount(int r4) {
            r3 = this;
            if (r4 >= 0) goto L13
            androidx.collection.MutableIntIntMap r0 = r3.nodeCountVirtualOverrides
            r1 = 0
            if (r0 == 0) goto L12
            boolean r2 = r0.contains(r4)
            if (r2 == 0) goto L12
            int r4 = r0.get(r4)
            r1 = r4
        L12:
            return r1
        L13:
            int[] r0 = r3.nodeCountOverrides
            if (r0 == 0) goto L1c
            r0 = r0[r4]
            if (r0 < 0) goto L1c
            return r0
        L1c:
            androidx.compose.runtime.SlotReader r0 = r3.reader
            int r4 = r0.nodeCount(r4)
            return r4
    }

    private final void validateNodeExpected() {
            r1 = this;
            boolean r0 = r1.nodeExpected
            if (r0 != 0) goto L9
            java.lang.String r0 = "A call to createNode(), emitNode() or useNode() expected was not expected"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L9:
            r0 = 0
            r1.nodeExpected = r0
            return
    }

    private final void validateNodeNotExpected() {
            r1 = this;
            boolean r0 = r1.nodeExpected
            if (r0 == 0) goto L9
            java.lang.String r0 = "A call to createNode(), emitNode() or useNode() expected"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L9:
            return
    }

    private final <R> R withReader(androidx.compose.runtime.SlotReader r5, kotlin.jvm.functions.Function0<? extends R> r6) {
            r4 = this;
            androidx.compose.runtime.SlotReader r0 = r4.getReader$runtime_release()
            int[] r1 = access$getNodeCountOverrides$p(r4)
            androidx.compose.runtime.collection.IntMap r2 = access$getProviderUpdates$p(r4)
            r3 = 0
            access$setNodeCountOverrides$p(r4, r3)
            access$setProviderUpdates$p(r4, r3)
            r3 = 1
            r4.setReader$runtime_release(r5)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r5 = r6.invoke()     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            r4.setReader$runtime_release(r0)
            access$setNodeCountOverrides$p(r4, r1)
            access$setProviderUpdates$p(r4, r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return r5
        L2b:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            r4.setReader$runtime_release(r0)
            access$setNodeCountOverrides$p(r4, r1)
            access$setProviderUpdates$p(r4, r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r5
    }

    @Override // androidx.compose.runtime.Composer
    public <V, T> void apply(V r2, kotlin.jvm.functions.Function2<? super T, ? super V, kotlin.Unit> r3) {
            r1 = this;
            boolean r0 = r1.getInserting()
            if (r0 == 0) goto Lc
            androidx.compose.runtime.changelist.FixupList r0 = r1.insertFixups
            r0.updateNode(r2, r3)
            goto L11
        Lc:
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r1.changeListWriter
            r0.updateNode(r2, r3)
        L11:
            return
    }

    @Override // androidx.compose.runtime.Composer
    public androidx.compose.runtime.CompositionContext buildContext() {
            r9 = this;
            r0 = 206(0xce, float:2.89E-43)
            java.lang.Object r1 = androidx.compose.runtime.ComposerKt.getReference()
            r9.startGroup(r0, r1)
            boolean r0 = r9.getInserting()
            r1 = 0
            if (r0 == 0) goto L17
            androidx.compose.runtime.SlotWriter r0 = r9.writer
            r2 = 0
            r3 = 1
            androidx.compose.runtime.SlotWriter.markGroup$default(r0, r2, r3, r1)
        L17:
            java.lang.Object r0 = r9.nextSlot()
            boolean r2 = r0 instanceof androidx.compose.runtime.ComposerImpl.CompositionContextHolder
            if (r2 == 0) goto L22
            androidx.compose.runtime.ComposerImpl$CompositionContextHolder r0 = (androidx.compose.runtime.ComposerImpl.CompositionContextHolder) r0
            goto L23
        L22:
            r0 = r1
        L23:
            if (r0 != 0) goto L4f
            androidx.compose.runtime.ComposerImpl$CompositionContextHolder r0 = new androidx.compose.runtime.ComposerImpl$CompositionContextHolder
            androidx.compose.runtime.ComposerImpl$CompositionContextImpl r8 = new androidx.compose.runtime.ComposerImpl$CompositionContextImpl
            int r4 = r9.getCompoundKeyHash()
            boolean r5 = r9.forceRecomposeScopes
            boolean r6 = r9.sourceMarkersEnabled
            androidx.compose.runtime.ControlledComposition r2 = r9.getComposition()
            boolean r3 = r2 instanceof androidx.compose.runtime.CompositionImpl
            if (r3 == 0) goto L3c
            androidx.compose.runtime.CompositionImpl r2 = (androidx.compose.runtime.CompositionImpl) r2
            goto L3d
        L3c:
            r2 = r1
        L3d:
            if (r2 == 0) goto L43
            androidx.compose.runtime.CompositionObserverHolder r1 = r2.getObserverHolder$runtime_release()
        L43:
            r7 = r1
            r2 = r8
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            r0.<init>(r8)
            r9.updateValue(r0)
        L4f:
            androidx.compose.runtime.ComposerImpl$CompositionContextImpl r1 = r0.getRef()
            androidx.compose.runtime.PersistentCompositionLocalMap r2 = r9.currentCompositionLocalScope()
            r1.updateCompositionLocalScope(r2)
            r9.endGroup()
            androidx.compose.runtime.ComposerImpl$CompositionContextImpl r0 = r0.getRef()
            androidx.compose.runtime.CompositionContext r0 = (androidx.compose.runtime.CompositionContext) r0
            return r0
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public final <T> T cache(boolean r3, kotlin.jvm.functions.Function0<? extends T> r4) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlotForCache()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 == r1) goto Le
            if (r3 == 0) goto L15
        Le:
            java.lang.Object r0 = r4.invoke()
            r2.updateCachedValue(r0)
        L15:
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(byte r3) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlot()
            boolean r1 = r0 instanceof java.lang.Byte
            if (r1 == 0) goto L12
            java.lang.Number r0 = (java.lang.Number) r0
            byte r0 = r0.byteValue()
            if (r3 != r0) goto L12
            r3 = 0
            return r3
        L12:
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r2.updateValue(r3)
            r3 = 1
            return r3
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(char r3) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlot()
            boolean r1 = r0 instanceof java.lang.Character
            if (r1 == 0) goto L12
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            if (r3 != r0) goto L12
            r3 = 0
            return r3
        L12:
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            r2.updateValue(r3)
            r3 = 1
            return r3
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(double r3) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlot()
            boolean r1 = r0 instanceof java.lang.Double
            if (r1 == 0) goto L14
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            r3 = 0
            return r3
        L14:
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r2.updateValue(r3)
            r3 = 1
            return r3
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(float r3) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlot()
            boolean r1 = r0 instanceof java.lang.Float
            if (r1 == 0) goto L14
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            r3 = 0
            return r3
        L14:
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r2.updateValue(r3)
            r3 = 1
            return r3
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(int r3) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlot()
            boolean r1 = r0 instanceof java.lang.Integer
            if (r1 == 0) goto L12
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r3 != r0) goto L12
            r3 = 0
            return r3
        L12:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.updateValue(r3)
            r3 = 1
            return r3
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(long r3) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlot()
            boolean r1 = r0 instanceof java.lang.Long
            if (r1 == 0) goto L14
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            r3 = 0
            return r3
        L14:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.updateValue(r3)
            r3 = 1
            return r3
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.nextSlot()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Lf
            r1.updateValue(r2)
            r2 = 1
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(short r3) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlot()
            boolean r1 = r0 instanceof java.lang.Short
            if (r1 == 0) goto L12
            java.lang.Number r0 = (java.lang.Number) r0
            short r0 = r0.shortValue()
            if (r3 != r0) goto L12
            r3 = 0
            return r3
        L12:
            java.lang.Short r3 = java.lang.Short.valueOf(r3)
            r2.updateValue(r3)
            r3 = 1
            return r3
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changed(boolean r3) {
            r2 = this;
            java.lang.Object r0 = r2.nextSlot()
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L12
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r3 != r0) goto L12
            r3 = 0
            return r3
        L12:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.updateValue(r3)
            r3 = 1
            return r3
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public boolean changedInstance(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.nextSlot()
            if (r0 == r2) goto Lb
            r1.updateValue(r2)
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
    }

    public final void changesApplied$runtime_release() {
            r1 = this;
            r0 = 0
            r1.providerUpdates = r0
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void collectParameterInformation() {
            r1 = this;
            r0 = 1
            r1.forceRecomposeScopes = r0
            r1.sourceMarkersEnabled = r0
            androidx.compose.runtime.SlotTable r0 = r1.slotTable
            r0.collectSourceInformation()
            androidx.compose.runtime.SlotTable r0 = r1.insertTable
            r0.collectSourceInformation()
            androidx.compose.runtime.SlotWriter r0 = r1.writer
            r0.updateToTableMaps()
            return
    }

    public final void composeContent$runtime_release(androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changes
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r0 = "Expected applyChanges() to have been called"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Ld:
            r1.doCompose(r2, r3)
            return
    }

    @Override // androidx.compose.runtime.Composer
    public <T> T consume(androidx.compose.runtime.CompositionLocal<T> r2) {
            r1 = this;
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r1.currentCompositionLocalScope()
            java.lang.Object r2 = androidx.compose.runtime.CompositionLocalMapKt.read(r0, r2)
            return r2
    }

    @Override // androidx.compose.runtime.Composer
    public <T> void createNode(kotlin.jvm.functions.Function0<? extends T> r4) {
            r3 = this;
            r3.validateNodeExpected()
            boolean r0 = r3.getInserting()
            if (r0 != 0) goto Le
            java.lang.String r0 = "createNode() can only be called when inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Le:
            androidx.compose.runtime.IntStack r0 = r3.parentStateStack
            int r0 = r0.peek()
            androidx.compose.runtime.SlotWriter r1 = r3.writer
            int r2 = r1.getParent()
            androidx.compose.runtime.Anchor r1 = r1.anchor(r2)
            int r2 = r3.groupNodeCount
            int r2 = r2 + 1
            r3.groupNodeCount = r2
            androidx.compose.runtime.changelist.FixupList r2 = r3.insertFixups
            r2.createAndInsertNode(r4, r0, r1)
            return
    }

    public final void deactivate$runtime_release() {
            r1 = this;
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r0 = r1.invalidateStack
            r0.clear()
            java.util.List<androidx.compose.runtime.Invalidation> r0 = r1.invalidations
            r0.clear()
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changes
            r0.clear()
            r0 = 0
            r1.providerUpdates = r0
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void deactivateToEndGroup(boolean r3) {
            r2 = this;
            int r0 = r2.groupNodeCount
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 != 0) goto Le
            java.lang.String r0 = "No nodes can be emitted before calling dactivateToEndGroup"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Le:
            boolean r0 = r2.getInserting()
            if (r0 != 0) goto L35
            if (r3 != 0) goto L1a
            r2.skipReaderToGroupEnd()
            return
        L1a:
            androidx.compose.runtime.SlotReader r3 = r2.reader
            int r3 = r3.getCurrentGroup()
            androidx.compose.runtime.SlotReader r0 = r2.reader
            int r0 = r0.getCurrentEnd()
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r2.changeListWriter
            r1.deactivateCurrentGroup()
            java.util.List<androidx.compose.runtime.Invalidation> r1 = r2.invalidations
            androidx.compose.runtime.ComposerKt.access$removeRange(r1, r3, r0)
            androidx.compose.runtime.SlotReader r3 = r2.reader
            r3.skipToGroupEnd()
        L35:
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void disableReusing() {
            r1 = this;
            r0 = 0
            r1.reusing = r0
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void disableSourceInformation() {
            r1 = this;
            r0 = 0
            r1.sourceMarkersEnabled = r0
            return
    }

    public final void dispose$runtime_release() {
            r3 = this;
            java.lang.String r0 = "Compose:Composer.dispose"
            androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
            java.lang.Object r0 = r1.beginSection(r0)
            androidx.compose.runtime.CompositionContext r1 = r3.parentContext     // Catch: java.lang.Throwable -> L25
            r2 = r3
            androidx.compose.runtime.Composer r2 = (androidx.compose.runtime.Composer) r2     // Catch: java.lang.Throwable -> L25
            r1.unregisterComposer$runtime_release(r2)     // Catch: java.lang.Throwable -> L25
            r3.deactivate$runtime_release()     // Catch: java.lang.Throwable -> L25
            androidx.compose.runtime.Applier r1 = r3.getApplier()     // Catch: java.lang.Throwable -> L25
            r1.clear()     // Catch: java.lang.Throwable -> L25
            r1 = 1
            r3.isDisposed = r1     // Catch: java.lang.Throwable -> L25
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L25
            androidx.compose.runtime.Trace r1 = androidx.compose.runtime.Trace.INSTANCE
            r1.endSection(r0)
            return
        L25:
            r1 = move-exception
            androidx.compose.runtime.Trace r2 = androidx.compose.runtime.Trace.INSTANCE
            r2.endSection(r0)
            throw r1
    }

    @Override // androidx.compose.runtime.Composer
    public void enableReusing() {
            r1 = this;
            int r0 = r1.reusingGroup
            if (r0 < 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            r1.reusing = r0
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void endDefaults() {
            r2 = this;
            r2.endGroup()
            androidx.compose.runtime.RecomposeScopeImpl r0 = r2.getCurrentRecomposeScope$runtime_release()
            if (r0 == 0) goto L13
            boolean r1 = r0.getUsed()
            if (r1 == 0) goto L13
            r1 = 1
            r0.setDefaultsInScope(r1)
        L13:
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void endMovableGroup() {
            r0 = this;
            r0.endGroup()
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void endNode() {
            r1 = this;
            r0 = 1
            r1.end(r0)
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void endProvider() {
            r1 = this;
            r1.endGroup()
            r1.endGroup()
            androidx.compose.runtime.IntStack r0 = r1.providersInvalidStack
            int r0 = r0.pop()
            boolean r0 = androidx.compose.runtime.ComposerKt.access$asBool(r0)
            r1.providersInvalid = r0
            r0 = 0
            r1.providerCache = r0
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void endProviders() {
            r1 = this;
            r1.endGroup()
            r1.endGroup()
            androidx.compose.runtime.IntStack r0 = r1.providersInvalidStack
            int r0 = r0.pop()
            boolean r0 = androidx.compose.runtime.ComposerKt.access$asBool(r0)
            r1.providersInvalid = r0
            r0 = 0
            r1.providerCache = r0
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void endReplaceGroup() {
            r0 = this;
            r0.endGroup()
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void endReplaceableGroup() {
            r0 = this;
            r0.endGroup()
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public androidx.compose.runtime.ScopeUpdateScope endRestartGroup() {
            r6 = this;
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r0 = r6.invalidateStack
            boolean r0 = r0.isNotEmpty()
            r1 = 0
            if (r0 == 0) goto L12
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r0 = r6.invalidateStack
            java.lang.Object r0 = r0.pop()
            androidx.compose.runtime.RecomposeScopeImpl r0 = (androidx.compose.runtime.RecomposeScopeImpl) r0
            goto L13
        L12:
            r0 = r1
        L13:
            r2 = 0
            if (r0 != 0) goto L17
            goto L1a
        L17:
            r0.setRequiresRecompose(r2)
        L1a:
            if (r0 == 0) goto L2f
            int r3 = r6.compositionToken
            kotlin.jvm.functions.Function1 r3 = r0.end(r3)
            if (r3 == 0) goto L2f
            androidx.compose.runtime.changelist.ComposerChangeListWriter r4 = r6.changeListWriter
            androidx.compose.runtime.ControlledComposition r5 = r6.getComposition()
            androidx.compose.runtime.Composition r5 = (androidx.compose.runtime.Composition) r5
            r4.endCompositionScope(r3, r5)
        L2f:
            if (r0 == 0) goto L69
            boolean r3 = r0.getSkipped$runtime_release()
            if (r3 != 0) goto L69
            boolean r3 = r0.getUsed()
            if (r3 != 0) goto L41
            boolean r3 = r6.forceRecomposeScopes
            if (r3 == 0) goto L69
        L41:
            androidx.compose.runtime.Anchor r1 = r0.getAnchor()
            if (r1 != 0) goto L65
            boolean r1 = r6.getInserting()
            if (r1 == 0) goto L58
            androidx.compose.runtime.SlotWriter r1 = r6.writer
            int r3 = r1.getParent()
            androidx.compose.runtime.Anchor r1 = r1.anchor(r3)
            goto L62
        L58:
            androidx.compose.runtime.SlotReader r1 = r6.reader
            int r3 = r1.getParent()
            androidx.compose.runtime.Anchor r1 = r1.anchor(r3)
        L62:
            r0.setAnchor(r1)
        L65:
            r0.setDefaultsInvalid(r2)
            r1 = r0
        L69:
            r6.end(r2)
            androidx.compose.runtime.ScopeUpdateScope r1 = (androidx.compose.runtime.ScopeUpdateScope) r1
            return r1
    }

    @Override // androidx.compose.runtime.Composer
    public void endReusableGroup() {
            r3 = this;
            boolean r0 = r3.reusing
            r1 = 0
            if (r0 == 0) goto L14
            androidx.compose.runtime.SlotReader r0 = r3.reader
            int r0 = r0.getParent()
            int r2 = r3.reusingGroup
            if (r0 != r2) goto L14
            r0 = -1
            r3.reusingGroup = r0
            r3.reusing = r1
        L14:
            r3.end(r1)
            return
    }

    public final void endReuseFromRoot() {
            r3 = this;
            boolean r0 = r3.isComposing
            r1 = 0
            if (r0 != 0) goto Ld
            int r0 = r3.reusingGroup
            r2 = 100
            if (r0 != r2) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = r1
        Le:
            if (r0 != 0) goto L15
            java.lang.String r0 = "Cannot disable reuse from root if it was caused by other groups"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L15:
            r0 = -1
            r3.reusingGroup = r0
            r3.reusing = r1
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void endToMarker(int r3) {
            r2 = this;
            if (r3 >= 0) goto L13
            int r3 = -r3
            androidx.compose.runtime.SlotWriter r0 = r2.writer
        L5:
            int r1 = r0.getParent()
            if (r1 <= r3) goto L3d
            boolean r1 = r0.isNode(r1)
            r2.end(r1)
            goto L5
        L13:
            boolean r0 = r2.getInserting()
            if (r0 == 0) goto L2d
            androidx.compose.runtime.SlotWriter r0 = r2.writer
        L1b:
            boolean r1 = r2.getInserting()
            if (r1 == 0) goto L2d
            int r1 = r0.getParent()
            boolean r1 = r0.isNode(r1)
            r2.end(r1)
            goto L1b
        L2d:
            androidx.compose.runtime.SlotReader r0 = r2.reader
        L2f:
            int r1 = r0.getParent()
            if (r1 <= r3) goto L3d
            boolean r1 = r0.isNode(r1)
            r2.end(r1)
            goto L2f
        L3d:
            return
    }

    public final boolean forceRecomposeScopes$runtime_release() {
            r1 = this;
            boolean r0 = r1.forceRecomposeScopes
            if (r0 != 0) goto La
            r0 = 1
            r1.forceRecomposeScopes = r0
            r1.forciblyRecompose = r0
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public androidx.compose.runtime.Applier<?> getApplier() {
            r1 = this;
            androidx.compose.runtime.Applier<?> r0 = r1.applier
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public kotlin.coroutines.CoroutineContext getApplyCoroutineContext() {
            r1 = this;
            androidx.compose.runtime.CompositionContext r0 = r1.parentContext
            kotlin.coroutines.CoroutineContext r0 = r0.getEffectCoroutineContext()
            return r0
    }

    public final boolean getAreChildrenComposing$runtime_release() {
            r1 = this;
            int r0 = r1.childrenComposing
            if (r0 <= 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final int getChangeCount$runtime_release() {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changes
            int r0 = r0.getSize()
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public androidx.compose.runtime.ControlledComposition getComposition() {
            r1 = this;
            androidx.compose.runtime.ControlledComposition r0 = r1.composition
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public androidx.compose.runtime.tooling.CompositionData getCompositionData() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.slotTable
            androidx.compose.runtime.tooling.CompositionData r0 = (androidx.compose.runtime.tooling.CompositionData) r0
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public int getCompoundKeyHash() {
            r1 = this;
            int r0 = r1.compoundKeyHash
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public androidx.compose.runtime.CompositionLocalMap getCurrentCompositionLocalMap() {
            r1 = this;
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r1.currentCompositionLocalScope()
            androidx.compose.runtime.CompositionLocalMap r0 = (androidx.compose.runtime.CompositionLocalMap) r0
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public int getCurrentMarker() {
            r1 = this;
            boolean r0 = r1.getInserting()
            if (r0 == 0) goto Le
            androidx.compose.runtime.SlotWriter r0 = r1.writer
            int r0 = r0.getParent()
            int r0 = -r0
            goto L14
        Le:
            androidx.compose.runtime.SlotReader r0 = r1.reader
            int r0 = r0.getParent()
        L14:
            return r0
    }

    public final androidx.compose.runtime.RecomposeScopeImpl getCurrentRecomposeScope$runtime_release() {
            r2 = this;
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r0 = r2.invalidateStack
            int r1 = r2.childrenComposing
            if (r1 != 0) goto L13
            boolean r1 = r0.isNotEmpty()
            if (r1 == 0) goto L13
            java.lang.Object r0 = r0.peek()
            androidx.compose.runtime.RecomposeScopeImpl r0 = (androidx.compose.runtime.RecomposeScopeImpl) r0
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public boolean getDefaultsInvalid() {
            r2 = this;
            boolean r0 = r2.getSkipping()
            r1 = 1
            if (r0 == 0) goto L19
            boolean r0 = r2.providersInvalid
            if (r0 != 0) goto L19
            androidx.compose.runtime.RecomposeScopeImpl r0 = r2.getCurrentRecomposeScope$runtime_release()
            if (r0 == 0) goto L18
            boolean r0 = r0.getDefaultsInvalid()
            if (r0 != r1) goto L18
            goto L19
        L18:
            r1 = 0
        L19:
            return r1
    }

    public final androidx.compose.runtime.changelist.ChangeList getDeferredChanges$runtime_release() {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.deferredChanges
            return r0
    }

    public final boolean getHasInvalidations() {
            r1 = this;
            java.util.List<androidx.compose.runtime.Invalidation> r0 = r1.invalidations
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public final boolean getHasPendingChanges$runtime_release() {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changes
            boolean r0 = r0.isNotEmpty()
            return r0
    }

    public final androidx.compose.runtime.SlotTable getInsertTable$runtime_release() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.insertTable
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public boolean getInserting() {
            r1 = this;
            boolean r0 = r1.inserting
            return r0
    }

    public final androidx.compose.runtime.SlotReader getReader$runtime_release() {
            r1 = this;
            androidx.compose.runtime.SlotReader r0 = r1.reader
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public androidx.compose.runtime.RecomposeScope getRecomposeScope() {
            r1 = this;
            androidx.compose.runtime.RecomposeScopeImpl r0 = r1.getCurrentRecomposeScope$runtime_release()
            androidx.compose.runtime.RecomposeScope r0 = (androidx.compose.runtime.RecomposeScope) r0
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public java.lang.Object getRecomposeScopeIdentity() {
            r1 = this;
            androidx.compose.runtime.RecomposeScopeImpl r0 = r1.getCurrentRecomposeScope$runtime_release()
            if (r0 == 0) goto Lb
            androidx.compose.runtime.Anchor r0 = r0.getAnchor()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public boolean getSkipping() {
            r1 = this;
            boolean r0 = r1.getInserting()
            if (r0 != 0) goto L20
            boolean r0 = r1.reusing
            if (r0 != 0) goto L20
            boolean r0 = r1.providersInvalid
            if (r0 != 0) goto L20
            androidx.compose.runtime.RecomposeScopeImpl r0 = r1.getCurrentRecomposeScope$runtime_release()
            if (r0 == 0) goto L20
            boolean r0 = r0.getRequiresRecompose()
            if (r0 != 0) goto L20
            boolean r0 = r1.forciblyRecompose
            if (r0 != 0) goto L20
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    public void insertMovableContent(androidx.compose.runtime.MovableContent<?> r3, java.lang.Object r4) {
            r2 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r2.currentCompositionLocalScope()
            r1 = 0
            r2.invokeMovableContentLambda(r3, r0, r4, r1)
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void insertMovableContentReferences(java.util.List<kotlin.Pair<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentStateReference>> r1) {
            r0 = this;
            r0.insertMovableContentGuarded(r1)     // Catch: java.lang.Throwable -> L7
            r0.cleanUpCompose()
            return
        L7:
            r1 = move-exception
            r0.abortRoot()
            throw r1
    }

    public final boolean isComposing$runtime_release() {
            r1 = this;
            boolean r0 = r1.isComposing
            return r0
    }

    public final boolean isDisposed$runtime_release() {
            r1 = this;
            boolean r0 = r1.isDisposed
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public java.lang.Object joinKey(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            androidx.compose.runtime.SlotReader r0 = r1.reader
            java.lang.Object r0 = r0.getGroupObjectKey()
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.access$getKey(r0, r2, r3)
            if (r0 != 0) goto L11
            androidx.compose.runtime.JoinedKey r0 = new androidx.compose.runtime.JoinedKey
            r0.<init>(r2, r3)
        L11:
            return r0
    }

    public final java.lang.Object nextSlot() {
            r2 = this;
            boolean r0 = r2.getInserting()
            if (r0 == 0) goto L10
            r2.validateNodeNotExpected()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            goto L24
        L10:
            androidx.compose.runtime.SlotReader r0 = r2.reader
            java.lang.Object r0 = r0.next()
            boolean r1 = r2.reusing
            if (r1 == 0) goto L24
            boolean r1 = r0 instanceof androidx.compose.runtime.ReusableRememberObserver
            if (r1 != 0) goto L24
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
        L24:
            return r0
    }

    public final java.lang.Object nextSlotForCache() {
            r2 = this;
            boolean r0 = r2.getInserting()
            if (r0 == 0) goto L10
            r2.validateNodeNotExpected()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            goto L2f
        L10:
            androidx.compose.runtime.SlotReader r0 = r2.reader
            java.lang.Object r0 = r0.next()
            boolean r1 = r2.reusing
            if (r1 == 0) goto L25
            boolean r1 = r0 instanceof androidx.compose.runtime.ReusableRememberObserver
            if (r1 != 0) goto L25
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            goto L2f
        L25:
            boolean r1 = r0 instanceof androidx.compose.runtime.RememberObserverHolder
            if (r1 == 0) goto L2f
            androidx.compose.runtime.RememberObserverHolder r0 = (androidx.compose.runtime.RememberObserverHolder) r0
            androidx.compose.runtime.RememberObserver r0 = r0.getWrapped()
        L2f:
            return r0
    }

    public final int parentKey$runtime_release() {
            r2 = this;
            boolean r0 = r2.getInserting()
            if (r0 == 0) goto L11
            androidx.compose.runtime.SlotWriter r0 = r2.writer
            int r1 = r0.getParent()
            int r0 = r0.groupKey(r1)
            goto L1b
        L11:
            androidx.compose.runtime.SlotReader r0 = r2.reader
            int r1 = r0.getParent()
            int r0 = r0.groupKey(r1)
        L1b:
            return r0
    }

    public final void prepareCompose$runtime_release(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            boolean r0 = r1.isComposing
            if (r0 == 0) goto L9
            java.lang.String r0 = "Preparing a composition while composing is not supported"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L9:
            r0 = 1
            r1.isComposing = r0
            r0 = 0
            r2.invoke()     // Catch: java.lang.Throwable -> L13
            r1.isComposing = r0
            return
        L13:
            r2 = move-exception
            r1.isComposing = r0
            throw r2
    }

    public final boolean recompose$runtime_release(androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl, java.lang.Object> r2) {
            r1 = this;
            androidx.compose.runtime.changelist.ChangeList r0 = r1.changes
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ld
            java.lang.String r0 = "Expected applyChanges() to have been called"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Ld:
            int r0 = r2.getSize()
            if (r0 > 0) goto L24
            java.util.List<androidx.compose.runtime.Invalidation> r0 = r1.invalidations
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L24
            boolean r0 = r1.forciblyRecompose
            if (r0 == 0) goto L22
            goto L24
        L22:
            r2 = 0
            return r2
        L24:
            r0 = 0
            r1.doCompose(r2, r0)
            androidx.compose.runtime.changelist.ChangeList r2 = r1.changes
            boolean r2 = r2.isNotEmpty()
            return r2
    }

    @Override // androidx.compose.runtime.Composer
    public void recordSideEffect(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r1.changeListWriter
            r0.sideEffect(r2)
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void recordUsed(androidx.compose.runtime.RecomposeScope r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r0 == 0) goto L7
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
            goto L8
        L7:
            r2 = 0
        L8:
            if (r2 != 0) goto Lb
            goto Lf
        Lb:
            r0 = 1
            r2.setUsed(r0)
        Lf:
            return
    }

    @Override // androidx.compose.runtime.Composer
    public java.lang.Object rememberedValue() {
            r1 = this;
            java.lang.Object r0 = r1.nextSlotForCache()
            return r0
    }

    public final void setDeferredChanges$runtime_release(androidx.compose.runtime.changelist.ChangeList r1) {
            r0 = this;
            r0.deferredChanges = r1
            return
    }

    public final void setInsertTable$runtime_release(androidx.compose.runtime.SlotTable r1) {
            r0 = this;
            r0.insertTable = r1
            return
    }

    public final void setReader$runtime_release(androidx.compose.runtime.SlotReader r1) {
            r0 = this;
            r0.reader = r1
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void skipCurrentGroup() {
            r9 = this;
            java.util.List<androidx.compose.runtime.Invalidation> r0 = r9.invalidations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld
            r9.skipGroup()
            goto Ldf
        Ld:
            androidx.compose.runtime.SlotReader r0 = r9.reader
            int r1 = r0.getGroupKey()
            java.lang.Object r2 = r0.getGroupObjectKey()
            java.lang.Object r3 = r0.getGroupAux()
            int r4 = r9.rGroupIndex
            r5 = 207(0xcf, float:2.9E-43)
            r6 = 3
            if (r2 != 0) goto L56
            if (r3 == 0) goto L47
            if (r1 != r5) goto L47
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r7 != 0) goto L47
            int r7 = r3.hashCode()
            int r8 = r9.getCompoundKeyHash()
            int r8 = java.lang.Integer.rotateLeft(r8, r6)
            r7 = r7 ^ r8
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r4
            r9.compoundKeyHash = r7
            goto L75
        L47:
            int r7 = r9.getCompoundKeyHash()
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r1
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
            r7 = r7 ^ r4
            goto L73
        L56:
            boolean r7 = r2 instanceof java.lang.Enum
            if (r7 == 0) goto L62
            r7 = r2
            java.lang.Enum r7 = (java.lang.Enum) r7
            int r7 = r7.ordinal()
            goto L66
        L62:
            int r7 = r2.hashCode()
        L66:
            int r8 = r9.getCompoundKeyHash()
            int r8 = java.lang.Integer.rotateLeft(r8, r6)
            r7 = r7 ^ r8
            int r7 = java.lang.Integer.rotateLeft(r7, r6)
        L73:
            r9.compoundKeyHash = r7
        L75:
            boolean r7 = r0.isNode()
            r8 = 0
            r9.startReaderGroup(r7, r8)
            r9.recomposeToGroupEnd()
            r0.endGroup()
            if (r2 != 0) goto Lbd
            if (r3 == 0) goto Lae
            if (r1 != r5) goto Lae
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto Lae
            int r0 = r3.hashCode()
            int r1 = r9.getCompoundKeyHash()
            r1 = r1 ^ r4
            int r1 = java.lang.Integer.rotateRight(r1, r6)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            r9.compoundKeyHash = r0
            goto Ldf
        Lae:
            int r0 = r9.getCompoundKeyHash()
            r0 = r0 ^ r4
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            int r1 = java.lang.Integer.hashCode(r1)
            r0 = r0 ^ r1
            goto Ld9
        Lbd:
            boolean r0 = r2 instanceof java.lang.Enum
            if (r0 == 0) goto Lc8
            java.lang.Enum r2 = (java.lang.Enum) r2
            int r0 = r2.ordinal()
            goto Lcc
        Lc8:
            int r0 = r2.hashCode()
        Lcc:
            int r1 = r9.getCompoundKeyHash()
            int r1 = java.lang.Integer.rotateRight(r1, r6)
            int r0 = java.lang.Integer.hashCode(r0)
            r0 = r0 ^ r1
        Ld9:
            int r0 = java.lang.Integer.rotateRight(r0, r6)
            r9.compoundKeyHash = r0
        Ldf:
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void skipToGroupEnd() {
            r1 = this;
            int r0 = r1.groupNodeCount
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 != 0) goto Le
            java.lang.String r0 = "No nodes can be emitted before calling skipAndEndGroup"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Le:
            androidx.compose.runtime.RecomposeScopeImpl r0 = r1.getCurrentRecomposeScope$runtime_release()
            if (r0 == 0) goto L17
            r0.scopeSkipped()
        L17:
            java.util.List<androidx.compose.runtime.Invalidation> r0 = r1.invalidations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L23
            r1.skipReaderToGroupEnd()
            goto L26
        L23:
            r1.recomposeToGroupEnd()
        L26:
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void sourceInformation(java.lang.String r2) {
            r1 = this;
            boolean r0 = r1.getInserting()
            if (r0 == 0) goto Lf
            boolean r0 = r1.sourceMarkersEnabled
            if (r0 == 0) goto Lf
            androidx.compose.runtime.SlotWriter r0 = r1.writer
            r0.recordGroupSourceInformation(r2)
        Lf:
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void sourceInformationMarkerEnd() {
            r1 = this;
            boolean r0 = r1.getInserting()
            if (r0 == 0) goto Lf
            boolean r0 = r1.sourceMarkersEnabled
            if (r0 == 0) goto Lf
            androidx.compose.runtime.SlotWriter r0 = r1.writer
            r0.recordGrouplessCallSourceInformationEnd()
        Lf:
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void sourceInformationMarkerStart(int r2, java.lang.String r3) {
            r1 = this;
            boolean r0 = r1.getInserting()
            if (r0 == 0) goto Lf
            boolean r0 = r1.sourceMarkersEnabled
            if (r0 == 0) goto Lf
            androidx.compose.runtime.SlotWriter r0 = r1.writer
            r0.recordGrouplessCallSourceInformationStart(r2, r3)
        Lf:
            return
    }

    public final int stacksSize$runtime_release() {
            r2 = this;
            androidx.compose.runtime.IntStack r0 = r2.entersStack
            int r0 = r0.getSize()
            androidx.compose.runtime.Stack<androidx.compose.runtime.RecomposeScopeImpl> r1 = r2.invalidateStack
            int r1 = r1.getSize()
            int r0 = r0 + r1
            androidx.compose.runtime.IntStack r1 = r2.providersInvalidStack
            int r1 = r1.getSize()
            int r0 = r0 + r1
            androidx.compose.runtime.Stack<androidx.compose.runtime.Pending> r1 = r2.pendingStack
            int r1 = r1.getSize()
            int r0 = r0 + r1
            androidx.compose.runtime.IntStack r1 = r2.parentStateStack
            int r1 = r1.getSize()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void startDefaults() {
            r3 = this;
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3310getGroupULZAiWs()
            r1 = -127(0xffffffffffffff81, float:NaN)
            r2 = 0
            r3.m3300startBaiHCIY(r1, r2, r0, r2)
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void startMovableGroup(int r3, java.lang.Object r4) {
            r2 = this;
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3310getGroupULZAiWs()
            r1 = 0
            r2.m3300startBaiHCIY(r3, r4, r0, r1)
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void startNode() {
            r3 = this;
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3311getNodeULZAiWs()
            r1 = 125(0x7d, float:1.75E-43)
            r2 = 0
            r3.m3300startBaiHCIY(r1, r2, r0, r2)
            r0 = 1
            r3.nodeExpected = r0
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void startProvider(androidx.compose.runtime.ProvidedValue<?> r9) {
            r8 = this;
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r8.currentCompositionLocalScope()
            r1 = 201(0xc9, float:2.82E-43)
            java.lang.Object r2 = androidx.compose.runtime.ComposerKt.getProvider()
            r8.startGroup(r1, r2)
            java.lang.Object r1 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r2 == 0) goto L1f
            r1 = 0
            goto L26
        L1f:
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
        L26:
            androidx.compose.runtime.CompositionLocal r2 = r9.getCompositionLocal()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r3)
            androidx.compose.runtime.ValueHolder r3 = r2.updatedStateOf$runtime_release(r9, r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r1 != 0) goto L41
            r8.updateRememberedValue(r3)
        L41:
            boolean r4 = r8.getInserting()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L5c
            boolean r9 = r9.getCanOverride()
            if (r9 != 0) goto L55
            boolean r9 = androidx.compose.runtime.CompositionLocalMapKt.contains(r0, r2)
            if (r9 != 0) goto L59
        L55:
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r0.putValue(r2, r3)
        L59:
            r8.writerHasAProvider = r5
            goto L92
        L5c:
            androidx.compose.runtime.SlotReader r4 = r8.reader
            int r7 = r4.getCurrentGroup()
            java.lang.Object r4 = r4.groupAux(r7)
            java.lang.String r7 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r7)
            androidx.compose.runtime.PersistentCompositionLocalMap r4 = (androidx.compose.runtime.PersistentCompositionLocalMap) r4
            boolean r7 = r8.getSkipping()
            if (r7 == 0) goto L75
            if (r1 != 0) goto L82
        L75:
            boolean r9 = r9.getCanOverride()
            if (r9 != 0) goto L84
            boolean r9 = androidx.compose.runtime.CompositionLocalMapKt.contains(r0, r2)
            if (r9 != 0) goto L82
            goto L84
        L82:
            r0 = r4
            goto L89
        L84:
            androidx.compose.runtime.PersistentCompositionLocalMap r9 = r0.putValue(r2, r3)
            r0 = r9
        L89:
            boolean r9 = r8.reusing
            if (r9 != 0) goto L91
            if (r4 == r0) goto L90
            goto L91
        L90:
            r5 = r6
        L91:
            r6 = r5
        L92:
            if (r6 == 0) goto L9d
            boolean r9 = r8.getInserting()
            if (r9 != 0) goto L9d
            r8.recordProviderUpdate(r0)
        L9d:
            androidx.compose.runtime.IntStack r9 = r8.providersInvalidStack
            boolean r1 = r8.providersInvalid
            int r1 = androidx.compose.runtime.ComposerKt.access$asInt(r1)
            r9.push(r1)
            r8.providersInvalid = r6
            r8.providerCache = r0
            java.lang.Object r9 = androidx.compose.runtime.ComposerKt.getCompositionLocalMap()
            androidx.compose.runtime.GroupKind$Companion r1 = androidx.compose.runtime.GroupKind.Companion
            int r1 = r1.m3310getGroupULZAiWs()
            r2 = 202(0xca, float:2.83E-43)
            r8.m3300startBaiHCIY(r2, r9, r1, r0)
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void startProviders(androidx.compose.runtime.ProvidedValue<?>[] r7) {
            r6 = this;
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = r6.currentCompositionLocalScope()
            r1 = 201(0xc9, float:2.82E-43)
            java.lang.Object r2 = androidx.compose.runtime.ComposerKt.getProvider()
            r6.startGroup(r1, r2)
            boolean r1 = r6.getInserting()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L22
            r1 = 4
            r4 = 0
            androidx.compose.runtime.PersistentCompositionLocalMap r7 = androidx.compose.runtime.CompositionLocalMapKt.updateCompositionMap$default(r7, r0, r4, r1, r4)
            androidx.compose.runtime.PersistentCompositionLocalMap r7 = r6.updateProviderMapGroup(r0, r7)
            r6.writerHasAProvider = r2
            goto L65
        L22:
            androidx.compose.runtime.SlotReader r1 = r6.reader
            java.lang.Object r1 = r1.groupGet(r3)
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
            androidx.compose.runtime.PersistentCompositionLocalMap r1 = (androidx.compose.runtime.PersistentCompositionLocalMap) r1
            androidx.compose.runtime.SlotReader r5 = r6.reader
            java.lang.Object r5 = r5.groupGet(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r4)
            androidx.compose.runtime.PersistentCompositionLocalMap r5 = (androidx.compose.runtime.PersistentCompositionLocalMap) r5
            androidx.compose.runtime.PersistentCompositionLocalMap r7 = androidx.compose.runtime.CompositionLocalMapKt.updateCompositionMap(r7, r0, r5)
            boolean r4 = r6.getSkipping()
            if (r4 == 0) goto L54
            boolean r4 = r6.reusing
            if (r4 != 0) goto L54
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)
            if (r4 != 0) goto L4f
            goto L54
        L4f:
            r6.skipGroup()
            r7 = r1
            goto L65
        L54:
            androidx.compose.runtime.PersistentCompositionLocalMap r7 = r6.updateProviderMapGroup(r0, r7)
            boolean r0 = r6.reusing
            if (r0 != 0) goto L64
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
            if (r0 != 0) goto L63
            goto L64
        L63:
            r2 = r3
        L64:
            r3 = r2
        L65:
            if (r3 == 0) goto L70
            boolean r0 = r6.getInserting()
            if (r0 != 0) goto L70
            r6.recordProviderUpdate(r7)
        L70:
            androidx.compose.runtime.IntStack r0 = r6.providersInvalidStack
            boolean r1 = r6.providersInvalid
            int r1 = androidx.compose.runtime.ComposerKt.access$asInt(r1)
            r0.push(r1)
            r6.providersInvalid = r3
            r6.providerCache = r7
            java.lang.Object r0 = androidx.compose.runtime.ComposerKt.getCompositionLocalMap()
            androidx.compose.runtime.GroupKind$Companion r1 = androidx.compose.runtime.GroupKind.Companion
            int r1 = r1.m3310getGroupULZAiWs()
            r2 = 202(0xca, float:2.83E-43)
            r6.m3300startBaiHCIY(r2, r0, r1, r7)
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void startReplaceGroup(int r9) {
            r8 = this;
            androidx.compose.runtime.Pending r0 = r8.pending
            r1 = 0
            if (r0 == 0) goto Lf
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3310getGroupULZAiWs()
            r8.m3300startBaiHCIY(r9, r1, r0, r1)
            return
        Lf:
            r8.validateNodeNotExpected()
            int r0 = r8.rGroupIndex
            int r2 = r8.getCompoundKeyHash()
            r3 = 3
            int r2 = java.lang.Integer.rotateLeft(r2, r3)
            r2 = r2 ^ r9
            int r2 = java.lang.Integer.rotateLeft(r2, r3)
            r0 = r0 ^ r2
            r8.compoundKeyHash = r0
            int r0 = r8.rGroupIndex
            r2 = 1
            int r0 = r0 + r2
            r8.rGroupIndex = r0
            androidx.compose.runtime.SlotReader r0 = r8.reader
            boolean r3 = r8.getInserting()
            r4 = 0
            if (r3 == 0) goto L46
            r0.beginEmpty()
            androidx.compose.runtime.SlotWriter r0 = r8.writer
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r0.startGroup(r9, r2)
            r8.enterGroup(r4, r1)
            return
        L46:
            int r3 = r0.getGroupKey()
            if (r3 != r9) goto L59
            boolean r3 = r0.getHasObjectKey()
            if (r3 != 0) goto L59
            r0.startGroup()
            r8.enterGroup(r4, r1)
            return
        L59:
            boolean r3 = r0.isGroupEnd()
            if (r3 != 0) goto L7a
            int r3 = r8.nodeIndex
            int r5 = r0.getCurrentGroup()
            r8.recordDelete()
            int r6 = r0.skipGroup()
            androidx.compose.runtime.changelist.ComposerChangeListWriter r7 = r8.changeListWriter
            r7.removeNode(r3, r6)
            java.util.List<androidx.compose.runtime.Invalidation> r3 = r8.invalidations
            int r6 = r0.getCurrentGroup()
            androidx.compose.runtime.ComposerKt.access$removeRange(r3, r5, r6)
        L7a:
            r0.beginEmpty()
            r8.inserting = r2
            r8.providerCache = r1
            r8.ensureWriter()
            androidx.compose.runtime.SlotWriter r0 = r8.writer
            r0.beginInsert()
            int r2 = r0.getCurrentGroup()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            r0.startGroup(r9, r3)
            androidx.compose.runtime.Anchor r9 = r0.anchor(r2)
            r8.insertAnchor = r9
            r8.enterGroup(r4, r1)
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public void startReplaceableGroup(int r3) {
            r2 = this;
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3310getGroupULZAiWs()
            r1 = 0
            r2.m3300startBaiHCIY(r3, r1, r0, r1)
            return
    }

    @Override // androidx.compose.runtime.Composer
    @androidx.compose.runtime.ComposeCompilerApi
    public androidx.compose.runtime.Composer startRestartGroup(int r1) {
            r0 = this;
            r0.startReplaceGroup(r1)
            r0.addRecomposeScope()
            r1 = r0
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            return r1
    }

    @Override // androidx.compose.runtime.Composer
    public void startReusableGroup(int r3, java.lang.Object r4) {
            r2 = this;
            boolean r0 = r2.getInserting()
            if (r0 != 0) goto L29
            androidx.compose.runtime.SlotReader r0 = r2.reader
            int r0 = r0.getGroupKey()
            if (r0 != r3) goto L29
            androidx.compose.runtime.SlotReader r0 = r2.reader
            java.lang.Object r0 = r0.getGroupAux()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L29
            int r0 = r2.reusingGroup
            if (r0 >= 0) goto L29
            androidx.compose.runtime.SlotReader r0 = r2.reader
            int r0 = r0.getCurrentGroup()
            r2.reusingGroup = r0
            r0 = 1
            r2.reusing = r0
        L29:
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3310getGroupULZAiWs()
            r1 = 0
            r2.m3300startBaiHCIY(r3, r1, r0, r4)
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void startReusableNode() {
            r3 = this;
            androidx.compose.runtime.GroupKind$Companion r0 = androidx.compose.runtime.GroupKind.Companion
            int r0 = r0.m3312getReusableNodeULZAiWs()
            r1 = 125(0x7d, float:1.75E-43)
            r2 = 0
            r3.m3300startBaiHCIY(r1, r2, r0, r2)
            r0 = 1
            r3.nodeExpected = r0
            return
    }

    public final void startReuseFromRoot() {
            r1 = this;
            r0 = 100
            r1.reusingGroup = r0
            r0 = 1
            r1.reusing = r0
            return
    }

    public final boolean tryImminentInvalidation$runtime_release(androidx.compose.runtime.RecomposeScopeImpl r4, java.lang.Object r5) {
            r3 = this;
            androidx.compose.runtime.Anchor r0 = r4.getAnchor()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.runtime.SlotReader r2 = r3.reader
            androidx.compose.runtime.SlotTable r2 = r2.getTable$runtime_release()
            int r0 = r0.toIndexFor(r2)
            boolean r2 = r3.isComposing
            if (r2 == 0) goto L25
            androidx.compose.runtime.SlotReader r2 = r3.reader
            int r2 = r2.getCurrentGroup()
            if (r0 < r2) goto L25
            java.util.List<androidx.compose.runtime.Invalidation> r1 = r3.invalidations
            androidx.compose.runtime.ComposerKt.access$insertIfMissing(r1, r0, r4, r5)
            r4 = 1
            return r4
        L25:
            return r1
    }

    public final void updateCachedValue(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.runtime.RememberObserver
            if (r0 == 0) goto L23
            boolean r0 = r2.getInserting()
            if (r0 == 0) goto L12
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r2.changeListWriter
            r1 = r3
            androidx.compose.runtime.RememberObserver r1 = (androidx.compose.runtime.RememberObserver) r1
            r0.remember(r1)
        L12:
            java.util.Set<androidx.compose.runtime.RememberObserver> r0 = r2.abandonSet
            r0.add(r3)
            androidx.compose.runtime.RememberObserverHolder r0 = new androidx.compose.runtime.RememberObserverHolder
            androidx.compose.runtime.RememberObserver r3 = (androidx.compose.runtime.RememberObserver) r3
            androidx.compose.runtime.Anchor r1 = r2.rememberObserverAnchor()
            r0.<init>(r3, r1)
            r3 = r0
        L23:
            r2.updateValue(r3)
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void updateRememberedValue(java.lang.Object r1) {
            r0 = this;
            r0.updateCachedValue(r1)
            return
    }

    public final void updateValue(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r4.getInserting()
            if (r0 == 0) goto Lc
            androidx.compose.runtime.SlotWriter r0 = r4.writer
            r0.update(r5)
            goto L49
        Lc:
            androidx.compose.runtime.SlotReader r0 = r4.reader
            boolean r0 = r0.getHadNext()
            if (r0 == 0) goto L3a
            androidx.compose.runtime.SlotReader r0 = r4.reader
            int r0 = r0.getGroupSlotIndex()
            int r0 = r0 + (-1)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r4.changeListWriter
            boolean r1 = r1.getPastParent()
            if (r1 == 0) goto L34
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r4.changeListWriter
            androidx.compose.runtime.SlotReader r2 = r4.reader
            int r3 = r2.getParent()
            androidx.compose.runtime.Anchor r2 = r2.anchor(r3)
            r1.updateAnchoredValue(r5, r2, r0)
            goto L49
        L34:
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r4.changeListWriter
            r1.updateValue(r5, r0)
            goto L49
        L3a:
            androidx.compose.runtime.changelist.ComposerChangeListWriter r0 = r4.changeListWriter
            androidx.compose.runtime.SlotReader r1 = r4.reader
            int r2 = r1.getParent()
            androidx.compose.runtime.Anchor r1 = r1.anchor(r2)
            r0.appendValue(r1, r5)
        L49:
            return
    }

    @Override // androidx.compose.runtime.Composer
    public void useNode() {
            r2 = this;
            r2.validateNodeExpected()
            boolean r0 = r2.getInserting()
            if (r0 == 0) goto Lf
            java.lang.String r0 = "useNode() called while inserting"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        Lf:
            androidx.compose.runtime.SlotReader r0 = r2.reader
            java.lang.Object r0 = r2.getNode(r0)
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r2.changeListWriter
            r1.moveDown(r0)
            boolean r1 = r2.reusing
            if (r1 == 0) goto L27
            boolean r1 = r0 instanceof androidx.compose.runtime.ComposeNodeLifecycleCallback
            if (r1 == 0) goto L27
            androidx.compose.runtime.changelist.ComposerChangeListWriter r1 = r2.changeListWriter
            r1.useNode(r0)
        L27:
            return
    }

    public final void verifyConsistent$runtime_release() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.insertTable
            r0.verifyWellFormed()
            return
    }
}
