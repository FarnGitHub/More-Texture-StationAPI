package more_top_texture.logic;

import more_top_texture.Config;
import more_top_texture.MoreTexture;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.BlockView;

@SuppressWarnings("all")
public class ConnectedTextures {
    public static final boolean gcapi;

    static {
        gcapi = FabricLoader.getInstance().isModLoaded("gcapi3");
    }

    public static class Chest extends ConnectedTextureBase {

        public Chest(int id) {
            super(id);
        }

        @Override
        public boolean isEnabled() {
            if(gcapi) {
                return Config.instance.chestEnabled;
            }
            return true;
        }

        @Override
        public boolean isShouldBeConnected(BlockView view, int x, int y, int z, int i) {
            return view.getBlockId(x, y, z) == id;
        }

        @Override
        public int getTexture(BlockView view, int x, int y, int z, int side) {
            if(side <= 1) {
                int blockId = this.id;
                boolean[] shouldConnected = new boolean[]{this.isShouldBeConnected(view, x - 1, y, z, blockId), this.isShouldBeConnected(view, x + 1, y, z, blockId), this.isShouldBeConnected(view, x, y, z + 1, blockId), this.isShouldBeConnected(view, x, y, z - 1, blockId)};
                if(shouldConnected[0]) {
                    return MoreTexture.doubleChestTopTexture[1];
                } else if(shouldConnected[1]) {
                    return MoreTexture.doubleChestTopTexture[0];
                } else if(shouldConnected[2]) {
                    return MoreTexture.doubleChestTopTexture[2];
                } else if(shouldConnected[3]) {
                    return MoreTexture.doubleChestTopTexture[3];
                }
            }
            return -1;
        }
    }

    public static class Glass extends ConnectedTextureBase {

        public Glass(int id) {
            super(id);
        }

        @Override
        public boolean isShouldBeConnected(BlockView view, int x, int y, int z, int i) {
            return view.getBlockId(x, y, z) == this.id;
        }

