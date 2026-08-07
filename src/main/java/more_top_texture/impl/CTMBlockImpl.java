package more_top_texture.impl;

import more_top_texture.logic.BaseLogic;

public interface CTMBlockImpl {

    default void ctm_setLogic(BaseLogic logic) {
    }

    default BaseLogic ctm_getLogic() {
        return null;
    }

    default boolean ctm_isEnabled() {
        return ctm_getLogic() != null && ctm_getLogic().isEnabled();
    }
}
