.class public final LQ1/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP1/f;


# instance fields
.field public final d:LO1/q;


# direct methods
.method public constructor <init>(LO1/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ1/w;->d:LO1/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LQ1/w;->d:LO1/q;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LO1/q;->t(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 8
    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 13
    .line 14
    return-object p1
.end method
