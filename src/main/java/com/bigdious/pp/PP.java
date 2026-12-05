package com.bigdious.pp;

import com.bigdious.pp.client.ClientRegistrationEvents;
import com.bigdious.pp.client.PPClientEvents;
import com.bigdious.pp.config.ConfigSetup;
import com.bigdious.pp.init.*;
import com.bigdious.pp.network.RotatePPPacket;
import com.bigdious.pp.network.RotatePPPacketClient;
import com.google.common.reflect.Reflection;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Locale;

@Mod(PP.MODID)
public class PP {
	public static final String MODID = "pp";

	public static final Logger LOGGER = LogManager.getLogger();

	public PP(IEventBus bus, Dist dist) {
		Reflection.initialize(ConfigSetup.class);
		ModLoadingContext.get().registerExtensionPoint(IConfigScreenFactory.class, () -> ConfigurationScreen::new);
		bus.addListener(ConfigSetup::loadConfigs);
		bus.addListener(ConfigSetup::reloadConfigs);

		bus.addListener(PPTab::addToTabs);
		PPSoundEvents.SOUNDS.register(bus);
		PPDataComponents.COMPONENTS.register(bus);
		PPMobEffects.MOB_EFFECTS.register(bus);
		bus.addListener(this::registerPackets);

		Reflection.initialize(ConfigSetup.class);
		bus.addListener(ConfigSetup::loadConfigs);
		bus.addListener(ConfigSetup::reloadConfigs);

		PPItems.ITEMS.register(bus);

		if (dist.isClient()) {
			ClientRegistrationEvents.init(bus);
		}

	}

	public void registerPackets(RegisterPayloadHandlersEvent event) {
		PayloadRegistrar registrar = event.registrar(MODID).versioned("1.0.0").optional();
		registrar.playToServer(RotatePPPacket.TYPE, RotatePPPacket.STREAM_CODEC,(payload, context) -> RotatePPPacket.handle(context));
		registrar.playToClient(RotatePPPacketClient.TYPE, RotatePPPacketClient.STREAM_CODEC, RotatePPPacketClient::handle);
	}

	public static Identifier prefix(String name) {
		return Identifier.fromNamespaceAndPath(MODID, name.toLowerCase(Locale.ROOT));
	}

}
