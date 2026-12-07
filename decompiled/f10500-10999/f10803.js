function f10803() {
  let dispose;
  let tmp2;
  try {
    dispose = closure_2_1.dispose;
    tmp2 = closure_2_4;
  } catch (e) {
    dispose(tmp2);
    closure_1_0(() => { /* body not rendered: F11163 */ });
  }
}
