package com.pvp.killeffects;

import java.util.List;

public class Presets {
    public static final List<String> NAMES = List.of("beauty", "pvp", "minimal", "epic", "dark", "winter", "fire", "chaos", "horror", "christmas", "scare", "heaven");

    private static void set(String kill, String eat, String pop, String hit, String block, double scale, double vol) {
        KillEffectsConfig c = Cfg.CONFIG;
        ExtraSettings e = Cfg.EXTRA;
        c.killMode = kill;
        c.eatMode = eat;
        c.popMode = pop;
        e.hitMode = hit;
        e.blockMode = block;
        e.killScale = scale; e.eatScale = scale; e.popScale = scale; e.hitScale = scale; e.blockScale = scale;
        e.killVolume = vol; e.eatVolume = vol; e.popVolume = vol; e.hitVolume = vol; e.blockVolume = vol;
    }

    public static boolean apply(String name) {
        switch (name) {
            case "beauty" -> set("random:lovestruck,star,crown,saturn,dna,fireworks,angel_wings,heartbreak", "random:sakura,rainbow,fireflies,lanterns,confetti,comet,spring,halo", "random:angel,lotus,aurora,rebirth,starfall,clockwork,dome", "random:stardust,blossom,hearts,ripple,crescent,flare", "random:holy,parry,barrier", 1.0, 1.0);
            case "pvp" -> set("random:lightning,sword,mace,explosion,shatter", "random:golden,flame,powerup", "random:shockwave,crystal,shield,thunder", "random:slash,sparks,zap", "random:parry,reflect,ironwall", 0.8, 0.7);
            case "minimal" -> set("lightning", "golden", "shockwave", "sparks", "parry", 0.5, 0.4);
            case "epic" -> set("random:meteor,volcano,thunderstorm,blackhole,tsunami,universe,reaper,eclipse", "random:dragon,galaxy,nebula,wizard,powerup,moonlight", "random:supernova,inferno,dragon_wings,crossflare,runes,vortex,stormring", "random:fireburst,zap,shockring,bloodsplat,neonslash", "random:reflect,barrier,holy", 1.3, 1.0);
            case "dark" -> set("random:soul,wither,reaper,nether,blackhole,eclipse,gateway", "random:dragon,nebula,galaxy,featherfire", "random:void,ghost,soulfire,vortex", "random:shadow,venom,bloodsplat,glitch", "random:ironwall,reflect", 1.0, 0.8);
            case "winter" -> set("random:christmas,santa,moon,shatter,iceberg", "random:frost,snowfall,gift", "random:winter,blizzard,frostnova", "random:frostbite,ripple", "frostshield", 1.0, 1.0);
            case "fire" -> set("random:sun,volcano,meteor,explosion", "random:flame,lanterns,featherfire", "random:phoenix,inferno", "random:fireburst,embers,flare", "random:reflect,ironwall", 1.1, 1.0);
            case "chaos" -> set("random", "random", "random", "random", "random", 1.0, 1.0);
            case "horror" -> set("random:nightmare,possession,bloodmoon,bonehands,reaper,wither,soul", "random:vampire,infection,whispers", "random:demon,scream,haunting,soulabsorb,ghost,soulfire", "random:claws,bleed,rot,bite,shadow,bloodsplat", "random:bonewall,curseshield,ironwall", 1.0, 0.8);
            case "christmas" -> set("random:christmas,santa,santasleigh,xmastree,moon", "random:gift,candycane,giftrain,snowfall,frost", "random:winter,northstar,snowguardian,frostnova,blizzard", "random:snowball,candywhip,frostbite", "random:holly,frostshield", 1.0, 1.0);
            case "scare" -> set("random:abyssgrab,skyabduct,jumpscare,tentacles", "random:thousandeyes,shadowgrasp", "random:deathgrip,hellmaw", "random:monsterhand,demonfist,shadowtendril,skeletonpunch", "random:bonewall,curseshield", 1.2, 1.0);
            case "heaven" -> set("random:ascend,angel_wings,crown,cosmicbeam,crystalrise", "random:halo,fairies,heartwave,auroraveil", "random:godsave,heavengate,valkyrie,angel,dome", "random:stardust,flare,comethit", "random:angelshield,holy,barrier", 1.0, 1.0);
            default -> { return false; }
        }
        setAll(true);
        return true;
    }

    public static void setAll(boolean on) {
        KillEffectsConfig c = Cfg.CONFIG;
        ExtraSettings e = Cfg.EXTRA;
        c.killEnabled = on;
        c.eatEnabled = on;
        c.popEnabled = on;
        e.hitEnabled = on;
        e.blockEnabled = on;
        c.save();
        e.save();
    }
}
