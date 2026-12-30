.class public final LC/c;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:LC/p;

.field public final synthetic j:LC/d;

.field public final synthetic k:Lq/k;


# direct methods
.method public constructor <init>(LC/p;LC/d;Lq/k;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC/c;->i:LC/p;

    .line 2
    .line 3
    iput-object p2, p0, LC/c;->j:LC/d;

    .line 4
    .line 5
    iput-object p3, p0, LC/c;->k:Lq/k;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lx1/i;-><init>(ILv1/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 3

    .line 1
    new-instance p1, LC/c;

    .line 2
    .line 3
    iget-object v0, p0, LC/c;->j:LC/d;

    .line 4
    .line 5
    iget-object v1, p0, LC/c;->k:Lq/k;

    .line 6
    .line 7
    iget-object v2, p0, LC/c;->i:LC/p;

    .line 8
    .line 9
    invoke-direct {p1, v2, v0, v1, p2}, LC/c;-><init>(LC/p;LC/d;Lq/k;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, LC/c;->h:I

    .line 4
    .line 5
    iget-object v2, p0, LC/c;->k:Lq/k;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, p0, LC/c;->j:LC/d;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :try_start_1
    iget-object p1, p0, LC/c;->i:LC/p;

    .line 32
    .line 33
    iput v3, p0, LC/c;->h:I

    .line 34
    .line 35
    invoke-virtual {p1, p0}, LC/p;->a(Lx1/c;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    :goto_0
    iget-object p1, v4, LC/d;->A:Lj/z;

    .line 43
    .line 44
    invoke-virtual {p1, v2}, Lj/z;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    invoke-static {v4}, Lq0/f;->m(Lq0/o;)V

    .line 48
    .line 49
    .line 50
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 51
    .line 52
    return-object p1

    .line 53
    :goto_1
    iget-object v0, v4, LC/d;->A:Lj/z;

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Lj/z;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    invoke-static {v4}, Lq0/f;->m(Lq0/o;)V

    .line 59
    .line 60
    .line 61
    throw p1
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
    invoke-virtual {p0, p1, p2}, LC/c;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LC/c;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LC/c;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
