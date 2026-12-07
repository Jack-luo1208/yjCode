function setUpMutationObserver() {
  const tmp = closure_1_3;
  if (!tmp) {
    closure_1_3 = true;
    closure_1_2.polyfillGlobal("MutationObserver", function() { /* body not rendered: F8008 */ });
    closure_1_2.polyfillGlobal("MutationRecord", function() { /* body not rendered: F8009 */ });
  }
}
