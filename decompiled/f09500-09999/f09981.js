function confirmRollback() {
  if (closure_23) {
    if (closure_11) {
      const versions = tmp.versions;
      const sum = versions.reduce(function() { /* body not rendered: F10994 */ }, 0) + 1;
      closure_0 = sum;
      closure_4(function() { /* body not rendered: F10995 */ });
      closure_8(tmp2.content);
      const obj = { version: null };
      obj.version = sum;
      closure_21(closure_1("modes.saved", obj));
      closure_12(null);
      closure_10(null);
    }
  }
}
