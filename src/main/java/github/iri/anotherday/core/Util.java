package github.iri.anotherday.core;

import net.minecraft.core.*;
import net.minecraft.network.protocol.*;
import net.minecraft.server.level.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.entity.*;

public class Util{
    public static void SUpdateTileEntityPacket(BlockEntity tile){
        if(tile.getLevel() instanceof ServerLevel){
            Packet<?> packet = tile.getUpdatePacket();
            if(packet != null){
                BlockPos pos = tile.getBlockPos();
                ((ServerChunkCache)tile.getLevel().getChunkSource()).chunkMap
                .getPlayers(new ChunkPos(pos), false)
                .forEach(e -> e.connection.send(packet));
            }
        }
    }
}
