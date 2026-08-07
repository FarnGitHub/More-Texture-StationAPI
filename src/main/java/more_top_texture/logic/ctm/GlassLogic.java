package more_top_texture.logic.ctm;

import more_top_texture.atlas.CTMAtlas;
import more_top_texture.config.Config;
import more_top_texture.logic.BaseLogic;
import net.minecraft.block.Block;
import net.minecraft.world.BlockView;

public class GlassLogic extends BaseLogic {
    public GlassLogic(Block block) {
        super(block);
    }

    @Override
    public int getTexture(BlockView view, int x, int y, int z, int side) {
        byte texture = 0;
        boolean[] b = new boolean[6];
        switch(side) {
            case 2 : {
                b[0] = canConnect(view, x + 1, y, z);
                b[1] = canConnect(view, x - 1, y, z);
                b[2] = canConnect(view, x, y - 1, z);
                b[3] = canConnect(view, x, y + 1, z);
                break;
            }
            case  3 : {
                b[0] = canConnect(view, x - 1, y, z);
                b[1] = canConnect(view, x + 1, y, z);
                b[2] = canConnect(view, x, y - 1, z);
                b[3] = canConnect(view, x, y + 1, z);
                break;
            }
            case 4 : {
                b[0] = canConnect(view, x, y, z - 1);
                b[1] = canConnect(view, x, y, z + 1);
                b[2] = canConnect(view, x, y - 1, z);
                b[3] = canConnect(view, x, y + 1, z);
                break;
            }
            case 5 : {
                b[0] = canConnect(view, x, y, z + 1);
                b[1] = canConnect(view, x, y, z - 1);
                b[2] = canConnect(view, x, y - 1, z);
                b[3] = canConnect(view, x, y + 1, z);
                break;
            }
            default : {
                b[0] = canConnect(view, x - 1, y, z);
                b[1] = canConnect(view, x + 1, y, z);
                b[2] = canConnect(view, x, y, z + 1);
                b[3] = canConnect(view, x, y, z - 1);
            }
        }

        if(b[0] & !b[1] & !b[2] & !b[3]) {
            texture = 3;
        } else if(!b[0] & b[1] & !b[2] & !b[3]) {
            texture = 1;
        } else if(!b[0] & !b[1] & b[2] & !b[3]) {
            texture = 16;
        } else if(!b[0] & !b[1] & !b[2] & b[3]) {
            texture = 48;
        } else if(b[0] & b[1] & !b[2] & !b[3]) {
            texture = 2;
        } else if(!b[0] & !b[1] & b[2] & b[3]) {
            texture = 32;
        } else if(b[0] & !b[1] & b[2] & !b[3]) {
            texture = 19;
        } else if(b[0] & !b[1] & !b[2] & b[3]) {
            texture = 51;
        } else if(!b[0] & b[1] & b[2] & !b[3]) {
            texture = 17;
        } else if(!b[0] & b[1] & !b[2] & b[3]) {
            texture = 49;
        } else if(!b[0] & b[1] & b[2] & b[3]) {
            texture = 33;
        } else if(b[0] & !b[1] & b[2] & b[3]) {
            texture = 35;
        } else if(b[0] & b[1] & !b[2] & b[3]) {
            texture = 50;
        } else if(b[0] & b[1] & b[2] & !b[3]) {
            texture = 18;
        } else if(b[0] & b[1] & b[2] & b[3]) {
            texture = 34;
        }

        boolean[] b2 = new boolean[6];
        switch(side) {
            case 2 : {
                b2[0] = !canConnect(view, x - 1, y - 1, z);
                b2[1] = !canConnect(view, x + 1, y - 1, z);
                b2[2] = !canConnect(view, x - 1, y + 1, z);
                b2[3] = !canConnect(view, x + 1, y + 1, z);
                break;
            }
            case  3 : {
                b2[0] = !canConnect(view, x + 1, y - 1, z);
                b2[1] = !canConnect(view, x - 1, y - 1, z);
                b2[2] = !canConnect(view, x + 1, y + 1, z);
                b2[3] = !canConnect(view, x - 1, y + 1, z);
                break;
            }
            case 4 : {
                b2[0] = !canConnect(view, x, y - 1, z + 1);
                b2[1] = !canConnect(view, x, y - 1, z - 1);
                b2[2] = !canConnect(view, x, y + 1, z + 1);
                b2[3] = !canConnect(view, x, y + 1, z - 1);
                break;
            }
            case 5 : {
                b2[0] = !canConnect(view, x, y - 1, z - 1);
                b2[1] = !canConnect(view, x, y - 1, z + 1);
                b2[2] = !canConnect(view, x, y + 1, z - 1);
                b2[3] = !canConnect(view, x, y + 1, z + 1);
                break;
            }
            default : {
                b2[0] = !canConnect(view, x + 1, y, z + 1);
                b2[1] = !canConnect(view, x - 1, y, z + 1);
                b2[2] = !canConnect(view, x + 1, y, z - 1);
                b2[3] = !canConnect(view, x - 1, y, z - 1);
            }
        }

        if(texture == 17 && b2[0]) {
            texture = 4;
        }

        if(texture == 19 && b2[1]) {
            texture = 5;
        }

        if(texture == 49 && b2[2]) {
            texture = 20;
        }

        if(texture == 51 && b2[3]) {
            texture = 21;
        }

        if(texture == 18 && b2[0] && b2[1]) {
            texture = 7;
        }

        if(texture == 33 && b2[0] && b2[2]) {
            texture = 6;
        }

        if(texture == 35 && b2[3] && b2[1]) {
            texture = 23;
        }

        if(texture == 50 && b2[3] && b2[2]) {
            texture = 22;
        }

        if(texture == 18 && !b2[0] && b2[1]) {
            texture = 39;
        }

        if(texture == 33 && b2[0]) {
            texture = 38;
        }

        if(texture == 35 && !b2[3] && b2[1]) {
            texture = 53;
        }

        if(texture == 50 && b2[3]) {
            texture = 52;
        }

        if(texture == 18 && b2[0]) {
            texture = 37;
        }

        if(texture == 33 && b2[2]) {
            texture = 36;
        }

        if(texture == 35 && b2[3]) {
            texture = 55;
        }

        if(texture == 50 && b2[2]) {
            texture = 54;
        }

        if(texture == 34 && b2[0] && b2[1] && b2[2] && b2[3]) {
            texture = 58;
        }

        if(texture == 34 && !b2[0] && b2[1] && b2[2] && b2[3]) {
            texture = 9;
        }

        if(texture == 34 && b2[0] && !b2[1] && b2[2] && b2[3]) {
            texture = 25;
        }

        if(texture == 34 && b2[0] && b2[1] && !b2[2] && b2[3]) {
            texture = 8;
        }

        if(texture == 34 && b2[0] && b2[1] && b2[2]) {
            texture = 24;
        }

        if(texture == 34 && b2[0] && b2[1]) {
            texture = 11;
        }

        if(texture == 34 && !b2[0] && !b2[1] && b2[2] && b2[3]) {
            texture = 26;
        }

        if(texture == 34 && !b2[0] && b2[1] && !b2[2] && b2[3]) {
            texture = 27;
        }

        if(texture == 34 && b2[0] && b2[2]) {
            texture = 10;
        }

        if(texture == 34 && b2[0] && b2[3]) {
            texture = 42;
        }

        if(texture == 34 && !b2[0] && b2[1] && b2[2]) {
            texture = 43;
        }

        if(texture == 34 && b2[0]) {
            texture = 40;
        }

        if(texture == 34 && b2[1]) {
            texture = 41;
        }

        if(texture == 34 && b2[2]) {
            texture = 56;
        }

        if(texture == 34 && b2[3]) {
            texture = 57;
        }

        return CTMAtlas.getTextureIndex(texture);
    }

    @Override
    public boolean isEnabled() {
        return !gcapi || Config.instance.glassEnabled;
    }

    @Override
    public int getTexture(int side, int meta) {
        return -1;
    }
}
