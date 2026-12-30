.class public final Lr0/p0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP/k;


# instance fields
.field public final a:Lr0/q0;

.field public final synthetic b:LP/l;


# direct methods
.method public constructor <init>(LP/l;Lr0/q0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lr0/p0;->a:Lr0/q0;

    .line 5
    .line 6
    iput-object p1, p0, Lr0/p0;->b:LP/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/p0;->b:LP/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LP/l;->b(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final c(Ljava/lang/String;LA/K;)LF0/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/p0;->b:LP/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LP/l;->c(Ljava/lang/String;LA/K;)LF0/n;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final d(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/p0;->b:LP/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LP/l;->d(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
