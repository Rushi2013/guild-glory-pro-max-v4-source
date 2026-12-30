.class public final LZ/q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LZ/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LZ/c;

    .line 5
    .line 6
    invoke-direct {v0}, LZ/c;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LZ/q;->a:LZ/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LZ/c;
    .locals 1

    .line 1
    iget-object v0, p0, LZ/q;->a:LZ/c;

    .line 2
    .line 3
    return-object v0
.end method
