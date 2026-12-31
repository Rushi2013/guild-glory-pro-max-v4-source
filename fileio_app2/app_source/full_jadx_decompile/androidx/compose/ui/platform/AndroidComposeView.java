package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u009e\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b*\u0002¾\u0001\b\u0000\u0018\u0000 \u0088\u00042\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u0088\u0004\u0089\u0004B\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001b\u0010\u0097\u0002\u001a\u0002062\b\u0010þ\u0001\u001a\u00030\u0098\u00022\b\u0010\u0099\u0002\u001a\u00030Á\u0001J&\u0010\u009a\u0002\u001a\u0002062\u0007\u0010\u009b\u0002\u001a\u00020G2\b\u0010\u009c\u0002\u001a\u00030\u009d\u00022\b\u0010\u009e\u0002\u001a\u00030\u009f\u0002H\u0002J\u0015\u0010 \u0002\u001a\u0002062\n\u0010¡\u0002\u001a\u0005\u0018\u00010ÿ\u0001H\u0016J!\u0010 \u0002\u001a\u0002062\n\u0010¡\u0002\u001a\u0005\u0018\u00010ÿ\u00012\n\u0010¢\u0002\u001a\u0005\u0018\u00010£\u0002H\u0016J\u001e\u0010 \u0002\u001a\u0002062\n\u0010¡\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010¤\u0002\u001a\u00020GH\u0016J*\u0010 \u0002\u001a\u0002062\n\u0010¡\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010¤\u0002\u001a\u00020G2\n\u0010¢\u0002\u001a\u0005\u0018\u00010£\u0002H\u0016J'\u0010 \u0002\u001a\u0002062\n\u0010¡\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010¥\u0002\u001a\u00020G2\u0007\u0010¦\u0002\u001a\u00020GH\u0016J\u0019\u0010#\u001a\u0002062\u000f\u0010§\u0002\u001a\n\u0012\u0005\u0012\u00030©\u00020¨\u0002H\u0016J\t\u0010ª\u0002\u001a\u00020mH\u0002J\u0010\u0010«\u0002\u001a\u000206H\u0086@¢\u0006\u0003\u0010¬\u0002J\u0010\u0010\u00ad\u0002\u001a\u000206H\u0086@¢\u0006\u0003\u0010¬\u0002J \u0010®\u0002\u001a\u00030\u008b\u00012\b\u0010¯\u0002\u001a\u00030\u008b\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b°\u0002\u0010±\u0002J \u0010²\u0002\u001a\u00030\u008b\u00012\b\u0010³\u0002\u001a\u00030\u008b\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b´\u0002\u0010±\u0002J\u0012\u0010µ\u0002\u001a\u00020m2\u0007\u0010¶\u0002\u001a\u00020GH\u0016J\u0012\u0010·\u0002\u001a\u00020m2\u0007\u0010¶\u0002\u001a\u00020GH\u0016J\u0012\u0010¸\u0002\u001a\u0002062\u0007\u0010¹\u0002\u001a\u00020\u0001H\u0002J\"\u0010º\u0002\u001a\u00030»\u00022\u0007\u0010¼\u0002\u001a\u00020GH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b½\u0002\u0010¾\u0002Jh\u0010¿\u0002\u001a\u00020Q2B\u0010À\u0002\u001a=\u0012\u0017\u0012\u00150Â\u0002¢\u0006\u000f\bÃ\u0002\u0012\n\bÄ\u0002\u0012\u0005\b\b(Å\u0002\u0012\u0019\u0012\u0017\u0018\u00010Æ\u0002¢\u0006\u000f\bÃ\u0002\u0012\n\bÄ\u0002\u0012\u0005\b\b(Ç\u0002\u0012\u0004\u0012\u0002060Á\u00022\r\u0010È\u0002\u001a\b\u0012\u0004\u0012\u0002060Z2\n\u0010É\u0002\u001a\u0005\u0018\u00010Æ\u0002H\u0016J\u0013\u0010Ê\u0002\u001a\u0002062\b\u0010Å\u0002\u001a\u00030Ë\u0002H\u0014J\u0013\u0010Ì\u0002\u001a\u00020m2\b\u0010Í\u0002\u001a\u00030º\u0001H\u0016J\u0013\u0010Î\u0002\u001a\u00020m2\b\u0010Ï\u0002\u001a\u00030º\u0001H\u0016J\u0013\u0010Ð\u0002\u001a\u00020m2\b\u0010Ï\u0002\u001a\u00030Ñ\u0002H\u0016J\u0013\u0010Ò\u0002\u001a\u00020m2\b\u0010Ï\u0002\u001a\u00030Ñ\u0002H\u0016J\t\u0010Ó\u0002\u001a\u000206H\u0002J\u0013\u0010Ô\u0002\u001a\u0002062\b\u0010Õ\u0002\u001a\u00030Ö\u0002H\u0016J\u0013\u0010×\u0002\u001a\u00020m2\b\u0010Í\u0002\u001a\u00030º\u0001H\u0016J\u001b\u0010Ø\u0002\u001a\u0002062\b\u0010þ\u0001\u001a\u00030\u0098\u00022\b\u0010Å\u0002\u001a\u00030Ë\u0002J\u0015\u0010Ù\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010¶\u0002\u001a\u00020GH\u0002J\u001f\u0010Ú\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010Û\u0002\u001a\u00020G2\b\u0010Ü\u0002\u001a\u00030ÿ\u0001H\u0002J\u0013\u0010Ý\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010Û\u0002\u001a\u00020GJ!\u0010Þ\u0002\u001a\u0005\u0018\u00010ÿ\u00012\n\u0010ß\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010¶\u0002\u001a\u00020GH\u0016J\u0012\u0010à\u0002\u001a\u0002062\u0007\u0010á\u0002\u001a\u00020mH\u0016J\u001c\u0010â\u0002\u001a\u0002062\b\u0010\u0099\u0002\u001a\u00030Á\u00012\u0007\u0010ã\u0002\u001a\u00020mH\u0016J\"\u0010ä\u0002\u001a\u0005\u0018\u00010å\u00022\b\u0010æ\u0002\u001a\u00030ç\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\bè\u0002\u0010é\u0002J\u0013\u0010ê\u0002\u001a\u0002062\b\u0010ë\u0002\u001a\u00030ì\u0002H\u0016J#\u0010í\u0002\u001a\u00030î\u00022\b\u0010Í\u0002\u001a\u00030º\u0001H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\bï\u0002\u0010ð\u0002J\u0013\u0010ñ\u0002\u001a\u00020m2\b\u0010Ï\u0002\u001a\u00030º\u0001H\u0002J\u001d\u0010ò\u0002\u001a\u00020m2\b\u0010Ï\u0002\u001a\u00030º\u00012\b\u0010ó\u0002\u001a\u00030º\u0001H\u0002J\t\u0010ô\u0002\u001a\u000206H\u0016J\u0013\u0010õ\u0002\u001a\u0002062\b\u0010ö\u0002\u001a\u00030Á\u0001H\u0002J\u0013\u0010÷\u0002\u001a\u0002062\b\u0010ö\u0002\u001a\u00030Á\u0001H\u0002J\u0013\u0010ø\u0002\u001a\u00020m2\b\u0010Ï\u0002\u001a\u00030º\u0001H\u0002J\u0013\u0010ù\u0002\u001a\u00020m2\b\u0010Ï\u0002\u001a\u00030º\u0001H\u0002J\u0013\u0010ú\u0002\u001a\u00020m2\b\u0010Í\u0002\u001a\u00030º\u0001H\u0002J\u0013\u0010û\u0002\u001a\u00020m2\b\u0010Ï\u0002\u001a\u00030º\u0001H\u0002J \u0010ü\u0002\u001a\u00030\u008b\u00012\b\u0010³\u0002\u001a\u00030\u008b\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bý\u0002\u0010±\u0002J\u001f\u0010ü\u0002\u001a\u0002062\b\u0010þ\u0002\u001a\u00030ø\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bÿ\u0002\u0010\u0080\u0003J)\u0010\u0081\u0003\u001a\u0002062\b\u0010\u0099\u0002\u001a\u00030Á\u00012\b\u0010\u0082\u0003\u001a\u00030¬\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0083\u0003\u0010\u0084\u0003J\u0012\u0010\u0081\u0003\u001a\u0002062\u0007\u0010\u0085\u0003\u001a\u00020mH\u0016J\t\u0010\u0086\u0003\u001a\u000206H\u0016J!\u0010\u0087\u0003\u001a\u0002062\u0007\u0010\u0088\u0003\u001a\u00020Q2\u0007\u0010\u0089\u0003\u001a\u00020mH\u0000¢\u0006\u0003\b\u008a\u0003J\u0013\u0010\u008b\u0003\u001a\u0002062\b\u0010ö\u0002\u001a\u00030Á\u0001H\u0016J\t\u0010\u008c\u0003\u001a\u000206H\u0014J\t\u0010\u008d\u0003\u001a\u00020mH\u0016J\t\u0010\u008e\u0003\u001a\u000206H\u0002J\u0012\u0010\u008f\u0003\u001a\u0002062\u0007\u0010\u0090\u0003\u001a\u000205H\u0014J\u0016\u0010\u0091\u0003\u001a\u0005\u0018\u00010\u0092\u00032\b\u0010\u0093\u0003\u001a\u00030\u0094\u0003H\u0016J0\u0010\u0095\u0003\u001a\u0002062\b\u0010\u0096\u0003\u001a\u00030\u0097\u00032\b\u0010\u0098\u0003\u001a\u00030û\u00012\u0011\u0010\u0099\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u009b\u00030\u009a\u0003H\u0017J\u0013\u0010\u009c\u0003\u001a\u0002062\b\u0010ö\u0002\u001a\u00030Á\u0001H\u0016J\t\u0010\u009d\u0003\u001a\u000206H\u0014J\u0013\u0010\u009e\u0003\u001a\u0002062\b\u0010Å\u0002\u001a\u00030Ë\u0002H\u0014J\t\u0010\u009f\u0003\u001a\u000206H\u0016J\f\u0010 \u0003\u001a\u0005\u0018\u00010¡\u0003H\u0002J'\u0010¢\u0003\u001a\u0002062\u0007\u0010£\u0003\u001a\u00020m2\u0007\u0010¶\u0002\u001a\u00020G2\n\u0010¤\u0003\u001a\u0005\u0018\u00010ì\u0002H\u0014J\u0018\u0010¥\u0003\u001a\u0002062\r\u0010þ\u0001\u001a\b0ÿ\u0001j\u0003`¦\u0003H\u0016J6\u0010§\u0003\u001a\u0002062\u0007\u0010¨\u0003\u001a\u00020m2\u0007\u0010©\u0003\u001a\u00020G2\u0007\u0010ª\u0003\u001a\u00020G2\u0007\u0010«\u0003\u001a\u00020G2\u0007\u0010¬\u0003\u001a\u00020GH\u0014J\u0013\u0010\u00ad\u0003\u001a\u0002062\b\u0010\u0099\u0002\u001a\u00030Á\u0001H\u0016J\u001b\u0010®\u0003\u001a\u0002062\u0007\u0010¯\u0003\u001a\u00020G2\u0007\u0010°\u0003\u001a\u00020GH\u0014J\u001f\u0010±\u0003\u001a\u00020m2\b\u0010²\u0003\u001a\u00030å\u0002H\u0002ø\u0001\u0000¢\u0006\u0006\b³\u0003\u0010´\u0003J\u001e\u0010µ\u0003\u001a\u0002062\n\u0010Õ\u0002\u001a\u0005\u0018\u00010Ö\u00022\u0007\u0010¶\u0003\u001a\u00020GH\u0016J*\u0010·\u0003\u001a\u00020m2\n\u0010²\u0003\u001a\u0005\u0018\u00010å\u00022\n\u0010¤\u0003\u001a\u0005\u0018\u00010¡\u0003H\u0002ø\u0001\u0000¢\u0006\u0003\b¸\u0003J.\u0010¹\u0003\u001a\u0002062\b\u0010\u0099\u0002\u001a\u00030Á\u00012\u0007\u0010ã\u0002\u001a\u00020m2\u0007\u0010º\u0003\u001a\u00020m2\u0007\u0010»\u0003\u001a\u00020mH\u0016J%\u0010¼\u0003\u001a\u0002062\b\u0010\u0099\u0002\u001a\u00030Á\u00012\u0007\u0010ã\u0002\u001a\u00020m2\u0007\u0010º\u0003\u001a\u00020mH\u0016J\u0013\u0010½\u0003\u001a\u0002062\b\u0010¾\u0003\u001a\u00030¿\u0003H\u0016J\u0012\u0010À\u0003\u001a\u0002062\u0007\u0010\u0096\u0001\u001a\u00020GH\u0016J.\u0010Á\u0003\u001a\u0002062\b\u0010Â\u0003\u001a\u00030ì\u00022\b\u0010Ã\u0003\u001a\u00030Ä\u00032\u000f\u0010Å\u0003\u001a\n\u0012\u0005\u0012\u00030Æ\u00030\u009a\u0003H\u0016J\t\u0010Ç\u0003\u001a\u000206H\u0016J\u001c\u0010È\u0003\u001a\u0002062\u0011\u0010É\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ë\u00030Ê\u0003H\u0017J\u0012\u0010Ì\u0003\u001a\u0002062\u0007\u0010Í\u0003\u001a\u00020mH\u0016J+\u0010Î\u0003\u001a\u00030»\u00022\u0007\u0010Ï\u0003\u001a\u00020G2\u0007\u0010¬\u0003\u001a\u00020GH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\bÐ\u0003\u0010Ñ\u0003J\t\u0010Ò\u0003\u001a\u000206H\u0002J\u0013\u0010Ò\u0003\u001a\u0002062\b\u0010Í\u0002\u001a\u00030º\u0001H\u0002J\t\u0010Ó\u0003\u001a\u000206H\u0002J\u0018\u0010Ô\u0003\u001a\u00020m2\u0007\u0010\u0088\u0003\u001a\u00020QH\u0000¢\u0006\u0003\bÕ\u0003J\u0018\u0010Ö\u0003\u001a\u0002062\r\u0010×\u0003\u001a\b\u0012\u0004\u0012\u0002060ZH\u0016J\u0013\u0010Ø\u0003\u001a\u0002062\b\u0010×\u0003\u001a\u00030Ù\u0003H\u0016J\u0011\u0010Ú\u0003\u001a\u0002062\b\u0010þ\u0001\u001a\u00030\u0098\u0002J\u0007\u0010Û\u0003\u001a\u000206J\u001e\u0010Ü\u0003\u001a\u00020m2\u0007\u0010¶\u0002\u001a\u00020G2\n\u0010¤\u0003\u001a\u0005\u0018\u00010ì\u0002H\u0016J\u0013\u0010Ý\u0003\u001a\u0002062\b\u0010\u0099\u0002\u001a\u00030Á\u0001H\u0016J\u0017\u0010»\u0003\u001a\u0002062\f\b\u0002\u0010Þ\u0003\u001a\u0005\u0018\u00010Á\u0001H\u0002J \u0010ß\u0003\u001a\u00030\u008b\u00012\b\u0010à\u0003\u001a\u00030\u008b\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\bá\u0003\u0010±\u0002J\u001f\u0010â\u0003\u001a\u00020m2\b\u0010æ\u0002\u001a\u00030ç\u0002H\u0016ø\u0001\u0000¢\u0006\u0006\bã\u0003\u0010ä\u0003J#\u0010å\u0003\u001a\u00030î\u00022\b\u0010Í\u0002\u001a\u00030º\u0001H\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\bæ\u0003\u0010ð\u0002J1\u0010ç\u0003\u001a\u0002062\b\u0010Í\u0002\u001a\u00030º\u00012\u0007\u0010è\u0003\u001a\u00020G2\b\u0010é\u0003\u001a\u00030\u008d\u00012\t\b\u0002\u0010ê\u0003\u001a\u00020mH\u0002J\u0013\u0010ë\u0003\u001a\u0002062\b\u0010ì\u0003\u001a\u00030\u008d\u0001H\u0016J\u001c\u0010í\u0003\u001a\u0002062\u0013\u0010î\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020604J\t\u0010ï\u0003\u001a\u00020mH\u0016JE\u0010ð\u0003\u001a\u00020m2\b\u0010ñ\u0003\u001a\u00030ò\u00032\b\u0010ó\u0003\u001a\u00030ô\u00032\u001a\u0010õ\u0003\u001a\u0015\u0012\u0005\u0012\u00030ö\u0003\u0012\u0004\u0012\u00020604¢\u0006\u0003\b÷\u0003H\u0002ø\u0001\u0000¢\u0006\u0006\bø\u0003\u0010ù\u0003JA\u0010ú\u0003\u001a\u00030û\u00032.\u0010ü\u0003\u001a)\b\u0001\u0012\u0005\u0012\u00030ý\u0003\u0012\f\u0012\n\u0012\u0005\u0012\u00030û\u00030þ\u0003\u0012\u0007\u0012\u0005\u0018\u00010ÿ\u00030Á\u0002¢\u0006\u0003\b÷\u0003H\u0096@¢\u0006\u0003\u0010\u0080\u0004J\t\u0010\u0081\u0004\u001a\u000206H\u0002J\u000e\u0010\u0082\u0004\u001a\u00020m*\u00030Á\u0001H\u0002J\u001b\u0010\u0083\u0004\u001a\u00020G*\u00030»\u0002H\u0082\nø\u0001\u0000¢\u0006\u0006\b\u0084\u0004\u0010\u0085\u0004J\u001b\u0010\u0086\u0004\u001a\u00020G*\u00030»\u0002H\u0082\nø\u0001\u0000¢\u0006\u0006\b\u0087\u0004\u0010\u0085\u0004R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020.X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R&\u00103\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010;\u001a\u00020<X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\b\u001a\u00020\t2\u0006\u0010A\u001a\u00020\t@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010I\u001a\u00020H2\u0006\u0010\u0011\u001a\u00020H8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010\u0019\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020Q0PX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010R\u001a\u00020SX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u000e\u0010V\u001a\u00020WX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010X\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000206\u0018\u00010Z0YX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010[\u001a\u00020\\X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R+\u0010`\u001a\u00020_2\u0006\u0010\u0011\u001a\u00020_8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\be\u0010\u0019\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001c\u0010f\u001a\u00020g8\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u000e\u0010l\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020oX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010p\u001a\u00020qX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010rR\u0014\u0010s\u001a\u00020tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010vR\u0014\u0010w\u001a\u00020xX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\by\u0010zR\u0014\u0010{\u001a\u00020m8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u000e\u0010~\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u007f\u001a\u00030\u0080\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u000f\u0010\u0083\u0001\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0084\u0001\u001a\u00020m8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010}R\u000f\u0010\u0085\u0001\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0087\u0001\u001a\u00030\u0088\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u008a\u0001\u001a\u00030\u008b\u0001X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010rR+\u0010\u008c\u0001\u001a\u00030\u008d\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b\u008e\u0001\u0010i\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020Q0\u0094\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R3\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0007\u0010\u0011\u001a\u00030\u0095\u00018V@RX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\b\u009b\u0001\u0010\u0019\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0010\u0010\u009c\u0001\u001a\u00030\u009d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u009e\u0001\u001a\u00030\u009f\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u0001\u001a\u00030¡\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010¢\u0001\u001a\u00030\u008d\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010\u0090\u0001R\u0018\u0010¤\u0001\u001a\u00030¥\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b¦\u0001\u0010§\u0001R\u0010\u0010¨\u0001\u001a\u00030©\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010«\u0001\u001a\u0005\u0018\u00010¬\u0001X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u001d\u0010\u00ad\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u000206\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010®\u0001\u001a\u00030¯\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001R\u0018\u0010²\u0001\u001a\u00030³\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b´\u0001\u0010µ\u0001R\u0010\u0010¶\u0001\u001a\u00030·\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010¸\u0001\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¹\u0001\u001a\u0005\u0018\u00010º\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010»\u0001\u001a\u00030\u008d\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u0002060ZX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010½\u0001\u001a\u00030¾\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010¿\u0001R\u0018\u0010À\u0001\u001a\u00030Á\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010Ä\u0001\u001a\u00030Å\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0010\u0010È\u0001\u001a\u00030É\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Ê\u0001\u001a\u00030\u0088\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010Ë\u0001\u001a\u0005\u0018\u00010Ì\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010Í\u0001\u001a\u00020m8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÎ\u0001\u0010}R\u0010\u0010Ï\u0001\u001a\u00030Ð\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010Ñ\u0001\u001a\u00030Ò\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010Ó\u0001\u001a\u00030Ô\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u0010\u0010×\u0001\u001a\u00030Ø\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010Ù\u0001\u001a\u00030Ú\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bÛ\u0001\u0010Ü\u0001R%\u0010Ý\u0001\u001a\u00020mX\u0096\u000e¢\u0006\u0018\n\u0000\u0012\u0005\bÞ\u0001\u0010i\u001a\u0005\bß\u0001\u0010}\"\u0006\bà\u0001\u0010á\u0001R\u0018\u0010â\u0001\u001a\u00030ã\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bä\u0001\u0010å\u0001R\u0018\u0010æ\u0001\u001a\u00030ç\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bè\u0001\u0010é\u0001R\u000f\u0010ê\u0001\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010ë\u0001\u001a\u00030ì\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bí\u0001\u0010î\u0001R \u0010ï\u0001\u001a\n\u0012\u0005\u0012\u00030ñ\u00010ð\u0001X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0005\n\u0003\u0010ò\u0001R\u0018\u0010ó\u0001\u001a\u00030ô\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\bõ\u0001\u0010ö\u0001R\u0019\u0010÷\u0001\u001a\u00030ø\u0001X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0005\n\u0003\u0010ù\u0001R\u0010\u0010ú\u0001\u001a\u00030û\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010ü\u0001\u001a\u00030ý\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010þ\u0001\u001a\u00030ÿ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0018\u0010\u0082\u0002\u001a\u00030\u0083\u0002X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0012\u0010\u0086\u0002\u001a\u0005\u0018\u00010\u0087\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0088\u0002\u001a\u00030ø\u0001X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0005\n\u0003\u0010ù\u0001R!\u0010\u0089\u0002\u001a\u0004\u0018\u00010\u00128FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a\u0005\b\u008a\u0002\u0010\u0015R\u000f\u0010\u008d\u0002\u001a\u00020mX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u008e\u0002\u001a\u00030\u008f\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0018\u0010\u0092\u0002\u001a\u00030\u008b\u0001X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010rR\u0019\u0010\u0093\u0002\u001a\u00030ø\u0001X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0005\n\u0003\u0010ù\u0001R\u001b\u0010\u0094\u0002\u001a\u00020G*\u0002058BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008a\u0004"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/platform/ViewRootForTest;", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "context", "Landroid/content/Context;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V", "_androidViewsHandler", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "_autofill", "Landroidx/compose/ui/autofill/AndroidAutofill;", "_inputModeManager", "Landroidx/compose/ui/input/InputModeManagerImpl;", "<set-?>", "Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "_viewTreeOwners", "get_viewTreeOwners", "()Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "set_viewTreeOwners", "(Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;)V", "_viewTreeOwners$delegate", "Landroidx/compose/runtime/MutableState;", "_windowInfo", "Landroidx/compose/ui/platform/WindowInfoImpl;", "accessibilityManager", "Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "androidViewsHandler", "getAndroidViewsHandler$ui_release", "()Landroidx/compose/ui/platform/AndroidViewsHandler;", "autofill", "Landroidx/compose/ui/autofill/Autofill;", "getAutofill", "()Landroidx/compose/ui/autofill/Autofill;", "autofillTree", "Landroidx/compose/ui/autofill/AutofillTree;", "getAutofillTree", "()Landroidx/compose/ui/autofill/AutofillTree;", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "clipboardManager", "Landroidx/compose/ui/platform/AndroidClipboardManager;", "getClipboardManager", "()Landroidx/compose/ui/platform/AndroidClipboardManager;", "composeAccessibilityDelegate", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "configurationChangeObserver", "Lkotlin/Function1;", "Landroid/content/res/Configuration;", "", "getConfigurationChangeObserver", "()Lkotlin/jvm/functions/Function1;", "setConfigurationChangeObserver", "(Lkotlin/jvm/functions/Function1;)V", "contentCaptureManager", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "getContentCaptureManager$ui_release", "()Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "setContentCaptureManager$ui_release", "(Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;)V", "value", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "setCoroutineContext", "(Lkotlin/coroutines/CoroutineContext;)V", "currentFontWeightAdjustment", "", "Landroidx/compose/ui/unit/Density;", "density", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "density$delegate", "dirtyLayers", "", "Landroidx/compose/ui/node/OwnedLayer;", "dragAndDropManager", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "getDragAndDropManager", "()Landroidx/compose/ui/draganddrop/DragAndDropManager;", "dragAndDropModifierOnDragListener", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "endApplyChangesListeners", "Landroidx/compose/runtime/collection/MutableVector;", "Lkotlin/Function0;", "focusOwner", "Landroidx/compose/ui/focus/FocusOwner;", "getFocusOwner", "()Landroidx/compose/ui/focus/FocusOwner;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "setFontFamilyResolver", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "fontFamilyResolver$delegate", "fontLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "getFontLoader$annotations", "()V", "getFontLoader", "()Landroidx/compose/ui/text/font/Font$ResourceLoader;", "forceUseMatrixCache", "", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalPosition", "Landroidx/compose/ui/unit/IntOffset;", "J", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/GraphicsContext;", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "hasPendingMeasureOrLayout", "getHasPendingMeasureOrLayout", "()Z", "hoverExitReceived", "inputModeManager", "Landroidx/compose/ui/input/InputModeManager;", "getInputModeManager", "()Landroidx/compose/ui/input/InputModeManager;", "isDrawingContent", "isLifecycleInResumedState", "isPendingInteropViewLayoutChangeDispatch", "isRenderNodeCompatible", "keyInputModifier", "Landroidx/compose/ui/Modifier;", "keyboardModifiersRequireUpdate", "lastDownPointerPosition", "Landroidx/compose/ui/geometry/Offset;", "lastMatrixRecalculationAnimationTime", "", "getLastMatrixRecalculationAnimationTime$ui_release$annotations", "getLastMatrixRecalculationAnimationTime$ui_release", "()J", "setLastMatrixRecalculationAnimationTime$ui_release", "(J)V", "layerCache", "Landroidx/compose/ui/platform/WeakCache;", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutDirection$delegate", "legacyTextInputServiceAndroid", "Landroidx/compose/ui/text/input/TextInputServiceAndroid;", "matrixToWindow", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "measureAndLayoutDelegate", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "measureIteration", "getMeasureIteration", "modifierLocalManager", "Landroidx/compose/ui/modifier/ModifierLocalManager;", "getModifierLocalManager", "()Landroidx/compose/ui/modifier/ModifierLocalManager;", "motionEventAdapter", "Landroidx/compose/ui/input/pointer/MotionEventAdapter;", "observationClearRequested", "onMeasureConstraints", "Landroidx/compose/ui/unit/Constraints;", "onViewTreeOwnersAvailable", "placementScope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "getPlacementScope", "()Landroidx/compose/ui/layout/Placeable$PlacementScope;", "pointerIconService", "Landroidx/compose/ui/input/pointer/PointerIconService;", "getPointerIconService", "()Landroidx/compose/ui/input/pointer/PointerIconService;", "pointerInputEventProcessor", "Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "postponedDirtyLayers", "previousMotionEvent", "Landroid/view/MotionEvent;", "relayoutTime", "resendMotionEventOnLayout", "resendMotionEventRunnable", "androidx/compose/ui/platform/AndroidComposeView$resendMotionEventRunnable$1", "Landroidx/compose/ui/platform/AndroidComposeView$resendMotionEventRunnable$1;", "root", "Landroidx/compose/ui/node/LayoutNode;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "rootForTest", "Landroidx/compose/ui/node/RootForTest;", "getRootForTest", "()Landroidx/compose/ui/node/RootForTest;", "rootSemanticsNode", "Landroidx/compose/ui/semantics/EmptySemanticsModifier;", "rotaryInputModifier", "scrollCapture", "Landroidx/compose/ui/scrollcapture/ScrollCapture;", "scrollCaptureInProgress", "getScrollCaptureInProgress$ui_release", "scrollChangedListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "semanticsModifier", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "semanticsOwner", "Landroidx/compose/ui/semantics/SemanticsOwner;", "getSemanticsOwner", "()Landroidx/compose/ui/semantics/SemanticsOwner;", "sendHoverExitEvent", "Ljava/lang/Runnable;", "sharedDrawScope", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "getSharedDrawScope", "()Landroidx/compose/ui/node/LayoutNodeDrawScope;", "showLayoutBounds", "getShowLayoutBounds$annotations", "getShowLayoutBounds", "setShowLayoutBounds", "(Z)V", "snapshotObserver", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "getSnapshotObserver", "()Landroidx/compose/ui/node/OwnerSnapshotObserver;", "softwareKeyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "superclassInitComplete", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", "getTextInputService", "()Landroidx/compose/ui/text/input/TextInputService;", "textInputSessionMutex", "Landroidx/compose/ui/SessionMutex;", "Landroidx/compose/ui/platform/AndroidPlatformTextInputSession;", "Ljava/util/concurrent/atomic/AtomicReference;", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "tmpMatrix", "Landroidx/compose/ui/graphics/Matrix;", "[F", "tmpPositionArray", "", "touchModeChangeListener", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "viewLayersContainer", "Landroidx/compose/ui/platform/DrawChildContainer;", "viewToWindowMatrix", "viewTreeOwners", "getViewTreeOwners", "viewTreeOwners$delegate", "Landroidx/compose/runtime/State;", "wasMeasuredWithMultipleConstraints", "windowInfo", "Landroidx/compose/ui/platform/WindowInfo;", "getWindowInfo", "()Landroidx/compose/ui/platform/WindowInfo;", "windowPosition", "windowToViewMatrix", "fontWeightAdjustmentCompat", "getFontWeightAdjustmentCompat", "(Landroid/content/res/Configuration;)I", "addAndroidView", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "layoutNode", "addExtraDataToAccessibilityNodeInfoHelper", "virtualViewId", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "extraDataKey", "", "addView", "child", "params", "Landroid/view/ViewGroup$LayoutParams;", "index", "width", "height", "values", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "autofillSupported", "boundsUpdatesAccessibilityEventLoop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "boundsUpdatesContentCaptureEventLoop", "calculateLocalPosition", "positionInWindow", "calculateLocalPosition-MK-Hz9U", "(J)J", "calculatePositionInWindow", "localPosition", "calculatePositionInWindow-MK-Hz9U", "canScrollHorizontally", "direction", "canScrollVertically", "clearChildInvalidObservations", "viewGroup", "convertMeasureSpec", "Lkotlin/ULong;", "measureSpec", "convertMeasureSpec-I7RO_PI", "(I)J", "createLayer", "drawBlock", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentLayer", "invalidateParentLayer", "explicitLayer", "dispatchDraw", "Landroid/graphics/Canvas;", "dispatchGenericMotionEvent", "motionEvent", "dispatchHoverEvent", "event", "dispatchKeyEvent", "Landroid/view/KeyEvent;", "dispatchKeyEventPreIme", "dispatchPendingInteropLayoutCallbacks", "dispatchProvideStructure", "structure", "Landroid/view/ViewStructure;", "dispatchTouchEvent", "drawAndroidView", "findNextNonChildView", "findViewByAccessibilityIdRootedAtCurrentView", "accessibilityId", "currentView", "findViewByAccessibilityIdTraversal", "focusSearch", "focused", "forceAccessibilityForTesting", "enable", "forceMeasureTheSubtree", "affectsLookahead", "getFocusDirection", "Landroidx/compose/ui/focus/FocusDirection;", "keyEvent", "Landroidx/compose/ui/input/key/KeyEvent;", "getFocusDirection-P8AzH3I", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/FocusDirection;", "getFocusedRect", "rect", "Landroid/graphics/Rect;", "handleMotionEvent", "Landroidx/compose/ui/input/pointer/ProcessResult;", "handleMotionEvent-8iAsVTc", "(Landroid/view/MotionEvent;)I", "handleRotaryEvent", "hasChangedDevices", "lastEvent", "invalidateDescendants", "invalidateLayers", "node", "invalidateLayoutNodeMeasurement", "isBadMotionEvent", "isDevicePressEvent", "isInBounds", "isPositionChanged", "localToScreen", "localToScreen-MK-Hz9U", "localTransform", "localToScreen-58bKbWc", "([F)V", "measureAndLayout", "constraints", "measureAndLayout-0kLqBqw", "(Landroidx/compose/ui/node/LayoutNode;J)V", "sendPointerUpdate", "measureAndLayoutForTest", "notifyLayerIsDirty", "layer", "isDirty", "notifyLayerIsDirty$ui_release", "onAttach", "onAttachedToWindow", "onCheckIsTextEditor", "onClearFocusForOwner", "onConfigurationChanged", "newConfig", "onCreateInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "onCreateVirtualViewTranslationRequests", "virtualIds", "", "supportedFormats", "requestsCollector", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "onDetach", "onDetachedFromWindow", "onDraw", "onEndApplyChanges", "onFetchFocusRect", "Landroidx/compose/ui/geometry/Rect;", "onFocusChanged", "gainFocus", "previouslyFocusedRect", "onInteropViewLayoutChange", "Landroidx/compose/ui/viewinterop/InteropView;", "onLayout", "changed", "l", "t", "r", "b", "onLayoutChange", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onMoveFocusInChildren", "focusDirection", "onMoveFocusInChildren-3ESFkO8", "(I)Z", "onProvideAutofillVirtualStructure", "flags", "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno", "onRequestMeasure", "forceRequest", "scheduleMeasureAndLayout", "onRequestRelayout", "onResume", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onRtlPropertiesChanged", "onScrollCaptureSearch", "localVisibleRect", "windowOffset", "Landroid/graphics/Point;", "targets", "Landroid/view/ScrollCaptureTarget;", "onSemanticsChange", "onVirtualViewTranslationResponses", "response", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "onWindowFocusChanged", "hasWindowFocus", "pack", "a", "pack-ZIaKswc", "(II)J", "recalculateWindowPosition", "recalculateWindowViewTransforms", "recycle", "recycle$ui_release", "registerOnEndApplyChangesListener", "listener", "registerOnLayoutCompletedListener", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "removeAndroidView", "requestClearInvalidObservations", "requestFocus", "requestOnPositionedCallback", "nodeToRemeasure", "screenToLocal", "positionOnScreen", "screenToLocal-MK-Hz9U", "sendKeyEvent", "sendKeyEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "sendMotionEvent", "sendMotionEvent-8iAsVTc", "sendSimulatedEvent", "action", "eventTime", "forceHover", "setAccessibilityEventBatchIntervalMillis", "intervalMillis", "setOnViewTreeOwnersAvailable", "callback", "shouldDelayChildPressedState", "startDrag", "transferData", "Landroidx/compose/ui/draganddrop/DragAndDropTransferData;", "decorationSize", "Landroidx/compose/ui/geometry/Size;", "drawDragDecoration", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "startDrag-12SF9DM", "(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", "textInputSession", "", "session", "Landroidx/compose/ui/platform/PlatformTextInputSessionScope;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePositionCacheAndDispatch", "childSizeCanAffectParentSize", "component1", "component1-VKZWuLQ", "(J)I", "component2", "component2-VKZWuLQ", "Companion", "ViewTreeOwners", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidComposeView extends android.view.ViewGroup implements androidx.compose.ui.node.Owner, androidx.compose.ui.platform.ViewRootForTest, androidx.compose.ui.input.pointer.PositionCalculator, androidx.lifecycle.DefaultLifecycleObserver {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.AndroidComposeView.Companion Companion = null;
    private static java.lang.reflect.Method getBooleanMethod;
    private static java.lang.Class<?> systemPropertiesClass;
    private androidx.compose.ui.platform.AndroidViewsHandler _androidViewsHandler;
    private final androidx.compose.ui.autofill.AndroidAutofill _autofill;
    private final androidx.compose.ui.input.InputModeManagerImpl _inputModeManager;
    private final androidx.compose.runtime.MutableState _viewTreeOwners$delegate;
    private final androidx.compose.ui.platform.WindowInfoImpl _windowInfo;
    private final androidx.compose.ui.platform.AndroidAccessibilityManager accessibilityManager;
    private final androidx.compose.ui.autofill.AutofillTree autofillTree;
    private final androidx.compose.ui.graphics.CanvasHolder canvasHolder;
    private final androidx.compose.ui.platform.AndroidClipboardManager clipboardManager;
    private final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat composeAccessibilityDelegate;
    private kotlin.jvm.functions.Function1<? super android.content.res.Configuration, kotlin.Unit> configurationChangeObserver;
    private androidx.compose.ui.contentcapture.AndroidContentCaptureManager contentCaptureManager;
    private kotlin.coroutines.CoroutineContext coroutineContext;
    private int currentFontWeightAdjustment;
    private final androidx.compose.runtime.MutableState density$delegate;
    private final java.util.List<androidx.compose.ui.node.OwnedLayer> dirtyLayers;
    private final androidx.compose.ui.draganddrop.DragAndDropManager dragAndDropManager;
    private final androidx.compose.ui.platform.DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener;
    private final androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> endApplyChangesListeners;
    private final androidx.compose.ui.focus.FocusOwner focusOwner;
    private final androidx.compose.runtime.MutableState fontFamilyResolver$delegate;
    private final androidx.compose.ui.text.font.Font.ResourceLoader fontLoader;
    private boolean forceUseMatrixCache;
    private final android.view.ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    private long globalPosition;
    private final androidx.compose.ui.graphics.GraphicsContext graphicsContext;
    private final androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack;
    private boolean hoverExitReceived;
    private boolean isDrawingContent;
    private boolean isPendingInteropViewLayoutChangeDispatch;
    private boolean isRenderNodeCompatible;
    private final androidx.compose.ui.Modifier keyInputModifier;
    private boolean keyboardModifiersRequireUpdate;
    private long lastDownPointerPosition;
    private long lastMatrixRecalculationAnimationTime;
    private final androidx.compose.ui.platform.WeakCache<androidx.compose.ui.node.OwnedLayer> layerCache;
    private final androidx.compose.runtime.MutableState layoutDirection$delegate;
    private final androidx.compose.ui.text.input.TextInputServiceAndroid legacyTextInputServiceAndroid;
    private final androidx.compose.ui.platform.CalculateMatrixToWindow matrixToWindow;
    private final androidx.compose.ui.node.MeasureAndLayoutDelegate measureAndLayoutDelegate;
    private final androidx.compose.ui.modifier.ModifierLocalManager modifierLocalManager;
    private final androidx.compose.ui.input.pointer.MotionEventAdapter motionEventAdapter;
    private boolean observationClearRequested;
    private androidx.compose.ui.unit.Constraints onMeasureConstraints;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.AndroidComposeView.ViewTreeOwners, kotlin.Unit> onViewTreeOwnersAvailable;
    private final androidx.compose.ui.input.pointer.PointerIconService pointerIconService;
    private final androidx.compose.ui.input.pointer.PointerInputEventProcessor pointerInputEventProcessor;
    private java.util.List<androidx.compose.ui.node.OwnedLayer> postponedDirtyLayers;
    private android.view.MotionEvent previousMotionEvent;
    private long relayoutTime;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> resendMotionEventOnLayout;
    private final androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1 resendMotionEventRunnable;
    private final androidx.compose.ui.node.LayoutNode root;
    private final androidx.compose.ui.node.RootForTest rootForTest;
    private final androidx.compose.ui.semantics.EmptySemanticsModifier rootSemanticsNode;
    private final androidx.compose.ui.Modifier rotaryInputModifier;
    private final androidx.compose.ui.scrollcapture.ScrollCapture scrollCapture;
    private final android.view.ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    private final androidx.compose.ui.semantics.EmptySemanticsElement semanticsModifier;
    private final androidx.compose.ui.semantics.SemanticsOwner semanticsOwner;
    private final java.lang.Runnable sendHoverExitEvent;
    private final androidx.compose.ui.node.LayoutNodeDrawScope sharedDrawScope;
    private boolean showLayoutBounds;
    private final androidx.compose.ui.node.OwnerSnapshotObserver snapshotObserver;
    private final androidx.compose.ui.platform.SoftwareKeyboardController softwareKeyboardController;
    private boolean superclassInitComplete;
    private final androidx.compose.ui.text.input.TextInputService textInputService;
    private final java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex.Session<T>> textInputSessionMutex;
    private final androidx.compose.ui.platform.TextToolbar textToolbar;
    private final float[] tmpMatrix;
    private final int[] tmpPositionArray;
    private final android.view.ViewTreeObserver.OnTouchModeChangeListener touchModeChangeListener;
    private final androidx.compose.ui.platform.ViewConfiguration viewConfiguration;
    private androidx.compose.ui.platform.DrawChildContainer viewLayersContainer;
    private final float[] viewToWindowMatrix;
    private final androidx.compose.runtime.State viewTreeOwners$delegate;
    private boolean wasMeasuredWithMultipleConstraints;
    private long windowPosition;
    private final float[] windowToViewMatrix;

    /* compiled from: AndroidComposeView.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$Companion;", "", "()V", "getBooleanMethod", "Ljava/lang/reflect/Method;", "systemPropertiesClass", "Ljava/lang/Class;", "getIsShowingLayoutBounds", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static final /* synthetic */ boolean access$getIsShowingLayoutBounds(androidx.compose.ui.platform.AndroidComposeView.Companion r0) {
                boolean r0 = r0.getIsShowingLayoutBounds()
                return r0
        }

        private final boolean getIsShowingLayoutBounds() {
                r7 = this;
                r0 = 0
                java.lang.Class r1 = androidx.compose.ui.platform.AndroidComposeView.access$getSystemPropertiesClass$cp()     // Catch: java.lang.Exception -> L51
                r2 = 0
                if (r1 != 0) goto L2e
                java.lang.String r1 = "android.os.SystemProperties"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Exception -> L51
                androidx.compose.ui.platform.AndroidComposeView.access$setSystemPropertiesClass$cp(r1)     // Catch: java.lang.Exception -> L51
                java.lang.Class r1 = androidx.compose.ui.platform.AndroidComposeView.access$getSystemPropertiesClass$cp()     // Catch: java.lang.Exception -> L51
                if (r1 == 0) goto L2a
                java.lang.String r3 = "getBoolean"
                r4 = 2
                java.lang.Class[] r4 = new java.lang.Class[r4]     // Catch: java.lang.Exception -> L51
                java.lang.Class<java.lang.String> r5 = java.lang.String.class
                r4[r0] = r5     // Catch: java.lang.Exception -> L51
                java.lang.Class r5 = java.lang.Boolean.TYPE     // Catch: java.lang.Exception -> L51
                r6 = 1
                r4[r6] = r5     // Catch: java.lang.Exception -> L51
                java.lang.reflect.Method r1 = r1.getDeclaredMethod(r3, r4)     // Catch: java.lang.Exception -> L51
                goto L2b
            L2a:
                r1 = r2
            L2b:
                androidx.compose.ui.platform.AndroidComposeView.access$setGetBooleanMethod$cp(r1)     // Catch: java.lang.Exception -> L51
            L2e:
                java.lang.reflect.Method r1 = androidx.compose.ui.platform.AndroidComposeView.access$getGetBooleanMethod$cp()     // Catch: java.lang.Exception -> L51
                if (r1 == 0) goto L43
                java.lang.String r3 = "debug.layout"
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L51
                java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}     // Catch: java.lang.Exception -> L51
                java.lang.Object r1 = r1.invoke(r2, r3)     // Catch: java.lang.Exception -> L51
                goto L44
            L43:
                r1 = r2
            L44:
                boolean r3 = r1 instanceof java.lang.Boolean     // Catch: java.lang.Exception -> L51
                if (r3 == 0) goto L4b
                r2 = r1
                java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L51
            L4b:
                if (r2 == 0) goto L51
                boolean r0 = r2.booleanValue()     // Catch: java.lang.Exception -> L51
            L51:
                return r0
        }
    }

    /* compiled from: AndroidComposeView.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "savedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;)V", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "getSavedStateRegistryOwner", "()Landroidx/savedstate/SavedStateRegistryOwner;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ViewTreeOwners {
        public static final int $stable = 8;
        private final androidx.lifecycle.LifecycleOwner lifecycleOwner;
        private final androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner;

        static {
                return
        }

        public ViewTreeOwners(androidx.lifecycle.LifecycleOwner r1, androidx.savedstate.SavedStateRegistryOwner r2) {
                r0 = this;
                r0.<init>()
                r0.lifecycleOwner = r1
                r0.savedStateRegistryOwner = r2
                return
        }

        public final androidx.lifecycle.LifecycleOwner getLifecycleOwner() {
                r1 = this;
                androidx.lifecycle.LifecycleOwner r0 = r1.lifecycleOwner
                return r0
        }

        public final androidx.savedstate.SavedStateRegistryOwner getSavedStateRegistryOwner() {
                r1 = this;
                androidx.savedstate.SavedStateRegistryOwner r0 = r1.savedStateRegistryOwner
                return r0
        }
    }

    /* renamed from: $r8$lambda$4xAewo2xS0F8prtLn-2_aehzBiM  reason: not valid java name */
    public static /* synthetic */ void m5484$r8$lambda$4xAewo2xS0F8prtLn2_aehzBiM(androidx.compose.ui.platform.AndroidComposeView r0, boolean r1) {
            touchModeChangeListener$lambda$6(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$FBV0JS_objw2nHVZq2Ihi36_bec(androidx.compose.ui.platform.AndroidComposeView r0) {
            sendHoverExitEvent$lambda$8(r0)
            return
    }

    /* renamed from: $r8$lambda$anwi6KZVel1ywLqe205EWVcD-js  reason: not valid java name */
    public static /* synthetic */ void m5485$r8$lambda$anwi6KZVel1ywLqe205EWVcDjs(androidx.compose.ui.platform.AndroidComposeView r0) {
            scrollChangedListener$lambda$5(r0)
            return
    }

    /* renamed from: $r8$lambda$iCc8VFD3-LI1S3c-DXxniqLvvJA  reason: not valid java name */
    public static /* synthetic */ void m5486$r8$lambda$iCc8VFD3LI1S3cDXxniqLvvJA(androidx.compose.ui.platform.AndroidComposeView r0) {
            globalLayoutListener$lambda$4(r0)
            return
    }

    static {
            androidx.compose.ui.platform.AndroidComposeView$Companion r0 = new androidx.compose.ui.platform.AndroidComposeView$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.AndroidComposeView.Companion = r0
            r0 = 8
            androidx.compose.ui.platform.AndroidComposeView.$stable = r0
            return
    }

    public AndroidComposeView(android.content.Context r13, kotlin.coroutines.CoroutineContext r14) {
            r12 = this;
            r12.<init>(r13)
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            r12.lastDownPointerPosition = r0
            r0 = 1
            r12.superclassInitComplete = r0
            androidx.compose.ui.node.LayoutNodeDrawScope r1 = new androidx.compose.ui.node.LayoutNodeDrawScope
            r2 = 0
            r1.<init>(r2, r0, r2)
            r12.sharedDrawScope = r1
            androidx.compose.ui.unit.Density r1 = androidx.compose.ui.unit.AndroidDensity_androidKt.Density(r13)
            androidx.compose.runtime.SnapshotMutationPolicy r3 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r3)
            r12.density$delegate = r1
            androidx.compose.ui.semantics.EmptySemanticsModifier r1 = new androidx.compose.ui.semantics.EmptySemanticsModifier
            r1.<init>()
            r12.rootSemanticsNode = r1
            androidx.compose.ui.semantics.EmptySemanticsElement r3 = new androidx.compose.ui.semantics.EmptySemanticsElement
            r3.<init>(r1)
            r12.semanticsModifier = r3
            androidx.compose.ui.focus.FocusOwnerImpl r11 = new androidx.compose.ui.focus.FocusOwnerImpl
            androidx.compose.ui.platform.AndroidComposeView$focusOwner$1 r4 = new androidx.compose.ui.platform.AndroidComposeView$focusOwner$1
            r4.<init>(r12)
            r5 = r4
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.ui.platform.AndroidComposeView$focusOwner$2 r4 = new androidx.compose.ui.platform.AndroidComposeView$focusOwner$2
            r4.<init>(r12)
            r6 = r4
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            androidx.compose.ui.platform.AndroidComposeView$focusOwner$3 r4 = new androidx.compose.ui.platform.AndroidComposeView$focusOwner$3
            r4.<init>(r12)
            r7 = r4
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.ui.platform.AndroidComposeView$focusOwner$4 r4 = new androidx.compose.ui.platform.AndroidComposeView$focusOwner$4
            r4.<init>(r12)
            r8 = r4
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            androidx.compose.ui.platform.AndroidComposeView$focusOwner$5 r4 = new androidx.compose.ui.platform.AndroidComposeView$focusOwner$5
            r4.<init>(r12)
            r9 = r4
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            androidx.compose.ui.platform.AndroidComposeView$focusOwner$6 r4 = new androidx.compose.ui.platform.AndroidComposeView$focusOwner$6
            r4.<init>(r12)
            r10 = r4
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9, r10)
            androidx.compose.ui.focus.FocusOwner r11 = (androidx.compose.ui.focus.FocusOwner) r11
            r12.focusOwner = r11
            androidx.compose.ui.platform.DragAndDropModifierOnDragListener r4 = new androidx.compose.ui.platform.DragAndDropModifierOnDragListener
            androidx.compose.ui.platform.AndroidComposeView$dragAndDropModifierOnDragListener$1 r5 = new androidx.compose.ui.platform.AndroidComposeView$dragAndDropModifierOnDragListener$1
            r5.<init>(r12)
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            r4.<init>(r5)
            r12.dragAndDropModifierOnDragListener = r4
            r12.coroutineContext = r14
            r14 = r4
            androidx.compose.ui.draganddrop.DragAndDropManager r14 = (androidx.compose.ui.draganddrop.DragAndDropManager) r14
            r12.dragAndDropManager = r14
            androidx.compose.ui.platform.WindowInfoImpl r14 = new androidx.compose.ui.platform.WindowInfoImpl
            r14.<init>()
            r12._windowInfo = r14
            androidx.compose.ui.Modifier$Companion r14 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r14 = (androidx.compose.ui.Modifier) r14
            androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1 r5 = new androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1
            r5.<init>(r12)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.input.key.KeyInputModifierKt.onKeyEvent(r14, r5)
            r12.keyInputModifier = r14
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            androidx.compose.ui.platform.AndroidComposeView$rotaryInputModifier$1 r6 = androidx.compose.ui.platform.AndroidComposeView$rotaryInputModifier$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.input.rotary.RotaryInputModifierKt.onRotaryScrollEvent(r5, r6)
            r12.rotaryInputModifier = r5
            androidx.compose.ui.graphics.CanvasHolder r6 = new androidx.compose.ui.graphics.CanvasHolder
            r6.<init>()
            r12.canvasHolder = r6
            androidx.compose.ui.node.LayoutNode r6 = new androidx.compose.ui.node.LayoutNode
            r7 = 3
            r8 = 0
            r6.<init>(r8, r8, r7, r2)
            androidx.compose.ui.layout.RootMeasurePolicy r7 = androidx.compose.ui.layout.RootMeasurePolicy.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
            r6.setMeasurePolicy(r7)
            androidx.compose.ui.unit.Density r7 = r12.getDensity()
            r6.setDensity(r7)
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.ui.Modifier r3 = r7.then(r3)
            androidx.compose.ui.Modifier r3 = r3.then(r5)
            androidx.compose.ui.Modifier r14 = r3.then(r14)
            androidx.compose.ui.focus.FocusOwner r3 = r12.getFocusOwner()
            androidx.compose.ui.Modifier r3 = r3.getModifier()
            androidx.compose.ui.Modifier r14 = r14.then(r3)
            androidx.compose.ui.Modifier r3 = r4.getModifier()
            androidx.compose.ui.Modifier r14 = r14.then(r3)
            r6.setModifier(r14)
            r12.root = r6
            r14 = r12
            androidx.compose.ui.node.RootForTest r14 = (androidx.compose.ui.node.RootForTest) r14
            r12.rootForTest = r14
            androidx.compose.ui.semantics.SemanticsOwner r14 = new androidx.compose.ui.semantics.SemanticsOwner
            androidx.compose.ui.node.LayoutNode r3 = r12.getRoot()
            r14.<init>(r3, r1)
            r12.semanticsOwner = r14
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r14 = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat
            r14.<init>(r12)
            r12.composeAccessibilityDelegate = r14
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r1 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager
            androidx.compose.ui.platform.AndroidComposeView$contentCaptureManager$1 r3 = new androidx.compose.ui.platform.AndroidComposeView$contentCaptureManager$1
            r3.<init>(r12)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r1.<init>(r12, r3)
            r12.contentCaptureManager = r1
            androidx.compose.ui.platform.AndroidAccessibilityManager r1 = new androidx.compose.ui.platform.AndroidAccessibilityManager
            r1.<init>(r13)
            r12.accessibilityManager = r1
            r1 = r12
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            androidx.compose.ui.graphics.GraphicsContext r1 = androidx.compose.ui.graphics.AndroidGraphicsContext_androidKt.GraphicsContext(r1)
            r12.graphicsContext = r1
            androidx.compose.ui.autofill.AutofillTree r1 = new androidx.compose.ui.autofill.AutofillTree
            r1.<init>()
            r12.autofillTree = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r12.dirtyLayers = r1
            androidx.compose.ui.input.pointer.MotionEventAdapter r1 = new androidx.compose.ui.input.pointer.MotionEventAdapter
            r1.<init>()
            r12.motionEventAdapter = r1
            androidx.compose.ui.input.pointer.PointerInputEventProcessor r1 = new androidx.compose.ui.input.pointer.PointerInputEventProcessor
            androidx.compose.ui.node.LayoutNode r3 = r12.getRoot()
            r1.<init>(r3)
            r12.pointerInputEventProcessor = r1
            androidx.compose.ui.platform.AndroidComposeView$configurationChangeObserver$1 r1 = androidx.compose.ui.platform.AndroidComposeView$configurationChangeObserver$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r12.configurationChangeObserver = r1
            boolean r1 = r12.autofillSupported()
            if (r1 == 0) goto L15c
            androidx.compose.ui.autofill.AndroidAutofill r1 = new androidx.compose.ui.autofill.AndroidAutofill
            r3 = r12
            android.view.View r3 = (android.view.View) r3
            androidx.compose.ui.autofill.AutofillTree r5 = r12.getAutofillTree()
            r1.<init>(r3, r5)
            goto L15d
        L15c:
            r1 = r2
        L15d:
            r12._autofill = r1
            androidx.compose.ui.platform.AndroidClipboardManager r1 = new androidx.compose.ui.platform.AndroidClipboardManager
            r1.<init>(r13)
            r12.clipboardManager = r1
            androidx.compose.ui.node.OwnerSnapshotObserver r1 = new androidx.compose.ui.node.OwnerSnapshotObserver
            androidx.compose.ui.platform.AndroidComposeView$snapshotObserver$1 r3 = new androidx.compose.ui.platform.AndroidComposeView$snapshotObserver$1
            r3.<init>(r12)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r1.<init>(r3)
            r12.snapshotObserver = r1
            androidx.compose.ui.node.MeasureAndLayoutDelegate r1 = new androidx.compose.ui.node.MeasureAndLayoutDelegate
            androidx.compose.ui.node.LayoutNode r3 = r12.getRoot()
            r1.<init>(r3)
            r12.measureAndLayoutDelegate = r1
            androidx.compose.ui.platform.AndroidViewConfiguration r1 = new androidx.compose.ui.platform.AndroidViewConfiguration
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r13)
            r1.<init>(r3)
            androidx.compose.ui.platform.ViewConfiguration r1 = (androidx.compose.ui.platform.ViewConfiguration) r1
            r12.viewConfiguration = r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            long r5 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r1, r1)
            r12.globalPosition = r5
            int[] r1 = new int[]{r8, r8}
            r12.tmpPositionArray = r1
            float[] r1 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r2, r0, r2)
            r12.tmpMatrix = r1
            float[] r3 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r2, r0, r2)
            r12.viewToWindowMatrix = r3
            float[] r3 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r2, r0, r2)
            r12.windowToViewMatrix = r3
            r5 = -1
            r12.lastMatrixRecalculationAnimationTime = r5
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r3.m3613getInfiniteF1C5BW0()
            r12.windowPosition = r5
            r12.isRenderNodeCompatible = r0
            r3 = 2
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r3, r2)
            r12._viewTreeOwners$delegate = r5
            androidx.compose.ui.platform.AndroidComposeView$viewTreeOwners$2 r5 = new androidx.compose.ui.platform.AndroidComposeView$viewTreeOwners$2
            r5.<init>(r12)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.runtime.State r5 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r5)
            r12.viewTreeOwners$delegate = r5
            androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda0 r5 = new androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda0
            r5.<init>(r12)
            r12.globalLayoutListener = r5
            androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda1 r5 = new androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda1
            r5.<init>(r12)
            r12.scrollChangedListener = r5
            androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda2 r5 = new androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda2
            r5.<init>(r12)
            r12.touchModeChangeListener = r5
            androidx.compose.ui.text.input.TextInputServiceAndroid r5 = new androidx.compose.ui.text.input.TextInputServiceAndroid
            android.view.View r6 = r12.getView()
            r7 = r12
            androidx.compose.ui.input.pointer.PositionCalculator r7 = (androidx.compose.ui.input.pointer.PositionCalculator) r7
            r5.<init>(r6, r7)
            r12.legacyTextInputServiceAndroid = r5
            androidx.compose.ui.text.input.TextInputService r6 = new androidx.compose.ui.text.input.TextInputService
            kotlin.jvm.functions.Function1 r7 = androidx.compose.ui.platform.AndroidComposeView_androidKt.getPlatformTextInputServiceInterceptor()
            java.lang.Object r5 = r7.invoke(r5)
            androidx.compose.ui.text.input.PlatformTextInputService r5 = (androidx.compose.ui.text.input.PlatformTextInputService) r5
            r6.<init>(r5)
            r12.textInputService = r6
            java.util.concurrent.atomic.AtomicReference r5 = androidx.compose.ui.SessionMutex.m3448constructorimpl()
            r12.textInputSessionMutex = r5
            androidx.compose.ui.platform.DelegatingSoftwareKeyboardController r5 = new androidx.compose.ui.platform.DelegatingSoftwareKeyboardController
            androidx.compose.ui.text.input.TextInputService r6 = r12.getTextInputService()
            r5.<init>(r6)
            androidx.compose.ui.platform.SoftwareKeyboardController r5 = (androidx.compose.ui.platform.SoftwareKeyboardController) r5
            r12.softwareKeyboardController = r5
            androidx.compose.ui.platform.AndroidFontResourceLoader r5 = new androidx.compose.ui.platform.AndroidFontResourceLoader
            r5.<init>(r13)
            androidx.compose.ui.text.font.Font$ResourceLoader r5 = (androidx.compose.ui.text.font.Font.ResourceLoader) r5
            r12.fontLoader = r5
            androidx.compose.ui.text.font.FontFamily$Resolver r5 = androidx.compose.ui.text.font.FontFamilyResolver_androidKt.createFontFamilyResolver(r13)
            androidx.compose.runtime.SnapshotMutationPolicy r6 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r5, r6)
            r12.fontFamilyResolver$delegate = r5
            android.content.res.Resources r5 = r13.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            int r5 = r12.getFontWeightAdjustmentCompat(r5)
            r12.currentFontWeightAdjustment = r5
            android.content.res.Resources r13 = r13.getResources()
            android.content.res.Configuration r13 = r13.getConfiguration()
            int r13 = r13.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r13 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.toLayoutDirection(r13)
            if (r13 != 0) goto L24f
            androidx.compose.ui.unit.LayoutDirection r13 = androidx.compose.ui.unit.LayoutDirection.Ltr
        L24f:
            androidx.compose.runtime.MutableState r13 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r13, r2, r3, r2)
            r12.layoutDirection$delegate = r13
            androidx.compose.ui.hapticfeedback.PlatformHapticFeedback r13 = new androidx.compose.ui.hapticfeedback.PlatformHapticFeedback
            r3 = r12
            android.view.View r3 = (android.view.View) r3
            r13.<init>(r3)
            androidx.compose.ui.hapticfeedback.HapticFeedback r13 = (androidx.compose.ui.hapticfeedback.HapticFeedback) r13
            r12.hapticFeedBack = r13
            androidx.compose.ui.input.InputModeManagerImpl r13 = new androidx.compose.ui.input.InputModeManagerImpl
            boolean r5 = r12.isInTouchMode()
            if (r5 == 0) goto L270
            androidx.compose.ui.input.InputMode$Companion r5 = androidx.compose.ui.input.InputMode.Companion
            int r5 = r5.m4587getTouchaOaMEAU()
            goto L276
        L270:
            androidx.compose.ui.input.InputMode$Companion r5 = androidx.compose.ui.input.InputMode.Companion
            int r5 = r5.m4586getKeyboardaOaMEAU()
        L276:
            androidx.compose.ui.platform.AndroidComposeView$_inputModeManager$1 r6 = new androidx.compose.ui.platform.AndroidComposeView$_inputModeManager$1
            r6.<init>(r12)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r13.<init>(r5, r6, r2)
            r12._inputModeManager = r13
            androidx.compose.ui.modifier.ModifierLocalManager r13 = new androidx.compose.ui.modifier.ModifierLocalManager
            r5 = r12
            androidx.compose.ui.node.Owner r5 = (androidx.compose.ui.node.Owner) r5
            r13.<init>(r5)
            r12.modifierLocalManager = r13
            androidx.compose.ui.platform.AndroidTextToolbar r13 = new androidx.compose.ui.platform.AndroidTextToolbar
            r13.<init>(r3)
            androidx.compose.ui.platform.TextToolbar r13 = (androidx.compose.ui.platform.TextToolbar) r13
            r12.textToolbar = r13
            androidx.compose.ui.platform.WeakCache r13 = new androidx.compose.ui.platform.WeakCache
            r13.<init>()
            r12.layerCache = r13
            androidx.compose.runtime.collection.MutableVector r13 = new androidx.compose.runtime.collection.MutableVector
            r6 = 16
            kotlin.jvm.functions.Function0[] r6 = new kotlin.jvm.functions.Function0[r6]
            r13.<init>(r6, r8)
            r12.endApplyChangesListeners = r13
            androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1 r13 = new androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1
            r13.<init>(r12)
            r12.resendMotionEventRunnable = r13
            androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda3 r13 = new androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda3
            r13.<init>(r12)
            r12.sendHoverExitEvent = r13
            androidx.compose.ui.platform.AndroidComposeView$resendMotionEventOnLayout$1 r13 = new androidx.compose.ui.platform.AndroidComposeView$resendMotionEventOnLayout$1
            r13.<init>(r12)
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r12.resendMotionEventOnLayout = r13
            int r13 = android.os.Build.VERSION.SDK_INT
            r6 = 29
            if (r13 >= r6) goto L2ca
            androidx.compose.ui.platform.CalculateMatrixToWindowApi21 r13 = new androidx.compose.ui.platform.CalculateMatrixToWindowApi21
            r13.<init>(r1, r2)
            goto L2cf
        L2ca:
            androidx.compose.ui.platform.CalculateMatrixToWindowApi29 r13 = new androidx.compose.ui.platform.CalculateMatrixToWindowApi29
            r13.<init>()
        L2cf:
            androidx.compose.ui.platform.CalculateMatrixToWindow r13 = (androidx.compose.ui.platform.CalculateMatrixToWindow) r13
            r12.matrixToWindow = r13
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r13 = r12.contentCaptureManager
            android.view.View$OnAttachStateChangeListener r13 = (android.view.View.OnAttachStateChangeListener) r13
            r12.addOnAttachStateChangeListener(r13)
            r12.setWillNotDraw(r8)
            r12.setFocusable(r0)
            int r13 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r13 < r1) goto L2eb
            androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsO r13 = androidx.compose.ui.platform.AndroidComposeViewVerificationHelperMethodsO.INSTANCE
            r13.focusable(r3, r0, r8)
        L2eb:
            r12.setFocusableInTouchMode(r0)
            r12.setClipChildren(r8)
            androidx.core.view.AccessibilityDelegateCompat r14 = (androidx.core.view.AccessibilityDelegateCompat) r14
            androidx.core.view.ViewCompat.setAccessibilityDelegate(r3, r14)
            androidx.compose.ui.platform.ViewRootForTest$Companion r13 = androidx.compose.ui.platform.ViewRootForTest.Companion
            kotlin.jvm.functions.Function1 r13 = r13.getOnViewCreatedCallback()
            if (r13 == 0) goto L301
            r13.invoke(r12)
        L301:
            android.view.View$OnDragListener r4 = (android.view.View.OnDragListener) r4
            r12.setOnDragListener(r4)
            androidx.compose.ui.node.LayoutNode r13 = r12.getRoot()
            r13.attach$ui_release(r5)
            int r13 = android.os.Build.VERSION.SDK_INT
            if (r13 < r6) goto L316
            androidx.compose.ui.platform.AndroidComposeViewForceDarkModeQ r13 = androidx.compose.ui.platform.AndroidComposeViewForceDarkModeQ.INSTANCE
            r13.disallowForceDark(r3)
        L316:
            int r13 = android.os.Build.VERSION.SDK_INT
            r14 = 31
            if (r13 < r14) goto L321
            androidx.compose.ui.scrollcapture.ScrollCapture r2 = new androidx.compose.ui.scrollcapture.ScrollCapture
            r2.<init>()
        L321:
            r12.scrollCapture = r2
            androidx.compose.ui.platform.AndroidComposeView$pointerIconService$1 r13 = new androidx.compose.ui.platform.AndroidComposeView$pointerIconService$1
            r13.<init>(r12)
            androidx.compose.ui.input.pointer.PointerIconService r13 = (androidx.compose.ui.input.pointer.PointerIconService) r13
            r12.pointerIconService = r13
            return
    }

    public static final /* synthetic */ void access$addExtraDataToAccessibilityNodeInfoHelper(androidx.compose.ui.platform.AndroidComposeView r0, int r1, android.view.accessibility.AccessibilityNodeInfo r2, java.lang.String r3) {
            r0.addExtraDataToAccessibilityNodeInfoHelper(r1, r2, r3)
            return
    }

    public static final /* synthetic */ boolean access$dispatchKeyEvent$s408734394(androidx.compose.ui.platform.AndroidComposeView r0, android.view.KeyEvent r1) {
            boolean r0 = super.dispatchKeyEvent(r1)
            return r0
    }

    public static final /* synthetic */ android.view.View access$findNextNonChildView(androidx.compose.ui.platform.AndroidComposeView r0, int r1) {
            android.view.View r0 = r0.findNextNonChildView(r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat access$getComposeAccessibilityDelegate$p(androidx.compose.ui.platform.AndroidComposeView r0) {
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r0.composeAccessibilityDelegate
            return r0
    }

    public static final /* synthetic */ java.lang.reflect.Method access$getGetBooleanMethod$cp() {
            java.lang.reflect.Method r0 = androidx.compose.ui.platform.AndroidComposeView.getBooleanMethod
            return r0
    }

    public static final /* synthetic */ android.view.MotionEvent access$getPreviousMotionEvent$p(androidx.compose.ui.platform.AndroidComposeView r0) {
            android.view.MotionEvent r0 = r0.previousMotionEvent
            return r0
    }

    public static final /* synthetic */ long access$getRelayoutTime$p(androidx.compose.ui.platform.AndroidComposeView r2) {
            long r0 = r2.relayoutTime
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1 access$getResendMotionEventRunnable$p(androidx.compose.ui.platform.AndroidComposeView r0) {
            androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1 r0 = r0.resendMotionEventRunnable
            return r0
    }

    public static final /* synthetic */ java.lang.Class access$getSystemPropertiesClass$cp() {
            java.lang.Class<?> r0 = androidx.compose.ui.platform.AndroidComposeView.systemPropertiesClass
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.platform.AndroidComposeView.ViewTreeOwners access$get_viewTreeOwners(androidx.compose.ui.platform.AndroidComposeView r0) {
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r0 = r0.get_viewTreeOwners()
            return r0
    }

    public static final /* synthetic */ void access$onClearFocusForOwner(androidx.compose.ui.platform.AndroidComposeView r0) {
            r0.onClearFocusForOwner()
            return
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$onFetchFocusRect(androidx.compose.ui.platform.AndroidComposeView r0) {
            androidx.compose.ui.geometry.Rect r0 = r0.onFetchFocusRect()
            return r0
    }

    /* renamed from: access$onMoveFocusInChildren-3ESFkO8  reason: not valid java name */
    public static final /* synthetic */ boolean m5487access$onMoveFocusInChildren3ESFkO8(androidx.compose.ui.platform.AndroidComposeView r0, int r1) {
            boolean r0 = r0.m5494onMoveFocusInChildren3ESFkO8(r1)
            return r0
    }

    /* renamed from: access$onRequestFocusForOwner-7o62pno  reason: not valid java name */
    public static final /* synthetic */ boolean m5488access$onRequestFocusForOwner7o62pno(androidx.compose.ui.platform.AndroidComposeView r0, androidx.compose.ui.focus.FocusDirection r1, androidx.compose.ui.geometry.Rect r2) {
            boolean r0 = r0.m5495onRequestFocusForOwner7o62pno(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$sendSimulatedEvent(androidx.compose.ui.platform.AndroidComposeView r0, android.view.MotionEvent r1, int r2, long r3, boolean r5) {
            r0.sendSimulatedEvent(r1, r2, r3, r5)
            return
    }

    public static final /* synthetic */ void access$setGetBooleanMethod$cp(java.lang.reflect.Method r0) {
            androidx.compose.ui.platform.AndroidComposeView.getBooleanMethod = r0
            return
    }

    public static final /* synthetic */ void access$setLayoutDirection(androidx.compose.ui.platform.AndroidComposeView r0, androidx.compose.ui.unit.LayoutDirection r1) {
            r0.setLayoutDirection(r1)
            return
    }

    public static final /* synthetic */ void access$setRelayoutTime$p(androidx.compose.ui.platform.AndroidComposeView r0, long r1) {
            r0.relayoutTime = r1
            return
    }

    public static final /* synthetic */ void access$setSystemPropertiesClass$cp(java.lang.Class r0) {
            androidx.compose.ui.platform.AndroidComposeView.systemPropertiesClass = r0
            return
    }

    /* renamed from: access$startDrag-12SF9DM  reason: not valid java name */
    public static final /* synthetic */ boolean m5489access$startDrag12SF9DM(androidx.compose.ui.platform.AndroidComposeView r0, androidx.compose.ui.draganddrop.DragAndDropTransferData r1, long r2, kotlin.jvm.functions.Function1 r4) {
            boolean r0 = r0.m5498startDrag12SF9DM(r1, r2, r4)
            return r0
    }

    private final void addExtraDataToAccessibilityNodeInfoHelper(int r3, android.view.accessibility.AccessibilityNodeInfo r4, java.lang.String r5) {
            r2 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r2.composeAccessibilityDelegate
            java.lang.String r0 = r0.getExtraDataTestTraversalBeforeVal$ui_release()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            r1 = -1
            if (r0 == 0) goto L21
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r2.composeAccessibilityDelegate
            androidx.collection.MutableIntIntMap r0 = r0.getIdToBeforeMap$ui_release()
            int r3 = r0.getOrDefault(r3, r1)
            if (r3 == r1) goto L40
            android.os.Bundle r4 = r4.getExtras()
            r4.putInt(r5, r3)
            goto L40
        L21:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r2.composeAccessibilityDelegate
            java.lang.String r0 = r0.getExtraDataTestTraversalAfterVal$ui_release()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L40
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r2.composeAccessibilityDelegate
            androidx.collection.MutableIntIntMap r0 = r0.getIdToAfterMap$ui_release()
            int r3 = r0.getOrDefault(r3, r1)
            if (r3 == r1) goto L40
            android.os.Bundle r4 = r4.getExtras()
            r4.putInt(r5, r3)
        L40:
            return
    }

    private final boolean autofillSupported() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    private final boolean childSizeCanAffectParentSize(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            boolean r0 = r1.wasMeasuredWithMultipleConstraints
            if (r0 != 0) goto L13
            androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()
            if (r2 == 0) goto L11
            boolean r2 = r2.getHasFixedInnerContentConstraints$ui_release()
            if (r2 != 0) goto L11
            goto L13
        L11:
            r2 = 0
            goto L14
        L13:
            r2 = 1
        L14:
            return r2
    }

    private final void clearChildInvalidObservations(android.view.ViewGroup r5) {
            r4 = this;
            int r0 = r5.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L21
            android.view.View r2 = r5.getChildAt(r1)
            boolean r3 = r2 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r3 == 0) goto L15
            androidx.compose.ui.platform.AndroidComposeView r2 = (androidx.compose.ui.platform.AndroidComposeView) r2
            r2.onEndApplyChanges()
            goto L1e
        L15:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1e
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r4.clearChildInvalidObservations(r2)
        L1e:
            int r1 = r1 + 1
            goto L5
        L21:
            return
    }

    /* renamed from: component1-VKZWuLQ  reason: not valid java name */
    private final int m5490component1VKZWuLQ(long r2) {
            r1 = this;
            r0 = 32
            long r2 = r2 >>> r0
            long r2 = kotlin.ULong.m6797constructorimpl(r2)
            int r2 = (int) r2
            return r2
    }

    /* renamed from: component2-VKZWuLQ  reason: not valid java name */
    private final int m5491component2VKZWuLQ(long r3) {
            r2 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r0
            long r3 = kotlin.ULong.m6797constructorimpl(r3)
            int r3 = (int) r3
            return r3
    }

    /* renamed from: convertMeasureSpec-I7RO_PI  reason: not valid java name */
    private final long m5492convertMeasureSpecI7RO_PI(int r4) {
            r3 = this;
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 0
            if (r0 == r1) goto L26
            if (r0 == 0) goto L1e
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto L18
            long r0 = r3.m5496packZIaKswc(r4, r4)
            goto L2a
        L18:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>()
            throw r4
        L1e:
            r4 = 2147483647(0x7fffffff, float:NaN)
            long r0 = r3.m5496packZIaKswc(r2, r4)
            goto L2a
        L26:
            long r0 = r3.m5496packZIaKswc(r2, r4)
        L2a:
            return r0
    }

    private final void dispatchPendingInteropLayoutCallbacks() {
            r1 = this;
            boolean r0 = r1.isPendingInteropViewLayoutChangeDispatch
            if (r0 == 0) goto Le
            android.view.ViewTreeObserver r0 = r1.getViewTreeObserver()
            r0.dispatchOnGlobalLayout()
            r0 = 0
            r1.isPendingInteropViewLayoutChangeDispatch = r0
        Le:
            return
    }

    private final android.view.View findNextNonChildView(int r6) {
            r5 = this;
            r0 = r5
            android.view.View r0 = (android.view.View) r0
            r1 = r0
        L4:
            if (r1 == 0) goto L22
            android.view.FocusFinder r2 = android.view.FocusFinder.getInstance()
            android.view.View r3 = r5.getRootView()
            java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.View r1 = r2.findNextFocus(r3, r1, r6)
            if (r1 == 0) goto L4
            boolean r2 = androidx.compose.ui.platform.AndroidComposeView_androidKt.access$containsDescendant(r0, r1)
            if (r2 != 0) goto L4
            return r1
        L22:
            r6 = 0
            return r6
    }

    private final android.view.View findViewByAccessibilityIdRootedAtCurrentView(int r5, android.view.View r6) {
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 >= r1) goto L44
            java.lang.String r0 = "android.view.View"
            java.lang.Class r0 = java.lang.Class.forName(r0)
            java.lang.String r1 = "getAccessibilityViewId"
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r3)
            r1 = 1
            r0.setAccessible(r1)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.Object r0 = r0.invoke(r6, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L2a
            return r6
        L2a:
            boolean r0 = r6 instanceof android.view.ViewGroup
            if (r0 == 0) goto L44
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            int r0 = r6.getChildCount()
        L34:
            if (r2 >= r0) goto L44
            android.view.View r1 = r6.getChildAt(r2)
            android.view.View r1 = r4.findViewByAccessibilityIdRootedAtCurrentView(r5, r1)
            if (r1 == 0) goto L41
            return r1
        L41:
            int r2 = r2 + 1
            goto L34
        L44:
            r5 = 0
            return r5
    }

    @kotlin.Deprecated(message = "fontLoader is deprecated, use fontFamilyResolver", replaceWith = @kotlin.ReplaceWith(expression = "fontFamilyResolver", imports = {}))
    public static /* synthetic */ void getFontLoader$annotations() {
            return
    }

    private final int getFontWeightAdjustmentCompat(android.content.res.Configuration r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L9
            int r3 = r3.fontWeightAdjustment
            goto La
        L9:
            r3 = 0
        La:
            return r3
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
            return
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
            return
    }

    private final androidx.compose.ui.platform.AndroidComposeView.ViewTreeOwners get_viewTreeOwners() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1._viewTreeOwners$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r0 = (androidx.compose.ui.platform.AndroidComposeView.ViewTreeOwners) r0
            return r0
    }

    private static final void globalLayoutListener$lambda$4(androidx.compose.ui.platform.AndroidComposeView r0) {
            r0.updatePositionCacheAndDispatch()
            return
    }

    /* renamed from: handleMotionEvent-8iAsVTc  reason: not valid java name */
    private final int m5493handleMotionEvent8iAsVTc(android.view.MotionEvent r18) {
            r17 = this;
            r9 = r17
            r0 = r18
            androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1 r1 = r9.resendMotionEventRunnable
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r9.removeCallbacks(r1)
            r10 = 0
            r17.recalculateWindowPosition(r18)     // Catch: java.lang.Throwable -> L129
            r11 = 1
            r9.forceUseMatrixCache = r11     // Catch: java.lang.Throwable -> L129
            r9.measureAndLayout(r10)     // Catch: java.lang.Throwable -> L129
            java.lang.String r1 = "AndroidOwner:onTouch"
            android.os.Trace.beginSection(r1)     // Catch: java.lang.Throwable -> L129
            int r12 = r18.getActionMasked()     // Catch: java.lang.Throwable -> L124
            android.view.MotionEvent r13 = r9.previousMotionEvent     // Catch: java.lang.Throwable -> L124
            r14 = 3
            if (r13 == 0) goto L2b
            int r1 = r13.getToolType(r10)     // Catch: java.lang.Throwable -> L124
            if (r1 != r14) goto L2b
            r15 = r11
            goto L2c
        L2b:
            r15 = r10
        L2c:
            r8 = 10
            if (r13 == 0) goto L5f
            boolean r1 = r9.hasChangedDevices(r0, r13)     // Catch: java.lang.Throwable -> L124
            if (r1 == 0) goto L5f
            boolean r1 = r9.isDevicePressEvent(r13)     // Catch: java.lang.Throwable -> L124
            if (r1 == 0) goto L42
            androidx.compose.ui.input.pointer.PointerInputEventProcessor r1 = r9.pointerInputEventProcessor     // Catch: java.lang.Throwable -> L124
            r1.processCancel()     // Catch: java.lang.Throwable -> L124
            goto L5f
        L42:
            int r1 = r13.getActionMasked()     // Catch: java.lang.Throwable -> L124
            if (r1 == r8) goto L5f
            if (r15 == 0) goto L5f
            long r4 = r13.getEventTime()     // Catch: java.lang.Throwable -> L124
            r7 = 8
            r16 = 0
            r3 = 10
            r6 = 0
            r1 = r17
            r2 = r13
            r11 = r8
            r8 = r16
            sendSimulatedEvent$default(r1, r2, r3, r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L124
            goto L60
        L5f:
            r11 = r8
        L60:
            int r1 = r0.getToolType(r10)     // Catch: java.lang.Throwable -> L124
            if (r1 != r14) goto L68
            r1 = 1
            goto L69
        L68:
            r1 = r10
        L69:
            r8 = 9
            if (r15 != 0) goto L8d
            if (r1 == 0) goto L8d
            if (r12 == r14) goto L8d
            if (r12 == r8) goto L8d
            boolean r1 = r17.isInBounds(r18)     // Catch: java.lang.Throwable -> L124
            if (r1 == 0) goto L8d
            long r4 = r18.getEventTime()     // Catch: java.lang.Throwable -> L124
            r7 = 8
            r12 = 0
            r3 = 9
            r6 = 0
            r1 = r17
            r2 = r18
            r14 = r8
            r8 = r12
            sendSimulatedEvent$default(r1, r2, r3, r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L124
            goto L8e
        L8d:
            r14 = r8
        L8e:
            if (r13 == 0) goto L93
            r13.recycle()     // Catch: java.lang.Throwable -> L124
        L93:
            android.view.MotionEvent r1 = r9.previousMotionEvent     // Catch: java.lang.Throwable -> L124
            if (r1 == 0) goto L114
            int r1 = r1.getAction()     // Catch: java.lang.Throwable -> L124
            if (r1 != r11) goto L114
            android.view.MotionEvent r1 = r9.previousMotionEvent     // Catch: java.lang.Throwable -> L124
            if (r1 == 0) goto La6
            int r1 = r1.getPointerId(r10)     // Catch: java.lang.Throwable -> L124
            goto La7
        La6:
            r1 = -1
        La7:
            int r2 = r18.getAction()     // Catch: java.lang.Throwable -> L124
            if (r2 != r14) goto Lbb
            int r2 = r18.getHistorySize()     // Catch: java.lang.Throwable -> L124
            if (r2 != 0) goto Lbb
            if (r1 < 0) goto L114
            androidx.compose.ui.input.pointer.MotionEventAdapter r2 = r9.motionEventAdapter     // Catch: java.lang.Throwable -> L124
            r2.endStream(r1)     // Catch: java.lang.Throwable -> L124
            goto L114
        Lbb:
            int r2 = r18.getAction()     // Catch: java.lang.Throwable -> L124
            if (r2 != 0) goto L114
            int r2 = r18.getHistorySize()     // Catch: java.lang.Throwable -> L124
            if (r2 != 0) goto L114
            android.view.MotionEvent r2 = r9.previousMotionEvent     // Catch: java.lang.Throwable -> L124
            r3 = 2143289344(0x7fc00000, float:NaN)
            if (r2 == 0) goto Ld2
            float r2 = r2.getX()     // Catch: java.lang.Throwable -> L124
            goto Ld3
        Ld2:
            r2 = r3
        Ld3:
            android.view.MotionEvent r4 = r9.previousMotionEvent     // Catch: java.lang.Throwable -> L124
            if (r4 == 0) goto Ldb
            float r3 = r4.getY()     // Catch: java.lang.Throwable -> L124
        Ldb:
            float r4 = r18.getX()     // Catch: java.lang.Throwable -> L124
            float r5 = r18.getY()     // Catch: java.lang.Throwable -> L124
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto Led
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 != 0) goto Led
            r2 = r10
            goto Lee
        Led:
            r2 = 1
        Lee:
            android.view.MotionEvent r3 = r9.previousMotionEvent     // Catch: java.lang.Throwable -> L124
            if (r3 == 0) goto Lf7
            long r3 = r3.getEventTime()     // Catch: java.lang.Throwable -> L124
            goto Lf9
        Lf7:
            r3 = -1
        Lf9:
            long r5 = r18.getEventTime()     // Catch: java.lang.Throwable -> L124
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L103
            r11 = 1
            goto L104
        L103:
            r11 = r10
        L104:
            if (r2 != 0) goto L108
            if (r11 == 0) goto L114
        L108:
            if (r1 < 0) goto L10f
            androidx.compose.ui.input.pointer.MotionEventAdapter r2 = r9.motionEventAdapter     // Catch: java.lang.Throwable -> L124
            r2.endStream(r1)     // Catch: java.lang.Throwable -> L124
        L10f:
            androidx.compose.ui.input.pointer.PointerInputEventProcessor r1 = r9.pointerInputEventProcessor     // Catch: java.lang.Throwable -> L124
            r1.clearPreviouslyHitModifierNodes()     // Catch: java.lang.Throwable -> L124
        L114:
            android.view.MotionEvent r1 = android.view.MotionEvent.obtainNoHistory(r18)     // Catch: java.lang.Throwable -> L124
            r9.previousMotionEvent = r1     // Catch: java.lang.Throwable -> L124
            int r0 = r17.m5497sendMotionEvent8iAsVTc(r18)     // Catch: java.lang.Throwable -> L124
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L129
            r9.forceUseMatrixCache = r10
            return r0
        L124:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L129
            throw r0     // Catch: java.lang.Throwable -> L129
        L129:
            r0 = move-exception
            r9.forceUseMatrixCache = r10
            throw r0
    }

    private final boolean handleRotaryEvent(android.view.MotionEvent r10) {
            r9 = this;
            android.content.Context r0 = r9.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            r1 = 26
            float r1 = r10.getAxisValue(r1)
            float r1 = -r1
            androidx.compose.ui.input.rotary.RotaryScrollEvent r8 = new androidx.compose.ui.input.rotary.RotaryScrollEvent
            android.content.Context r2 = r9.getContext()
            float r2 = androidx.core.view.ViewConfigurationCompat.getScaledVerticalScrollFactor(r0, r2)
            float r3 = r1 * r2
            android.content.Context r2 = r9.getContext()
            float r0 = androidx.core.view.ViewConfigurationCompat.getScaledHorizontalScrollFactor(r0, r2)
            float r4 = r1 * r0
            long r5 = r10.getEventTime()
            int r7 = r10.getDeviceId()
            r2 = r8
            r2.<init>(r3, r4, r5, r7)
            androidx.compose.ui.focus.FocusOwner r10 = r9.getFocusOwner()
            boolean r10 = r10.dispatchRotaryEvent(r8)
            return r10
    }

    private final boolean hasChangedDevices(android.view.MotionEvent r3, android.view.MotionEvent r4) {
            r2 = this;
            int r0 = r4.getSource()
            int r1 = r3.getSource()
            if (r0 != r1) goto L15
            r0 = 0
            int r4 = r4.getToolType(r0)
            int r3 = r3.getToolType(r0)
            if (r4 == r3) goto L16
        L15:
            r0 = 1
        L16:
            return r0
    }

    private final void invalidateLayers(androidx.compose.ui.node.LayoutNode r4) {
            r3 = this;
            r4.invalidateLayers$ui_release()
            androidx.compose.runtime.collection.MutableVector r4 = r4.get_children$ui_release()
            int r0 = r4.getSize()
            if (r0 <= 0) goto L1d
            java.lang.Object[] r4 = r4.getContent()
            r1 = 0
        L12:
            r2 = r4[r1]
            androidx.compose.ui.node.LayoutNode r2 = (androidx.compose.ui.node.LayoutNode) r2
            r3.invalidateLayers(r2)
            int r1 = r1 + 1
            if (r1 < r0) goto L12
        L1d:
            return
    }

    private final void invalidateLayoutNodeMeasurement(androidx.compose.ui.node.LayoutNode r5) {
            r4 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r4.measureAndLayoutDelegate
            r1 = 2
            r2 = 0
            r3 = 0
            androidx.compose.ui.node.MeasureAndLayoutDelegate.requestRemeasure$default(r0, r5, r3, r1, r2)
            androidx.compose.runtime.collection.MutableVector r5 = r5.get_children$ui_release()
            int r0 = r5.getSize()
            if (r0 <= 0) goto L21
            java.lang.Object[] r5 = r5.getContent()
        L16:
            r1 = r5[r3]
            androidx.compose.ui.node.LayoutNode r1 = (androidx.compose.ui.node.LayoutNode) r1
            r4.invalidateLayoutNodeMeasurement(r1)
            int r3 = r3 + 1
            if (r3 < r0) goto L16
        L21:
            return
    }

    private final boolean isBadMotionEvent(android.view.MotionEvent r7) {
            r6 = this;
            float r0 = r7.getX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r7.getY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r7.getRawX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r7.getRawY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            r0 = r2
            goto L45
        L44:
            r0 = r3
        L45:
            if (r0 != 0) goto L85
            int r1 = r7.getPointerCount()
            r4 = r3
        L4c:
            if (r4 >= r1) goto L85
            float r0 = r7.getX(r4)
            boolean r5 = java.lang.Float.isInfinite(r0)
            if (r5 != 0) goto L7f
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L7f
            float r0 = r7.getY(r4)
            boolean r5 = java.lang.Float.isInfinite(r0)
            if (r5 != 0) goto L7f
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L7f
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 29
            if (r0 < r5) goto L7d
            androidx.compose.ui.platform.MotionEventVerifierApi29 r0 = androidx.compose.ui.platform.MotionEventVerifierApi29.INSTANCE
            boolean r0 = r0.isValidMotionEvent(r7, r4)
            if (r0 != 0) goto L7d
            goto L7f
        L7d:
            r0 = r2
            goto L80
        L7f:
            r0 = r3
        L80:
            if (r0 != 0) goto L85
            int r4 = r4 + 1
            goto L4c
        L85:
            return r0
    }

    private final boolean isDevicePressEvent(android.view.MotionEvent r3) {
            r2 = this;
            int r0 = r3.getButtonState()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            int r3 = r3.getActionMasked()
            if (r3 == 0) goto L15
            r0 = 2
            if (r3 == r0) goto L15
            r0 = 6
            if (r3 == r0) goto L15
            r1 = 0
        L15:
            return r1
    }

    private final boolean isInBounds(android.view.MotionEvent r4) {
            r3 = this;
            float r0 = r4.getX()
            float r4 = r4.getY()
            r1 = 0
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 > 0) goto L25
            int r2 = r3.getWidth()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L25
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 > 0) goto L25
            int r0 = r3.getHeight()
            float r0 = (float) r0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L25
            r4 = 1
            goto L26
        L25:
            r4 = 0
        L26:
            return r4
    }

    private final boolean isPositionChanged(android.view.MotionEvent r5) {
            r4 = this;
            int r0 = r5.getPointerCount()
            r1 = 1
            if (r0 == r1) goto L8
            return r1
        L8:
            android.view.MotionEvent r0 = r4.previousMotionEvent
            if (r0 == 0) goto L2f
            int r2 = r0.getPointerCount()
            int r3 = r5.getPointerCount()
            if (r2 != r3) goto L2f
            float r2 = r5.getRawX()
            float r3 = r0.getRawX()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L2f
            float r5 = r5.getRawY()
            float r0 = r0.getRawY()
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 != 0) goto L2f
            r1 = 0
        L2f:
            return r1
    }

    private final void onClearFocusForOwner() {
            r1 = this;
            boolean r0 = r1.isFocused()
            if (r0 != 0) goto Lc
            boolean r0 = r1.hasFocus()
            if (r0 == 0) goto Lf
        Lc:
            super.clearFocus()
        Lf:
            return
    }

    private final androidx.compose.ui.geometry.Rect onFetchFocusRect() {
            r1 = this;
            boolean r0 = r1.isFocused()
            if (r0 == 0) goto Lf
            androidx.compose.ui.focus.FocusOwner r0 = r1.getFocusOwner()
            androidx.compose.ui.geometry.Rect r0 = r0.getFocusRect()
            goto L1b
        Lf:
            android.view.View r0 = r1.findFocus()
            if (r0 == 0) goto L1a
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.calculateBoundingRect(r0)
            goto L1b
        L1a:
            r0 = 0
        L1b:
            return r0
    }

    /* renamed from: onMoveFocusInChildren-3ESFkO8  reason: not valid java name */
    private final boolean m5494onMoveFocusInChildren3ESFkO8(int r6) {
            r5 = this;
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3518getEnterdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r6, r0)
            r1 = 0
            if (r0 != 0) goto L62
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3519getExitdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r6, r0)
            if (r0 == 0) goto L1a
            goto L62
        L1a:
            java.lang.Integer r6 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.m3525toAndroidFocusDirection3ESFkO8(r6)
            if (r6 == 0) goto L56
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            androidx.compose.ui.geometry.Rect r0 = r5.onFetchFocusRect()
            if (r0 == 0) goto L31
            android.graphics.Rect r0 = androidx.compose.ui.graphics.RectHelper_androidKt.toAndroidRect(r0)
            goto L32
        L31:
            r0 = 0
        L32:
            android.view.FocusFinder r2 = android.view.FocusFinder.getInstance()
            if (r0 != 0) goto L44
            r3 = r5
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.View r4 = r5.findFocus()
            android.view.View r2 = r2.findNextFocus(r3, r4, r6)
            goto L4b
        L44:
            r3 = r5
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            android.view.View r2 = r2.findNextFocusFromRect(r3, r0, r6)
        L4b:
            if (r2 == 0) goto L55
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r1 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.requestInteropFocus(r2, r6, r0)
        L55:
            return r1
        L56:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid focus direction"
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L62:
            return r1
    }

    /* renamed from: onRequestFocusForOwner-7o62pno  reason: not valid java name */
    private final boolean m5495onRequestFocusForOwner7o62pno(androidx.compose.ui.focus.FocusDirection r2, androidx.compose.ui.geometry.Rect r3) {
            r1 = this;
            boolean r0 = r1.isFocused()
            if (r0 != 0) goto L2d
            boolean r0 = r1.hasFocus()
            if (r0 == 0) goto Ld
            goto L2d
        Ld:
            if (r2 == 0) goto L1e
            int r2 = r2.m3514unboximpl()
            java.lang.Integer r2 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.m3525toAndroidFocusDirection3ESFkO8(r2)
            if (r2 == 0) goto L1e
            int r2 = r2.intValue()
            goto L20
        L1e:
            r2 = 130(0x82, float:1.82E-43)
        L20:
            if (r3 == 0) goto L27
            android.graphics.Rect r3 = androidx.compose.ui.graphics.RectHelper_androidKt.toAndroidRect(r3)
            goto L28
        L27:
            r3 = 0
        L28:
            boolean r2 = super.requestFocus(r2, r3)
            return r2
        L2d:
            r2 = 1
            return r2
    }

    /* renamed from: pack-ZIaKswc  reason: not valid java name */
    private final long m5496packZIaKswc(int r3, int r4) {
            r2 = this;
            long r0 = (long) r3
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            r3 = 32
            long r0 = r0 << r3
            long r0 = kotlin.ULong.m6797constructorimpl(r0)
            long r3 = (long) r4
            long r3 = kotlin.ULong.m6797constructorimpl(r3)
            long r3 = r3 | r0
            long r3 = kotlin.ULong.m6797constructorimpl(r3)
            return r3
    }

    private final void recalculateWindowPosition() {
            r6 = this;
            boolean r0 = r6.forceUseMatrixCache
            if (r0 != 0) goto L4b
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            long r2 = r6.lastMatrixRecalculationAnimationTime
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L4b
            r6.lastMatrixRecalculationAnimationTime = r0
            r6.recalculateWindowViewTransforms()
            android.view.ViewParent r0 = r6.getParent()
            r1 = r6
            android.view.View r1 = (android.view.View) r1
        L1a:
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L29
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            r0 = r1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.ViewParent r0 = r0.getParent()
            goto L1a
        L29:
            int[] r0 = r6.tmpPositionArray
            r1.getLocationOnScreen(r0)
            int[] r0 = r6.tmpPositionArray
            r2 = 0
            r3 = r0[r2]
            float r3 = (float) r3
            r4 = 1
            r5 = r0[r4]
            float r5 = (float) r5
            r1.getLocationInWindow(r0)
            int[] r0 = r6.tmpPositionArray
            r1 = r0[r2]
            float r1 = (float) r1
            r0 = r0[r4]
            float r0 = (float) r0
            float r3 = r3 - r1
            float r5 = r5 - r0
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r5)
            r6.windowPosition = r0
        L4b:
            return
    }

    private final void recalculateWindowPosition(android.view.MotionEvent r5) {
            r4 = this;
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            r4.lastMatrixRecalculationAnimationTime = r0
            r4.recalculateWindowViewTransforms()
            float[] r0 = r4.viewToWindowMatrix
            float r1 = r5.getX()
            float r2 = r5.getY()
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            long r0 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r0, r1)
            float r2 = r5.getRawX()
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r2 = r2 - r3
            float r5 = r5.getRawY()
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r5 = r5 - r0
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r5)
            r4.windowPosition = r0
            return
    }

    private final void recalculateWindowViewTransforms() {
            r3 = this;
            androidx.compose.ui.platform.CalculateMatrixToWindow r0 = r3.matrixToWindow
            r1 = r3
            android.view.View r1 = (android.view.View) r1
            float[] r2 = r3.viewToWindowMatrix
            r0.mo5514calculateMatrixToWindowEL8BTi8(r1, r2)
            float[] r0 = r3.viewToWindowMatrix
            float[] r1 = r3.windowToViewMatrix
            androidx.compose.ui.platform.InvertMatrixKt.m5540invertToJiSxe2E(r0, r1)
            return
    }

    private final void scheduleMeasureAndLayout(androidx.compose.ui.node.LayoutNode r3) {
            r2 = this;
            boolean r0 = r2.isLayoutRequested()
            if (r0 != 0) goto L41
            boolean r0 = r2.isAttachedToWindow()
            if (r0 == 0) goto L41
            if (r3 == 0) goto L2d
        Le:
            if (r3 == 0) goto L23
            androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r3.getMeasuredByParent$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            if (r0 != r1) goto L23
            boolean r0 = r2.childSizeCanAffectParentSize(r3)
            if (r0 == 0) goto L23
            androidx.compose.ui.node.LayoutNode r3 = r3.getParent$ui_release()
            goto Le
        L23:
            androidx.compose.ui.node.LayoutNode r0 = r2.getRoot()
            if (r3 != r0) goto L2d
            r2.requestLayout()
            return
        L2d:
            int r3 = r2.getWidth()
            if (r3 == 0) goto L3e
            int r3 = r2.getHeight()
            if (r3 != 0) goto L3a
            goto L3e
        L3a:
            r2.invalidate()
            goto L41
        L3e:
            r2.requestLayout()
        L41:
            return
    }

    static /* synthetic */ void scheduleMeasureAndLayout$default(androidx.compose.ui.platform.AndroidComposeView r0, androidx.compose.ui.node.LayoutNode r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.scheduleMeasureAndLayout(r1)
            return
    }

    private static final void scrollChangedListener$lambda$5(androidx.compose.ui.platform.AndroidComposeView r0) {
            r0.updatePositionCacheAndDispatch()
            return
    }

    private static final void sendHoverExitEvent$lambda$8(androidx.compose.ui.platform.AndroidComposeView r3) {
            r0 = 0
            r3.hoverExitReceived = r0
            android.view.MotionEvent r0 = r3.previousMotionEvent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r0.getActionMasked()
            r2 = 10
            if (r1 != r2) goto L14
            r3.m5497sendMotionEvent8iAsVTc(r0)
            return
        L14:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "The ACTION_HOVER_EXIT event was not cleared."
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
    }

    /* renamed from: sendMotionEvent-8iAsVTc  reason: not valid java name */
    private final int m5497sendMotionEvent8iAsVTc(android.view.MotionEvent r7) {
            r6 = this;
            boolean r0 = r6.keyboardModifiersRequireUpdate
            r1 = 0
            if (r0 == 0) goto L14
            r6.keyboardModifiersRequireUpdate = r1
            androidx.compose.ui.platform.WindowInfoImpl r0 = r6._windowInfo
            int r2 = r7.getMetaState()
            int r2 = androidx.compose.ui.input.pointer.PointerKeyboardModifiers.m5109constructorimpl(r2)
            r0.m5576setKeyboardModifiers5xRPYO0(r2)
        L14:
            androidx.compose.ui.input.pointer.MotionEventAdapter r0 = r6.motionEventAdapter
            r2 = r6
            androidx.compose.ui.input.pointer.PositionCalculator r2 = (androidx.compose.ui.input.pointer.PositionCalculator) r2
            androidx.compose.ui.input.pointer.PointerInputEvent r0 = r0.convertToPointerInputEvent$ui_release(r7, r2)
            if (r0 == 0) goto L72
            java.util.List r1 = r0.getPointers()
            int r3 = r1.size()
            int r3 = r3 + (-1)
            if (r3 < 0) goto L40
        L2b:
            int r4 = r3 + (-1)
            java.lang.Object r3 = r1.get(r3)
            r5 = r3
            androidx.compose.ui.input.pointer.PointerInputEventData r5 = (androidx.compose.ui.input.pointer.PointerInputEventData) r5
            boolean r5 = r5.getDown()
            if (r5 == 0) goto L3b
            goto L41
        L3b:
            if (r4 >= 0) goto L3e
            goto L40
        L3e:
            r3 = r4
            goto L2b
        L40:
            r3 = 0
        L41:
            androidx.compose.ui.input.pointer.PointerInputEventData r3 = (androidx.compose.ui.input.pointer.PointerInputEventData) r3
            if (r3 == 0) goto L4b
            long r3 = r3.m5063getPositionF1C5BW0()
            r6.lastDownPointerPosition = r3
        L4b:
            androidx.compose.ui.input.pointer.PointerInputEventProcessor r1 = r6.pointerInputEventProcessor
            boolean r3 = r6.isInBounds(r7)
            int r0 = r1.m5068processBIzXfog(r0, r2, r3)
            int r1 = r7.getActionMasked()
            if (r1 == 0) goto L5e
            r2 = 5
            if (r1 != r2) goto L7b
        L5e:
            boolean r1 = androidx.compose.ui.input.pointer.ProcessResult.m5135getDispatchedToAPointerInputModifierimpl(r0)
            if (r1 != 0) goto L7b
            androidx.compose.ui.input.pointer.MotionEventAdapter r1 = r6.motionEventAdapter
            int r2 = r7.getActionIndex()
            int r7 = r7.getPointerId(r2)
            r1.endStream(r7)
            goto L7b
        L72:
            androidx.compose.ui.input.pointer.PointerInputEventProcessor r7 = r6.pointerInputEventProcessor
            r7.processCancel()
            int r0 = androidx.compose.ui.input.pointer.PointerInputEventProcessorKt.ProcessResult(r1, r1)
        L7b:
            return r0
    }

    private final void sendSimulatedEvent(android.view.MotionEvent r19, int r20, long r21, boolean r23) {
            r18 = this;
            r0 = r18
            r1 = r19
            r5 = r20
            int r2 = r19.getActionMasked()
            r3 = -1
            r4 = 0
            r15 = 1
            if (r2 == r15) goto L18
            r6 = 6
            if (r2 == r6) goto L13
            goto L21
        L13:
            int r3 = r19.getActionIndex()
            goto L21
        L18:
            r2 = 9
            if (r5 == r2) goto L21
            r2 = 10
            if (r5 == r2) goto L21
            r3 = r4
        L21:
            int r2 = r19.getPointerCount()
            if (r3 < 0) goto L29
            r6 = r15
            goto L2a
        L29:
            r6 = r4
        L2a:
            int r6 = r2 - r6
            if (r6 != 0) goto L2f
            return
        L2f:
            android.view.MotionEvent$PointerProperties[] r7 = new android.view.MotionEvent.PointerProperties[r6]
            r2 = r4
        L32:
            if (r2 >= r6) goto L3e
            android.view.MotionEvent$PointerProperties r8 = new android.view.MotionEvent$PointerProperties
            r8.<init>()
            r7[r2] = r8
            int r2 = r2 + 1
            goto L32
        L3e:
            android.view.MotionEvent$PointerCoords[] r8 = new android.view.MotionEvent.PointerCoords[r6]
            r2 = r4
        L41:
            if (r2 >= r6) goto L4d
            android.view.MotionEvent$PointerCoords r9 = new android.view.MotionEvent$PointerCoords
            r9.<init>()
            r8[r2] = r9
            int r2 = r2 + 1
            goto L41
        L4d:
            r2 = r4
        L4e:
            if (r2 >= r6) goto L7e
            if (r3 < 0) goto L57
            if (r2 >= r3) goto L55
            goto L57
        L55:
            r9 = r15
            goto L58
        L57:
            r9 = r4
        L58:
            int r9 = r9 + r2
            r10 = r7[r2]
            r1.getPointerProperties(r9, r10)
            r10 = r8[r2]
            r1.getPointerCoords(r9, r10)
            float r9 = r10.x
            float r11 = r10.y
            long r11 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r11)
            long r11 = r0.mo5128localToScreenMKHz9U(r11)
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
            r10.x = r9
            float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r11)
            r10.y = r9
            int r2 = r2 + 1
            goto L4e
        L7e:
            if (r23 == 0) goto L82
            r10 = r4
            goto L87
        L82:
            int r2 = r19.getButtonState()
            r10 = r2
        L87:
            long r2 = r19.getDownTime()
            long r11 = r19.getEventTime()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L96
            r2 = r21
            goto L9a
        L96:
            long r2 = r19.getDownTime()
        L9a:
            int r9 = r19.getMetaState()
            float r11 = r19.getXPrecision()
            float r12 = r19.getYPrecision()
            int r13 = r19.getDeviceId()
            int r14 = r19.getEdgeFlags()
            int r16 = r19.getSource()
            int r17 = r19.getFlags()
            r1 = r2
            r3 = r21
            r5 = r20
            r15 = r16
            r16 = r17
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r1, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.ui.input.pointer.MotionEventAdapter r2 = r0.motionEventAdapter
            r3 = r0
            androidx.compose.ui.input.pointer.PositionCalculator r3 = (androidx.compose.ui.input.pointer.PositionCalculator) r3
            androidx.compose.ui.input.pointer.PointerInputEvent r2 = r2.convertToPointerInputEvent$ui_release(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.ui.input.pointer.PointerInputEventProcessor r4 = r0.pointerInputEventProcessor
            r5 = 1
            r4.m5068processBIzXfog(r2, r3, r5)
            r1.recycle()
            return
    }

    static /* synthetic */ void sendSimulatedEvent$default(androidx.compose.ui.platform.AndroidComposeView r6, android.view.MotionEvent r7, int r8, long r9, boolean r11, int r12, java.lang.Object r13) {
            r12 = r12 & 8
            if (r12 == 0) goto L5
            r11 = 1
        L5:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.sendSimulatedEvent(r1, r2, r3, r5)
            return
    }

    private void setDensity(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.density$delegate
            r0.setValue(r2)
            return
    }

    private void setFontFamilyResolver(androidx.compose.ui.text.font.FontFamily.Resolver r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.fontFamilyResolver$delegate
            r0.setValue(r2)
            return
    }

    private void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.layoutDirection$delegate
            r0.setValue(r2)
            return
    }

    private final void set_viewTreeOwners(androidx.compose.ui.platform.AndroidComposeView.ViewTreeOwners r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1._viewTreeOwners$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: startDrag-12SF9DM  reason: not valid java name */
    private final boolean m5498startDrag12SF9DM(androidx.compose.ui.draganddrop.DragAndDropTransferData r9, long r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r12) {
            r8 = this;
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            float r1 = r1.density
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            androidx.compose.ui.unit.Density r3 = androidx.compose.ui.unit.DensityKt.Density(r1, r0)
            androidx.compose.ui.draganddrop.ComposeDragShadowBuilder r0 = new androidx.compose.ui.draganddrop.ComposeDragShadowBuilder
            r7 = 0
            r2 = r0
            r4 = r10
            r6 = r12
            r2.<init>(r3, r4, r6, r7)
            androidx.compose.ui.platform.AndroidComposeViewStartDragAndDropN r10 = androidx.compose.ui.platform.AndroidComposeViewStartDragAndDropN.INSTANCE
            r11 = r8
            android.view.View r11 = (android.view.View) r11
            boolean r9 = r10.startDragAndDrop(r11, r9, r0)
            return r9
    }

    private static final void touchModeChangeListener$lambda$6(androidx.compose.ui.platform.AndroidComposeView r0, boolean r1) {
            androidx.compose.ui.input.InputModeManagerImpl r0 = r0._inputModeManager
            if (r1 == 0) goto Lb
            androidx.compose.ui.input.InputMode$Companion r1 = androidx.compose.ui.input.InputMode.Companion
            int r1 = r1.m4587getTouchaOaMEAU()
            goto L11
        Lb:
            androidx.compose.ui.input.InputMode$Companion r1 = androidx.compose.ui.input.InputMode.Companion
            int r1 = r1.m4586getKeyboardaOaMEAU()
        L11:
            r0.m4590setInputModeiuPiT84(r1)
            return
    }

    private final void updatePositionCacheAndDispatch() {
            r8 = this;
            int[] r0 = r8.tmpPositionArray
            r8.getLocationOnScreen(r0)
            long r0 = r8.globalPosition
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            int[] r1 = r8.tmpPositionArray
            r3 = 0
            r4 = r1[r3]
            r5 = 1
            if (r2 != r4) goto L1b
            r6 = r1[r5]
            if (r0 == r6) goto L3a
        L1b:
            r1 = r1[r5]
            long r6 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r4, r1)
            r8.globalPosition = r6
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == r1) goto L3a
            if (r0 == r1) goto L3a
            androidx.compose.ui.node.LayoutNode r0 = r8.getRoot()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.getLayoutDelegate$ui_release()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r0.getMeasurePassDelegate$ui_release()
            r0.notifyChildrenUsingCoordinatesWhilePlacing()
            r3 = r5
        L3a:
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r8.measureAndLayoutDelegate
            r0.dispatchOnPositionedCallbacks(r3)
            return
    }

    public final void addAndroidView(androidx.compose.ui.viewinterop.AndroidViewHolder r3, androidx.compose.ui.node.LayoutNode r4) {
            r2 = this;
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r2.getAndroidViewsHandler$ui_release()
            java.util.HashMap r0 = r0.getHolderToLayoutNode()
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r3, r4)
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r2.getAndroidViewsHandler$ui_release()
            r1 = r3
            android.view.View r1 = (android.view.View) r1
            r0.addView(r1)
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r2.getAndroidViewsHandler$ui_release()
            java.util.HashMap r0 = r0.getLayoutNodeToHolder()
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r4, r3)
            r0 = 1
            r3.setImportantForAccessibility(r0)
            androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1 r3 = new androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1
            r3.<init>(r2, r4, r2)
            androidx.core.view.AccessibilityDelegateCompat r3 = (androidx.core.view.AccessibilityDelegateCompat) r3
            androidx.core.view.ViewCompat.setAccessibilityDelegate(r1, r3)
            return
    }

    @Override // android.view.ViewGroup
    public void addView(android.view.View r2) {
            r1 = this;
            r0 = -1
            r1.addView(r2, r0)
            return
    }

    @Override // android.view.ViewGroup
    public void addView(android.view.View r2, int r3) {
            r1 = this;
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            if (r0 != 0) goto Ld
            android.view.ViewGroup$LayoutParams r0 = r1.generateDefaultLayoutParams()
        Ld:
            r1.addView(r2, r3, r0)
            return
    }

    @Override // android.view.ViewGroup
    public void addView(android.view.View r2, int r3, int r4) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r1.generateDefaultLayoutParams()
            r0.width = r3
            r0.height = r4
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r3 = -1
            r1.addView(r2, r3, r0)
            return
    }

    @Override // android.view.ViewGroup
    public void addView(android.view.View r2, int r3, android.view.ViewGroup.LayoutParams r4) {
            r1 = this;
            r0 = 1
            r1.addViewInLayout(r2, r3, r4, r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(android.view.View r2, android.view.ViewGroup.LayoutParams r3) {
            r1 = this;
            r0 = -1
            r1.addView(r2, r0, r3)
            return
    }

    @Override // android.view.View
    public void autofill(android.util.SparseArray<android.view.autofill.AutofillValue> r2) {
            r1 = this;
            boolean r0 = r1.autofillSupported()
            if (r0 == 0) goto Ld
            androidx.compose.ui.autofill.AndroidAutofill r0 = r1._autofill
            if (r0 == 0) goto Ld
            androidx.compose.ui.autofill.AndroidAutofill_androidKt.performAutofill(r0, r2)
        Ld:
            return
    }

    public final java.lang.Object boundsUpdatesAccessibilityEventLoop(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r1.composeAccessibilityDelegate
            java.lang.Object r2 = r0.boundsUpdatesEventLoop$ui_release(r2)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public final java.lang.Object boundsUpdatesContentCaptureEventLoop(kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0 = r1.contentCaptureManager
            java.lang.Object r2 = r0.boundsUpdatesEventLoop$ui_release(r2)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    @Override // androidx.compose.ui.node.Owner
    /* renamed from: calculateLocalPosition-MK-Hz9U */
    public long mo5463calculateLocalPositionMKHz9U(long r2) {
            r1 = this;
            r1.recalculateWindowPosition()
            float[] r0 = r1.windowToViewMatrix
            long r2 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r0, r2)
            return r2
    }

    @Override // androidx.compose.ui.node.Owner
    /* renamed from: calculatePositionInWindow-MK-Hz9U */
    public long mo5464calculatePositionInWindowMKHz9U(long r2) {
            r1 = this;
            r1.recalculateWindowPosition()
            float[] r0 = r1.viewToWindowMatrix
            long r2 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r0, r2)
            return r2
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int r5) {
            r4 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r4.composeAccessibilityDelegate
            r1 = 0
            long r2 = r4.lastDownPointerPosition
            boolean r5 = r0.m5508canScroll0AR0LA0$ui_release(r1, r5, r2)
            return r5
    }

    @Override // android.view.View
    public boolean canScrollVertically(int r5) {
            r4 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r4.composeAccessibilityDelegate
            r1 = 1
            long r2 = r4.lastDownPointerPosition
            boolean r5 = r0.m5508canScroll0AR0LA0$ui_release(r1, r5, r2)
            return r5
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.node.OwnedLayer createLayer(kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9, androidx.compose.ui.graphics.layer.GraphicsLayer r10) {
            r7 = this;
            if (r10 == 0) goto L10
            androidx.compose.ui.platform.GraphicsLayerOwnerLayer r6 = new androidx.compose.ui.platform.GraphicsLayerOwnerLayer
            r2 = 0
            r0 = r6
            r1 = r10
            r3 = r7
            r4 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.node.OwnedLayer r6 = (androidx.compose.ui.node.OwnedLayer) r6
            return r6
        L10:
            androidx.compose.ui.platform.WeakCache<androidx.compose.ui.node.OwnedLayer> r10 = r7.layerCache
            java.lang.Object r10 = r10.pop()
            androidx.compose.ui.node.OwnedLayer r10 = (androidx.compose.ui.node.OwnedLayer) r10
            if (r10 == 0) goto L1e
            r10.reuseLayer(r8, r9)
            return r10
        L1e:
            boolean r10 = r7.isHardwareAccelerated()
            if (r10 == 0) goto L42
            int r10 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r10 == r0) goto L42
            androidx.compose.ui.platform.GraphicsLayerOwnerLayer r10 = new androidx.compose.ui.platform.GraphicsLayerOwnerLayer
            androidx.compose.ui.graphics.GraphicsContext r0 = r7.getGraphicsContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r0.createGraphicsLayer()
            androidx.compose.ui.graphics.GraphicsContext r3 = r7.getGraphicsContext()
            r1 = r10
            r4 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.ui.node.OwnedLayer r10 = (androidx.compose.ui.node.OwnedLayer) r10
            return r10
        L42:
            boolean r10 = r7.isHardwareAccelerated()
            if (r10 == 0) goto L57
            boolean r10 = r7.isRenderNodeCompatible
            if (r10 == 0) goto L57
            androidx.compose.ui.platform.RenderNodeLayer r10 = new androidx.compose.ui.platform.RenderNodeLayer     // Catch: java.lang.Throwable -> L54
            r10.<init>(r7, r8, r9)     // Catch: java.lang.Throwable -> L54
            androidx.compose.ui.node.OwnedLayer r10 = (androidx.compose.ui.node.OwnedLayer) r10     // Catch: java.lang.Throwable -> L54
            return r10
        L54:
            r10 = 0
            r7.isRenderNodeCompatible = r10
        L57:
            androidx.compose.ui.platform.DrawChildContainer r10 = r7.viewLayersContainer
            if (r10 != 0) goto L95
            androidx.compose.ui.platform.ViewLayer$Companion r10 = androidx.compose.ui.platform.ViewLayer.Companion
            boolean r10 = r10.getHasRetrievedMethod()
            if (r10 != 0) goto L71
            androidx.compose.ui.platform.ViewLayer$Companion r10 = androidx.compose.ui.platform.ViewLayer.Companion
            android.view.View r0 = new android.view.View
            android.content.Context r1 = r7.getContext()
            r0.<init>(r1)
            r10.updateDisplayList(r0)
        L71:
            androidx.compose.ui.platform.ViewLayer$Companion r10 = androidx.compose.ui.platform.ViewLayer.Companion
            boolean r10 = r10.getShouldUseDispatchDraw()
            if (r10 == 0) goto L83
            androidx.compose.ui.platform.DrawChildContainer r10 = new androidx.compose.ui.platform.DrawChildContainer
            android.content.Context r0 = r7.getContext()
            r10.<init>(r0)
            goto L8e
        L83:
            androidx.compose.ui.platform.ViewLayerContainer r10 = new androidx.compose.ui.platform.ViewLayerContainer
            android.content.Context r0 = r7.getContext()
            r10.<init>(r0)
            androidx.compose.ui.platform.DrawChildContainer r10 = (androidx.compose.ui.platform.DrawChildContainer) r10
        L8e:
            r7.viewLayersContainer = r10
            android.view.View r10 = (android.view.View) r10
            r7.addView(r10)
        L95:
            androidx.compose.ui.platform.ViewLayer r10 = new androidx.compose.ui.platform.ViewLayer
            androidx.compose.ui.platform.DrawChildContainer r0 = r7.viewLayersContainer
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r10.<init>(r7, r0, r8, r9)
            androidx.compose.ui.node.OwnedLayer r10 = (androidx.compose.ui.node.OwnedLayer) r10
            return r10
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas r7) {
            r6 = this;
            boolean r0 = r6.isAttachedToWindow()
            if (r0 != 0) goto Ld
            androidx.compose.ui.node.LayoutNode r0 = r6.getRoot()
            r6.invalidateLayers(r0)
        Ld:
            r0 = r6
            androidx.compose.ui.node.Owner r0 = (androidx.compose.ui.node.Owner) r0
            r1 = 0
            r2 = 1
            r3 = 0
            androidx.compose.ui.node.Owner.measureAndLayout$default(r0, r1, r2, r3)
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            r0.sendApplyNotifications()
            r6.isDrawingContent = r2
            androidx.compose.ui.graphics.CanvasHolder r0 = r6.canvasHolder
            androidx.compose.ui.graphics.AndroidCanvas r2 = r0.getAndroidCanvas()
            android.graphics.Canvas r2 = r2.getInternalCanvas()
            androidx.compose.ui.graphics.AndroidCanvas r4 = r0.getAndroidCanvas()
            r4.setInternalCanvas(r7)
            androidx.compose.ui.graphics.AndroidCanvas r4 = r0.getAndroidCanvas()
            androidx.compose.ui.graphics.Canvas r4 = (androidx.compose.ui.graphics.Canvas) r4
            androidx.compose.ui.node.LayoutNode r5 = r6.getRoot()
            r5.draw$ui_release(r4, r3)
            androidx.compose.ui.graphics.AndroidCanvas r0 = r0.getAndroidCanvas()
            r0.setInternalCanvas(r2)
            java.util.List<androidx.compose.ui.node.OwnedLayer> r0 = r6.dirtyLayers
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L63
            java.util.List<androidx.compose.ui.node.OwnedLayer> r0 = r6.dirtyLayers
            int r0 = r0.size()
            r2 = r1
        L53:
            if (r2 >= r0) goto L63
            java.util.List<androidx.compose.ui.node.OwnedLayer> r3 = r6.dirtyLayers
            java.lang.Object r3 = r3.get(r2)
            androidx.compose.ui.node.OwnedLayer r3 = (androidx.compose.ui.node.OwnedLayer) r3
            r3.updateDisplayList()
            int r2 = r2 + 1
            goto L53
        L63:
            androidx.compose.ui.platform.ViewLayer$Companion r0 = androidx.compose.ui.platform.ViewLayer.Companion
            boolean r0 = r0.getShouldUseDispatchDraw()
            if (r0 == 0) goto L79
            int r0 = r7.save()
            r2 = 0
            r7.clipRect(r2, r2, r2, r2)
            super.dispatchDraw(r7)
            r7.restoreToCount(r0)
        L79:
            java.util.List<androidx.compose.ui.node.OwnedLayer> r7 = r6.dirtyLayers
            r7.clear()
            r6.isDrawingContent = r1
            java.util.List<androidx.compose.ui.node.OwnedLayer> r7 = r6.postponedDirtyLayers
            if (r7 == 0) goto L92
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.util.List<androidx.compose.ui.node.OwnedLayer> r0 = r6.dirtyLayers
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            r0.addAll(r1)
            r7.clear()
        L92:
            return
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(android.view.MotionEvent r3) {
            r2 = this;
            boolean r0 = r2.hoverExitReceived
            r1 = 8
            if (r0 == 0) goto L1a
            java.lang.Runnable r0 = r2.sendHoverExitEvent
            r2.removeCallbacks(r0)
            int r0 = r3.getActionMasked()
            if (r0 != r1) goto L15
            r0 = 0
            r2.hoverExitReceived = r0
            goto L1a
        L15:
            java.lang.Runnable r0 = r2.sendHoverExitEvent
            r0.run()
        L1a:
            int r0 = r3.getActionMasked()
            if (r0 != r1) goto L48
            boolean r0 = r2.isBadMotionEvent(r3)
            if (r0 != 0) goto L43
            boolean r0 = r2.isAttachedToWindow()
            if (r0 != 0) goto L2d
            goto L43
        L2d:
            r0 = 4194304(0x400000, float:5.877472E-39)
            boolean r0 = r3.isFromSource(r0)
            if (r0 == 0) goto L3a
            boolean r3 = r2.handleRotaryEvent(r3)
            goto L4c
        L3a:
            int r3 = r2.m5493handleMotionEvent8iAsVTc(r3)
            boolean r3 = androidx.compose.ui.input.pointer.ProcessResult.m5135getDispatchedToAPointerInputModifierimpl(r3)
            goto L4c
        L43:
            boolean r3 = super.dispatchGenericMotionEvent(r3)
            goto L4c
        L48:
            boolean r3 = super.dispatchGenericMotionEvent(r3)
        L4c:
            return r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(android.view.MotionEvent r5) {
            r4 = this;
            boolean r0 = r4.hoverExitReceived
            if (r0 == 0) goto Le
            java.lang.Runnable r0 = r4.sendHoverExitEvent
            r4.removeCallbacks(r0)
            java.lang.Runnable r0 = r4.sendHoverExitEvent
            r0.run()
        Le:
            boolean r0 = r4.isBadMotionEvent(r5)
            r1 = 0
            if (r0 != 0) goto L69
            boolean r0 = r4.isAttachedToWindow()
            if (r0 != 0) goto L1c
            goto L69
        L1c:
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r4.composeAccessibilityDelegate
            r0.dispatchHoverEvent$ui_release(r5)
            int r0 = r5.getActionMasked()
            r2 = 7
            if (r0 == r2) goto L59
            r2 = 10
            if (r0 == r2) goto L2d
            goto L60
        L2d:
            boolean r0 = r4.isInBounds(r5)
            if (r0 == 0) goto L60
            int r0 = r5.getToolType(r1)
            r2 = 3
            if (r0 != r2) goto L41
            int r0 = r5.getButtonState()
            if (r0 == 0) goto L41
            return r1
        L41:
            android.view.MotionEvent r0 = r4.previousMotionEvent
            if (r0 == 0) goto L48
            r0.recycle()
        L48:
            android.view.MotionEvent r5 = android.view.MotionEvent.obtainNoHistory(r5)
            r4.previousMotionEvent = r5
            r5 = 1
            r4.hoverExitReceived = r5
            java.lang.Runnable r5 = r4.sendHoverExitEvent
            r2 = 8
            r4.postDelayed(r5, r2)
            return r1
        L59:
            boolean r0 = r4.isPositionChanged(r5)
            if (r0 != 0) goto L60
            return r1
        L60:
            int r5 = r4.m5493handleMotionEvent8iAsVTc(r5)
            boolean r5 = androidx.compose.ui.input.pointer.ProcessResult.m5135getDispatchedToAPointerInputModifierimpl(r5)
            return r5
        L69:
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(android.view.KeyEvent r5) {
            r4 = this;
            boolean r0 = r4.isFocused()
            if (r0 == 0) goto L2e
            androidx.compose.ui.platform.WindowInfoImpl r0 = r4._windowInfo
            int r1 = r5.getMetaState()
            int r1 = androidx.compose.ui.input.pointer.PointerKeyboardModifiers.m5109constructorimpl(r1)
            r0.m5576setKeyboardModifiers5xRPYO0(r1)
            androidx.compose.ui.focus.FocusOwner r0 = r4.getFocusOwner()
            android.view.KeyEvent r1 = androidx.compose.ui.input.key.KeyEvent.m4888constructorimpl(r5)
            r2 = 2
            r3 = 0
            boolean r0 = androidx.compose.ui.focus.FocusOwner.m3527dispatchKeyEventYhN2O0w$default(r0, r1, r3, r2, r3)
            if (r0 != 0) goto L2c
            boolean r5 = super.dispatchKeyEvent(r5)
            if (r5 == 0) goto L2a
            goto L2c
        L2a:
            r5 = 0
            goto L41
        L2c:
            r5 = 1
            goto L41
        L2e:
            androidx.compose.ui.focus.FocusOwner r0 = r4.getFocusOwner()
            android.view.KeyEvent r1 = androidx.compose.ui.input.key.KeyEvent.m4888constructorimpl(r5)
            androidx.compose.ui.platform.AndroidComposeView$dispatchKeyEvent$1 r2 = new androidx.compose.ui.platform.AndroidComposeView$dispatchKeyEvent$1
            r2.<init>(r4, r5)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            boolean r5 = r0.mo3530dispatchKeyEventYhN2O0w(r1, r2)
        L41:
            return r5
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(android.view.KeyEvent r3) {
            r2 = this;
            boolean r0 = r2.isFocused()
            if (r0 == 0) goto L14
            androidx.compose.ui.focus.FocusOwner r0 = r2.getFocusOwner()
            android.view.KeyEvent r1 = androidx.compose.ui.input.key.KeyEvent.m4888constructorimpl(r3)
            boolean r0 = r0.mo3529dispatchInterceptedSoftKeyboardEventZmokQxo(r1)
            if (r0 != 0) goto L1a
        L14:
            boolean r3 = super.dispatchKeyEventPreIme(r3)
            if (r3 == 0) goto L1c
        L1a:
            r3 = 1
            goto L1d
        L1c:
            r3 = 0
        L1d:
            return r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(android.view.ViewStructure r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 >= r1) goto L10
            androidx.compose.ui.platform.AndroidComposeViewAssistHelperMethodsO r0 = androidx.compose.ui.platform.AndroidComposeViewAssistHelperMethodsO.INSTANCE
            android.view.View r1 = r2.getView()
            r0.setClassName(r3, r1)
            goto L13
        L10:
            super.dispatchProvideStructure(r3)
        L13:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(android.view.MotionEvent r4) {
            r3 = this;
            boolean r0 = r3.hoverExitReceived
            r1 = 0
            if (r0 == 0) goto L24
            java.lang.Runnable r0 = r3.sendHoverExitEvent
            r3.removeCallbacks(r0)
            android.view.MotionEvent r0 = r3.previousMotionEvent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r4.getActionMasked()
            if (r2 != 0) goto L1f
            boolean r0 = r3.hasChangedDevices(r4, r0)
            if (r0 == 0) goto L1c
            goto L1f
        L1c:
            r3.hoverExitReceived = r1
            goto L24
        L1f:
            java.lang.Runnable r0 = r3.sendHoverExitEvent
            r0.run()
        L24:
            boolean r0 = r3.isBadMotionEvent(r4)
            if (r0 != 0) goto L56
            boolean r0 = r3.isAttachedToWindow()
            if (r0 != 0) goto L31
            goto L56
        L31:
            int r0 = r4.getActionMasked()
            r2 = 2
            if (r0 != r2) goto L3f
            boolean r0 = r3.isPositionChanged(r4)
            if (r0 != 0) goto L3f
            return r1
        L3f:
            int r4 = r3.m5493handleMotionEvent8iAsVTc(r4)
            boolean r0 = androidx.compose.ui.input.pointer.ProcessResult.m5134getAnyMovementConsumedimpl(r4)
            if (r0 == 0) goto L51
            android.view.ViewParent r0 = r3.getParent()
            r1 = 1
            r0.requestDisallowInterceptTouchEvent(r1)
        L51:
            boolean r4 = androidx.compose.ui.input.pointer.ProcessResult.m5135getDispatchedToAPointerInputModifierimpl(r4)
            return r4
        L56:
            return r1
    }

    public final void drawAndroidView(androidx.compose.ui.viewinterop.AndroidViewHolder r2, android.graphics.Canvas r3) {
            r1 = this;
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r1.getAndroidViewsHandler$ui_release()
            r0.drawView(r2, r3)
            return
    }

    public final android.view.View findViewByAccessibilityIdTraversal(int r8) {
            r7 = this;
            r0 = 0
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NoSuchMethodException -> L39
            r2 = 29
            if (r1 < r2) goto L32
            java.lang.String r1 = "android.view.View"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.NoSuchMethodException -> L39
            java.lang.String r2 = "findViewByAccessibilityIdTraversal"
            r3 = 1
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: java.lang.NoSuchMethodException -> L39
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L39
            r6 = 0
            r4[r6] = r5     // Catch: java.lang.NoSuchMethodException -> L39
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r4)     // Catch: java.lang.NoSuchMethodException -> L39
            r1.setAccessible(r3)     // Catch: java.lang.NoSuchMethodException -> L39
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.NoSuchMethodException -> L39
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.lang.NoSuchMethodException -> L39
            java.lang.Object r8 = r1.invoke(r7, r8)     // Catch: java.lang.NoSuchMethodException -> L39
            boolean r1 = r8 instanceof android.view.View     // Catch: java.lang.NoSuchMethodException -> L39
            if (r1 == 0) goto L39
            android.view.View r8 = (android.view.View) r8     // Catch: java.lang.NoSuchMethodException -> L39
            r0 = r8
            goto L39
        L32:
            r1 = r7
            android.view.View r1 = (android.view.View) r1     // Catch: java.lang.NoSuchMethodException -> L39
            android.view.View r0 = r7.findViewByAccessibilityIdRootedAtCurrentView(r8, r1)     // Catch: java.lang.NoSuchMethodException -> L39
        L39:
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public android.view.View focusSearch(android.view.View r5, int r6) {
            r4 = this;
            if (r5 == 0) goto L32
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.calculateBoundingRect(r5)
            androidx.compose.ui.focus.FocusDirection r1 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.toFocusDirection(r6)
            if (r1 == 0) goto L11
            int r1 = r1.m3514unboximpl()
            goto L17
        L11:
            androidx.compose.ui.focus.FocusDirection$Companion r1 = androidx.compose.ui.focus.FocusDirection.Companion
            int r1 = r1.m3517getDowndhqQ8s()
        L17:
            androidx.compose.ui.focus.FocusOwner r2 = r4.getFocusOwner()
            androidx.compose.ui.platform.AndroidComposeView$focusSearch$1 r3 = androidx.compose.ui.platform.AndroidComposeView$focusSearch$1.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Boolean r0 = r2.mo3531focusSearchULY8qGw(r1, r0, r3)
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L32
            r5 = r4
            android.view.View r5 = (android.view.View) r5
            return r5
        L32:
            android.view.View r5 = super.focusSearch(r5, r6)
            return r5
    }

    @Override // androidx.compose.ui.node.RootForTest
    public void forceAccessibilityForTesting(boolean r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r1.composeAccessibilityDelegate
            r0.setAccessibilityForceEnabledForTesting$ui_release(r2)
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void forceMeasureTheSubtree(androidx.compose.ui.node.LayoutNode r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r1.measureAndLayoutDelegate
            r0.forceMeasureTheSubtree(r2, r3)
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public /* bridge */ /* synthetic */ androidx.compose.ui.platform.AccessibilityManager getAccessibilityManager() {
            r1 = this;
            androidx.compose.ui.platform.AndroidAccessibilityManager r0 = r1.getAccessibilityManager()
            androidx.compose.ui.platform.AccessibilityManager r0 = (androidx.compose.ui.platform.AccessibilityManager) r0
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.platform.AndroidAccessibilityManager getAccessibilityManager() {
            r1 = this;
            androidx.compose.ui.platform.AndroidAccessibilityManager r0 = r1.accessibilityManager
            return r0
    }

    public final androidx.compose.ui.platform.AndroidViewsHandler getAndroidViewsHandler$ui_release() {
            r2 = this;
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r2._androidViewsHandler
            if (r0 != 0) goto L17
            androidx.compose.ui.platform.AndroidViewsHandler r0 = new androidx.compose.ui.platform.AndroidViewsHandler
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2._androidViewsHandler = r0
            android.view.View r0 = (android.view.View) r0
            r2.addView(r0)
            r2.requestLayout()
        L17:
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r2._androidViewsHandler
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.autofill.Autofill getAutofill() {
            r1 = this;
            androidx.compose.ui.autofill.AndroidAutofill r0 = r1._autofill
            androidx.compose.ui.autofill.Autofill r0 = (androidx.compose.ui.autofill.Autofill) r0
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.autofill.AutofillTree getAutofillTree() {
            r1 = this;
            androidx.compose.ui.autofill.AutofillTree r0 = r1.autofillTree
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.platform.AndroidClipboardManager getClipboardManager() {
            r1 = this;
            androidx.compose.ui.platform.AndroidClipboardManager r0 = r1.clipboardManager
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public /* bridge */ /* synthetic */ androidx.compose.ui.platform.ClipboardManager getClipboardManager() {
            r1 = this;
            androidx.compose.ui.platform.AndroidClipboardManager r0 = r1.getClipboardManager()
            androidx.compose.ui.platform.ClipboardManager r0 = (androidx.compose.ui.platform.ClipboardManager) r0
            return r0
    }

    public final kotlin.jvm.functions.Function1<android.content.res.Configuration, kotlin.Unit> getConfigurationChangeObserver() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super android.content.res.Configuration, kotlin.Unit> r0 = r1.configurationChangeObserver
            return r0
    }

    public final androidx.compose.ui.contentcapture.AndroidContentCaptureManager getContentCaptureManager$ui_release() {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0 = r1.contentCaptureManager
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public kotlin.coroutines.CoroutineContext getCoroutineContext() {
            r1 = this;
            kotlin.coroutines.CoroutineContext r0 = r1.coroutineContext
            return r0
    }

    @Override // androidx.compose.ui.node.Owner, androidx.compose.ui.node.RootForTest
    public androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.density$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.draganddrop.DragAndDropManager getDragAndDropManager() {
            r1 = this;
            androidx.compose.ui.draganddrop.DragAndDropManager r0 = r1.dragAndDropManager
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    /* renamed from: getFocusDirection-P8AzH3I */
    public androidx.compose.ui.focus.FocusDirection mo5465getFocusDirectionP8AzH3I(android.view.KeyEvent r6) {
            r5 = this;
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r6)
            androidx.compose.ui.input.key.Key$Companion r2 = androidx.compose.ui.input.key.Key.Companion
            long r2 = r2.m4832getTabEK5gGoQ()
            boolean r2 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r2)
            if (r2 == 0) goto L29
            boolean r6 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4910isShiftPressedZmokQxo(r6)
            if (r6 == 0) goto L1d
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3522getPreviousdhqQ8s()
            goto L23
        L1d:
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3521getNextdhqQ8s()
        L23:
            androidx.compose.ui.focus.FocusDirection r6 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r6)
            goto Lfd
        L29:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r2 = r6.m4673getDirectionRightEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r2)
            if (r6 == 0) goto L41
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3523getRightdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r6 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r6)
            goto Lfd
        L41:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r2 = r6.m4672getDirectionLeftEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r2)
            if (r6 == 0) goto L59
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3520getLeftdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r6 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r6)
            goto Lfd
        L59:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r2 = r6.m4674getDirectionUpEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r2)
            r2 = 1
            if (r6 == 0) goto L68
            r6 = r2
            goto L72
        L68:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r3 = r6.m4785getPageUpEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r3)
        L72:
            if (r6 == 0) goto L80
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3524getUpdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r6 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r6)
            goto Lfd
        L80:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r3 = r6.m4669getDirectionDownEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r3)
            if (r6 == 0) goto L8e
            r6 = r2
            goto L98
        L8e:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r3 = r6.m4784getPageDownEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r3)
        L98:
            if (r6 == 0) goto La5
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3517getDowndhqQ8s()
            androidx.compose.ui.focus.FocusDirection r6 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r6)
            goto Lfd
        La5:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r3 = r6.m4668getDirectionCenterEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r3)
            if (r6 == 0) goto Lb3
            r6 = r2
            goto Lbd
        Lb3:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r3 = r6.m4682getEnterEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r3)
        Lbd:
            if (r6 == 0) goto Lc1
            r6 = r2
            goto Lcb
        Lc1:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r3 = r6.m4774getNumPadEnterEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r3)
        Lcb:
            if (r6 == 0) goto Ld8
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3518getEnterdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r6 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r6)
            goto Lfd
        Ld8:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r3 = r6.m4611getBackEK5gGoQ()
            boolean r6 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r3)
            if (r6 == 0) goto Le5
            goto Lef
        Le5:
            androidx.compose.ui.input.key.Key$Companion r6 = androidx.compose.ui.input.key.Key.Companion
            long r2 = r6.m4685getEscapeEK5gGoQ()
            boolean r2 = androidx.compose.ui.input.key.Key.m4596equalsimpl0(r0, r2)
        Lef:
            if (r2 == 0) goto Lfc
            androidx.compose.ui.focus.FocusDirection$Companion r6 = androidx.compose.ui.focus.FocusDirection.Companion
            int r6 = r6.m3519getExitdhqQ8s()
            androidx.compose.ui.focus.FocusDirection r6 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r6)
            goto Lfd
        Lfc:
            r6 = 0
        Lfd:
            return r6
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.focus.FocusOwner getFocusOwner() {
            r1 = this;
            androidx.compose.ui.focus.FocusOwner r0 = r1.focusOwner
            return r0
    }

    @Override // android.view.View
    public void getFocusedRect(android.graphics.Rect r3) {
            r2 = this;
            androidx.compose.ui.geometry.Rect r0 = r2.onFetchFocusRect()
            if (r0 == 0) goto L31
            float r1 = r0.getLeft()
            int r1 = java.lang.Math.round(r1)
            r3.left = r1
            float r1 = r0.getTop()
            int r1 = java.lang.Math.round(r1)
            r3.top = r1
            float r1 = r0.getRight()
            int r1 = java.lang.Math.round(r1)
            r3.right = r1
            float r0 = r0.getBottom()
            int r0 = java.lang.Math.round(r0)
            r3.bottom = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L32
        L31:
            r0 = 0
        L32:
            if (r0 != 0) goto L37
            super.getFocusedRect(r3)
        L37:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.text.font.FontFamily.Resolver getFontFamilyResolver() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.fontFamilyResolver$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = (androidx.compose.ui.text.font.FontFamily.Resolver) r0
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.text.font.Font.ResourceLoader getFontLoader() {
            r1 = this;
            androidx.compose.ui.text.font.Font$ResourceLoader r0 = r1.fontLoader
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.graphics.GraphicsContext getGraphicsContext() {
            r1 = this;
            androidx.compose.ui.graphics.GraphicsContext r0 = r1.graphicsContext
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.hapticfeedback.HapticFeedback getHapticFeedBack() {
            r1 = this;
            androidx.compose.ui.hapticfeedback.HapticFeedback r0 = r1.hapticFeedBack
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public boolean getHasPendingMeasureOrLayout() {
            r1 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r1.measureAndLayoutDelegate
            boolean r0 = r0.getHasPendingMeasureOrLayout()
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.input.InputModeManager getInputModeManager() {
            r1 = this;
            androidx.compose.ui.input.InputModeManagerImpl r0 = r1._inputModeManager
            androidx.compose.ui.input.InputModeManager r0 = (androidx.compose.ui.input.InputModeManager) r0
            return r0
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
            r2 = this;
            long r0 = r2.lastMatrixRecalculationAnimationTime
            return r0
    }

    @Override // android.view.View, android.view.ViewParent, androidx.compose.ui.node.Owner
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.layoutDirection$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.LayoutDirection r0 = (androidx.compose.ui.unit.LayoutDirection) r0
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public long getMeasureIteration() {
            r2 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r2.measureAndLayoutDelegate
            long r0 = r0.getMeasureIteration()
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.modifier.ModifierLocalManager getModifierLocalManager() {
            r1 = this;
            androidx.compose.ui.modifier.ModifierLocalManager r0 = r1.modifierLocalManager
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.layout.Placeable.PlacementScope getPlacementScope() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.Owner r0 = (androidx.compose.ui.node.Owner) r0
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = androidx.compose.ui.layout.PlaceableKt.PlacementScope(r0)
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.input.pointer.PointerIconService getPointerIconService() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerIconService r0 = r1.pointerIconService
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.node.LayoutNode getRoot() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.root
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.node.RootForTest getRootForTest() {
            r1 = this;
            androidx.compose.ui.node.RootForTest r0 = r1.rootForTest
            return r0
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 0
            if (r0 < r1) goto Lf
            androidx.compose.ui.scrollcapture.ScrollCapture r0 = r3.scrollCapture
            if (r0 == 0) goto Lf
            boolean r2 = r0.getScrollCaptureInProgress()
        Lf:
            return r2
    }

    @Override // androidx.compose.ui.node.RootForTest
    public androidx.compose.ui.semantics.SemanticsOwner getSemanticsOwner() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsOwner r0 = r1.semanticsOwner
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.node.LayoutNodeDrawScope getSharedDrawScope() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeDrawScope r0 = r1.sharedDrawScope
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public boolean getShowLayoutBounds() {
            r1 = this;
            boolean r0 = r1.showLayoutBounds
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.node.OwnerSnapshotObserver getSnapshotObserver() {
            r1 = this;
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r1.snapshotObserver
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.platform.SoftwareKeyboardController getSoftwareKeyboardController() {
            r1 = this;
            androidx.compose.ui.platform.SoftwareKeyboardController r0 = r1.softwareKeyboardController
            return r0
    }

    @Override // androidx.compose.ui.node.Owner, androidx.compose.ui.node.RootForTest
    public androidx.compose.ui.text.input.TextInputService getTextInputService() {
            r1 = this;
            androidx.compose.ui.text.input.TextInputService r0 = r1.textInputService
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.platform.TextToolbar getTextToolbar() {
            r1 = this;
            androidx.compose.ui.platform.TextToolbar r0 = r1.textToolbar
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public android.view.View getView() {
            r1 = this;
            r0 = r1
            android.view.View r0 = (android.view.View) r0
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.platform.ViewConfiguration getViewConfiguration() {
            r1 = this;
            androidx.compose.ui.platform.ViewConfiguration r0 = r1.viewConfiguration
            return r0
    }

    public final androidx.compose.ui.platform.AndroidComposeView.ViewTreeOwners getViewTreeOwners() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.viewTreeOwners$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r0 = (androidx.compose.ui.platform.AndroidComposeView.ViewTreeOwners) r0
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public androidx.compose.ui.platform.WindowInfo getWindowInfo() {
            r1 = this;
            androidx.compose.ui.platform.WindowInfoImpl r0 = r1._windowInfo
            androidx.compose.ui.platform.WindowInfo r0 = (androidx.compose.ui.platform.WindowInfo) r0
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public void invalidateDescendants() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.getRoot()
            r1.invalidateLayers(r0)
            return
    }

    @Override // androidx.compose.ui.platform.ViewRootForTest
    public boolean isLifecycleInResumedState() {
            r2 = this;
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r0 = r2.getViewTreeOwners()
            if (r0 == 0) goto L17
            androidx.lifecycle.LifecycleOwner r0 = r0.getLifecycleOwner()
            if (r0 == 0) goto L17
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            if (r0 == 0) goto L17
            androidx.lifecycle.Lifecycle$State r0 = r0.getCurrentState()
            goto L18
        L17:
            r0 = 0
        L18:
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.RESUMED
            if (r0 != r1) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.PositionCalculator
    /* renamed from: localToScreen-58bKbWc */
    public void mo5127localToScreen58bKbWc(float[] r4) {
            r3 = this;
            r3.recalculateWindowPosition()
            float[] r0 = r3.viewToWindowMatrix
            androidx.compose.ui.graphics.Matrix.m4088timesAssign58bKbWc(r4, r0)
            long r0 = r3.windowPosition
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            long r1 = r3.windowPosition
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            float[] r2 = r3.tmpMatrix
            androidx.compose.ui.platform.AndroidComposeView_androidKt.m5510access$preTranslatecG2Xzmc(r4, r0, r1, r2)
            return
    }

    @Override // androidx.compose.ui.input.pointer.PositionCalculator
    /* renamed from: localToScreen-MK-Hz9U */
    public long mo5128localToScreenMKHz9U(long r4) {
            r3 = this;
            r3.recalculateWindowPosition()
            float[] r0 = r3.viewToWindowMatrix
            long r4 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r0, r4)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            long r1 = r3.windowPosition
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            float r0 = r0 + r1
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            long r1 = r3.windowPosition
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            float r4 = r4 + r5
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r4)
            return r4
    }

    @Override // androidx.compose.ui.node.Owner
    public void measureAndLayout(boolean r4) {
            r3 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r3.measureAndLayoutDelegate
            boolean r0 = r0.getHasPendingMeasureOrLayout()
            if (r0 != 0) goto L10
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r3.measureAndLayoutDelegate
            boolean r0 = r0.getHasPendingOnPositionedCallbacks()
            if (r0 == 0) goto L38
        L10:
            java.lang.String r0 = "AndroidOwner:measureAndLayout"
            android.os.Trace.beginSection(r0)
            r0 = 0
            if (r4 == 0) goto L1d
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r3.resendMotionEventOnLayout     // Catch: java.lang.Throwable -> L1b
            goto L1e
        L1b:
            r4 = move-exception
            goto L39
        L1d:
            r4 = r0
        L1e:
            androidx.compose.ui.node.MeasureAndLayoutDelegate r1 = r3.measureAndLayoutDelegate     // Catch: java.lang.Throwable -> L1b
            boolean r4 = r1.measureAndLayout(r4)     // Catch: java.lang.Throwable -> L1b
            if (r4 == 0) goto L29
            r3.requestLayout()     // Catch: java.lang.Throwable -> L1b
        L29:
            androidx.compose.ui.node.MeasureAndLayoutDelegate r4 = r3.measureAndLayoutDelegate     // Catch: java.lang.Throwable -> L1b
            r1 = 0
            r2 = 1
            androidx.compose.ui.node.MeasureAndLayoutDelegate.dispatchOnPositionedCallbacks$default(r4, r1, r2, r0)     // Catch: java.lang.Throwable -> L1b
            r3.dispatchPendingInteropLayoutCallbacks()     // Catch: java.lang.Throwable -> L1b
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1b
            android.os.Trace.endSection()
        L38:
            return
        L39:
            android.os.Trace.endSection()
            throw r4
    }

    @Override // androidx.compose.ui.node.Owner
    /* renamed from: measureAndLayout-0kLqBqw */
    public void mo5466measureAndLayout0kLqBqw(androidx.compose.ui.node.LayoutNode r2, long r3) {
            r1 = this;
            java.lang.String r0 = "AndroidOwner:measureAndLayout"
            android.os.Trace.beginSection(r0)
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r1.measureAndLayoutDelegate     // Catch: java.lang.Throwable -> L23
            r0.m5364measureAndLayout0kLqBqw(r2, r3)     // Catch: java.lang.Throwable -> L23
            androidx.compose.ui.node.MeasureAndLayoutDelegate r2 = r1.measureAndLayoutDelegate     // Catch: java.lang.Throwable -> L23
            boolean r2 = r2.getHasPendingMeasureOrLayout()     // Catch: java.lang.Throwable -> L23
            if (r2 != 0) goto L1d
            androidx.compose.ui.node.MeasureAndLayoutDelegate r2 = r1.measureAndLayoutDelegate     // Catch: java.lang.Throwable -> L23
            r3 = 1
            r4 = 0
            r0 = 0
            androidx.compose.ui.node.MeasureAndLayoutDelegate.dispatchOnPositionedCallbacks$default(r2, r0, r3, r4)     // Catch: java.lang.Throwable -> L23
            r1.dispatchPendingInteropLayoutCallbacks()     // Catch: java.lang.Throwable -> L23
        L1d:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L23
            android.os.Trace.endSection()
            return
        L23:
            r2 = move-exception
            android.os.Trace.endSection()
            throw r2
    }

    @Override // androidx.compose.ui.node.RootForTest
    public void measureAndLayoutForTest() {
            r4 = this;
            r0 = r4
            androidx.compose.ui.node.Owner r0 = (androidx.compose.ui.node.Owner) r0
            r1 = 1
            r2 = 0
            r3 = 0
            androidx.compose.ui.node.Owner.measureAndLayout$default(r0, r3, r1, r2)
            return
    }

    public final void notifyLayerIsDirty$ui_release(androidx.compose.ui.node.OwnedLayer r1, boolean r2) {
            r0 = this;
            if (r2 != 0) goto L13
            boolean r2 = r0.isDrawingContent
            if (r2 != 0) goto L31
            java.util.List<androidx.compose.ui.node.OwnedLayer> r2 = r0.dirtyLayers
            r2.remove(r1)
            java.util.List<androidx.compose.ui.node.OwnedLayer> r2 = r0.postponedDirtyLayers
            if (r2 == 0) goto L31
            r2.remove(r1)
            goto L31
        L13:
            boolean r2 = r0.isDrawingContent
            if (r2 != 0) goto L1f
            java.util.List<androidx.compose.ui.node.OwnedLayer> r2 = r0.dirtyLayers
            java.util.Collection r2 = (java.util.Collection) r2
            r2.add(r1)
            goto L31
        L1f:
            java.util.List<androidx.compose.ui.node.OwnedLayer> r2 = r0.postponedDirtyLayers
            if (r2 != 0) goto L2c
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            r0.postponedDirtyLayers = r2
        L2c:
            java.util.Collection r2 = (java.util.Collection) r2
            r2.add(r1)
        L31:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void onAttach(androidx.compose.ui.node.LayoutNode r1) {
            r0 = this;
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
            r6 = this;
            super.onAttachedToWindow()
            androidx.compose.ui.platform.WindowInfoImpl r0 = r6._windowInfo
            boolean r1 = r6.hasWindowFocus()
            r0.setWindowFocused(r1)
            androidx.compose.ui.node.LayoutNode r0 = r6.getRoot()
            r6.invalidateLayoutNodeMeasurement(r0)
            androidx.compose.ui.node.LayoutNode r0 = r6.getRoot()
            r6.invalidateLayers(r0)
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r6.getSnapshotObserver()
            r0.startObserving$ui_release()
            boolean r0 = r6.autofillSupported()
            if (r0 == 0) goto L30
            androidx.compose.ui.autofill.AndroidAutofill r0 = r6._autofill
            if (r0 == 0) goto L30
            androidx.compose.ui.autofill.AutofillCallback r1 = androidx.compose.ui.autofill.AutofillCallback.INSTANCE
            r1.register(r0)
        L30:
            r0 = r6
            android.view.View r0 = (android.view.View) r0
            androidx.lifecycle.LifecycleOwner r1 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r0)
            androidx.savedstate.SavedStateRegistryOwner r2 = androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(r0)
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r3 = r6.getViewTreeOwners()
            r4 = 0
            if (r3 == 0) goto L52
            if (r1 == 0) goto L85
            if (r2 == 0) goto L85
            androidx.lifecycle.LifecycleOwner r5 = r3.getLifecycleOwner()
            if (r1 != r5) goto L52
            androidx.lifecycle.LifecycleOwner r5 = r3.getLifecycleOwner()
            if (r2 == r5) goto L85
        L52:
            if (r1 == 0) goto Lf6
            if (r2 == 0) goto Lee
            if (r3 == 0) goto L6a
            androidx.lifecycle.LifecycleOwner r3 = r3.getLifecycleOwner()
            if (r3 == 0) goto L6a
            androidx.lifecycle.Lifecycle r3 = r3.getLifecycle()
            if (r3 == 0) goto L6a
            r5 = r6
            androidx.lifecycle.LifecycleObserver r5 = (androidx.lifecycle.LifecycleObserver) r5
            r3.removeObserver(r5)
        L6a:
            androidx.lifecycle.Lifecycle r3 = r1.getLifecycle()
            r5 = r6
            androidx.lifecycle.LifecycleObserver r5 = (androidx.lifecycle.LifecycleObserver) r5
            r3.addObserver(r5)
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r3 = new androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners
            r3.<init>(r1, r2)
            r6.set_viewTreeOwners(r3)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners, kotlin.Unit> r1 = r6.onViewTreeOwnersAvailable
            if (r1 == 0) goto L83
            r1.invoke(r3)
        L83:
            r6.onViewTreeOwnersAvailable = r4
        L85:
            androidx.compose.ui.input.InputModeManagerImpl r1 = r6._inputModeManager
            boolean r2 = r6.isInTouchMode()
            if (r2 == 0) goto L94
            androidx.compose.ui.input.InputMode$Companion r2 = androidx.compose.ui.input.InputMode.Companion
            int r2 = r2.m4587getTouchaOaMEAU()
            goto L9a
        L94:
            androidx.compose.ui.input.InputMode$Companion r2 = androidx.compose.ui.input.InputMode.Companion
            int r2 = r2.m4586getKeyboardaOaMEAU()
        L9a:
            r1.m4590setInputModeiuPiT84(r2)
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r1 = r6.getViewTreeOwners()
            if (r1 == 0) goto Lad
            androidx.lifecycle.LifecycleOwner r1 = r1.getLifecycleOwner()
            if (r1 == 0) goto Lad
            androidx.lifecycle.Lifecycle r4 = r1.getLifecycle()
        Lad:
            if (r4 == 0) goto Le3
            r1 = r6
            androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
            r4.addObserver(r1)
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r1 = r6.contentCaptureManager
            androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
            r4.addObserver(r1)
            android.view.ViewTreeObserver r1 = r6.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r2 = r6.globalLayoutListener
            r1.addOnGlobalLayoutListener(r2)
            android.view.ViewTreeObserver r1 = r6.getViewTreeObserver()
            android.view.ViewTreeObserver$OnScrollChangedListener r2 = r6.scrollChangedListener
            r1.addOnScrollChangedListener(r2)
            android.view.ViewTreeObserver r1 = r6.getViewTreeObserver()
            android.view.ViewTreeObserver$OnTouchModeChangeListener r2 = r6.touchModeChangeListener
            r1.addOnTouchModeChangeListener(r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto Le2
            androidx.compose.ui.platform.AndroidComposeViewTranslationCallbackS r1 = androidx.compose.ui.platform.AndroidComposeViewTranslationCallbackS.INSTANCE
            r1.setViewTranslationCallback(r0)
        Le2:
            return
        Le3:
            java.lang.String r0 = "No lifecycle owner exists"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        Lee:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!"
            r0.<init>(r1)
            throw r0
        Lf6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Composed into the View which doesn't propagate ViewTreeLifecycleOwner!"
            r0.<init>(r1)
            throw r0
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r0 = r1.textInputSessionMutex
            java.lang.Object r0 = androidx.compose.ui.SessionMutex.m3452getCurrentSessionimpl(r0)
            androidx.compose.ui.platform.AndroidPlatformTextInputSession r0 = (androidx.compose.ui.platform.AndroidPlatformTextInputSession) r0
            if (r0 != 0) goto L11
            androidx.compose.ui.text.input.TextInputServiceAndroid r0 = r1.legacyTextInputServiceAndroid
            boolean r0 = r0.isEditorFocused()
            return r0
        L11:
            boolean r0 = r0.isReadyForConnection()
            return r0
    }

    @Override // android.view.View
    protected void onConfigurationChanged(android.content.res.Configuration r3) {
            r2 = this;
            super.onConfigurationChanged(r3)
            android.content.Context r0 = r2.getContext()
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.unit.AndroidDensity_androidKt.Density(r0)
            r2.setDensity(r0)
            int r0 = r2.getFontWeightAdjustmentCompat(r3)
            int r1 = r2.currentFontWeightAdjustment
            if (r0 == r1) goto L27
            int r0 = r2.getFontWeightAdjustmentCompat(r3)
            r2.currentFontWeightAdjustment = r0
            android.content.Context r0 = r2.getContext()
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = androidx.compose.ui.text.font.FontFamilyResolver_androidKt.createFontFamilyResolver(r0)
            r2.setFontFamilyResolver(r0)
        L27:
            kotlin.jvm.functions.Function1<? super android.content.res.Configuration, kotlin.Unit> r0 = r2.configurationChangeObserver
            r0.invoke(r3)
            return
    }

    @Override // android.view.View
    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r0 = r1.textInputSessionMutex
            java.lang.Object r0 = androidx.compose.ui.SessionMutex.m3452getCurrentSessionimpl(r0)
            androidx.compose.ui.platform.AndroidPlatformTextInputSession r0 = (androidx.compose.ui.platform.AndroidPlatformTextInputSession) r0
            if (r0 != 0) goto L11
            androidx.compose.ui.text.input.TextInputServiceAndroid r0 = r1.legacyTextInputServiceAndroid
            android.view.inputmethod.InputConnection r2 = r0.createInputConnection(r2)
            return r2
        L11:
            android.view.inputmethod.InputConnection r2 = r0.createInputConnection(r2)
            return r2
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] r2, int[] r3, java.util.function.Consumer<android.view.translation.ViewTranslationRequest> r4) {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0 = r1.contentCaptureManager
            r0.onCreateVirtualViewTranslationRequests$ui_release(r2, r3, r4)
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void onDetach(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r1.measureAndLayoutDelegate
            r0.onNodeDetached(r2)
            r1.requestClearInvalidObservations()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r2.getSnapshotObserver()
            r0.stopObserving$ui_release()
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r0 = r2.getViewTreeOwners()
            if (r0 == 0) goto L1b
            androidx.lifecycle.LifecycleOwner r0 = r0.getLifecycleOwner()
            if (r0 == 0) goto L1b
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            goto L1c
        L1b:
            r0 = 0
        L1c:
            if (r0 == 0) goto L64
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r1 = r2.contentCaptureManager
            androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
            r0.removeObserver(r1)
            r1 = r2
            androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
            r0.removeObserver(r1)
            boolean r0 = r2.autofillSupported()
            if (r0 == 0) goto L3a
            androidx.compose.ui.autofill.AndroidAutofill r0 = r2._autofill
            if (r0 == 0) goto L3a
            androidx.compose.ui.autofill.AutofillCallback r1 = androidx.compose.ui.autofill.AutofillCallback.INSTANCE
            r1.unregister(r0)
        L3a:
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r2.globalLayoutListener
            r0.removeOnGlobalLayoutListener(r1)
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            android.view.ViewTreeObserver$OnScrollChangedListener r1 = r2.scrollChangedListener
            r0.removeOnScrollChangedListener(r1)
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            android.view.ViewTreeObserver$OnTouchModeChangeListener r1 = r2.touchModeChangeListener
            r0.removeOnTouchModeChangeListener(r1)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L63
            androidx.compose.ui.platform.AndroidComposeViewTranslationCallbackS r0 = androidx.compose.ui.platform.AndroidComposeViewTranslationCallbackS.INSTANCE
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            r0.clearViewTranslationCallback(r1)
        L63:
            return
        L64:
            java.lang.String r0 = "No lifecycle owner exists"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void onEndApplyChanges() {
            r6 = this;
            boolean r0 = r6.observationClearRequested
            r1 = 0
            if (r0 == 0) goto Le
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r6.getSnapshotObserver()
            r0.clearInvalidObservations$ui_release()
            r6.observationClearRequested = r1
        Le:
            androidx.compose.ui.platform.AndroidViewsHandler r0 = r6._androidViewsHandler
            if (r0 == 0) goto L17
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r6.clearChildInvalidObservations(r0)
        L17:
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r6.endApplyChangesListeners
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L46
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r6.endApplyChangesListeners
            int r0 = r0.getSize()
            r2 = r1
        L26:
            if (r2 >= r0) goto L40
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r3 = r6.endApplyChangesListeners
            java.lang.Object[] r3 = r3.getContent()
            r3 = r3[r2]
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r4 = r6.endApplyChangesListeners
            r5 = 0
            r4.set(r2, r5)
            if (r3 == 0) goto L3d
            r3.invoke()
        L3d:
            int r2 = r2 + 1
            goto L26
        L40:
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r2 = r6.endApplyChangesListeners
            r2.removeRange(r1, r0)
            goto L17
        L46:
            return
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean r1, int r2, android.graphics.Rect r3) {
            r0 = this;
            super.onFocusChanged(r1, r2, r3)
            if (r1 != 0) goto L12
            boolean r1 = r0.hasFocus()
            if (r1 != 0) goto L12
            androidx.compose.ui.focus.FocusOwner r1 = r0.getFocusOwner()
            r1.releaseFocus()
        L12:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void onInteropViewLayoutChange(android.view.View r1) {
            r0 = this;
            r1 = 1
            r0.isPendingInteropViewLayoutChangeDispatch = r1
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r2 = r1.measureAndLayoutDelegate
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.resendMotionEventOnLayout
            r2.measureAndLayout(r0)
            r2 = 0
            r1.onMeasureConstraints = r2
            r1.updatePositionCacheAndDispatch()
            androidx.compose.ui.platform.AndroidViewsHandler r2 = r1._androidViewsHandler
            if (r2 == 0) goto L1b
            androidx.compose.ui.platform.AndroidViewsHandler r2 = r1.getAndroidViewsHandler$ui_release()
            int r5 = r5 - r3
            int r6 = r6 - r4
            r3 = 0
            r2.layout(r3, r3, r5, r6)
        L1b:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void onLayoutChange(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r1.composeAccessibilityDelegate
            r0.onLayoutChange$ui_release(r2)
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0 = r1.contentCaptureManager
            r0.onLayoutChange$ui_release(r2)
            return
    }

    @Override // android.view.View
    protected void onMeasure(int r8, int r9) {
            r7 = this;
            java.lang.String r0 = "AndroidOwner:onMeasure"
            android.os.Trace.beginSection(r0)
            boolean r0 = r7.isAttachedToWindow()     // Catch: java.lang.Throwable -> La7
            if (r0 != 0) goto L12
            androidx.compose.ui.node.LayoutNode r0 = r7.getRoot()     // Catch: java.lang.Throwable -> La7
            r7.invalidateLayoutNodeMeasurement(r0)     // Catch: java.lang.Throwable -> La7
        L12:
            long r0 = r7.m5492convertMeasureSpecI7RO_PI(r8)     // Catch: java.lang.Throwable -> La7
            r8 = 32
            long r2 = r0 >>> r8
            long r2 = kotlin.ULong.m6797constructorimpl(r2)     // Catch: java.lang.Throwable -> La7
            int r2 = (int) r2     // Catch: java.lang.Throwable -> La7
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            long r0 = kotlin.ULong.m6797constructorimpl(r0)     // Catch: java.lang.Throwable -> La7
            int r0 = (int) r0     // Catch: java.lang.Throwable -> La7
            long r5 = r7.m5492convertMeasureSpecI7RO_PI(r9)     // Catch: java.lang.Throwable -> La7
            long r8 = r5 >>> r8
            long r8 = kotlin.ULong.m6797constructorimpl(r8)     // Catch: java.lang.Throwable -> La7
            int r8 = (int) r8     // Catch: java.lang.Throwable -> La7
            long r3 = r3 & r5
            long r3 = kotlin.ULong.m6797constructorimpl(r3)     // Catch: java.lang.Throwable -> La7
            int r9 = (int) r3     // Catch: java.lang.Throwable -> La7
            androidx.compose.ui.unit.Constraints$Companion r1 = androidx.compose.ui.unit.Constraints.Companion     // Catch: java.lang.Throwable -> La7
            long r8 = r1.m6260fitPrioritizingHeightZbe2FdA(r2, r0, r8, r9)     // Catch: java.lang.Throwable -> La7
            androidx.compose.ui.unit.Constraints r0 = r7.onMeasureConstraints     // Catch: java.lang.Throwable -> La7
            r1 = 0
            if (r0 != 0) goto L4f
            androidx.compose.ui.unit.Constraints r0 = androidx.compose.ui.unit.Constraints.m6240boximpl(r8)     // Catch: java.lang.Throwable -> La7
            r7.onMeasureConstraints = r0     // Catch: java.lang.Throwable -> La7
            r7.wasMeasuredWithMultipleConstraints = r1     // Catch: java.lang.Throwable -> La7
            goto L5f
        L4f:
            if (r0 != 0) goto L52
            goto L5a
        L52:
            long r0 = r0.m6258unboximpl()     // Catch: java.lang.Throwable -> La7
            boolean r1 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r0, r8)     // Catch: java.lang.Throwable -> La7
        L5a:
            if (r1 != 0) goto L5f
            r0 = 1
            r7.wasMeasuredWithMultipleConstraints = r0     // Catch: java.lang.Throwable -> La7
        L5f:
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r7.measureAndLayoutDelegate     // Catch: java.lang.Throwable -> La7
            r0.m5365updateRootConstraintsBRTryo0(r8)     // Catch: java.lang.Throwable -> La7
            androidx.compose.ui.node.MeasureAndLayoutDelegate r8 = r7.measureAndLayoutDelegate     // Catch: java.lang.Throwable -> La7
            r8.measureOnly()     // Catch: java.lang.Throwable -> La7
            androidx.compose.ui.node.LayoutNode r8 = r7.getRoot()     // Catch: java.lang.Throwable -> La7
            int r8 = r8.getWidth()     // Catch: java.lang.Throwable -> La7
            androidx.compose.ui.node.LayoutNode r9 = r7.getRoot()     // Catch: java.lang.Throwable -> La7
            int r9 = r9.getHeight()     // Catch: java.lang.Throwable -> La7
            r7.setMeasuredDimension(r8, r9)     // Catch: java.lang.Throwable -> La7
            androidx.compose.ui.platform.AndroidViewsHandler r8 = r7._androidViewsHandler     // Catch: java.lang.Throwable -> La7
            if (r8 == 0) goto La1
            androidx.compose.ui.platform.AndroidViewsHandler r8 = r7.getAndroidViewsHandler$ui_release()     // Catch: java.lang.Throwable -> La7
            androidx.compose.ui.node.LayoutNode r9 = r7.getRoot()     // Catch: java.lang.Throwable -> La7
            int r9 = r9.getWidth()     // Catch: java.lang.Throwable -> La7
            r0 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r0)     // Catch: java.lang.Throwable -> La7
            androidx.compose.ui.node.LayoutNode r1 = r7.getRoot()     // Catch: java.lang.Throwable -> La7
            int r1 = r1.getHeight()     // Catch: java.lang.Throwable -> La7
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)     // Catch: java.lang.Throwable -> La7
            r8.measure(r9, r0)     // Catch: java.lang.Throwable -> La7
        La1:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La7
            android.os.Trace.endSection()
            return
        La7:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(android.view.ViewStructure r1, int r2) {
            r0 = this;
            boolean r2 = r0.autofillSupported()
            if (r2 == 0) goto Lf
            if (r1 == 0) goto Lf
            androidx.compose.ui.autofill.AndroidAutofill r2 = r0._autofill
            if (r2 == 0) goto Lf
            androidx.compose.ui.autofill.AndroidAutofill_androidKt.populateViewStructure(r2, r1)
        Lf:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void onRequestMeasure(androidx.compose.ui.node.LayoutNode r1, boolean r2, boolean r3, boolean r4) {
            r0 = this;
            if (r2 == 0) goto L10
            androidx.compose.ui.node.MeasureAndLayoutDelegate r2 = r0.measureAndLayoutDelegate
            boolean r2 = r2.requestLookaheadRemeasure(r1, r3)
            if (r2 == 0) goto L1d
            if (r4 == 0) goto L1d
            r0.scheduleMeasureAndLayout(r1)
            goto L1d
        L10:
            androidx.compose.ui.node.MeasureAndLayoutDelegate r2 = r0.measureAndLayoutDelegate
            boolean r2 = r2.requestRemeasure(r1, r3)
            if (r2 == 0) goto L1d
            if (r4 == 0) goto L1d
            r0.scheduleMeasureAndLayout(r1)
        L1d:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void onRequestRelayout(androidx.compose.ui.node.LayoutNode r3, boolean r4, boolean r5) {
            r2 = this;
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L10
            androidx.compose.ui.node.MeasureAndLayoutDelegate r4 = r2.measureAndLayoutDelegate
            boolean r3 = r4.requestLookaheadRelayout(r3, r5)
            if (r3 == 0) goto L1b
            scheduleMeasureAndLayout$default(r2, r1, r0, r1)
            goto L1b
        L10:
            androidx.compose.ui.node.MeasureAndLayoutDelegate r4 = r2.measureAndLayoutDelegate
            boolean r3 = r4.requestRelayout(r3, r5)
            if (r3 == 0) goto L1b
            scheduleMeasureAndLayout$default(r2, r1, r0, r1)
        L1b:
            return
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(androidx.lifecycle.LifecycleOwner r1) {
            r0 = this;
            androidx.compose.ui.platform.AndroidComposeView$Companion r1 = androidx.compose.ui.platform.AndroidComposeView.Companion
            boolean r1 = androidx.compose.ui.platform.AndroidComposeView.Companion.access$getIsShowingLayoutBounds(r1)
            r0.setShowLayoutBounds(r1)
            return
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r2) {
            r1 = this;
            boolean r0 = r1.superclassInitComplete
            if (r0 == 0) goto Lf
            androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.toLayoutDirection(r2)
            if (r2 != 0) goto Lc
            androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
        Lc:
            r1.setLayoutDirection(r2)
        Lf:
            return
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(android.graphics.Rect r3, android.graphics.Point r4, java.util.function.Consumer<android.view.ScrollCaptureTarget> r5) {
            r2 = this;
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r3 < r4) goto L18
            androidx.compose.ui.scrollcapture.ScrollCapture r3 = r2.scrollCapture
            if (r3 == 0) goto L18
            r4 = r2
            android.view.View r4 = (android.view.View) r4
            androidx.compose.ui.semantics.SemanticsOwner r0 = r2.getSemanticsOwner()
            kotlin.coroutines.CoroutineContext r1 = r2.getCoroutineContext()
            r3.onScrollCaptureSearch(r4, r0, r1, r5)
        L18:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void onSemanticsChange() {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r1.composeAccessibilityDelegate
            r0.onSemanticsChange$ui_release()
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0 = r1.contentCaptureManager
            r0.onSemanticsChange$ui_release()
            return
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(android.util.LongSparseArray<android.view.translation.ViewTranslationResponse> r2) {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0 = r1.contentCaptureManager
            r0.onVirtualViewTranslationResponses$ui_release(r0, r2)
            return
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean r2) {
            r1 = this;
            androidx.compose.ui.platform.WindowInfoImpl r0 = r1._windowInfo
            r0.setWindowFocused(r2)
            r0 = 1
            r1.keyboardModifiersRequireUpdate = r0
            super.onWindowFocusChanged(r2)
            if (r2 == 0) goto L1f
            androidx.compose.ui.platform.AndroidComposeView$Companion r2 = androidx.compose.ui.platform.AndroidComposeView.Companion
            boolean r2 = androidx.compose.ui.platform.AndroidComposeView.Companion.access$getIsShowingLayoutBounds(r2)
            boolean r0 = r1.getShowLayoutBounds()
            if (r0 == r2) goto L1f
            r1.setShowLayoutBounds(r2)
            r1.invalidateDescendants()
        L1f:
            return
    }

    public final boolean recycle$ui_release(androidx.compose.ui.node.OwnedLayer r2) {
            r1 = this;
            androidx.compose.ui.platform.DrawChildContainer r0 = r1.viewLayersContainer
            if (r0 == 0) goto L9
            androidx.compose.ui.platform.ViewLayer$Companion r0 = androidx.compose.ui.platform.ViewLayer.Companion
            r0.getShouldUseDispatchDraw()
        L9:
            androidx.compose.ui.platform.WeakCache<androidx.compose.ui.node.OwnedLayer> r0 = r1.layerCache
            r0.push(r2)
            r2 = 1
            return r2
    }

    @Override // androidx.compose.ui.node.Owner
    public void registerOnEndApplyChangesListener(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r1.endApplyChangesListeners
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto Ld
            androidx.compose.runtime.collection.MutableVector<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r1.endApplyChangesListeners
            r0.add(r2)
        Ld:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void registerOnLayoutCompletedListener(androidx.compose.ui.node.Owner.OnLayoutCompletedListener r2) {
            r1 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r1.measureAndLayoutDelegate
            r0.registerOnLayoutCompletedListener(r2)
            r2 = 0
            r0 = 1
            scheduleMeasureAndLayout$default(r1, r2, r0, r2)
            return
    }

    public final void removeAndroidView(androidx.compose.ui.viewinterop.AndroidViewHolder r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView$removeAndroidView$1 r0 = new androidx.compose.ui.platform.AndroidComposeView$removeAndroidView$1
            r0.<init>(r1, r2)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1.registerOnEndApplyChangesListener(r0)
            return
    }

    public final void requestClearInvalidObservations() {
            r1 = this;
            r0 = 1
            r1.observationClearRequested = r0
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int r3, android.graphics.Rect r4) {
            r2 = this;
            boolean r0 = r2.isFocused()
            if (r0 == 0) goto L8
            r3 = 1
            return r3
        L8:
            androidx.compose.ui.focus.FocusOwner r0 = r2.getFocusOwner()
            androidx.compose.ui.focus.FocusState r0 = r0.getRootState()
            boolean r0 = r0.getHasFocus()
            if (r0 == 0) goto L1b
            boolean r3 = super.requestFocus(r3, r4)
            return r3
        L1b:
            androidx.compose.ui.focus.FocusDirection r3 = androidx.compose.ui.focus.FocusInteropUtils_androidKt.toFocusDirection(r3)
            if (r3 == 0) goto L26
            int r3 = r3.m3514unboximpl()
            goto L2c
        L26:
            androidx.compose.ui.focus.FocusDirection$Companion r3 = androidx.compose.ui.focus.FocusDirection.Companion
            int r3 = r3.m3518getEnterdhqQ8s()
        L2c:
            androidx.compose.ui.focus.FocusOwner r0 = r2.getFocusOwner()
            if (r4 == 0) goto L37
            androidx.compose.ui.geometry.Rect r4 = androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(r4)
            goto L38
        L37:
            r4 = 0
        L38:
            androidx.compose.ui.platform.AndroidComposeView$requestFocus$1 r1 = new androidx.compose.ui.platform.AndroidComposeView$requestFocus$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Boolean r3 = r0.mo3531focusSearchULY8qGw(r3, r4, r1)
            if (r3 == 0) goto L4a
            boolean r3 = r3.booleanValue()
            goto L4b
        L4a:
            r3 = 0
        L4b:
            return r3
    }

    @Override // androidx.compose.ui.node.Owner
    public void requestOnPositionedCallback(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.compose.ui.node.MeasureAndLayoutDelegate r0 = r1.measureAndLayoutDelegate
            r0.requestOnPositionedCallback(r2)
            r2 = 0
            r0 = 1
            scheduleMeasureAndLayout$default(r1, r2, r0, r2)
            return
    }

    @Override // androidx.compose.ui.input.pointer.PositionCalculator
    /* renamed from: screenToLocal-MK-Hz9U */
    public long mo5129screenToLocalMKHz9U(long r4) {
            r3 = this;
            r3.recalculateWindowPosition()
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            long r1 = r3.windowPosition
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            float r0 = r0 - r1
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            long r1 = r3.windowPosition
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            float r4 = r4 - r5
            float[] r5 = r3.windowToViewMatrix
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r4)
            long r4 = androidx.compose.ui.graphics.Matrix.m4077mapMKHz9U(r5, r0)
            return r4
    }

    @Override // androidx.compose.ui.node.RootForTest
    /* renamed from: sendKeyEvent-ZmokQxo */
    public boolean mo5467sendKeyEventZmokQxo(android.view.KeyEvent r4) {
            r3 = this;
            androidx.compose.ui.focus.FocusOwner r0 = r3.getFocusOwner()
            boolean r0 = r0.mo3529dispatchInterceptedSoftKeyboardEventZmokQxo(r4)
            if (r0 != 0) goto L19
            androidx.compose.ui.focus.FocusOwner r0 = r3.getFocusOwner()
            r1 = 2
            r2 = 0
            boolean r4 = androidx.compose.ui.focus.FocusOwner.m3527dispatchKeyEventYhN2O0w$default(r0, r4, r2, r1, r2)
            if (r4 == 0) goto L17
            goto L19
        L17:
            r4 = 0
            goto L1a
        L19:
            r4 = 1
        L1a:
            return r4
    }

    @Override // androidx.compose.ui.node.RootForTest
    public void setAccessibilityEventBatchIntervalMillis(long r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r1.composeAccessibilityDelegate
            r0.setSendRecurringAccessibilityEventsIntervalMillis$ui_release(r2)
            return
    }

    public final void setConfigurationChangeObserver(kotlin.jvm.functions.Function1<? super android.content.res.Configuration, kotlin.Unit> r1) {
            r0 = this;
            r0.configurationChangeObserver = r1
            return
    }

    public final void setContentCaptureManager$ui_release(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r1) {
            r0 = this;
            r0.contentCaptureManager = r1
            return
    }

    public void setCoroutineContext(kotlin.coroutines.CoroutineContext r13) {
            r12 = this;
            r12.coroutineContext = r13
            androidx.compose.ui.node.LayoutNode r13 = r12.getRoot()
            androidx.compose.ui.node.NodeChain r13 = r13.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r13 = r13.getHead$ui_release()
            boolean r0 = r13 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
            if (r0 == 0) goto L18
            r0 = r13
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r0
            r0.resetPointerInputHandler()
        L18:
            androidx.compose.ui.node.DelegatableNode r13 = (androidx.compose.ui.node.DelegatableNode) r13
            r0 = 16
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            androidx.compose.ui.Modifier$Node r2 = r13.getNode()
            boolean r2 = r2.isAttached()
            if (r2 != 0) goto L30
            java.lang.String r2 = "visitSubtree called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
        L30:
            androidx.compose.ui.Modifier$Node r2 = r13.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            androidx.compose.ui.node.LayoutNode r13 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r13)
            androidx.compose.ui.node.NestedVectorStack r3 = new androidx.compose.ui.node.NestedVectorStack
            r3.<init>()
        L41:
            if (r13 == 0) goto Ld6
            if (r2 != 0) goto L4d
            androidx.compose.ui.node.NodeChain r2 = r13.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r2 = r2.getHead$ui_release()
        L4d:
            int r4 = r2.getAggregateChildKindSet$ui_release()
            r4 = r4 & r1
            r5 = 0
            if (r4 == 0) goto Lbe
        L55:
            if (r2 == 0) goto Lbe
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r1
            if (r4 == 0) goto Lb9
            r4 = r2
            r6 = r5
        L60:
            if (r4 == 0) goto Lb9
            boolean r7 = r4 instanceof androidx.compose.ui.node.PointerInputModifierNode
            if (r7 == 0) goto L72
            androidx.compose.ui.node.PointerInputModifierNode r4 = (androidx.compose.ui.node.PointerInputModifierNode) r4
            boolean r7 = r4 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
            if (r7 == 0) goto Lb4
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r4 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r4
            r4.resetPointerInputHandler()
            goto Lb4
        L72:
            int r7 = r4.getKindSet$ui_release()
            r7 = r7 & r1
            if (r7 == 0) goto Lb4
            boolean r7 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r7 == 0) goto Lb4
            r7 = r4
            androidx.compose.ui.node.DelegatingNode r7 = (androidx.compose.ui.node.DelegatingNode) r7
            androidx.compose.ui.Modifier$Node r7 = r7.getDelegate$ui_release()
            r8 = 0
            r9 = r8
        L86:
            r10 = 1
            if (r7 == 0) goto Lb1
            int r11 = r7.getKindSet$ui_release()
            r11 = r11 & r1
            if (r11 == 0) goto Lac
            int r9 = r9 + 1
            if (r9 != r10) goto L96
            r4 = r7
            goto Lac
        L96:
            if (r6 != 0) goto L9f
            androidx.compose.runtime.collection.MutableVector r6 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r0]
            r6.<init>(r10, r8)
        L9f:
            if (r4 == 0) goto La7
            if (r6 == 0) goto La6
            r6.add(r4)
        La6:
            r4 = r5
        La7:
            if (r6 == 0) goto Lac
            r6.add(r7)
        Lac:
            androidx.compose.ui.Modifier$Node r7 = r7.getChild$ui_release()
            goto L86
        Lb1:
            if (r9 != r10) goto Lb4
            goto L60
        Lb4:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r6)
            goto L60
        Lb9:
            androidx.compose.ui.Modifier$Node r2 = r2.getChild$ui_release()
            goto L55
        Lbe:
            androidx.compose.runtime.collection.MutableVector r13 = r13.get_children$ui_release()
            r3.push(r13)
            boolean r13 = r3.isNotEmpty()
            if (r13 == 0) goto Ld2
            java.lang.Object r13 = r3.pop()
            androidx.compose.ui.node.LayoutNode r13 = (androidx.compose.ui.node.LayoutNode) r13
            goto Ld3
        Ld2:
            r13 = r5
        Ld3:
            r2 = r5
            goto L41
        Ld6:
            return
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long r1) {
            r0 = this;
            r0.lastMatrixRecalculationAnimationTime = r1
            return
    }

    public final void setOnViewTreeOwnersAvailable(kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.AndroidComposeView.ViewTreeOwners, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r0 = r1.getViewTreeOwners()
            if (r0 == 0) goto L9
            r2.invoke(r0)
        L9:
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto L11
            r1.onViewTreeOwnersAvailable = r2
        L11:
            return
    }

    @Override // androidx.compose.ui.node.Owner
    public void setShowLayoutBounds(boolean r1) {
            r0 = this;
            r0.showLayoutBounds = r1
            return
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.node.Owner
    public java.lang.Object textInputSession(kotlin.jvm.functions.Function2<? super androidx.compose.ui.platform.PlatformTextInputSessionScope, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.ui.platform.AndroidComposeView$textInputSession$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$1 r0 = (androidx.compose.ui.platform.AndroidComposeView$textInputSession$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$1 r0 = new androidx.compose.ui.platform.AndroidComposeView$textInputSession$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2e:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r6 = r4.textInputSessionMutex
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$2 r2 = new androidx.compose.ui.platform.AndroidComposeView$textInputSession$2
            r2.<init>(r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r0.label = r3
            java.lang.Object r5 = androidx.compose.ui.SessionMutex.m3455withSessionCancellingPreviousimpl(r6, r2, r5, r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
    }
}
