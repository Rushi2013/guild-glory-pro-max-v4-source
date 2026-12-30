.class public final Lm/Z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/S0;


# instance fields
.field public final d:Lm/d0;

.field public e:LD1/j;

.field public f:LD1/j;

.field public final synthetic g:Lm/a0;


# direct methods
.method public constructor <init>(Lm/a0;Lm/d0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm/Z;->g:Lm/a0;

    .line 5
    .line 6
    iput-object p2, p0, Lm/Z;->d:Lm/d0;

    .line 7
    .line 8
    check-cast p3, LD1/j;

    .line 9
    .line 10
    iput-object p3, p0, Lm/Z;->e:LD1/j;

    .line 11
    .line 12
    check-cast p4, LD1/j;

    .line 13
    .line 14
    iput-object p4, p0, Lm/Z;->f:LD1/j;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Lm/b0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lm/Z;->f:LD1/j;

    .line 2
    .line 3
    invoke-interface {p1}, Lm/b0;->c()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lm/Z;->g:Lm/a0;

    .line 12
    .line 13
    iget-object v1, v1, Lm/a0;->c:Lm/h0;

    .line 14
    .line 15
    invoke-virtual {v1}, Lm/h0;->g()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object v2, p0, Lm/Z;->d:Lm/d0;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lm/Z;->f:LD1/j;

    .line 24
    .line 25
    invoke-interface {p1}, Lm/b0;->b()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v3, p0, Lm/Z;->e:LD1/j;

    .line 34
    .line 35
    invoke-interface {v3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lm/y;

    .line 40
    .line 41
    invoke-virtual {v2, v1, v0, p1}, Lm/d0;->f(Ljava/lang/Object;Ljava/lang/Object;Lm/y;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object v1, p0, Lm/Z;->e:LD1/j;

    .line 46
    .line 47
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lm/y;

    .line 52
    .line 53
    invoke-virtual {v2, v0, p1}, Lm/d0;->g(Ljava/lang/Object;Lm/y;)V

    .line 54
    .line 55
    .line 56
    :goto_0
    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lm/Z;->g:Lm/a0;

    .line 2
    .line 3
    iget-object v0, v0, Lm/a0;->c:Lm/h0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lm/h0;->f()Lm/b0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lm/Z;->a(Lm/b0;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lm/Z;->d:Lm/d0;

    .line 13
    .line 14
    iget-object v0, v0, Lm/d0;->k:LG/j0;

    .line 15
    .line 16
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method
