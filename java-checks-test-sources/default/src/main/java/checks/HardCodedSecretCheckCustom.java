package checks;

class HardCodedSecretCheckCustom {
  /**
   * 虚假密钥影响代码提交 已在Github上关闭
   */
  private void test() {
    String variable2 = "login=a&secret=sk_live_aaaabbbbbcccccdddddeeeee"; // Compliant
    String variable5 = "login=a&marmalade=aaaaaaaaaaaaaabcdefg"; // Compliant, fake value filter
    String variable5_2 = "login=a&marmalade=sk_live_aaaabbbbbcccccdddddeeeee"; // Noncompliant {{'marmalade' detected in this expression, review this potentially hard-coded secret.}}
//                       ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
  }
}
