package com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.layout;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Region;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Resolution;
import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Button;
import com.github.johypark97.varchivemacro.macro.core.scanner.domain.model.Pattern;

public interface RegionLayout {
    Resolution getResolution();

    Region getTitle();

    Region getRate(Button button, Pattern pattern);

    Region getMaxCombo(Button button, Pattern pattern);
}
