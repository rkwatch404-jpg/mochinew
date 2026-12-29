package cc.mochi262.mixin;

import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientboundMoveEntityPacket.class)
public interface EntityS2CPacketAccessor {
   @Accessor("entityId:I")
   int getEntityId();
}
