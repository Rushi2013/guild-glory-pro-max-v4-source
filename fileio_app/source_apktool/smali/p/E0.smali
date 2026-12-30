.class public final Lp/E0;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lk0/C;

.field public final synthetic k:Lx1/i;

.field public final synthetic l:LD1/j;

.field public final synthetic m:Lp/Q;


# direct methods
.method public constructor <init>(Lk0/C;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lp/Q;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/E0;->j:Lk0/C;

    .line 2
    .line 3
    check-cast p2, Lx1/i;

    .line 4
    .line 5
    iput-object p2, p0, Lp/E0;->k:Lx1/i;

    .line 6
    .line 7
    check-cast p3, LD1/j;

    .line 8
    .line 9
    iput-object p3, p0, Lp/E0;->l:LD1/j;

    .line 10
    .line 11
    iput-object p4, p0, Lp/E0;->m:Lp/Q;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p5}, Lx1/i;-><init>(ILv1/d;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 7

    .line 1
    new-instance v6, Lp/E0;

    .line 2
    .line 3
    iget-object v3, p0, Lp/E0;->l:LD1/j;

    .line 4
    .line 5
    iget-object v4, p0, Lp/E0;->m:Lp/Q;

    .line 6
    .line 7
    iget-object v2, p0, Lp/E0;->k:Lx1/i;

    .line 8
    .line 9
    iget-object v1, p0, Lp/E0;->j:Lk0/C;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lp/E0;-><init>(Lk0/C;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lp/Q;Lv1/d;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v6, Lp/E0;->i:Ljava/lang/Object;

    .line 17
    .line 18
    return-object v6
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lp/E0;->h:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lp/E0;->i:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v4, p1

    .line 28
    check-cast v4, LM1/w;

    .line 29
    .line 30
    new-instance p1, Lp/D0;

    .line 31
    .line 32
    iget-object v7, p0, Lp/E0;->m:Lp/Q;

    .line 33
    .line 34
    iget-object v5, p0, Lp/E0;->k:Lx1/i;

    .line 35
    .line 36
    iget-object v6, p0, Lp/E0;->l:LD1/j;

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    move-object v3, p1

    .line 40
    invoke-direct/range {v3 .. v8}, Lp/D0;-><init>(LM1/w;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lp/Q;Lv1/d;)V

    .line 41
    .line 42
    .line 43
    iput v2, p0, Lp/E0;->h:I

    .line 44
    .line 45
    iget-object v1, p0, Lp/E0;->j:Lk0/C;

    .line 46
    .line 47
    invoke-static {v1, p1, p0}, LY/f;->k(Lk0/C;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-ne p1, v0, :cond_2

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_2
    :goto_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 55
    .line 56
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp/E0;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/E0;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/E0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
