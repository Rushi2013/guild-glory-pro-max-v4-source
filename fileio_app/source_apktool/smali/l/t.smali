.class public final Ll/t;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ll/D;

.field public final b:Ll/E;

.field public final c:LG/f0;

.field public final d:Ll/J;


# direct methods
.method public constructor <init>(Ll/D;Ll/E;)V
    .locals 3

    .line 1
    sget-object v0, Ll/f;->e:Ll/f;

    .line 2
    .line 3
    new-instance v1, Ll/J;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, v2, v0}, Ll/J;-><init>(ZLkotlin/jvm/functions/Function2;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Ll/t;->a:Ll/D;

    .line 13
    .line 14
    iput-object p2, p0, Ll/t;->b:Ll/E;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-static {p1}, LG/d;->H(F)LG/f0;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Ll/t;->c:LG/f0;

    .line 22
    .line 23
    iput-object v1, p0, Ll/t;->d:Ll/J;

    .line 24
    .line 25
    return-void
.end method
