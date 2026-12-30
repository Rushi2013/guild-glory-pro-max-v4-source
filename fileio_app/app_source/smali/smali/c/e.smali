.class public final Lc/e;
.super Lb/x;
.source "SourceFile"


# instance fields
.field public final synthetic d:LG/c0;


# direct methods
.method public constructor <init>(ZLG/c0;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lc/e;->d:LG/c0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lb/x;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lc/e;->d:LG/c0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/S0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lkotlin/jvm/functions/Function0;

    .line 8
    .line 9
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method
