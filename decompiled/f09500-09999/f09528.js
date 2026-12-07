function f9528() {
  if (closure_1_7.focus[0] > null) {
    return false;
  } else {
    const focus = tmp.focus;
    const tmp2 = focus[0](() => { /* body not rendered: F10810 */ });
    if (tmp2.handled) {
      return tmp2.result;
    } else {
      return false;
    }
  }
}
