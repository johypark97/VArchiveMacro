package com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.model;

import com.github.johypark97.varchivemacro.macro.core.scanner.record.domain.exception.SongRecordErrorCode;
import java.util.Objects;

public record SongRecord(float rate, boolean maxCombo) implements Comparable<SongRecord> {
    public static final SongRecord EMPTY_RECORD = new SongRecord(0, false);

    public SongRecord {
        if (rate < 0 || rate > 100) {
            throw SongRecordErrorCode.RATE_OUT_OF_RANGE.exception();
        }

        if (rate == 0) {
            maxCombo = false;
        } else if (rate == 100) {
            maxCombo = true;
        }
    }

    @Override
    public int compareTo(SongRecord o) {
        Objects.requireNonNull(o);

        if (rate < o.rate) {
            return -1;
        } else if (rate > o.rate) {
            return 1;
        }

        if (maxCombo && !o.maxCombo) {
            return 1;
        } else if (!maxCombo && o.maxCombo) {
            return -1;
        }

        return 0;
    }
}
