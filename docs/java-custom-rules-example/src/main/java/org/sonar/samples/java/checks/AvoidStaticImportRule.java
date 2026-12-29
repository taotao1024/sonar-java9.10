/*
 * Copyright (C) SonarSource Sàrl - mailto:info AT sonarsource DOT com
 * This code is released under [MIT No Attribution](https://opensource.org/licenses/MIT-0) license.
 */
package org.sonar.samples.java.checks;

import java.util.List;
import org.sonar.check.Rule;
import org.sonar.plugins.java.api.IssuableSubscriptionVisitor;
import org.sonar.plugins.java.api.tree.ImportTree;
import org.sonar.plugins.java.api.tree.Tree;

@Rule(key = "AvoidStaticImport")
public class AvoidStaticImportRule extends IssuableSubscriptionVisitor {

  private static final String MESSAGE = "Avoid using static imports.";

  @Override
  public List<Tree.Kind> nodesToVisit() {
    return List.of(Tree.Kind.IMPORT);
  }

  @Override
  public void visitNode(Tree tree) {
    ImportTree importTree = (ImportTree) tree;
    if (importTree.isStatic()) {
      reportIssue(importTree.staticKeyword(), MESSAGE);
    }
  }
}
