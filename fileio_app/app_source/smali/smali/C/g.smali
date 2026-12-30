.class public final LC/g;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lq/i;

.field public final synthetic k:LC/a;


# direct methods
.method public constructor <init>(Lq/i;LC/a;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/g;->j:Lq/i;

    .line 2
    .line 3
    iput-object p2, p0, LC/g;->k:LC/a;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 3

    .line 1
    new-instance v0, LC/g;

    .line 2
    .line 3
    iget-object v1, p0, LC/g;->j:Lq/i;

    .line 4
    .line 5
    iget-object v2, p0, LC/g;->k:LC/a;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LC/g;-><init>(Lq/i;LC/a;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LC/g;->i:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, LC/g;->h:I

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
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LC/g;->i:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, LM1/w;

    .line 30
    .line 31
    iget-object v1, p0, LC/g;->j:Lq/i;

    .line 32
    .line 33
    iget-object v1, v1, Lq/i;->a:LP1/v;

    .line 34
    .line 35
    new-instance v3, LA/M;

    .line 36
    .line 37
    iget-object v4, p0, LC/g;->k:LC/a;

    .line 38
    .line 39
    const/4 v5, 0x1

    .line 40
    invoke-direct {v3, v4, p1, v5}, LA/M;-><init>(Ljava/lang/Object;LM1/w;I)V

    .line 41
    .line 42
    .line 43
    iput v2, p0, LC/g;->h:I

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {v1, v3, p0}, LP1/v;->k(LP1/v;LP1/f;Lv1/d;)V

    .line 49
    .line 50
    .line 51
    return-object v0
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
    invoke-virtual {p0, p1, p2}, LC/g;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LC/g;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LC/g;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
