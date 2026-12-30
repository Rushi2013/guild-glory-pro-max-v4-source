.class public final synthetic Lo1/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lf0/e;

.field public final synthetic f:J

.field public final synthetic g:Z

.field public final synthetic h:LS/q;

.field public final synthetic i:Lkotlin/jvm/functions/Function0;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lf0/e;JZLS/q;Lkotlin/jvm/functions/Function0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/w;->d:Ljava/lang/String;

    iput-object p2, p0, Lo1/w;->e:Lf0/e;

    iput-wide p3, p0, Lo1/w;->f:J

    iput-boolean p5, p0, Lo1/w;->g:Z

    iput-object p6, p0, Lo1/w;->h:LS/q;

    iput-object p7, p0, Lo1/w;->i:Lkotlin/jvm/functions/Function0;

    iput p8, p0, Lo1/w;->j:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, LG/p;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lo1/w;->j:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, LG/d;->T(I)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget-object v0, p0, Lo1/w;->d:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v1, p0, Lo1/w;->e:Lf0/e;

    .line 20
    .line 21
    iget-object v5, p0, Lo1/w;->h:LS/q;

    .line 22
    .line 23
    iget-object v6, p0, Lo1/w;->i:Lkotlin/jvm/functions/Function0;

    .line 24
    .line 25
    iget-wide v2, p0, Lo1/w;->f:J

    .line 26
    .line 27
    iget-boolean v4, p0, Lo1/w;->g:Z

    .line 28
    .line 29
    invoke-static/range {v0 .. v8}, LY/d;->C(Ljava/lang/String;Lf0/e;JZLS/q;Lkotlin/jvm/functions/Function0;LG/p;I)V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 33
    .line 34
    return-object p1
.end method
