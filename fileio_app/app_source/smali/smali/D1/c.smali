.class public abstract LD1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ1/a;
.implements Ljava/io/Serializable;


# instance fields
.field public transient d:LJ1/a;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Class;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:Z


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD1/c;->e:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LD1/c;->f:Ljava/lang/Class;

    .line 7
    .line 8
    iput-object p3, p0, LD1/c;->g:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LD1/c;->h:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, LD1/c;->i:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()LJ1/a;
    .locals 1

    .line 1
    iget-object v0, p0, LD1/c;->d:LJ1/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LD1/c;->b()LJ1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LD1/c;->d:LJ1/a;

    .line 10
    .line 11
    :cond_0
    return-object v0
.end method

.method public abstract b()LJ1/a;
.end method

.method public final c()LD1/d;
    .locals 2

    .line 1
    iget-object v0, p0, LD1/c;->f:Ljava/lang/Class;

    .line 2
    .line 3
    iget-boolean v1, p0, LD1/c;->i:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-object v1, LD1/u;->a:LD1/v;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    new-instance v1, LD1/m;

    .line 13
    .line 14
    invoke-direct {v1, v0}, LD1/m;-><init>(Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {v0}, LD1/u;->a(Ljava/lang/Class;)LD1/e;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :goto_0
    return-object v1
.end method

.method public abstract d()LJ1/a;
.end method

.method public final getAnnotations()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, LD1/c;->d()LJ1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LD1/c;

    .line 6
    .line 7
    invoke-virtual {v0}, LD1/c;->getAnnotations()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
