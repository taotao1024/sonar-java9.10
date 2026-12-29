/*
 * Copyright (C) SonarSource Sàrl - mailto:info AT sonarsource DOT com
 * This code is released under [MIT No Attribution](https://opensource.org/licenses/MIT-0) license.
 */
package org.sonar.samples.java.checks;

import org.junit.jupiter.api.Test;
import org.sonar.java.checks.verifier.CheckVerifier;

class AvoidStaticImportRuleTest {

  private static final String SAMPLE = "src/test/files/AvoidStaticImportRule.java";
  private static final AvoidStaticImportRule CHECK = new AvoidStaticImportRule();

  @Test
  void verify() {
    CheckVerifier.newVerifier()
      .onFile(SAMPLE)
      .withCheck(CHECK)
      .verifyIssues();
  }

  @Test
  void verify_without_semantic() {
    CheckVerifier.newVerifier()
      .onFile(SAMPLE)
      .withCheck(CHECK)
      .withoutSemantic()
      .verifyIssues();
  }
}
