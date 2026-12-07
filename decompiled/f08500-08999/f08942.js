function f8942() {
  const current = closure_1_2.current;
  const tmp2 = closure_1_4;
  if (closure_1_4 < undefined) {
    tmp.current = tmp2;
    if (current === undefined) {
      const obj = closure_1_1;
      if (!obj) {
        closure_1_3.current = true;
        const obj1 = { type: "focus", target: null };
        obj1.target = tmp2;
        closure_1_0.emit(obj1);
      }
    }
    if (current < tmp2) {
      let flag3 = true;
      const obj3 = closure_1_1;
      if (closure_1_1) {
        flag3 = obj3.isFocused();
      }
      if (flag3) {
        if (current !== undefined) {
          const obj6 = { type: "blur", target: null };
          obj6.target = current;
          closure_1_0.emit(obj6);
          closure_1_3.current = true;
          const obj7 = { type: "focus", target: null };
          obj7.target = tmp2;
          closure_1_0.emit(obj7);
        }
      }
    }
  }
}
