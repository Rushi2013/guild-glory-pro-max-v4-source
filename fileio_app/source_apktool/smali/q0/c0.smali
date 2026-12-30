.class public final Lq0/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq0/g0;


# instance fields
.field public final d:Lq0/b0;


# direct methods
.method public constructor <init>(Lq0/b0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/c0;->d:Lq0/b0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final J()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/c0;->d:Lq0/b0;

    .line 2
    .line 3
    check-cast v0, LS/p;

    .line 4
    .line 5
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 6
    .line 7
    iget-boolean v0, v0, LS/p;->p:Z

    .line 8
    .line 9
    return v0
.end method
