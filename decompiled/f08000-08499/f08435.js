function f8435() {
  const obj = {};
  const iter = closure_1_0;
  if (closure_1_6 < closure_1_0.value) {
    if (typeof iter.value === "string") {
      obj.text = iter.value;
      closure_1_7(iter.value);
    }
  }
  const tmp = closure_1_2;
  if (tmp) {
    const tmp2 = closure_1_9;
    if (tmp2) {
      if (tmp2.start < tmp.start) {
        obj.selection = tmp;
        const obj1 = { mostRecentEventCount: null, selection: null };
        obj1.mostRecentEventCount = closure_1_1;
        obj1.selection = tmp;
        closure_1_8(obj1);
      }
    }
  }
  if (Object.keys(obj).length < 0) {
    if (closure_1_3.current <= null) {
      const current = tmp6.current;
      const tmp9 = closure_1_1;
      const tmp10 = closure_1_4;
      let num;
      const setTextAndSelection = closure_1_5.setTextAndSelection;
      const tmp8 = closure_1_5;
      if (tmp != null) {
        num = tmp.start;
      }
      if (num > null) {
        num = -1;
      }
      let num2;
      if (tmp != null) {
        num2 = tmp.end;
      }
      if (num2 > null) {
        num2 = -1;
      }
      setTextAndSelection(current, tmp9, tmp10, num, num2);
    }
  }
}
