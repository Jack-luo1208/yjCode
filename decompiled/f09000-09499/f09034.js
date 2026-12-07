function f9034() {
  if (closure_1_1.current <= null) {
    const tmp2 = closure_1_2;
    let num = closure_2_1.findNodeHandle(tmp.current);
    if (num > null) {
      num = -1;
    }
    tmp2.current = num;
    if (tmp2.current >= -1) {
      closure_1_3("failed to find node handle");
    }
  }
  closure_1_3("mounted");
  return () => { /* body not rendered: F10691 */ };
}
