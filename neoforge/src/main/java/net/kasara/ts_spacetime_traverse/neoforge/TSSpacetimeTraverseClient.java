package net.kasara.ts_spacetime_traverse.neoforge;

import net.kasara.tokorotenslime.api.TokorotenSlimeAPI;
import net.kasara.ts_spacetime_traverse.client.option.ModKeyMappingsCommon;
import net.kasara.ts_spacetime_traverse.client.render.entity.PortalRenderer;
import net.kasara.ts_spacetime_traverse.entity.PortalEntity;
import net.kasara.ts_spacetime_traverse.network.ModPacketsCommon;
import net.kasara.ts_spacetime_traverse.neoforge.client.ModClientEvents;
import net.kasara.ts_spacetime_traverse.neoforge.client.option.ModKeyMappings;
import net.kasara.ts_spacetime_traverse.neoforge.entity.ModEntities;
import net.kasara.ts_spacetime_traverse.neoforge.network.ModPackets;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = TSSpacetimeTraverse.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = TSSpacetimeTraverse.MOD_ID, value = Dist.CLIENT)
public class TSSpacetimeTraverseClient {

    public TSSpacetimeTraverseClient(IEventBus modEventBus) {
        // クライアント→サーバー送信ブリッジ
        ModPacketsCommon.SEND_TO_SERVER = ModPackets::sendToServer;

        ModKeyMappingsCommon.POSITION_SWAP = ModKeyMappings.POSITION_SWAP;
        ModKeyMappingsCommon.PORTAL_ACTION = ModKeyMappings.PORTAL_ACTION;

        // クライアントイベント登録
        ModClientEvents.register();

        // キーマッピング登録
        modEventBus.addListener(this::registerKeys);

        // レンダリング登録
        modEventBus.addListener(this::registerRenderers);
    }

    private void registerKeys(RegisterKeyMappingsEvent event) {
        // 位置入れ替えキー登録
        event.register(ModKeyMappings.POSITION_SWAP);
        // ポータル操作キー登録
        event.register(ModKeyMappings.PORTAL_ACTION);

        // 登録完了ログを出力
        TSSpacetimeTraverse.LOGGER.info("Registering addon Key Mappings for "+ TokorotenSlimeAPI.getModId() +" (from " + TSSpacetimeTraverse.MOD_ID + ")");
    }

    private void registerRenderers(RegisterEvent event) {
        // ポータルエンティティの描画
        event.register(ClientRegistries.ENTITY_RENDERER, helper -> {
            EntityRendererProvider<PortalEntity> portal = PortalRenderer::new;
            helper.register(ModEntities.PORTAL.getId(), portal);

            // 登録完了ログを出力
            TSSpacetimeTraverse.LOGGER.info("Registering addon Renderers for "+ TokorotenSlimeAPI.getModId() +" (from " + TSSpacetimeTraverse.MOD_ID + ")");
        });
    }
}
