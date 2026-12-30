.class public interface abstract LS/q;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
.end method

.method public abstract g(Lkotlin/jvm/functions/Function1;)Z
.end method

.method public i(LS/q;)LS/q;
    .locals 1

    .line 1
    sget-object v0, LS/n;->a:LS/n;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LS/k;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LS/k;-><init>(LS/q;LS/q;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    return-object v0
.end method
