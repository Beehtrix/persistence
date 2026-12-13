/*
 * Copyright 2024-2026 JPersist
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package persistence.tools;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * Checks the {@link LintSeverity} levels, including the {@code OFF} level that
 * build plugins use to suppress a rule.
 */
class LintSeverityTest {

    @Test
    void offLevelExists() {
        assertThat(LintSeverity.valueOf("OFF")).isEqualTo(LintSeverity.OFF);
    }

    @Test
    void reportingLevelsKeepTheirOrder() {
        assertThat(LintSeverity.ERROR.ordinal()).isLessThan(LintSeverity.WARNING.ordinal());
        assertThat(LintSeverity.WARNING.ordinal()).isLessThan(LintSeverity.INFO.ordinal());
        assertThat(LintSeverity.INFO.ordinal()).isLessThan(LintSeverity.OFF.ordinal());
    }

    @Test
    void everyLevelIsNamed() {
        assertThat(LintSeverity.values()).hasSize(4);
        for (LintSeverity level : LintSeverity.values()) {
            assertThat(level.name()).isNotBlank();
        }
    }
}
