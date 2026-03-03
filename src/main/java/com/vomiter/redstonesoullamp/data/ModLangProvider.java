package com.vomiter.redstonesoullamp.data;

import com.vomiter.redstonesoullamp.RedStoneSoulLamp;
import com.vomiter.redstonesoullamp.common.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLangProvider extends LanguageProvider {
    String locale;
    static String[] locales = {
            "en_us",
            "zh_tw"
    };

    public ModLangProvider(PackOutput output, String locale) {
        super(output, RedStoneSoulLamp.MOD_ID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        addBlock(ModBlocks.REDSTONE_SOUL_LAMP, tr("Redstone Soul Lamp", "靈魂紅石燈"));
    }

    /**
     * 讓同一份 provider 同時支援 en_us / zh_tw（用 locale 判斷）
     */
    private String tr(String en, String zhTw) {
        return switch (getName()) {
            default -> (locale.equals("zh_tw") ? zhTw : en);
        };
    }
}
