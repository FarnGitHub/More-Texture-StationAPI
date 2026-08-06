package more_top_texture.mixin.block;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.block.Block;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Block.class)
public abstract class MixinBlockStub {
    @Shadow @Final
    public int id;

    @WrapMethod(method="getTextureId")
    public int getWrapTextureId(BlockView view, int x, int y, int z, int side, Operation<Integer> original) {
        return original.call(view, x,y,z, side);
    }
}
