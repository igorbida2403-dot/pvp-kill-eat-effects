package com.pvp.killeffects;

import java.util.List;

public class Modes {
    public static final List<String> KILL_MODES = List.of("random", "lightning", "blood", "explosion", "soul", "wither", "sword", "mace", "christmas", "santa", "moon", "sun", "universe", "meteor", "nether", "cage", "tornado", "angel_wings", "blackhole", "fireworks", "dna", "ascend", "saturn", "lovestruck", "star", "volcano", "shatter", "thunderstorm", "crown", "tsunami", "reaper", "eclipse", "iceberg", "heartbreak", "gateway", "nightmare", "possession", "bloodmoon", "bonehands", "eventhorizon", "meteorshower", "grave", "portalsummon", "phoenixflight", "stormcloud", "abyssgrab", "skyabduct", "jumpscare", "tentacles", "santasleigh", "xmastree", "crystalrise", "cosmicbeam", "reaperscythe", "meteorstrike", "dragonfire", "soulharvest");
    public static final List<String> EAT_MODES = List.of("random", "golden", "heart", "sparkle", "flame", "dragon", "emerald", "frost", "gift", "cookie", "galaxy", "neon", "nebula", "gold_rush", "music", "rainbow", "candy", "aura", "sakura", "fireflies", "ocean", "wizard", "confetti", "diamond", "storm", "snowfall", "powerup", "lanterns", "bubblegum", "comet", "spring", "moonlight", "featherfire", "halo", "vampire", "infection", "whispers", "auroraveil", "butterflyswarm", "lanternfestival", "fireworkshow", "cometshower", "thousandeyes", "shadowgrasp", "candycane", "giftrain", "fairies", "heartwave", "ghostparty", "waterspout", "firebird", "crystalgarden", "rainbowbridge", "moonrise");
    public static final List<String> POP_MODES = List.of("random", "phoenix", "angel", "void", "winter", "shockwave", "crystal", "shield", "thunder", "ghost", "supernova", "aurora", "blizzard", "inferno", "starfall", "lotus", "runes", "rebirth", "soulfire", "dragon_wings", "clockwork", "crossflare", "frostnova", "stormring", "dome", "vortex", "demon", "scream", "haunting", "soulabsorb", "totemsink", "timerewind", "dragonpass", "lightningcage", "soulstorm", "rebirthpillar", "galaxyspin", "godsave", "heavengate", "deathgrip", "hellmaw", "northstar", "snowguardian", "valkyrie", "sigil", "phoenixrise", "timestop", "titanhand", "constellation");
    public static final List<String> HIT_MODES = List.of("random", "slash", "sparks", "fireburst", "frostbite", "zap", "ripple", "shadow", "stardust", "hearts", "coins", "bloodsplat", "venom", "crescent", "shockring", "embers", "confettihit", "runehit", "blossom", "gust", "crystalshard", "leafburst", "neonslash", "glitch", "flare", "claws", "bleed", "rot", "bite", "monsterhand", "demonfist", "shadowtendril", "skeletonpunch", "snowball", "candywhip", "lightningpunch", "comethit", "shockwavepunch", "dragonclaw", "thunderstrike", "icespike", "vinewhip", "voidslash");
    public static final List<String> BLOCK_MODES = List.of("random", "parry", "barrier", "reflect", "ironwall", "holy", "frostshield", "bonewall", "curseshield", "angelshield", "holly", "runeward", "mirrorshield");
    public static final List<String> AURA_MODES = List.of("random", "flames", "souls", "electric", "holy", "frost", "shadow", "rainbow", "void", "nature", "blood", "stars");

    public static String buildMode(String m, String list, List<String> all) {
        m = m.toLowerCase();
        boolean combo = m.equals("combo");
        if ((!m.equals("random") && !combo) || list == null) return m;
        List<String> ok = new java.util.ArrayList<>();
        for (String s : list.toLowerCase().split("[\\s,]+")) {
            if (!s.isEmpty() && !s.equals("random") && all.contains(s) && !ok.contains(s)) ok.add(s);
        }
        return ok.isEmpty() ? "random" : (combo ? "combo:" : "random:") + String.join(",", ok);
    }

    public static String pick(String cfg, List<String> all) {
        if (!cfg.startsWith("random")) return cfg;
        if (cfg.startsWith("random:")) {
            List<String> ok = new java.util.ArrayList<>();
            for (String s : cfg.substring(7).split(",")) {
                if (all.contains(s) && !s.equals("random")) ok.add(s);
            }
            if (!ok.isEmpty()) return ok.get((int) (Math.random() * ok.size()));
        }
        return all.get(1 + (int) (Math.random() * (all.size() - 1)));
    }

    public static java.util.concurrent.CompletableFuture<com.mojang.brigadier.suggestion.Suggestions> suggestList(com.mojang.brigadier.suggestion.SuggestionsBuilder b, List<String> all) {
        String rem = b.getRemaining();
        int idx = rem.lastIndexOf(' ');
        var nb = b.createOffset(b.getStart() + idx + 1);
        for (String s : all) {
            if (!s.equals("random")) nb.suggest(s);
        }
        return nb.buildFuture();
    }

    public static List<String> modes(String cfg, List<String> all) {
        if (cfg.startsWith("combo:")) {
            List<String> ok = new java.util.ArrayList<>();
            for (String s : cfg.substring(6).split(",")) {
                if (all.contains(s) && !s.equals("random")) ok.add(s);
            }
            if (!ok.isEmpty()) return ok;
        }
        boolean combo = cfg.equals("combo") || cfg.startsWith("combo:");
        return List.of(pick(combo ? "random" : cfg, all));
    }
}
