.class public final LG/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/A0;


# instance fields
.field public final d:LR1/d;


# direct methods
.method public constructor <init>(LR1/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG/y;->d:LR1/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    new-instance v0, LG/V;

    .line 2
    .line 3
    invoke-direct {v0}, LG/V;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LG/y;->d:LR1/d;

    .line 7
    .line 8
    invoke-static {v1, v0}, LM1/x;->b(LM1/w;Ljava/util/concurrent/CancellationException;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    new-instance v0, LG/V;

    .line 2
    .line 3
    invoke-direct {v0}, LG/V;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LG/y;->d:LR1/d;

    .line 7
    .line 8
    invoke-static {v1, v0}, LM1/x;->b(LM1/w;Ljava/util/concurrent/CancellationException;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
