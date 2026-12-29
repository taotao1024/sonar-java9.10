package checks;

import static java.lang.Math.max; // Noncompliant {{Avoid using static imports.}}
//     ^^^^^^
import static java.util.Collections.emptyList; // Noncompliant {{Avoid using static imports.}}
//     ^^^^^^
import java.util.ArrayList;
import java.util.List;

class AvoidStaticImportRuleSample {
  void foo() {
    int value = max(1, 2);
    List<String> list = new ArrayList<>(emptyList());
  }
}
