package com.github.johypark97.varchivemacro.macro.core.scanner.capture.infra.layout;

import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.exception.NotSupportedResolutionException;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.layout.RegionLayout;
import com.github.johypark97.varchivemacro.macro.core.scanner.capture.domain.model.Resolution;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class RegionLayoutProvider {
    private final Map<Resolution, RegionLayout> layoutMap;

    public RegionLayoutProvider(RegionLayout... layouts) {
        layoutMap = Arrays.stream(Objects.requireNonNull(layouts))
                .collect(Collectors.toMap(RegionLayout::getResolution, x -> x));
    }

    public static RegionLayoutProvider createDefault() {
        return new RegionLayoutProvider(new FhdRegionLayout());
    }

    public RegionLayout getLayout(Resolution resolution) throws NotSupportedResolutionException {
        Objects.requireNonNull(resolution);

        RegionLayout regionLayout = layoutMap.get(resolution);
        if (regionLayout == null) {
            throw new NotSupportedResolutionException(resolution);
        }

        return regionLayout;
    }

    public boolean isSupportedResolution(Resolution resolution) {
        return layoutMap.containsKey(Objects.requireNonNull(resolution));
    }
}
