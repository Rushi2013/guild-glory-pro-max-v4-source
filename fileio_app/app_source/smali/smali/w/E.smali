.class public final Lw/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/E;


# static fields
.field public static final a:Lw/E;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw/E;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw/E;->a:Lw/E;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lo0/G;Ljava/util/List;J)Lo0/F;
    .locals 1

    .line 1
    invoke-static {p3, p4}, LL0/a;->h(J)I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-static {p3, p4}, LL0/a;->g(J)I

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    sget-object p4, Lw/e;->h:Lw/e;

    .line 10
    .line 11
    sget-object v0, Ls1/u;->d:Ls1/u;

    .line 12
    .line 13
    invoke-interface {p1, p2, p3, v0, p4}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
