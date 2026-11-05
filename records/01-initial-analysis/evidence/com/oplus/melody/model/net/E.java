package com.oplus.melody.model.net;

import com.oplus.melody.alive.component.speechfind.SpeechFindManager;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: SmartHomeIotService.java */
/* JADX INFO: loaded from: classes3.dex */
interface E {
    @Ce.o("v1/earphone/personalize/list_series")
    CompletableFuture<String> a(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/resource/{type}")
    CompletableFuture<String> b(@Ce.s(SpeechFindManager.TYPE) String str, @Ce.j Map<String, String> map, @Ce.a String str2);

    @Ce.o("v1/earphone/policyResources")
    CompletableFuture<String> c(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/new/latestWhiteList")
    CompletableFuture<String> d(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/personalize/get_default_theme")
    CompletableFuture<String> e(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/firmwareImage")
    CompletableFuture<String> f(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/personalize/list_theme")
    CompletableFuture<String> g(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/resource/fetch")
    CompletableFuture<String> h(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/meditate")
    CompletableFuture<String> i(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/firmwareInfo")
    CompletableFuture<String> j(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/firmwareCoverImage")
    CompletableFuture<String> k(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.o("v1/earphone/personalize/list_series_theme")
    CompletableFuture<String> l(@Ce.j Map<String, String> map, @Ce.a String str);

    @Ce.f
    @Ce.w
    CompletableFuture<okhttp3.v> m(@Ce.y String str, @Ce.j Map<String, String> map);
}