        @Override
        public int getTexture(BlockView blockView, int x, int y, int z, int side) {
            byte texture = 0;
            boolean[] b = new boolean[6];
            switch(side) {
                case 2 : {
                    b[0] = this.isShouldBeConnected(blockView, x + 1, y, z, side);
                    b[1] = this.isShouldBeConnected(blockView, x - 1, y, z, side);
                    b[2] = this.isShouldBeConnected(blockView, x, y - 1, z, side);
                    b[3] = this.isShouldBeConnected(blockView, x, y + 1, z, side);
                    break;
                }
                case  3 : {
                    b[0] = this.isShouldBeConnected(blockView, x - 1, y, z, side);
                    b[1] = this.isShouldBeConnected(blockView, x + 1, y, z, side);
                    b[2] = this.isShouldBeConnected(blockView, x, y - 1, z, side);
                    b[3] = this.isShouldBeConnected(blockView, x, y + 1, z, side);
                    break;
                }
                case 4 : {
                    b[0] = this.isShouldBeConnected(blockView, x, y, z - 1, side);
                    b[1] = this.isShouldBeConnected(blockView, x, y, z + 1, side);
                    b[2] = this.isShouldBeConnected(blockView, x, y - 1, z, side);
                    b[3] = this.isShouldBeConnected(blockView, x, y + 1, z, side);
                    break;
                }
                case 5 : {
                    b[0] = this.isShouldBeConnected(blockView, x, y, z + 1, side);
                    b[1] = this.isShouldBeConnected(blockView, x, y, z - 1, side);
                    b[2] = this.isShouldBeConnected(blockView, x, y - 1, z, side);
                    b[3] = this.isShouldBeConnected(blockView, x, y + 1, z, side);
                    break;
                }
                default : {
                    b[0] = this.isShouldBeConnected(blockView, x - 1, y, z, side);
                    b[1] = this.isShouldBeConnected(blockView, x + 1, y, z, side);
                    b[2] = this.isShouldBeConnected(blockView, x, y, z + 1, side);
                    b[3] = this.isShouldBeConnected(blockView, x, y, z - 1, side);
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
                    b2[0] = !this.isShouldBeConnected(blockView, x - 1, y - 1, z, side);
                    b2[1] = !this.isShouldBeConnected(blockView, x + 1, y - 1, z, side);
                    b2[2] = !this.isShouldBeConnected(blockView, x - 1, y + 1, z, side);
                    b2[3] = !this.isShouldBeConnected(blockView, x + 1, y + 1, z, side);
                    break;
                }
                case  3 : {
                    b2[0] = !this.isShouldBeConnected(blockView, x + 1, y - 1, z, side);
                    b2[1] = !this.isShouldBeConnected(blockView, x - 1, y - 1, z, side);
                    b2[2] = !this.isShouldBeConnected(blockView, x + 1, y + 1, z, side);
                    b2[3] = !this.isShouldBeConnected(blockView, x - 1, y + 1, z, side);
                    break;
                }
                case 4 : {
                    b2[0] = !this.isShouldBeConnected(blockView, x, y - 1, z + 1, side);
                    b2[1] = !this.isShouldBeConnected(blockView, x, y - 1, z - 1, side);
                    b2[2] = !this.isShouldBeConnected(blockView, x, y + 1, z + 1, side);
                    b2[3] = !this.isShouldBeConnected(blockView, x, y + 1, z - 1, side);
                    break;
                }
                case 5 : {
                    b2[0] = !this.isShouldBeConnected(blockView, x, y - 1, z - 1, side);
                    b2[1] = !this.isShouldBeConnected(blockView, x, y - 1, z + 1, side);
                    b2[2] = !this.isShouldBeConnected(blockView, x, y + 1, z - 1, side);
                    b2[3] = !this.isShouldBeConnected(blockView, x, y + 1, z + 1, side);
                    break;
                }
                default : {
                    b2[0] = !this.isShouldBeConnected(blockView, x + 1, y, z + 1, side);
                    b2[1] = !this.isShouldBeConnected(blockView, x - 1, y, z + 1, side);
                    b2[2] = !this.isShouldBeConnected(blockView, x + 1, y, z - 1, side);
                    b2[3] = !this.isShouldBeConnected(blockView, x - 1, y, z - 1, side);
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

            if(texture == 33 && b2[0] && !b2[2]) {
                texture = 38;
            }

            if(texture == 35 && !b2[3] && b2[1]) {
                texture = 53;
            }

            if(texture == 50 && b2[3] && !b2[2]) {
                texture = 52;
            }

            if(texture == 18 && b2[0] && !b2[1]) {
                texture = 37;
            }

            if(texture == 33 && !b2[0] && b2[2]) {
                texture = 36;
            }

            if(texture == 35 && b2[3] && !b2[1]) {
                texture = 55;
            }

            if(texture == 50 && !b2[3] && b2[2]) {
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

            if(texture == 34 && b2[0] && b2[1] && b2[2] && !b2[3]) {
                texture = 24;
            }

            if(texture == 34 && b2[0] && b2[1] && !b2[2] && !b2[3]) {
                texture = 11;
            }

            if(texture == 34 && !b2[0] && !b2[1] && b2[2] && b2[3]) {
                texture = 26;
            }

            if(texture == 34 && !b2[0] && b2[1] && !b2[2] && b2[3]) {
                texture = 27;
            }

            if(texture == 34 && b2[0] && !b2[1] && b2[2] && !b2[3]) {
                texture = 10;
            }

            if(texture == 34 && b2[0] && !b2[1] && !b2[2] && b2[3]) {
                texture = 42;
            }

            if(texture == 34 && !b2[0] && b2[1] && b2[2] && !b2[3]) {
                texture = 43;
            }

            if(texture == 34 && b2[0] && !b2[1] && !b2[2] && !b2[3]) {
                texture = 40;
            }

            if(texture == 34 && !b2[0] && b2[1] && !b2[2] && !b2[3]) {
                texture = 41;
            }

            if(texture == 34 && !b2[0] && !b2[1] && b2[2] && !b2[3]) {
                texture = 56;
            }

            if(texture == 34 && !b2[0] && !b2[1] && !b2[2] && b2[3]) {
                texture = 57;
            }

            return MoreTexture.ctmTextures[texture];
        }

        @Override
        public boolean isEnabled() {
            if(gcapi) {
                return Config.instance.glassEnabled;
            }
            return true;
        }
    }

    public static class BookShelf extends ConnectedTextureBase {
        public BookShelf(int id) {
            super(id);
        }

        @Override
        public boolean isEnabled() {
            if(gcapi) {
                return Config.instance.bookshelfEnabled;
            }
            return true;
        }

        @Override
        public boolean isShouldBeConnected(BlockView iblockaccess, int x, int y, int z, int i) {
            return iblockaccess.getBlockId(x, y, z) == this.id;
        }

        @Override
        public int getTexture(BlockView view, int x, int y, int z, int side) {
            byte texture = 0;
            boolean[] b = new boolean[]{this.isShouldBeConnected(view, x - 1, y, z, side), this.isShouldBeConnected(view, x + 1, y, z, side), this.isShouldBeConnected(view, x, y, z + 1, side), this.isShouldBeConnected(view, x, y, z - 1, side)};
            switch(side) {
                case 2:
                    if(!b[0] && !b[1]) {
                        texture = 15;
                    } else if(b[0] && !b[1]) {
                        texture = 12;
                    } else if(!b[0] && b[1]) {
                        texture = 14;
                    } else if(b[0] && b[1]) {
                        texture = 13;
                    }
                    break;
                case 3:
                    if(!b[0] && !b[1]) {
                        texture = 15;
                    } else if(b[0] && !b[1]) {
                        texture = 14;
                    } else if(!b[0] && b[1]) {
                        texture = 12;
                    } else if(b[0] && b[1]) {
                        texture = 13;
                    }
                    break;
                case 4:
                    if(!b[2] && !b[3]) {
                        texture = 15;
                    } else if(b[2] && !b[3]) {
                        texture = 12;
                    } else if(!b[2] && b[3]) {
                        texture = 14;
                    } else if(b[2] && b[3]) {
                        texture = 13;
                    }
                    break;
                case 5:
                    if(!b[2] && !b[3]) {
                        texture = 15;
                    } else if(b[2] && !b[3]) {
                        texture = 14;
                    } else if(!b[2] && b[3]) {
                        texture = 12;
                    } else if(b[2] && b[3]) {
                        texture = 13;
                    }
                    break;
                default:
                    return -1;
            }

            return MoreTexture.ctmTextures[texture];
        }
    }

    public static class SandStone extends ConnectedTextureBase {

        public SandStone(int id) {
            super(id);
        }

        @Override
        public boolean isEnabled() {
            if(gcapi) {
                return Config.instance.sandStoneEnabled;
            }
            return true;
        }

        @Override
        public boolean isShouldBeConnected(BlockView iblockaccess, int x, int y, int z, int i) {
            return iblockaccess.getBlockId(x, y, z) == this.id;
        }

        @Override
        public int getTexture(BlockView view, int x, int y, int z, int side) {
            if(side <= 1) {
                return -1;
            }
            return !this.isShouldBeConnected(view, x, y + 1, z, side) ? -1 : MoreTexture.ctmTextures[66];
        }
    }
}
