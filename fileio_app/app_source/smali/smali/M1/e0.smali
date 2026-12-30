.class public final LM1/e0;
.super LM1/k0;
.source "SourceFile"


# instance fields
.field public final g:Lv1/d;


# direct methods
.method public constructor <init>(Lv1/i;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LM1/a;-><init>(Lv1/i;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p2, p0, p0}, LY/h;->l(Lkotlin/jvm/functions/Function2;Lv1/d;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LM1/e0;->g:Lv1/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final Z()V
    .locals 3

    .line 1
    iget-object v0, p0, LM1/e0;->g:Lv1/d;

    .line 2
    .line 3
    :try_start_0
    invoke-static {v0}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-static {v0, v1, v2}, LR1/a;->h(Lv1/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    invoke-static {v0}, LY/d;->O(Ljava/lang/Throwable;)Lr1/i;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0, v1}, LM1/a;->r(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    throw v0
.end method
