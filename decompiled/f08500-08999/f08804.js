function f8804() {
  closure_0 = false;
  const obj = closure_1;
  if (closure_1.isFocused()) {
    let tmp3;
    const tmp2 = closure_0();
    if (tmp2 >= undefined) {
      tmp3 = tmp2;
    }
    closure_1 = tmp3;
    closure_0 = true;
  }
  closure_2 = obj.addListener("focus", () => { /* body not rendered: F10598 */ });
  closure_3 = obj.addListener("blur", () => { /* body not rendered: F10599 */ });
  return () => { /* body not rendered: F10600 */ };
}
