.class public final Lm/a0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ly/s;

.field public final b:LG/j0;

.field public final synthetic c:Lm/h0;


# direct methods
.method public constructor <init>(Lm/h0;Ly/s;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm/a0;->c:Lm/h0;

    .line 5
    .line 6
    iput-object p2, p0, Lm/a0;->a:Ly/s;

    .line 7
    .line 8
    sget-object p1, LG/W;->i:LG/W;

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-static {p2, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lm/a0;->b:LG/j0;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lm/Z;
    .locals 8

    .line 1
    iget-object v0, p0, Lm/a0;->b:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lm/Z;

    .line 8
    .line 9
    iget-object v2, p0, Lm/a0;->c:Lm/h0;

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Lm/Z;

    .line 14
    .line 15
    new-instance v3, Lm/d0;

    .line 16
    .line 17
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-interface {p2, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-interface {p2, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v6, p0, Lm/a0;->a:Ly/s;

    .line 34
    .line 35
    iget-object v7, v6, Ly/s;->e:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 38
    .line 39
    invoke-interface {v7, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Lm/o;

    .line 44
    .line 45
    invoke-virtual {v5}, Lm/o;->d()V

    .line 46
    .line 47
    .line 48
    invoke-direct {v3, v2, v4, v5, v6}, Lm/d0;-><init>(Lm/h0;Ljava/lang/Object;Lm/o;Ly/s;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {v1, p0, v3, p1, p2}, Lm/Z;-><init>(Lm/a0;Lm/d0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, v2, Lm/h0;->i:LQ/s;

    .line 58
    .line 59
    invoke-virtual {v0, v3}, LQ/s;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    :cond_0
    check-cast p2, LD1/j;

    .line 63
    .line 64
    iput-object p2, v1, Lm/Z;->f:LD1/j;

    .line 65
    .line 66
    check-cast p1, LD1/j;

    .line 67
    .line 68
    iput-object p1, v1, Lm/Z;->e:LD1/j;

    .line 69
    .line 70
    invoke-virtual {v2}, Lm/h0;->f()Lm/b0;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {v1, p1}, Lm/Z;->a(Lm/b0;)V

    .line 75
    .line 76
    .line 77
    return-object v1
.end method
