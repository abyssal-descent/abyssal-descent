package AbyssalDescent.adresources;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

@Mod.EventBusSubscriber(modid = ADResources.MODID)
public class NetherBurn {
	private static final Item CHARM_ITEM = BuiltInRegistries.ITEM.get(new ResourceLocation("minecraft:blaze_rod"));

	@SubscribeEvent
	public static void onPlayerTick(TickEvent.PlayerTickEvent e) {
		if (e.phase != TickEvent.Phase.END) return;
		var player = e.player;

		if (player.level().isClientSide) return;
		if (!player.level().dimension().equals(Level.NETHER)) return;

		var inv = player.getInventory();
		var has_charm = false;

		for (var comp : List.of(inv.items, inv.armor, inv.offhand)) {
			var iter = comp.iterator();

			while (iter.hasNext()) {
				if (iter.next().is(CHARM_ITEM)) {
					has_charm = true;
					break;
				}
			}
		}

		if (!has_charm) player.setSecondsOnFire(5);
	}
}
